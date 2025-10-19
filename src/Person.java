public class Person {
    String name;
    int age;
    String world;
    double salary;
    double phonePrice;
    public Person (String name ,int age,String world,double salary,double phonePrice){
        this.name=name;
        this.age=age;
        this.world=world;
        this.salary=salary;
        this.phonePrice=phonePrice;

    }
    public String sout(){
        return "IMY: "+name +" "+age+" "+world+" "+salary+" "+phonePrice+" ";
    }
}
