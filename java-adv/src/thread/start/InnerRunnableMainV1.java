package thread.start;

import static util.MYLogger.log;

public class InnerRunnableMainV1 {
    public static void main(String[] args) {
        log("main() start");
        MYRunnable runnable = new MYRunnable();
        Thread thread = new Thread(runnable);
        thread.start();
        log("main() end");
    }
     static class MYRunnable implements  Runnable {

        @Override
         public void run(){
            log("run()");
        }
    }
}
