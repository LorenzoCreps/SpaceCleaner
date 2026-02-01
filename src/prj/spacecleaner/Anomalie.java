/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class Anomalie extends Oggetto {

    private String descrizione;
    private int penalita;

    public Anomalie(String nome, String descrizione, int penalita) {
        super(0, nome, false);
        this.descrizione = descrizione;
        this.penalita = penalita;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public int getPenalita() {
        return penalita;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setPenalita(int penalita) {
        this.penalita = penalita;
    }

    @Override
    public String toString() {
        return "Anomalie{" + super.toString() + "descrizione=" + descrizione + ", penalita=" + penalita + '}';
    }

}
