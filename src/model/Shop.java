package model;

public class Shop {
    private int id;
    private String name;
    private long queryTime;

    public Shop(int id) {
        this.id = id;
        this.name = String.format("shop_%s",id);
        this.queryTime = id*1000;
    }

    public long getQueryTime() {
        return queryTime;
    }
}
