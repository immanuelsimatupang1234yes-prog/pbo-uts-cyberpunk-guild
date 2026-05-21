package cyberpunk;


/**
 * Entry Point / Arena Simulasi Sistem Pertahanan Guild Neo-Medan.
 */
public class GuildMain {
    public static void main(String[] args) {
        System.out.println("=== INITIALIZING NEO-MEDAN CYBERPUNK GUILD SYSTEM ===");
        
        // Upcasting Array: Mengelompokkan berbagai agen berbeda ke dalam satu tipe basis data (Agent)
        Agent[] guildRoster = new Agent[2];
        guildRoster[0] = new Hacker("Anya_Netrunner", 100);
        guildRoster[1] = new Cyborg("T-800_Medan", 150);

        System.out.println("\n--- TAHAP 1: EKSEKUSI POLYMORPHISM LOOP ---");
        // Melakukan iterasi menggunakan for-each loop untuk memicu aksi dinamis agen
        for (Agent currentAgent : guildRoster) {
            // Memanggil ultimateSkill secara polimorfi (output berbeda tergantung jenis instansiasi objek)
            currentAgent.ultimateSkill();

            // Pengecekan tipe objek spesifik menggunakan operator instanceof
            if (currentAgent instanceof Hackable) {
                // Melakukan Downcasting ke interface Hackable agar bisa mengakses method bypassFirewall()
                Hackable hackerAgent = (Hackable) currentAgent;
                hackerAgent.bypassFirewall();
            } else {
                System.out.println("[" + currentAgent.name + "] -> Hak Akses Ditolak: Agen ini tidak memiliki modul hacking.");
            }
            System.out.println("----------------------------------------");
        }

        System.out.println("\n--- TAHAP 2: SIMULASI UJI COBA EXCEPTION (SERANGAN AI) ---");
        // Menggunakan blok try-catch untuk menangkap simulasi kematian agen tanpa merusak runtime terminal
        try {
            System.out.println("Status Awal -> " + guildRoster[1].name + " HP: " + guildRoster[1].getHp());
            System.out.println("Menerima serangan virus AI sebesar -200 DMG...");
            
            // Menyerang Cyborg melewati batas minimum HP-nya untuk memicu Error
            guildRoster[1].setHp(guildRoster[1].getHp() - 200);
            
            // Baris ini tidak akan dieksekusi jika exception terlempar di baris atasnya
            System.out.println("Status Akhir -> HP berhasil di-update.");
            
        } catch (DeadAgentException e) {
            // Menangkap custom exception dan mencetak pesan penjelas ke terminal keselamatan
            System.err.println("[ALERT] " + e.getMessage());
        }

        System.out.println("\n=== SYSTEM SIMULATION FINISHED CLEANLY ===");
    }
}