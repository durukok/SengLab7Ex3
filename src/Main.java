public class Main {
    public static void main(String[] args) {
        Pet p=new Pet(3,true);
        System.out.println("Is pet male:"+p.getIsMale());

        Dog d=new Dog(3,true,"white","");
        d.beAdopted("Peter","Lassie");
        System.out.println("Dog's Name:"+d.getName()+"Human Age:"+d.getHumanAge());
        d.speak();

    }
}