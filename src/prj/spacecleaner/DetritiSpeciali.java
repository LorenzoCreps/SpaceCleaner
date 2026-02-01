/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class DetritiSpeciali extends Oggetto {

    private int bonus;
    private String descrizione;

    public DetritiSpeciali(int punteggio, String nome, int bonus, String descrizione) {
        super(punteggio, nome, true);
        this.bonus = bonus;
        this.descrizione = descrizione;
    }

    public int getBonus() {
        return bonus;
    }

    public int getPunteggioTotale() {
        return super.getPunteggio() + bonus;
    }

    public String getDescrizione() {
        return descrizione;
    }

    @Override
    public String toString() {
        return "DetritiSpeciali{" + super.toString() + "bonus=" + bonus + ", descrizione=" + descrizione + '}';
    }

}
