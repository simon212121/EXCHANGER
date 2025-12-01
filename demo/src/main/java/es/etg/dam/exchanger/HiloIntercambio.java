package es.etg.dam.exchanger;

import java.util.concurrent.Exchanger;

public class HiloIntercambio extends Thread {

    private Exchanger<String> exchanger;
    private String cadenaEnviada;

    public HiloIntercambio(Exchanger<String> exchanger, String cadenaEnviada, String nombre) {
        super(nombre);
        this.exchanger = exchanger;
        this.cadenaEnviada = cadenaEnviada;
    }

    @Override
    public void run() {
        try {
            String cadenaRecibida = exchanger.exchange(cadenaEnviada);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}