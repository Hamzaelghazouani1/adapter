package ma.enset.glsid.hamzaelghazouani.adapter;

public class TV implements HDMI {
    @Override
    public void view(byte[] data) {
        String message = new String(data);
        System.out.println("??? TV HDMI ??? : " + message);
    }
}
