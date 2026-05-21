package cyberpunk;

/**
 * Abstract Class sebagai cetakan dasar (super class) untuk semua agen di Guild.
 */
public abstract class Agent {
    // Atribut dilindungi untuk subclass, namun tidak bisa diakses langsung dari luar package secara liar
    protected String name;
    // Encapsulation: Atribut HP disembunyikan total dari akses luar
    private int hp;

    // Constructor untuk inisialisasi identitas awal agen
    public Agent(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    // Getter untuk mengambil data HP yang terenkapsulasi
    public int getHp() {
        return this.hp;
    }

    /**
     * Setter dengan validasi ketat. 
     * WAJIB melempar DeadAgentException jika HP menyentuh angka 0 atau minus.
     */
    public void setHp(int hp) throws DeadAgentException {
        // Melakukan validasi HP agar agen tidak bisa hidup dengan kondisi minus/nol
        if (hp <= 0) {
            this.hp = 0; // Mengunci nilai terendah di angka 0
            // Throw custom exception jika agen terindikasi tewas dalam simulasi
            throw new DeadAgentException("CRITICAL ERROR: " + this.name + " telah gugur di medan tempur (HP <= 0)!");
        }
        this.hp = hp;
    }

    // Method abstrak yang wajib di-override secara dinamis oleh subclass (Polymorphism)
    public abstract void ultimateSkill();
}