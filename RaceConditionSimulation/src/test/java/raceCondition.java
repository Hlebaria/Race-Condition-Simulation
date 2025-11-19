import org.example.DBalternative;
import org.example.Service;
import org.junit.Test;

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


}
