import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Object> transportes = new ArrayList<Object>();

        Transporte transporteGenerico = new Transporte("Generico", 2018);
        Furgon furgon = new Furgon("Volvo", 2020, 10.5f);
        Ciclo ciclo = new Ciclo("Trek", 2023, 21);

        transportes.add(transporteGenerico);
        transportes.add(furgon);
        transportes.add(ciclo);

        for (Object obj : transportes) {
            if (obj instanceof Transporte) {
                Transporte transporte = (Transporte) obj;
                System.out.println(transporte.mostrarInfo());
                transporte.acelerar();
            } else if (obj instanceof Furgon) {
                Furgon furgonObj = (Furgon) obj;
                System.out.println(furgonObj.mostrarInfo());
                furgonObj.acelerar();
            } else if (obj instanceof Ciclo) {
                Ciclo cicloObj = (Ciclo) obj;
                System.out.println(cicloObj.mostrarInfo());
                cicloObj.acelerar();
            }
            System.out.println();
        }
    }
}