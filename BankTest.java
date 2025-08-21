public class BankTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        Thread depositor1 = new Thread(new Runnable() {
        public void run() {
            for (int i = 0; i < 10000; i++) {
                account.deposit(1);
                }
            }
        });
        Thread depositor2 = new Thread(new Runnable() {
            public void run(){
                for(int i=0;i <10000;i++){
                    account.deposit(1);
                }
            }
        });
        Thread depositor3 = new Thread(new Runnable() {
            public void run(){
                for(int i=0;i <10000;i++){
                    account.deposit(1);
                }
            }
        });
        Thread withdrawer1 = new Thread(new Runnable() {
            public void run(){
                for(int i=0;i <10000;i++){
                    account.withdraw(1);
                }
            }
        });
        Thread withdrawer2 = new Thread(new Runnable() {
            public void run(){
                for(int i=0;i <10000;i++){
                    account.withdraw(1);
                }
            }
        });
        depositor1.start();
        depositor2.start();
        depositor3.start();
        withdrawer1.start();
        withdrawer2.start();

         try {
            depositor1.join();
            depositor2.join();
            depositor3.join();
            withdrawer1.join();
            withdrawer2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Final balance = " + account.getbalance());

    }
}
