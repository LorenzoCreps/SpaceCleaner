/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class Detriti extends Oggetto {

    private String origine;

    public Detriti(int punteggio, String nome, String origine) {
        super(punteggio, nome, true);
        this.origine = origine;
    }

    public String getOrigine() {
        return origine;
    }

    public void setOrigine(String origine) {
        this.origine = origine;
    }

    @Override
    public String toString() {
        return "Detriti{" + super.toString() + "origine=" + origine + '}';
    }

}
