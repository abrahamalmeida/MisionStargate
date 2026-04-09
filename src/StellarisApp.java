import java.util.Scanner;
import java.util.Random;

public class StellarisApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random azar = new Random();
        boolean simulacionActiva = true;

        System.out.println("\n");
        System.out.println("   AGENCIA ESPACIAL STELLARIS - version 1");
        System.out.println("\n");

        //Parte de configuracion
        System.out.print("\nIngrese el nombre de su nave: ");
        String nombre = sc.nextLine();

        Nave miNave = NaveFactory.crearNave("exploracion", nombre);

        Mision mision = new Mision();
        mision.setEstado(new EstadoPreparacion());


        // Parte de preparacion adaptando radar
        System.out.println("\n[SISTEMA]: Adaptando radares externos...");
        RadarAntiguo viejo = new RadarAntiguo();
        SistemaRadar radar = new RadarAdapter(viejo);

        radar.escanear();


        // Parte de la simulacion
        while (simulacionActiva) {

            System.out.println("\n PANEL DE CONTROL: ");
            System.out.println("1. Revisar Sistemas");
            System.out.println("2. Seleccionar Destino");
            System.out.println("3. Iniciar Despegue");
            System.out.println("4. Abortar Misión");
            System.out.print("Seleccione una opción: ");

            String op = sc.nextLine();

            switch (op) {

                case "1":
                    mision.actualizar();
                    break;

                case "2":
                    System.out.println("\n RUTAS DISPONIBLES: ");
                    System.out.println("A. Marte");
                    System.out.println("B. Luna");
                    System.out.println("C. Saturno");
                    System.out.print("Elija su destino: ");
                    String sel = sc.nextLine().toUpperCase();

                    if (sel.equals("A")) mision.setDestino("Marte");
                    else if (sel.equals("B")) mision.setDestino("Luna");
                    else mision.setDestino("Saturno");

                    System.out.println("[SISTEMA]: Destino actualizado a " + mision.getDestino() + "..");
                    break;

                case "3":
                    if (mision.getDestino().equals("No seleccionado")) {
                        System.out.println("\n[ERROR]: Debe seleccionar un destino antes de despegar.");
                        break;
                    }

                    System.out.println("\n[!] Iniciando secuencia de ignición...");

                    if (azar.nextInt(100) > 20) {
                        mision.despegar();
                        miNave.despegar();

                        mision.setEstado(new EstadoEnVuelo());
                        mision.setReporte("ÉXITO TOTAL: Tu nave alcanzó la órbita de " + mision.getDestino() + ".");

                        mision.actualizar();

                        System.out.println("\nPresione ENTER para finalizar la misión...");
                        sc.nextLine();
                        simulacionActiva = false;
                    }
                    else {
                        System.out.println("\n[ALERTA]: ¡FALLO EN EL MOTOR PRINCIPAL!");
                        System.out.println(">>> EXPLOSIÓN EN LA PLATAFORMA <<<");

                        mision.setReporte("FRACASO: Nave destruida intentando ir a " + mision.getDestino() + ".");
                        simulacionActiva = false;
                    }
                    break;

                case "4":
                    System.out.println("\nAbortando... Sistemas apagados.");
                    mision.setReporte("ABORTADA: Cancelada por el comandante.");
                    simulacionActiva = false;
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }


        // El reporte final
        System.out.println("\n\n");
        System.out.println("        REPORTE FINAL DE MISIÓN");
        System.out.println("\n");
        System.out.println("NAVE: " + miNave.nombre);
        System.out.println("DESTINO: " + mision.getDestino());
        System.out.println("RESULTADO: " + mision.getReporte());
        System.out.println("\n");
        System.out.println("TELEMETRIA FINAL:");
        System.out.println("> Combustible: " + mision.getCombustible() + "%");
        System.out.println("> Velocidad: " + mision.getVelocidad() + " km/h");
        System.out.println("\n");

    }
}