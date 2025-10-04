package job;

import model.Shop;

import java.util.Random;
import java.util.concurrent.Callable;

public class PriceCompareJob implements Callable<Double> {

    private Shop shop;

    public PriceCompareJob(Shop shop){
        this.shop = shop;
    }

    @Override
    public Double call() throws Exception {
        Thread.sleep(shop.getQueryTime());
        return Math.floor(Math.random()*100);
    }
}
