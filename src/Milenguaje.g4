grammar Milenguaje;

// Entrada 
prog : (sentencia | funcion)* EOF ;




//  Sentencias
sentencia
  : declaracion ';'
  | asignar ';'
  | imprimir ';'
  | escanear ';'
  | si
  | mientras
  | para
  | retornar ';'
  | bloque
  ;




bloque : '{' sentencia* '}' ;




// Declaraciones / asignaciones 
declaracion : ('entero' | 'decimal' | 'booleano' | 'cadena') ID ('=' expr)? ;
asignar     : ID '=' expr ;




// I/O 
imprimir : 'imprimir' '(' expr ')' ;
escanear : 'escanear' '(' ID ')' ; // lee a variable




// Control de flujo 
si       : 'si' '(' expr ')' sentencia ('sino' sentencia)? ;
mientras : 'mientras' '(' expr ')' sentencia ;
para     : 'para' '(' (declaracion | asignar)? ';' expr? ';' asignar? ')' sentencia ;




//  Funciones
funcion  : 'funcion' ID '(' params? ')' bloque ;
params   : ID (',' ID)* ;
retornar : 'retornar' expr? ;





// Expresiones 
expr    : orExpr ;
orExpr  : andExpr ( 'o' andExpr )* ;
andExpr : eqExpr  ( 'y' eqExpr )* ;
eqExpr  : relExpr ( ('==' | '!=') relExpr )* ;
relExpr : addExpr ( ('<' | '<=' | '>' | '>=') addExpr )* ;
addExpr : mulExpr ( ('+' | '-') mulExpr )* ;
mulExpr : powExpr ( ('*' | '/' | '%') powExpr )* ;
powExpr : unExpr  ( '^' powExpr )? ;                // derecha-asociativa
unExpr  : ('no' | '+' | '-') unExpr | primario ;
primario
  : literal
  | ID '(' args? ')'   
  | ID                 
  | '(' expr ')'       
  ;
args : expr (',' expr)* ;




// Literales 
literal : INT | FLOAT | STRING | VERDADERO | FALSO ;


// Booleanos como tokens (más claro en el visitor)
VERDADERO : 'verdadero' ;
FALSO     : 'falso' ;




//Léxico
// ID ≤ 10 caracteres (validación por acción)
ID
  : ALPHA
  | ALPHA ALNUM
  | ALPHA ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM
  | ALPHA ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM ALNUM
  ;




// Números
INT   : [0-9]+ ;
FLOAT : [0-9]+ '.' [0-9]+ ([eE][+-]?[0-9]+)? ;




// Cadenas (versión simple, una línea, sin escapes avanzados)
STRING : '"' .*? '"' ;




// Espacios y comentarios (se ignoran)
WS            : [ \t\r\n]+    -> skip ;
LINE_COMMENT  : '//' ~[\r\n]* -> skip ;
BLOCK_COMMENT : '/*' .*? '*/' -> skip ;
ALPHA : [a-zA-Z_] ;
ALNUM : [a-zA-Z_0-9] ;