import manager.JobManager;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class PriceComparisonApp {
    public static void main(String[] args){
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            JobManager jobManager = new JobManager();
            jobManager.initJobs();
            List<Future<Double>> futures = executor.invokeAll(jobManager.getAllJobs());
            List<Double> prices =futures.stream().map(f-> {
                try {
                    return f.get();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }).collect(Collectors.toList());

            prices.forEach(p -> System.out.println("價格: " + p));

            prices.stream().min(
               /*(o1, o2) -> o1.compareTo(o2)*/
                    Double::compareTo
            ).ifPresent(min -> System.out.println("最低價: " + min));
        } catch (InterruptedException e){
            throw new RuntimeException("執行錯誤");
        }
        executor.shutdown();
    }
}
