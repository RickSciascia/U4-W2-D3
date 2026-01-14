package entities;

public class Customer {
    private static long idCounter = 0;
    private long id;
    private String name;
    private int tier;

//    costruttore
    public Customer(String name, int tier) {
        this.name = name;
        this.tier = tier;
        this.id = idCounter++;
    }
}

