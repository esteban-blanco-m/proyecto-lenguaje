import java.util.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.runtime.*;

public class EvalVisitor extends MilenguajeBaseVisitor<Object> {

    enum Tipo {
        ENTERO, DECIMAL, BOOLEANO, CADENA
    }

    static class Valor {
        final Tipo tipo;
        final Object val;

        Valor(Tipo t, Object v) {
            tipo = t;
            val = v;
        }

        public String toString() {
            return String.valueOf(val);
        }
    }

    static class Funcion {
        final List<String> params;
        final MilenguajeParser.BloqueContext cuerpo;

        Funcion(List<String> p, MilenguajeParser.BloqueContext c) {
            params = p;
            cuerpo = c;
        }
    }

    static class ReturnSignal extends RuntimeException {
        final Valor value;

        ReturnSignal(Valor v) {
            value = v;
        }
    }

    private final Deque<Map<String, Valor>> pila = new ArrayDeque<>();
    private final Deque<Map<String, Tipo>> pilaTipos = new ArrayDeque<>();
    private final Map<String, Funcion> funciones = new HashMap<>();
    private final Scanner in = new Scanner(System.in);

    public EvalVisitor() {
        // ámbito global
        pila.push(new HashMap<>());
        pilaTipos.push(new HashMap<>());
    }

    // ===== helpers de ámbitos =====
    private Map<String, Valor> top() {
        return pila.peek();
    }

    private Map<String, Tipo> topT() {
        return pilaTipos.peek();
    }

    private Valor buscarValor(String id) {
        for (Map<String, Valor> m : pila)
            if (m.containsKey(id))
                return m.get(id);
        throw new RuntimeException("Variable no declarada: " + id);
    }

    private Tipo buscarTipo(String id) {
        for (Map<String, Tipo> m : pilaTipos)
            if (m.containsKey(id))
                return m.get(id);
        throw new RuntimeException("Variable no declarada: " + id);
    }

    private void declarar(String id, Tipo t, Valor v) {
        if (top().containsKey(id))
            throw new RuntimeException("Redeclaración de variable: " + id);
        top().put(id, v);
        topT().put(id, t);
    }

    private void asignar(String id, Valor v) {
        for (Map<String, Valor> m : pila) {
            if (m.containsKey(id)) {
                Tipo t = buscarTipo(id);
                exigirTipo(t, v.tipo, "asignación a '" + id + "'");
                m.put(id, v);
                return;
            }
        }
        throw new RuntimeException("Variable no declarada: " + id);
    }

    private void exigirTipo(Tipo esperado, Tipo real, String donde) {
        if (esperado != real)
            throw new RuntimeException("Error de tipos en " + donde + ": se esperaba " + esperado + " y llegó " + real);
    }

    // ====== programa: 1ra pasada funciones, 2da ejecuta sentencias ======
    @Override
    public Object visitProg(MilenguajeParser.ProgContext ctx) {
        // coleccionar funciones
        for (MilenguajeParser.FuncionContext f : ctx.funcion()) {
            String nombre = f.ID().getText();
            List<String> ps = new ArrayList<>();
            if (f.params() != null) {
                for (TerminalNode id : f.params().ID())
                    ps.add(id.getText());
            }
            funciones.put(nombre, new Funcion(ps, f.bloque()));
        }
        // ejecutar sentencias en orden
        for (MilenguajeParser.SentenciaContext s : ctx.sentencia())
            visit(s);
        return null;
    }

    // ====== sentencias ======
    @Override
    public Object visitDeclaracion(MilenguajeParser.DeclaracionContext ctx) {
        String id = ctx.ID().getText();
        Tipo t = switch (ctx.getStart().getText()) {
            case "entero" -> Tipo.ENTERO;
            case "decimal" -> Tipo.DECIMAL;
            case "booleano" -> Tipo.BOOLEANO;
            case "cadena" -> Tipo.CADENA;
            default -> throw new RuntimeException("Tipo desconocido");
        };
        Valor v = switch (t) {
            case ENTERO -> new Valor(t, 0L);
            case DECIMAL -> new Valor(t, 0.0);
            case BOOLEANO -> new Valor(t, false);
            case CADENA -> new Valor(t, "");
        };
        if (ctx.expr() != null) {
            Valor r = (Valor) visit(ctx.expr());
            exigirTipo(t, r.tipo, "inicialización de '" + id + "'");
            v = r;
        }
        declarar(id, t, v);
        return null;
    }

    @Override
    public Object visitAsignar(MilenguajeParser.AsignarContext ctx) {
        String id = ctx.ID().getText();
        Valor v = (Valor) visit(ctx.expr());
        asignar(id, v);
        return null;
    }

    @Override
    public Object visitImprimir(MilenguajeParser.ImprimirContext ctx) {
        Valor v = (Valor) visit(ctx.expr());
        System.out.println(v.val);
        return null;
    }

    @Override
    public Object visitEscanear(MilenguajeParser.EscanearContext ctx) {
        String id = ctx.ID().getText();
        Tipo t = buscarTipo(id);
        System.out.print("Ingrese " + t + " para " + id + ": ");
        String s = in.nextLine();
        Valor v = switch (t) {
            case ENTERO -> new Valor(t, Long.parseLong(s));
            case DECIMAL -> new Valor(t, Double.parseDouble(s));
            case BOOLEANO -> {
                if (!s.equals("verdadero") && !s.equals("falso"))
                    throw new RuntimeException("Booleano debe ser 'verdadero' o 'falso'");
                yield new Valor(t, s.equals("verdadero"));
            }
            case CADENA -> new Valor(t, s);
        };
        asignar(id, v);
        return null;
    }

    @Override
    public Object visitSi(MilenguajeParser.SiContext ctx) {
        Valor c = (Valor) visit(ctx.expr());
        exigirTipo(Tipo.BOOLEANO, c.tipo, "condición de si");
        if ((Boolean) c.val)
            visit(ctx.sentencia(0));
        else if (ctx.sentencia().size() > 1)
            visit(ctx.sentencia(1));
        return null;
    }

    @Override
    public Object visitMientras(MilenguajeParser.MientrasContext ctx) {
        while (true) {
            Valor c = (Valor) visit(ctx.expr());
            exigirTipo(Tipo.BOOLEANO, c.tipo, "condición de mientras");
            if (!((Boolean) c.val))
                break;
            visit(ctx.sentencia());
        }
        return null;
    }

    @Override
    public Object visitPara(MilenguajeParser.ParaContext ctx) {
        // Puede haber: init = declaracion | asignar | vacío
        MilenguajeParser.DeclaracionContext initDecl = ctx.declaracion();

        // Como hay dos posiciones con 'asignar' (init y paso), ANTLR entrega una lista
        // 0..2
        java.util.List<MilenguajeParser.AsignarContext> asigs = ctx.asignar();
        MilenguajeParser.AsignarContext initAsig = null;
        MilenguajeParser.AsignarContext stepAsig = null;

        if (asigs.size() == 1) {
            if (initDecl == null)
                initAsig = asigs.get(0); // es el init
            else
                stepAsig = asigs.get(0); // solo hay paso
        } else if (asigs.size() == 2) {
            initAsig = asigs.get(0);
            stepAsig = asigs.get(1);
        }

        // init
        if (initDecl != null)
            visit(initDecl);
        if (initAsig != null)
            visit(initAsig);

        // loop
        while (true) {
            if (ctx.expr() != null) {
                Valor c = (Valor) visit(ctx.expr());
                exigirTipo(Tipo.BOOLEANO, c.tipo, "condición de para");
                if (!((Boolean) c.val))
                    break;
            }
            visit(ctx.sentencia());
            if (stepAsig != null)
                visit(stepAsig); // paso
        }
        return null;
    }

    @Override
    public Object visitRetornar(MilenguajeParser.RetornarContext ctx) {
        Valor v = (ctx.expr() == null) ? null : (Valor) visit(ctx.expr());
        throw new ReturnSignal(v);
    }

    @Override
    public Object visitFuncion(MilenguajeParser.FuncionContext ctx) {
        // ya se registran en visitProg(); no ejecutar aquí
        return null;
    }

    // ====== expresiones ======
    @Override
    public Object visitLiteral(MilenguajeParser.LiteralContext ctx) {
        if (ctx.INT() != null)
            return new Valor(Tipo.ENTERO, Long.parseLong(ctx.INT().getText()));
        if (ctx.FLOAT() != null)
            return new Valor(Tipo.DECIMAL, Double.parseDouble(ctx.FLOAT().getText()));
        if (ctx.STRING() != null)
            return new Valor(Tipo.CADENA, strip(ctx.STRING().getText()));
        if (ctx.VERDADERO() != null)
            return new Valor(Tipo.BOOLEANO, true);
        if (ctx.FALSO() != null)
            return new Valor(Tipo.BOOLEANO, false);
        throw new RuntimeException("Literal no reconocido");
    }

    private String strip(String s) {
        return s.substring(1, s.length() - 1);
    }

    @Override
    public Object visitPrimario(MilenguajeParser.PrimarioContext ctx) {
        if (ctx.literal() != null)
            return visit(ctx.literal());

        if (ctx.ID() != null && ctx.getChildCount() == 1) {
            return buscarValor(ctx.ID().getText()); // var
        }

        if (ctx.ID() != null && ctx.getChildCount() >= 3) {
            // llamada a función: ID '(' args? ')'
            String nombre = ctx.ID().getText();
            Funcion f = funciones.get(nombre);
            if (f == null)
                throw new RuntimeException("Función no definida: " + nombre);

            java.util.List<MilenguajeParser.ExprContext> argsCtx = (ctx.args() == null) ? java.util.List.of()
                    : ctx.args().expr();
            if (argsCtx.size() != f.params.size())
                throw new RuntimeException("Número de argumentos inválido en " + nombre +
                        ": se esperaban " + f.params.size() + " y llegaron " + argsCtx.size());

            pila.push(new java.util.HashMap<>());
            pilaTipos.push(new java.util.HashMap<>());
            Valor ret = null;
            try {
                for (int i = 0; i < argsCtx.size(); i++) {
                    Valor v = (Valor) visit(argsCtx.get(i));
                    declarar(f.params.get(i), v.tipo, v);
                }
                try {
                    visit(f.cuerpo);
                } catch (ReturnSignal r) {
                    ret = r.value;
                }
            } finally {
                pila.pop();
                pilaTipos.pop();
            }
            return ret == null ? new Valor(Tipo.ENTERO, 0L) : ret;
        }

        // '(' expr ')'
        if (ctx.getChildCount() == 3)
            return visit(ctx.expr());
        throw new RuntimeException("primario inválido");
    }

    @Override
    public Object visitUnExpr(MilenguajeParser.UnExprContext ctx) {
        if (ctx.primario() != null)
            return visit(ctx.primario());
        String op = ctx.getChild(0).getText();
        Valor v = (Valor) visit(ctx.unExpr());
        switch (op) {
            case "no":
                exigirTipo(Tipo.BOOLEANO, v.tipo, "operador 'no'");
                return new Valor(Tipo.BOOLEANO, !(Boolean) v.val);
            case "+":
                if (v.tipo == Tipo.ENTERO || v.tipo == Tipo.DECIMAL)
                    return v;
                break;
            case "-":
                if (v.tipo == Tipo.ENTERO)
                    return new Valor(Tipo.ENTERO, -((Long) v.val));
                if (v.tipo == Tipo.DECIMAL)
                    return new Valor(Tipo.DECIMAL, -((Double) v.val));
                break;
        }
        throw new RuntimeException("Operador unario incompatible: " + op + " con " + v.tipo);
    }

    @Override
    public Object visitPowExpr(MilenguajeParser.PowExprContext ctx) {
        Valor base = (Valor) visit(ctx.unExpr());
        if (ctx.powExpr() == null)
            return base;
        Valor exp = (Valor) visit(ctx.powExpr());
        if (base.tipo != exp.tipo)
            throw new RuntimeException("Tipos distintos en '^'");
        if (base.tipo == Tipo.ENTERO) {
            long b = (Long) base.val, e = (Long) exp.val;
            if (e < 0)
                throw new RuntimeException("Exponente entero negativo no permitido");
            long r = 1;
            for (long i = 0; i < e; i++)
                r *= b;
            return new Valor(Tipo.ENTERO, r);
        } else if (base.tipo == Tipo.DECIMAL) {
            return new Valor(Tipo.DECIMAL, Math.pow((Double) base.val, (Double) exp.val));
        }
        throw new RuntimeException("'^' solo numérico");
    }

    @Override
    public Object visitMulExpr(MilenguajeParser.MulExprContext ctx) {
        Valor v = (Valor) visit(ctx.powExpr(0));
        for (int i = 1; i < ctx.powExpr().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            Valor w = (Valor) visit(ctx.powExpr(i));
            v = opMul(op, v, w);
        }
        return v;
    }

    private Valor opMul(String op, Valor a, Valor b) {
        if (a.tipo != b.tipo || (a.tipo != Tipo.ENTERO && a.tipo != Tipo.DECIMAL))
            throw new RuntimeException("Operación '" + op + "' requiere números del mismo tipo");
        if (a.tipo == Tipo.ENTERO) {
            long x = (Long) a.val, y = (Long) b.val;
            return switch (op) {
                case "*" -> new Valor(Tipo.ENTERO, x * y);
                case "/" -> new Valor(Tipo.ENTERO, x / y);
                case "%" -> new Valor(Tipo.ENTERO, x % y);
                default -> throw new RuntimeException("Op inválido: " + op);
            };
        } else {
            double x = (Double) a.val, y = (Double) b.val;
            return switch (op) {
                case "*" -> new Valor(Tipo.DECIMAL, x * y);
                case "/" -> new Valor(Tipo.DECIMAL, x / y);
                case "%" -> new Valor(Tipo.DECIMAL, x % y);
                default -> throw new RuntimeException("Op inválido: " + op);
            };
        }
    }

    @Override
    public Object visitAddExpr(MilenguajeParser.AddExprContext ctx) {
        Valor v = (Valor) visit(ctx.mulExpr(0));
        for (int i = 1; i < ctx.mulExpr().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            Valor w = (Valor) visit(ctx.mulExpr(i));
            v = opAdd(op, v, w);
        }
        return v;
    }

    private Valor opAdd(String op, Valor a, Valor b) {
        if (op.equals("+") && a.tipo == Tipo.CADENA && b.tipo == Tipo.CADENA)
            return new Valor(Tipo.CADENA, (String) a.val + (String) b.val);

        if (a.tipo != b.tipo || (a.tipo != Tipo.ENTERO && a.tipo != Tipo.DECIMAL))
            throw new RuntimeException("Operación '" + op + "' requiere números del mismo tipo");
        if (a.tipo == Tipo.ENTERO) {
            long x = (Long) a.val, y = (Long) b.val;
            return op.equals("+") ? new Valor(Tipo.ENTERO, x + y) : new Valor(Tipo.ENTERO, x - y);
        } else {
            double x = (Double) a.val, y = (Double) b.val;
            return op.equals("+") ? new Valor(Tipo.DECIMAL, x + y) : new Valor(Tipo.DECIMAL, x - y);
        }
    }

    @Override
    public Object visitRelExpr(MilenguajeParser.RelExprContext ctx) {
        Valor v = (Valor) visit(ctx.addExpr(0));
        for (int i = 1; i < ctx.addExpr().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            Valor w = (Valor) visit(ctx.addExpr(i));
            if (v.tipo != w.tipo || (v.tipo != Tipo.ENTERO && v.tipo != Tipo.DECIMAL))
                throw new RuntimeException("Comparación '" + op + "' requiere números del mismo tipo");
            boolean b = switch (op) {
                case "<" -> (v.tipo == Tipo.ENTERO) ? ((Long) v.val) < ((Long) w.val)
                        : ((Double) v.val) < ((Double) w.val);
                case "<=" -> (v.tipo == Tipo.ENTERO) ? ((Long) v.val) <= ((Long) w.val)
                        : ((Double) v.val) <= ((Double) w.val);
                case ">" -> (v.tipo == Tipo.ENTERO) ? ((Long) v.val) > ((Long) w.val)
                        : ((Double) v.val) > ((Double) w.val);
                case ">=" -> (v.tipo == Tipo.ENTERO) ? ((Long) v.val) >= ((Long) w.val)
                        : ((Double) v.val) >= ((Double) w.val);
                default -> throw new RuntimeException("Op relacional inválido: " + op);
            };
            v = new Valor(Tipo.BOOLEANO, b);
        }
        return v;
    }

    @Override
    public Object visitEqExpr(MilenguajeParser.EqExprContext ctx) {
        Valor v = (Valor) visit(ctx.relExpr(0));
        for (int i = 1; i < ctx.relExpr().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            Valor w = (Valor) visit(ctx.relExpr(i));
            if (v.tipo != w.tipo)
                throw new RuntimeException("Comparación '" + op + "' entre tipos distintos");
            boolean b = op.equals("==") ? v.val.equals(w.val) : !v.val.equals(w.val);
            v = new Valor(Tipo.BOOLEANO, b);
        }
        return v;
    }

    @Override
    public Object visitAndExpr(MilenguajeParser.AndExprContext ctx) {
        Valor v = (Valor) visit(ctx.eqExpr(0));
        int n = ctx.eqExpr().size();
        if (n == 1) {
            // No hay operador 'y' -> devuelve el valor tal cual (puede ser entero, decimal,
            // etc.)
            return v;
        }
        // Hay al menos un 'y'
        exigirTipo(Tipo.BOOLEANO, v.tipo, "operador 'y'");
        for (int i = 1; i < n; i++) {
            if (!((Boolean) v.val))
                return new Valor(Tipo.BOOLEANO, false); // short-circuit
            Valor w = (Valor) visit(ctx.eqExpr(i));
            exigirTipo(Tipo.BOOLEANO, w.tipo, "operador 'y'");
            v = new Valor(Tipo.BOOLEANO, (Boolean) v.val && (Boolean) w.val);
        }
        return v;
    }

    @Override
    public Object visitOrExpr(MilenguajeParser.OrExprContext ctx) {
        Valor v = (Valor) visit(ctx.andExpr(0));
        int n = ctx.andExpr().size();
        if (n == 1) {
            // No hay operador 'o'
            return v;
        }
        // Hay al menos un 'o'
        exigirTipo(Tipo.BOOLEANO, v.tipo, "operador 'o'");
        for (int i = 1; i < n; i++) {
            if ((Boolean) v.val)
                return new Valor(Tipo.BOOLEANO, true); // short-circuit
            Valor w = (Valor) visit(ctx.andExpr(i));
            exigirTipo(Tipo.BOOLEANO, w.tipo, "operador 'o'");
            v = new Valor(Tipo.BOOLEANO, (Boolean) v.val || (Boolean) w.val);
        }
        return v;
    }
}