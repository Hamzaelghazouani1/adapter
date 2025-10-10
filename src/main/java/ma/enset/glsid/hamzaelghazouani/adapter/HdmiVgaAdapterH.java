package ma.enset.glsid.hamzaelghazouani.adapter;

public class HdmiVgaAdapterH extends TV implements VGA {
    @Override
    public void print(String message) {
        System.out.println("AdapterH: Converting String to byte[]...");
        byte[] data = message.getBytes();
        super.view(data);
    }
}
