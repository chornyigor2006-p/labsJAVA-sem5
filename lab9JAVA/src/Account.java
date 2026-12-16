public class Account {
    private final int id;
    private int balance;

    public Account(int id, int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Початковий баланс не може бути від'ємним");
        }
        this.id = id;
        this.balance = initialBalance;
    }

    public int getId() {
        return id;
    }

    public int getBalance() {
        return balance;
    }

    public void withdraw(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сума зняття не може бути від'ємною");
        }
        if (balance < amount) {
            throw new IllegalStateException("Недостатньо коштів на рахунку #" + id);
        }
        balance -= amount;
    }

    public void deposit(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Сума поповнення не може бути від'ємною");
        }
        balance += amount;
    }
}