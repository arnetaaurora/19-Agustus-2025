package AccountTest;

public class SavingsAccount {
    double saldo;
    String nama;
    double Bunga;
    public void cetak(){
    System.out.println("Nama; " + nama);
    System.out.println("Saldo: " + saldo); 
    System.out.println("Bunga: " + Bunga); 
    System.out.println("Total Bunga: " + (saldo*Bunga));
    System.out.println(); 
    }    
}
