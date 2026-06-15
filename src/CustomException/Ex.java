package CustomException;

class PrinterTask implements Runnable
{
    @Override
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+"---Running task "+i);
        }
    }
}
public class Ex
{
    public static void main(String[] args) throws InterruptedException{
        System.out.println();
        PrinterTask pt1=new PrinterTask();
        Thread work1=new Thread(pt1,"worker1");
        Thread work2=new Thread(pt1,"worker2");
        work1.start();
        work2.start();
        work1.join();
        work2.join();

    }
}