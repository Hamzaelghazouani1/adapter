package ma.enset.glsid.hamzaelghazouani.adapter;

public class VideoProjecteur implements VGA {
    @Override
    public void print(String message) {
        System.out.println("VP : " + message);
    }
}
