package kitchen.model;

public abstract class Counter implements Runnable {
    private final String name;
    private final String[] items;
    private final DaySales sales;
    private int bills;
    private int rejected;
    private int amount;

    protected Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
    }

    public abstract int extraCharge();

    @Override
    public void run() {
        for (String item : items) {
            try {
                int price = Menu.price(item) + extraCharge();
                Thread.sleep(50);
                int billNo = sales.issueBill(price);
                bills++;
                amount += price;
                System.out.printf("B%02d %s %s Rs. %d%n", billNo, name, item, price);
            } catch (ItemUnavailableException e) {
                rejected++;
                System.out.println(name + " rejected: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}
