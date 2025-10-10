package ma.enset.glsid.hamzaelghazouani.adapter;

public class SuperVideoProjecteur implements VGA, HDMI {
    @Override
    public void print(String message) {
        System.out.println("SuperVP (VGA): " + message);
    }

    @Override
    public void view(byte[] data) {
        String message = new String(data);
        System.out.println("SuperVP (HDMI): " + message);
    }
}
