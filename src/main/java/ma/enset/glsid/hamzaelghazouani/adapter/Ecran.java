package ma.enset.glsid.hamzaelghazouani.adapter;

public class Ecran implements VGA {
    @Override
    public void print(String message) {
        System.out.println("Ecran : " + message);
    }
}
