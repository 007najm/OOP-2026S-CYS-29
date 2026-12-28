class Monkey {
    void jump(){
        System.out.println("Monkey is jumping");
    }

    void bite(){
        System.out.println("Monkey is biting");
    }
}

interface BasicAnimal {

    void eat();

    void sleep();
}

class Human extends Monkey implements BasicAnimal {

    @Override
    public void eat(){
        System.out.println("Human is eating");
    }

    @Override
    public void sleep(){
        System.out.println("Human is sleeping");
    }
}

public class Main {

    public static void main(String[] args){
        Human h = new Human();

        h.jump();
        h.bite();
        h.eat();
        h.sleep();
    }
}
