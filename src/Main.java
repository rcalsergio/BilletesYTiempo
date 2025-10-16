import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] billetes = {500, 200, 100, 50, 20, 10, 5};
        getBilletes(802, billetes);


    }

    public static void getBilletes(int euros, int[] billetes){
        System.out.println("Billetes = " + euros );
        int resto = euros;

        for(int i = 0; i < billetes.length; i++){
            if(resto >= billetes[i]) {
                System.out.println(resto / billetes[i] + " Billete de " + billetes[i]);
                resto = resto % billetes[i];
            }
        }
        System.out.println("Resto: " + resto);
    }

    public static void conversionTiempo(int tiempoTotal){
        int horas = tiempoTotal/3600;
        int minutos = (tiempoTotal%3600)/60;
        int segundos = tiempoTotal%60;
        System.out.println("Horas: " + horas + " Minutos: " + minutos + " Segundos: " + segundos);

    }
}