package org.example;

import java.time.Duration;

public class Service implements Runnable {

    private DBalternative data;

    public Service (){
        data = new DBalternative();
    }

    public Service (DBalternative data){
        this.data = data;
    }

    public void addOneNormal(){
        data.setCounter(data.getCounter()+1);
    }

    @Override
    public void run() {

        try {
            int count = data.getCounter();
            Thread.sleep(1000);
            data.setCounter(count + 1);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}
