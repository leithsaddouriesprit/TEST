package main;

import entities.*;

public class Main {

    public static void main(String[] args ){

//        Animal firstAnimal = new Animal("Canidae", "Dog", 5, true);
//        Animal secondAnimal = new Animal("Feline", "Cat", 10, true);
//        Animal thirdAnimal = new Animal("Bird", "Parrot", 2, false);
//
//        Zoo firstZoo = new Zoo("MyZoo", "Paris");
      Zoo friguia = new Zoo("Friguia","Tunisie");
//
//        firstZoo.addAnimal(firstAnimal);
//        firstZoo.addAnimal(secondAnimal);
//        firstZoo.addAnimal(thirdAnimal);
//
//        System.out.println("Number of animals in firstZoo: " + firstZoo.getNbrAnimals());
//        System.out.println("Total animals in all zoos: " + Zoo.nbrTotal);
//
//        friguia.addAnimal(secondAnimal);
//        friguia.addAnimal(thirdAnimal);
//
//        System.out.println("\n------------------------------\n");
//        System.out.println("Number of animals in Friguia: " + friguia.getNbrAnimals());
//        System.out.println("Total animals in all zoos: " + Zoo.nbrTotal);


        Penguin peng1 = new Penguin("Bird", "Pingu", 2, false, "Ice", 30);
        Penguin peng2 = new Penguin("Bird", "Snowy", 3, false, "Ice", 45);
        Dolphin dolphin1 = new Dolphin("Mammal", "Flippy", 5, true, "Sea");
        Dolphin dolphin2 = new Dolphin("Mammal", "Blue", 7, true, "Ocean");

        // Add aquatic animals to zoo
        /*friguia.addAquaticAnimal(peng1);
        friguia.addAquaticAnimal(peng2);
        friguia.addAquaticAnimal(dolphin1);
        friguia.addAquaticAnimal(dolphin2);*/

        friguia.addAnimal(peng1);
        friguia.addAnimal(peng2);
        friguia.addAnimal(dolphin1);
        friguia.addAnimal(dolphin2);


        System.out.println("Animals swimming in Friguia:");
        friguia.showAquaticSwim();  // Calls swim() for each aquatic (polymorphism)

        System.out.println("\nMaximum swimming depth of penguins in Friguia: "
                + friguia.maxPenguinSwimmingDepth() + " meters");

        friguia.displayNumberOfAquaticsByType();

        //hsjygshjkdhdfhkqmslkhdjq
        //dmlksjfhjgskhjlx
        //dskf,jhukge
        friguia.addAquaticAnimal(peng1)
    }
}
