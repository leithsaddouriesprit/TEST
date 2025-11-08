package entities;

public non-sealed class Dolphin extends Aquatic {

    public Dolphin(){}

    public Dolphin(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal, habitat);
    }

    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }
//    public void jump(int X , String Y){
//        System.out.println("Dolphin is jumping");
//    }
//    public void jump( String Y, int X ){
//        System.out.println("Dolphin is Jumping");
//    }
//
//    public void jump(String Y){
//        System.out.println("Dolphin is Jumping");
//    }
//    public void jump(float XZ){
//        System.out.println("Dolphin is Jumping");
//    }
//    public int jump(int Z , String D){
//        return 5;
//    }


}
