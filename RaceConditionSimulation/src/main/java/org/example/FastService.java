package org.example;

public class FastService implements Runnable{

    private DBalternative data;

    public FastService (DBalternative data){
        this.data = data;
    }

    @Override
    public void run() {
        int count = data.getCounter();
        data.setCounter(count + 1);
    }

}
