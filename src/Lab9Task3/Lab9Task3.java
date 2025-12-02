package Lab9Task3;

class NotEnoughMoneyException extends Exception {
    public NotEnoughMoneyException(String message) {
        super(message);
    }
}

class Account {
    private String owner;
    private int balance;
    private String accountNumber;

    public Account(String owner, int balance, String accountNumber) {
        this.owner = owner;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void transfer(int amount) throws NotEnoughMoneyException {
        if (amount > balance) {
            throw new NotEnoughMoneyException("Not enough money for transfer.");
        }
        balance -= amount;
        System.out.println("Transfer successful! New balance = " + balance);
    }
}

class Task3 {
    public static void main(String[] args) {
        Account myAccount = new Account("John", 500, "ACC123");

        try {
            myAccount.transfer(1000);

        } catch (NotEnoughMoneyException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println("Some other error occurred.");

        } finally {
            System.out.println("Your final balance is: " + myAccount.getBalance());
        }
    }
}
