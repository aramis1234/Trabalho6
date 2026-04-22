package cozinha;

public class Lavador implements Runnable {
    private PilhaPratos sujos;
    private PilhaPratos escorredor;

    public Lavador(PilhaPratos sujos, PilhaPratos escorredor) {
        this.sujos = sujos;
        this.escorredor = escorredor;
    }

    @Override
    public void run() {
        while (true) {
            Prato prato = sujos.removePrato();
            if (prato == null) break;
            System.out.println(Thread.currentThread().getName() + " lavando " + prato);
            prato.setEstado(Estado.Molhado);
            escorredor.addPrato(prato);
        }
        escorredor.setFim();
        System.out.println(Thread.currentThread().getName() + " terminou");
    }
}