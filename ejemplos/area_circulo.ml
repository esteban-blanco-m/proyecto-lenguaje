decimal pi;
decimal radio;
decimal area;

pi = 3.141592653589793;

escanear(radio);

si (radio > 0.0) {
    area = pi * radio * radio;
    imprimir("El área es: ");
    imprimir(area);
} sino {
    imprimir("Error: el radio debe ser mayor a 0.");
}
