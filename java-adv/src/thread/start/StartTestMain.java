package thread.start;

import static util.MYLogger.log;

public class StartTestMain {
    public static void main(String[] args) {
    Thread thread = new Thread(new CounterThread(),"counter");
    thread.start();

    }
    static class CounterThread extends Thread{
        @Override
        public void run(){
            for (int i = 1; i < 5; i++) {
            log("value: "+i);
            try {
                Thread.sleep(1000);
            }catch (InterruptedException e){
                throw  new RuntimeException(e);
            }

            }
        }
    }
}
