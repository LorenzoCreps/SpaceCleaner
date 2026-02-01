/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class Cella {

    private Oggetto oggetto;
    private boolean visionata;

    public Cella(Oggetto oggetto) {
        this.oggetto = oggetto;
        this.visionata = false;
    }

    public Oggetto getOggetto() {
        return oggetto;
    }

    public boolean isVisionata() {
        return visionata;
    }

    public void setVisionata(boolean visionata) {
        this.visionata = visionata;
    }

    public void setOggetto(Oggetto oggetto) {
        this.oggetto = oggetto;
    }

    @Override
    public String toString() {
        String risultato;

        if (!visionata) {
            risultato = "[ ? ]";
        } else if (oggetto == null) {
            risultato = "[ vuota ]";
        } else {
            risultato = "[ " + oggetto.getNome() + " ]";
        }

        return risultato;
    }
}
