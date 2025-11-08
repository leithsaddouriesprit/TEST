package entities;

public class Zoo {

    private Animal[] animals;
    private String name;
    private String city;
    private final int NB_CAGES = 25;
    private int nbrAnimals;
    public static int nbrTotal;
    private Aquatic[] aquaticAnimals = new Aquatic[10];
    private int nbrAquatic;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.nbrAnimals = 0;
        this.animals = new Animal[2];
        //this.animals = new Animal[25];
    }

    public Zoo() {
        this.animals = new Animal[25];
        this.nbrAnimals = 0;
    }

    public void addAnimal(Animal a) {
try {
    animals[nbrAnimals++] = a;
    nbrTotal++;
}catch(Exception e) {
    System.out.println("Error in adding animal");
}
    }
    /*public boolean addAnimal(Animal a) {
        if (nbrAnimals >= NB_CAGES) {
            System.out.println("Zoo is full");
            return false;
        }
        animals[nbrAnimals++] = a;
        nbrTotal++;
        return true;
    }
*/
    public void addAquaticAnimal(Aquatic a) {
        if (nbrAquatic < aquaticAnimals.length) {
            aquaticAnimals[nbrAquatic++] = a;
        } else {
            System.out.println("Aquatic animals array is full");
        }
    }

    public void showAquaticSwim() {
        for (Aquatic a : aquaticAnimals) {
            if (a != null) a.swim();
        }
    }

    public float maxPenguinSwimmingDepth() {
        float max = 0;
        for (Aquatic a : aquaticAnimals) {
            if (a instanceof Penguin p) {
                if (p.swimmingDepth() > max) {
                    max = p.swimmingDepth();
                }
            }
        }
        return max;
    }

    public void displayNumberOfAquaticsByType() {
        int dolphins = 0, penguins = 0;
        for (Aquatic a : aquaticAnimals) {
            if (a instanceof Dolphin) dolphins++;
            else if (a instanceof Penguin) penguins++;
        }
        System.out.println("Number of dolphins: " + dolphins);
        System.out.println("Number of penguins: " + penguins);
    }

    public String getNbrAnimals() {
        return String.valueOf(nbrAnimals);
    }
}
