package multithreading;

public class ThreadExample8 {
    public static void main(String[] args) {
        Stoppablerunnable stoppablerunnable = new Stoppablerunnable();
        Thread thread = new Thread(stoppablerunnable, "The Thread");
        thread.start();

        System.out.println("running main thread");
        /*try {
            Thread.sleep(5000);
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }*/
        System.out.println("requesting stop");
        stoppablerunnable.requestStop();
        System.out.println("stop requested");
    }

    public static class Stoppablerunnable implements Runnable {
        private boolean stopRequested = false;

        public synchronized void requestStop() {
            this.stopRequested = true;
        }

        public synchronized  boolean isStopRequested() {
            return this.stopRequested;
        }

        private void sleep(long millis) {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        @Override
        public void  run() {
            System.out.println("StoppableRunnavle Running");
            while ( !isStopRequested()) {
                System.out.println("running sub thread");
                sleep(1000);
                System.out.println("...");
            }
            System.out.println("stoppableRunnavle Stopped");
        }
    }
}
