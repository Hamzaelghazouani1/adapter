package ma.enset.glsid.hamzaelghazouani.adapter;

public class UniteCentrale {
    private VGA vga;

    public void print(String message) {
        System.out.println("UNITÉ CENTRALE : " + message);
        if (vga != null) {
            vga.print(message);
        } else {
            System.out.println("Aucun périphérique VGA connecté.");
        }
    }

    public void setVga(VGA vga) {
        this.vga = vga;
    }
}
