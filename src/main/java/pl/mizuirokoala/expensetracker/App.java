package main.java.pl.mizuirokoala.expensetracker;

import main.java.pl.mizuirokoala.expensetracker.ui.ConsoleMenu;

public class App {
    public static void main(String[] args){

        ConsoleMenu menu = new ConsoleMenu();
        menu.start();

    }
}






/*Scanner skan = new Scanner(System.in);
        Random secret = new Random();
        int proba = 0;
        int strzal = 0;

        int wylosowanaLiczba = secret.nextInt(100);
        System.out.println("Losuje liczbe z zakresu od 0 do 100 ");

        while (strzal != wylosowanaLiczba) {
            System.out.println("Zgadnij jaka to liczba: ");
            strzal = skan.nextInt();
            proba++;
            if (strzal < wylosowanaLiczba) {
                System.out
                        .println("Podaj większą liczbę");
            } else if (strzal > wylosowanaLiczba) {
                System.out.println(
                        "Podaj mniejszą liczbę");
            } else if (strzal == wylosowanaLiczba) {
                System.out.println("Bravo!Zgadles w probie: " + proba);
            }
        }*/