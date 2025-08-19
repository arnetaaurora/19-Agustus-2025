package AccountTest;

public class AccountTest {
    //Property Data Bank
        public static void main(String[] args) {
            SavingsAccount account1 = new SavingsAccount();
            account1.nama = "Rehan";
            account1.saldo = 20000.0;
            account1.Bunga = 0.02;
            account1.cetak();
            
            SavingsAccount account2 = new SavingsAccount();
            account2.nama = "Arill Noah";
            account2.saldo = 89000.0;
            account2.cetak(); 
        }
}