package cozinha;

import java.util.Arrays;

public class PilhaPratos {
    private Prato[] pratos;
    private int qtde;
    private boolean fim;

    public PilhaPratos(int tamanho) {
        pratos = new Prato[tamanho];
    }

    public synchronized void addPrato(Prato prato) {
        while (qtde >= pratos.length) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        pratos[qtde++] = prato;
        notifyAll();
    }

    public synchronized Prato removePrato() {
        while (!fim && qtde == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        if (qtde > 0) {
            Prato prato = pratos[--qtde];
            pratos[qtde] = null;
            notifyAll();
            return prato;
        }

        return null;
    }

    public synchronized void setFim() {
        fim = true;
        notifyAll();
    }

    public synchronized boolean temPrato() {
        return qtde > 0;
    }

    public synchronized boolean temEspaco() {
        return qtde < pratos.length;
    }

    @Override
    public String toString() {
        return Arrays.toString(pratos);
    }
}