public class Main {
    public static void main(String[] args) {
        // Inheritance = One class inherits the attributes and methods from another class. Child <- Parent <- GrandParent
        Elephant elephant =  new Elephant();
        Cat cat = new Cat();
        Plant plant = new Plant();

        System.out.println(elephant.isAlive);
        elephant.eat();

        System.out.println(cat.isAlive);
        cat.eat();

        System.out.println(cat.lives);
        cat.speak();

        System.out.println(elephant.lives);
        elephant.speak();

        System.out.println(plant.isAlive);
        plant.photosynthesis();


    }




}
