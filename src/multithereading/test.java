package multithereading;

import javax.swing.plaf.synth.SynthTabbedPaneUI;

public class test extends Thread{
    public void run(){
        System.out.println("thread task");
    }
    public static void main(String[] args){
        test t=new test();
        t.start();
        test t1=new test();
        t1.start();

    }
}

