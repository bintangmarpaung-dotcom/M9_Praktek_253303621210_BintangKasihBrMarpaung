import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class GuildSystem {
    public static void main(String[] args) {
        
        // 1. Implementasi Set (Pencegah KTP Dobel)
        Set<String> registeredID = new HashSet<>();
        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Mencoba memasukkan ID dobel

        // 2. Implementasi List (History Log)
        List<String> loginHistory = new ArrayList<>();
        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // 3. Implementasi Map (Database Cepat)
        Map<String, String> memberJob = new HashMap<>();
        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // --- OUTPUT KE TERMINAL ---

        System.out.println("=== Verifikasi Data Guild ===");

        // Menampilkan ukuran registeredID (Bukti Set mencegah duplikat)
        System.out.println("Jumlah ID Terdaftar (Unique): " + registeredID.size());

        // Looping pada loginHistory
        System.out.println("\nHistory Login:");
        for (String log : loginHistory) {
            System.out.println("- " + log);
        }

        // Ambil data Job dari ID "A02" secara instan
        // SYARAT MUTLAK: Mengambil data menggunakan key secara instan O(1) tanpa looping
        String jobA02 = memberJob.get("A02"); 
        System.out.println("\nJob untuk ID A02: " + jobA02);
    }
}