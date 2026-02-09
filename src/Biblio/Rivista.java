package Biblio;
public class Rivista extends Elemento {
    private String casaEditrice;
    private int mese;
    private int annoDiPubblicazione;
    
    public Rivista(String titolo, String descrizione, String casaEditrice, int mese, int annoDiPubblicazione){
        super(titolo, descrizione);
        this.casaEditrice = casaEditrice;
        this.mese = mese;
        this.annoDiPubblicazione = annoDiPubblicazione;
    }
    
    
}
