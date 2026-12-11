public class Veicolo{
    private String targa;
    private String marca;
    private int annoImmatricolazione;
    private double costoGiornaliero;

    Veicolo(String targa, String marca, int annoImmatricolazione, double costoGiornaliero){
        this.targa=targa;
        this.marca=marca;
        this.annoImmatricolazione=annoImmatricolazione;
        this.costoGiornaliero=costoGiornaliero;
    }

    public String getTarga() {
        return targa;
    }

    public String getMarca() {
        return marca;
    }
    
    public int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }

    public double getCostoGiornaliero() {
        return costoGiornaliero;
    }

    @Override
    public String toString() {
        return "Veicolo [targa=" + targa + ", marca=" + marca + ", annoImmatricolazione=" + annoImmatricolazione
                + ", costoGiornaliero=" + costoGiornaliero + "]";
    }

    public double calcolaCostoNoleggio(int giorni){
        return costoGiornaliero*giorni;
    }
}