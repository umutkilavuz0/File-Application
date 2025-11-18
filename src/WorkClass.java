import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WorkClass {
	 static final Scanner s = new Scanner(System.in);
			
	static void ara() {
		boolean bulundu = false;	
		int satirNo = 0 ;
		System.out.println("Aranıcak Kelime");
		String kelime = s.nextLine().toLowerCase();
		
		String dosyaYolu =  "C:\\Users\\umutk\\OneDrive\\Masaüstü\\arancak.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(dosyaYolu))) {
			String satir;
			
			while((satir = br.readLine()) != null) {
				satirNo++;
				if (satir.toLowerCase().contains(kelime)) {
					
                    System.out.println("→ " + satirNo + ". satır: " + satir);
                    bulundu = true;
			     }}
			if (!bulundu) {
                System.out.println("⚠️ Aranan kelime bulunamadı.");
            }
			
        }
        catch (IOException e) {
            System.out.println("❌ Dosya okunamadı: " + e.getMessage());

        }
        }
	static void yaz() {
		String dosyaYolu = "C:\\Users\\umutk\\OneDrive\\Masaüstü\\arancak.txt";
		try (BufferedWriter a = new BufferedWriter(new FileWriter(dosyaYolu, true))) {
			String cumle;
			String devam;
			do {
				 System.out.print("Cümle yaz: ");
	                cumle = s.nextLine();

	                a.write(cumle);
	                a.newLine(); // alt satır
	                a.flush();   // hemen kaydet, program kapanınca değil

	                System.out.print("Devam etmek istiyor musun? (e/h): ");
	                devam = s.nextLine().toLowerCase();
			}
			while(devam.equals("e")); ;{ //kullanııcını girdiğin değer e se true))
	            System.out.println("Cümle yazma bitti knk!");
	    	
	    } 
			
		}	catch (IOException e) {
            System.out.println("Hata oluştu: " + e.getMessage());
        }
	}
	static void sil() {
		 Scanner s = new Scanner(System.in);
	        String dosya = "C:\\Users\\umutk\\OneDrive\\Masaüstü\\arancak.txt";
	        String tempDosya = "C:\\Users\\umutk\\OneDrive\\Masaüstü\\temp.txt";

	        System.out.print("Silmek istediğin kelime: ");
	        String silinecek = s.nextLine().toLowerCase();

	        try (
	            BufferedReader br = new BufferedReader(new FileReader(dosya));
	            BufferedWriter bw = new BufferedWriter(new FileWriter(tempDosya))
	        ) {

	            String satir;
	            int satirno = 0;

	            while ((satir = br.readLine()) != null) {
                   satirno++;
	                // 🔥 EĞER bu satır silinecek kelimeyi içeriyorsa
	                if (satir.toLowerCase().contains(silinecek)) {
	                    System.out.println("Silindi: " + satirno + ". satır");
	                    continue; // bu satırı YAZMA
	                }

	                // 🔥 İçermiyorsa → yeni dosyaya yaz
	                bw.write(satir);
	                bw.newLine();
	            }

	        } catch (IOException e) {
	            System.out.println("Hata: " + e.getMessage());
	        }

	        // 🔥 Eski dosyayı sil → temp'i onun yerine koy
	        File eski = new File(dosya);
	        File temp = new File(tempDosya);

	        if (eski.delete()) {
	            temp.renameTo(eski);
	            System.out.println("İşlem başarılı knk! Silme tamam.");
	        } else {
	            System.out.println("Dosya değiştirilemedi.");
	        }
	    }

    
}
