// Patron creacional - Factory Method

abstract class Nave {
    String nombre;

    abstract void despegar();
}


class NaveExploracion extends Nave {
    @Override
    void despegar() {
        System.out.println("\n[SISTEMA]: Nave de Exploración " + nombre + " iniciando motores ionicos..");
    }
}


class NaveCarga extends Nave {
    @Override
    void despegar() {
        System.out.println("\n[SISTEMA]: Nave de Carga " + nombre + " activando propulsores pesados..");
    }
}


class NaveFactory {

    public static Nave crearNave(String tipo, String nombre) {
        if (tipo.equalsIgnoreCase("exploracion")) {
            Nave n = new NaveExploracion();
            n.nombre = nombre;
            return n;
        } else {
            Nave n = new NaveCarga();
            n.nombre = nombre;
            return n;
        }
    }

}