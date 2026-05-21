package cyberpunk;

/**
 * Custom Exception untuk menangani kondisi ketika Agen kehabisan HP (mati).
 * Menggunakan checked exception karena meng-extends kelas Exception.
 */
public class DeadAgentException extends Exception {
    
    // Constructor untuk menerima pesan error kustom
    public DeadAgentException(String message) {
        super(message);
    }
}