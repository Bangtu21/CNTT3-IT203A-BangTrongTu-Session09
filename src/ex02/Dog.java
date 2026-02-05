package ex02;

public class Dog extends Animals{
    @Override
    public void sound() {
        super.sound();
        System.out.println("Chó kêu: Gâu gâu");
    }
}
