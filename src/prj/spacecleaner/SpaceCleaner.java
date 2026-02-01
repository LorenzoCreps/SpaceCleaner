/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
import java.util.ArrayList;

public class SpaceCleaner {

    private ArrayList<Giocatore> giocatori;
    private Tabellone tabellone;
    private int turno;

    public SpaceCleaner(int righe, int colonne) {
        this.tabellone = new Tabellone(righe, colonne);
        this.giocatori = new ArrayList<>();
        this.turno = 0;
    }

    public void aggiungiGiocatore(Giocatore giocatore) {
        giocatori.add(giocatore);
    }

    public Giocatore getGiocatoreCorrente() {
        return giocatori.get(turno);
    }

    /**
     * Il giocatore corrente tenta di pescare la cella (x, y) Aggiorna il
     * punteggio e il tabellone
     *
     * @param x
     * @param y
     */
    public void pescata(int x, int y) {

        Giocatore giocatore = getGiocatoreCorrente();
        Cella cella = tabellone.getGriglia()[x][y];

        int punti = tabellone.estraiOggetto(x, y);

        if (cella != null && cella.getOggetto() != null) {
            Oggetto oggetto = cella.getOggetto();

            if (oggetto instanceof Anomalie anomalie) {
                giocatore.togliPunti(anomalie.getPenalita());
            } else {
                giocatore.aggiungiPunti(punti);
            }
        }

        turno = (turno + 1) % giocatori.size();
    }

    public boolean partitaFinita() {
        return tabellone.getOggRimanenti() <= 0;
    }

    public void stampaClassifica() {
        String ris = "classifica";
        for (Giocatore g : giocatori) {
            ris += g.toString();
        }
    }

    public Tabellone getTabellone() {
        return tabellone;
    }
}
