/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class PrjSpaceCleaner {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        SpaceCleaner gioco = new SpaceCleaner(3, 3);

        gioco.aggiungiGiocatore(new Giocatore("Alice"));
        gioco.aggiungiGiocatore(new Giocatore("Bob"));

        gioco.getTabellone().setCella(0, 0, new Cella(new Detriti(10, "Detrito1", "Navetta")));
        gioco.getTabellone().setCella(1, 1, new Cella(new DetritiSpeciali(15, "DetritoSpeciale1", 5, "Bonus extra")));
        gioco.getTabellone().setCella(2, 2, new Cella(new Anomalie("Anomalia1", "Distorsione spazio", 5)));

        gioco.pescata(0, 0);

        gioco.pescata(2, 2);

        gioco.stampaClassifica();

        System.out.println(gioco.getTabellone());
    }

}
