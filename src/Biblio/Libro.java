package Biblio;
public class Libro extends Elemento {
    private String autore;
    private String casaEditrice;
    private boolean isPrestito;
    
    public Libro(String titolo, String descrizione, String autore, String casaEditrice, boolean isPrestito){
        super(titolo, descrizione);
        this.autore = autore;
        this.casaEditrice = casaEditrice;
        this.isPrestito = isPrestito;
    }
    
    
}
