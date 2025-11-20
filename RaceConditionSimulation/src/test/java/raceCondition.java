import org.example.DBalternative;
import org.example.FastService;
import org.example.Service;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class raceCondition {

    @Test
    public void normalAdd(){
        DBalternative data = new DBalternative();
        Service service = new Service(data);

        service.addOneNormal();
        service.addOneNormal();

        System.out.println("Normal example of 2 successive lines of code: " + data.getCounter() + " , expected 2");
    }

    @Test
    public void multiThreadAdd() throws InterruptedException {
        DBalternative data = new DBalternative();

        Thread t1 = new Thread(new Service(data));
        Thread t2 = new Thread(new Service(data));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Example of 2 actions, done with unsynchronized threads: " + data.getCounter() + " , expected 2");

    }

    @Test
    public void multiThreadAddMany() throws InterruptedException {
        DBalternative data = new DBalternative();
        List<Thread> threads = new ArrayList<>();

        for(int i = 0; i < 10000 ; i ++){
            Thread t = new Thread(new FastService(data));
            threads.add(t);
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Example of 10000 actions, done with unsynchronized threads and no sleep time on threads, simulating real race condition: " + data.getCounter() + " , expected 10000");

    }


}

