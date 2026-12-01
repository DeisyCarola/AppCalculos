package edu.itszn.appcalculos;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Calculos calculos = new Calculos();
        double[] numeros = {2, 1, 9, 6};
        double[] conNegativos = {2, -3, -4, 5};
        double limite = 5;

        System.out.println("Arreglo: " + Arrays.toString(numeros));
        System.out.println("Sumatoria: " + calculos.sumar(numeros));
        System.out.println("Promedio: " + calculos.promediar(numeros));
        System.out.println("Elementos mayores que " + limite + ": "
                + calculos.contarExcedentes(numeros, limite));
        System.out.println("Invertido: " + Arrays.toString(calculos.invertir(numeros)));
        System.out.println("Arreglo con negativos: " + Arrays.toString(conNegativos));
        System.out.println("Valores absolutos: "
                + Arrays.toString(calculos.absolutos(conNegativos)));
    }
}
