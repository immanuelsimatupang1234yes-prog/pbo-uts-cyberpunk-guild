package cyberpunk;



/**
 * Subclass Cyborg yang hanya mewarisi sifat Agent tanpa kemampuan hacking.
 */
public class Cyborg extends Agent {

    public Cyborg(String name, int hp) {
        super(name, hp);
    }

    // Overriding skill pamungkas spesifik untuk persenjataan berat Cyborg
    @Override
    public void ultimateSkill() {
        System.out.println("[" + this.name + "] -> Menembakkan Laser Plasma!");
    }
}