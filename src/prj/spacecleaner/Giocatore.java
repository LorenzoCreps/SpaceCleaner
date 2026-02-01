/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prj.spacecleaner;

/**
 *
 * @author Loren
 */
public class Giocatore {

    private String nome;
    private int punteggio;

    public Giocatore(String nome) {
        this.nome = nome;
        this.punteggio = 0;
    }

    public String getNome() {
        return nome;
    }

    public int getPunteggio() {
        return punteggio;
    }

    public void aggiungiPunti(int punti) {
        punteggio += punti;
    }

    public void togliPunti(int punti) {
        punteggio -= punti;
        if (punteggio < 0) {
            punteggio = 0;
        }
    }

    @Override
    public String toString() {
        return "Giocatore{" + "nome=" + nome + ", punteggio=" + punteggio + '}';
    }

}
