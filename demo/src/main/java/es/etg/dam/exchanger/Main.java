package es.etg.dam.exchanger;

import java.util.concurrent.Exchanger;

public class Main {
    public static void main(String[] args) {

        Exchanger<String> exchanger = new Exchanger<>();

        HiloIntercambio hilo1 = new HiloIntercambio(exchanger, "Hola!", "Hilo-1");
        HiloIntercambio hilo2 = new HiloIntercambio(exchanger, "Adios", "Hilo-2");

        hilo1.start();
        hilo2.start();
    }
}