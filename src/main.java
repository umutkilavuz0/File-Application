import java.util.Scanner;

public class main {
	static final Scanner sc = new Scanner(System.in);
	  

	@SuppressWarnings("static-access")
	public static void main(String[] args) {
		  WorkClass a = new WorkClass();

	 System.out.println("Secim Yap"); 
		int secim = sayiOku();
		
		
				
			switch (secim) {
			case 1 -> a.ara(); 
			case 2 -> a.yaz();
			case 3 -> a.sil();
			
	        default -> System.out.println("❌ Geçersiz seçim");

		}
			  
	}
	static int sayiOku() {
        while (!sc.hasNextInt()) { sc.nextLine(); System.out.print("Sayı gir: "); }
        int v = sc.nextInt(); sc.nextLine(); // buffer temizle
        return v;
    }
		
}
	
