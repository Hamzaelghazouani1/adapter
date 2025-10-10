# Adapter Design Pattern Project

This project simulates a video connection system between a Computer (VGA) and various displays (VGA/HDMI) using the Adapter Data Pattern.

## Structure
- **UniteCentrale**: Client (VGA).
- **Standard**: Ecran, VideoProjecteur.
- **HDMI**: TV.
- **Adapters**: 
  - `HdmiVgaAdapter` (Composition)
  - `HdmiVgaAdapterH` (Inheritance)
- **Hybrid**: `SuperVideoProjecteur`

## Build and Run
```bash
mvn clean package
java -cp target/adapter-1.0-SNAPSHOT.jar ma.enset.glsid.hamzaelghazouani.adapter.Main
```
