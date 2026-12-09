public class ProdottoElettronico extends Prodotto {
    private int mesiGaranzia;

    public ProdottoElettronico(String nome, double prezzo, int quantita, int mesiGaranzia) {
        super(nome, prezzo, quantita);
        this.mesiGaranzia = mesiGaranzia;
    }

    public int getMesiGaranzia() {
        return mesiGaranzia;
    }

    public static double discountPrice(int price, double discount) {
        double multiplier = 1 - (discount / 100);
        return price * multiplier;
    }

    @Override
    public String descrivi() {
        return "[Elettronico] " + super.descrivi() + " | Garanzia: " + mesiGaranzia + " mesi";
    }
}
