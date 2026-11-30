package tiendadispositivo.interfaz;

import tiendadispositivo.modelo.CamaraSeguridad;
import tiendadispositivo.modelo.Computador;
import tiendadispositivo.modelo.Dispositivo;

import java.util.ArrayList;
import java.util.List;

public class MainPolimorfismo {
    static void main() {
        Dispositivo d = new Computador(1,"hp",32);
        Dispositivo[] arrayDispositivo = new Dispositivo[3];
        List<Dispositivo> listaDispositivo = new ArrayList<Dispositivo>();

        System.out.println(d.mostrarInformacion());

        arrayDispositivo[0] = new Computador(2,"mac",64);
        arrayDispositivo[1] = new CamaraSeguridad(3,"patito",1028);
        arrayDispositivo[2] = new Computador(4,"dell",32);

        listaDispositivo.add(new Computador(4,"dell",32));
        listaDispositivo.add(new Computador(2,"mac",64));
        listaDispositivo.add(new CamaraSeguridad(3,"patito",1028));

        prenderArray(arrayDispositivo);
        mostrarInfoArray(arrayDispositivo);
    }
    public static void prenderArray(Dispositivo[] arreglo){
        System.out.println("Prendiendo el arreglo de dispositivos");
        for(int i = 0; i < arreglo.length; i++){
            System.out.println(arreglo[i].prender());
        }
    }
    public static void apagarLista(ArrayList<Dispositivo> lista){
        System.out.println("Apagando la lista de dispositivos");
        for(Dispositivo d: lista){
            System.out.println(d.apagar());
        }
    }
    public static void mostrarInfoArray(Dispositivo[] arreglo){
        System.out.println("Mostrando información del arreglo");
        for(Dispositivo d:arreglo){
            System.out.println(d.mostrarInformacion());
        }
    }

    public static void mostrarInfoLista(ArrayList<Dispositivo> lista){
        System.out.println("Mostrando información de la lista");
        for(Dispositivo d:lista){
            System.out.println(d.mostrarInformacion());
        }
    }
}
