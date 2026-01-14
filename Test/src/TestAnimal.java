public class TestAnimal {
    public static void main(String[] args) {
        Animal ani,bird,fish,tiger;

        ani = new Animal();
        bird = new Bird();
        fish = new Fish();
        tiger = new Tiger();

        polymor(ani);
        polymor(bird);
        polymor(fish);
        polymor(tiger);
    }
    public static void polymor(Animal a){
        a.move();
    }
}
