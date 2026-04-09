// Patron estructural - Adapter

interface SistemaRadar {
    void escanear();
}


class RadarAntiguo {

    void detectarPresencia() {
        System.out.println("[Radar 1984] Escaneando el espacio profundo por pulsos de radio...");
    }

}


class RadarAdapter implements SistemaRadar {

    private RadarAntiguo viejoRadar;

    public RadarAdapter(RadarAntiguo viejo) {
        this.viejoRadar = viejo;
    }

    @Override
    public void escanear() {

        // Adaptamos el viejo metodo al nombre del nuevo
        viejoRadar.detectarPresencia();
    }

}