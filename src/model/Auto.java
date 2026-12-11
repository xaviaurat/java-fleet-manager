public class Auto extends Veicolo {
    private int nPosti;

    Auto(String targa, String marca, int annoImmatricolazione, double costoGiornaliero, int nPosti){
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.nPosti=nPosti;
    }

    
}
