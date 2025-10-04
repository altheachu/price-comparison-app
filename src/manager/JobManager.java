package manager;

import constant.ShopList;
import job.PriceCompareJob;
import model.Shop;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

public class JobManager {

    private final String jobShopMapKey = "SHOP_%s";
    private final Map<String, Callable<Double>> jobMap = new HashMap<>();

    public void initJobs(){
        for(int shopId : ShopList.shopIds){
            jobMap.put(String.format(jobShopMapKey,shopId), new PriceCompareJob(new Shop(shopId)));
        }
    }

    public Collection<Callable<Double>> getAllJobs(){
        return jobMap.values();
    }
}
