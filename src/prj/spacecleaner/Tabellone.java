/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class Tabellone {

    private Cella[][] griglia;
    private int oggRimanenti;

    public Tabellone(int n, int m) {
        griglia = new Cella[n][m];
        oggRimanenti = 0;
    }

    public void setCella(int x, int y, Cella cella) {
        griglia[x][y] = cella;

        if (cella != null
                && cella.getOggetto() != null
                && cella.getOggetto().isRecuperabile()) {

            oggRimanenti++;
        }
    }

    public int getOggRimanenti() {
        return oggRimanenti;
    }

    public Cella[][] getGriglia() {
        return griglia;
    }

    public int estraiOggetto(int x, int y) {

        int punti = 0;
        Cella cella = griglia[x][y];

        if (cella != null && !cella.isVisionata()) {

            cella.setVisionata(true);
            Oggetto oggetto = cella.getOggetto();

            if (oggetto != null && oggetto.isRecuperabile()) {

                punti = oggetto.getPunteggio();

                if (oggetto instanceof DetritiSpeciali ds) {
                    punti = ds.getPunteggioTotale();
                }

                oggRimanenti--;
            }
        }

        return punti;
    }

    @Override
    public String toString() {

        String risultato = "";

        for (int i = 0; i < griglia.length; i++) {
            for (int j = 0; j < griglia[i].length; j++) {

                if (griglia[i][j] != null) {
                    risultato = risultato + griglia[i][j].toString();
                } else {
                    risultato = risultato + "[ null ]";
                }

                risultato = risultato + " ";
            }
            risultato = risultato + "\n";
        }

        return risultato;
    }
}
