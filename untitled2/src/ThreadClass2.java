public class ThreadClass2 {
        // controllling the main thread.
        public static void main(String args[]){
            Thread t = Thread.currentThread();
            System.out.println("Current thread: " + t);

            // change the name of the thread
            t.setName("My Thread");
            t.setPriority(2);
            System.out.println("After name change: " + t);
            try {
                for (int n=9; n>0; n--) {
                    System.out.println(n);
                    Thread.sleep(1000);
                }

            } catch (InterruptedException e){
                System.out.println("Main thread interrupted");
            }
        }
    }
