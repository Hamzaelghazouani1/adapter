package ma.enset.glsid.hamzaelghazouani.adapter;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciation de l'Unité Centrale
        UniteCentrale uniteCentrale = new UniteCentrale();

        System.out.println("--- Cas Standard : Ecran ---");
        // 2. Cas Standard : Ecran
        Ecran ecran = new Ecran();
        uniteCentrale.setVga(ecran);
        uniteCentrale.print("Bonjour Standard");

        System.out.println("\n--- Cas Adaptateur : Composition (TV) ---");
        // 4. Solution Composition
        TV tv = new TV();
        HdmiVgaAdapter tvAdapter = new HdmiVgaAdapter();
        tvAdapter.setHdmi(tv);
        uniteCentrale.setVga(tvAdapter);
        uniteCentrale.print("Bonjour via Adaptateur Composition");

        System.out.println("\n--- Cas Adaptateur : Héritage ---");
        // 5. Solution Héritage
        HdmiVgaAdapterH adapterH = new HdmiVgaAdapterH();
        uniteCentrale.setVga(adapterH);
        uniteCentrale.print("Bonjour via Adaptateur Héritage");

        System.out.println("\n--- Cas Hybride : SuperVP ---");
        SuperVideoProjecteur superVP = new SuperVideoProjecteur();

        // Utilisation directe via VGA
        System.out.println("[SuperVP comme VGA]");
        uniteCentrale.setVga(superVP);
        uniteCentrale.print("Test SuperVP VGA");

        // Utilisation via adaptateur (si on voulait forcer le HDMI par exemple ou si
        // l'UC ne supportait que VGA et SuperVP ne supportait que HDMI - mais ici il
        // supporte les deux)
        // Mais pour la démo, montrons qu'il est compatible direct.
    }
}
