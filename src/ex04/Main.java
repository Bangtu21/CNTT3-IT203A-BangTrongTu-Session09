package ex04;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();

        //animal.dogCatch();

        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.dogCatch();
        }
    }
}
