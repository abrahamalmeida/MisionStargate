// Patron de comportamiento - State

import java.util.Random;

interface EstadoMision {
    void ejecutarAccion(Mision context);
}


class EstadoPreparacion implements EstadoMision {

    @Override
    public void ejecutarAccion(Mision context) {
        System.out.println("\n REVISIÓN PRE-VUELO:");
        System.out.println("> Destino actual: " + context.getDestino());
        System.out.println("> Combustible: " + context.getCombustible() + "%");
        System.out.println("> Oxígeno: " + context.getOxigeno() + "%");
        System.out.println("> Velocidad: " + context.getVelocidad() + " km/h");
        System.out.println("> Status: La nave esta en la plataforma de lanzamiento.");
    }

}


class EstadoEnVuelo implements EstadoMision {

    @Override
    public void ejecutarAccion(Mision context) {
        context.consumirRecursos();

        System.out.println("\n MONITOREO DE VUELO HACIA " + context.getDestino().toUpperCase() + ":");
        System.out.println("> Velocidad: " + context.getVelocidad() + " km/h");
        System.out.println("> Combustible restante: " + context.getCombustible() + "%");
        System.out.println("> Trayectoria: SE ENCUENTRA ESTABLE VOLANDO HACIA EL OBJETIVO.");
    }

}


class Mision {

    private EstadoMision estadoActual;
    private int combustible;
    private int oxigeno;
    private int velocidad;
    private String destino = "No seleccionado";
    private String reporteFinal = "La Misión fue cancelada antes del despegue.";

    private Random rnd = new Random();

    public Mision() {

        this.combustible = 95 + rnd.nextInt(6);
        this.oxigeno = 100;
        this.velocidad = 0;
    }


    public void setEstado(EstadoMision nuevoEstado) {
        this.estadoActual = nuevoEstado;
    }

    public void setReporte(String mensaje) {
        this.reporteFinal = mensaje;
    }

    public String getReporte() {
        return reporteFinal;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getDestino() {
        return destino;
    }

    public void actualizar() {
        estadoActual.ejecutarAccion(this);
    }
9
    public void despegar() {
        this.velocidad = 27500 + rnd.nextInt(1500);
    }

    public void consumirRecursos() {
        if (combustible > 5) {
            combustible -= rnd.nextInt(3);
        }
    }

    public int getCombustible() { return combustible; }
    public int getOxigeno() { return oxigeno; }
    public int getVelocidad() { return velocidad; }

}