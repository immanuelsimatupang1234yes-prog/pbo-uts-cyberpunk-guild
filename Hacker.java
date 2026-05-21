package cyberpunk;

/**
 * Subclass Hacker yang mewarisi sifat Agent dan mengimplementasikan Interface Hackable.
 */
public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) {
        super(name, hp);
    }

    // Overriding skill pamungkas spesifik untuk kelas Hacker
    @Override
    public void ultimateSkill() {
        System.out.println("[" + this.name + "] -> Menyebarkan Virus EMP!");
    }

    // Overriding fungsionalitas dari interface Hackable
    @Override
    public void bypassFirewall() {
        System.out.println("[" + this.name + "] -> SYSTEM BREACHED: Firewall jebol dalam 3 detik.");
    }
}