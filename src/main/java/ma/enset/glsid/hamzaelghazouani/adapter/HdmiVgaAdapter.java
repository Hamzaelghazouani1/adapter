package ma.enset.glsid.hamzaelghazouani.adapter;

public class HdmiVgaAdapter implements VGA {
    private HDMI hdmi;

    public void setHdmi(HDMI hdmi) {
        this.hdmi = hdmi;
    }

    @Override
    public void print(String message) {
        System.out.println("Adapter: Converting String to byte[]...");
        byte[] data = message.getBytes();
        hdmi.view(data);
    }
}
