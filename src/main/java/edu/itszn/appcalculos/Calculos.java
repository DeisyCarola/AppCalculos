package edu.itszn.appcalculos;

public class Calculos {

    /** Regresa la sumatoria de los elementos. */
    public double sumar(double[] numeros) {
        double suma = 0;
        for (double n : numeros) {
            suma += n;
        }
        return suma;
    }

    /** Regresa el promedio de los elementos. */
    public double promediar(double[] numeros) {
        if (numeros.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede estar vacio");
        }
        return sumar(numeros) / numeros.length;
    }

    /** Regresa la cantidad de elementos mayores que el limite. */
    public int contarExcedentes(double[] numeros, double limite) {
        int cantidad = 0;
        for (double n : numeros) {
            if (n > limite) {
                cantidad++;
            }
        }
        return cantidad;
    }

    /** Regresa un arreglo nuevo con los elementos en orden inverso. */
    public double[] invertir(double[] numeros) {
        double[] resultado = new double[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            resultado[i] = numeros[numeros.length - 1 - i];
        }
        return resultado;
    }

    /** Regresa un arreglo nuevo con los valores absolutos. */
    public double[] absolutos(double[] numeros) {
        double[] resultado = new double[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            resultado[i] = Math.abs(numeros[i]);
        }
        return resultado;
    }
}
