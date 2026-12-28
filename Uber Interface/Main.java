abstract class Pen{
    abstract void write();
    abstract void refill();

}

class FountainPen extends Pen {

    @Override
    void write(){
        System.out.println("Writing with pen...");
    }

    @Override
    void refill(){
        System.out.println("Refilling the pen...");
    }
}

public class Main{
    public static void main(String[] args){
        FountainPen p = new FountainPen();
                p.write();
        p.refill();
    }
}