package thread.executor.myTest;

import javax.print.attribute.standard.PrinterState;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static util.MYLogger.log;
import static util.ThreadUtils.sleep;

public class NewOrderService {

    //확인용 메모
    private final ExecutorService es = Executors.newFixedThreadPool(10);

    public void order(String orderNo){
        InventoryWork inventoryWork = new InventoryWork(orderNo);

        Future<Boolean> inbentoryFuture = es.submit(inventoryWork);
        PrinterState()
    }



    static class InventoryWork implements Callable<Boolean> {

        private final String orderNo;

        public InventoryWork(String orderNo) {
            this.orderNo = orderNo;
        }

        @Override
        public Boolean call() throws Exception {
            log("재고 업데이트:"+orderNo);
            sleep(1000);

            return true;
        }
    }

}
