package Biblio;
public abstract class Elemento {
    private String titolo;
    private String descrizione;
    
    public Elemento(String titolo, String descrizione){
        this.titolo = titolo;
        this.descrizione = descrizione;
    }
}
