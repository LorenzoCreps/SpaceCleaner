/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public abstract class Oggetto {

    private int punteggio;
    private String nome;
    private boolean recuperabile;

    public Oggetto(int punteggio, String nome, boolean recuperabile) {
        this.punteggio = punteggio;
        this.nome = nome;
        this.recuperabile = recuperabile;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public String getNome() {
        return nome;
    }

    public boolean isRecuperabile() {
        return recuperabile;
    }

    public void setPunteggio(int punteggio) {
        this.punteggio = punteggio;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setRecuperabile(boolean recuperabile) {
        this.recuperabile = recuperabile;
    }

    @Override
    public String toString() {
        return "Oggetto{" + "punteggio=" + punteggio + ", nome=" + nome + ", recuperabile=" + recuperabile + '}';
    }
}
