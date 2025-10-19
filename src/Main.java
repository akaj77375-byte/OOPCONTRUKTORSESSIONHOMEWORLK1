//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
Person[] people={
    new Person("MAHINA",15,"KONSULTANT",40.000,10.000),
    new Person("MUHAMMAT",15,"BOMJ",15.000,4.500),
    new Person("BEKJAN",16,"PROGRAMIST",70.000,8.000),
    new Person("AIDANA",18,"PROGRAMIST",100.000,13.000),
    new Person("ALIHAN",16,"PROGRAMIST",1000.000,61.000)
        };
for (Person p :people)
    System.out.println(p.sout());
    Person max=people[0],min=people[0],phone=people[0];
    for (Person p:people){
        if (p.salary>max.salary) max=p;
        if (p.salary<min.salary) min=p;
        if (p.phonePrice>phone.phonePrice) phone=p;
    }
        System.out.println("SAMAYA BOLSHAY ZP U:"+max.name);
        System.out.println("SAMAYA MALENKAYA ZP U:"+min.name);
        System.out.println("SAMiy dorogoy telefon U:"+phone.name);
}
    }
