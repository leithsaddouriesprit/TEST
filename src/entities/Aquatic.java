package entities;

public sealed abstract class Aquatic extends Animal permits Dolphin, Penguin {

    protected String habitat;

    public Aquatic() {}

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        this.family = family;
        this.name  = name;
        this.age = age;
        this.isMammal = isMammal;
        this.habitat = habitat;
    }

    public String getHabitat(){
        return this.habitat;
    }

    public void setHabitat(String habitat){
        this.habitat = habitat;
    }

  public abstract void swim();

    /* @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aquatic a)) return false;
        return this.name.equals(a.name) && this.age == a.age && this.habitat.equals(a.habitat);
    }*/

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (null == obj) return false;
        if (obj.getClass() == Animal.class){
            Animal animal=(Animal) obj;
            return age == animal.age && name.equals(animal.name);
        }

        return false;
    }


//    public void jump(int X , String Y){
//        System.out.println("Jumping");
//    }


   }
