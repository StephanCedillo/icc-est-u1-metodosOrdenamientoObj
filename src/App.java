import controllers.PersonController;
import models.Person;
public class App {
    public static void main(String[] args) throws Exception {
        Person[] persona=  { 
            new Person("Juan", 25,new int[]{10,15,20}),
            new Person("Ana", 19,new int[]{15,15,20}),
            new Person("Carlos", 30,new int[]{10,10,10}),
            new Person("Maria", 22,new int[]{20,15,20}),
            new Person("Diego", 15,new int[]{20,10,20}),
        };
        Person[] personaClonado = persona.clone();
        // Imprimir
        for (Person person : persona) {
            System.out.println(person);
        }
        //Ordenar
        System.out.println("---- Ordenadas por edad ----");
        PersonController pController = new PersonController();
        pController.sortPersonByAge(persona);
        //Imprimir
        pController.mostrarArreglo(persona);
        System.out.println("---- Ordenadas por nombre ----");

        pController.sortPersonByName(persona);
        pController.mostrarArreglo(persona);

        System.out.println("---- Ordenadas por promedio ----");
        pController.sortPersonByAvrNotas(persona);
        pController.mostrarArreglo(persona);
         System.out.println("---- Ordenadas por valor de nombre ----");
        pController.sortPersonByNameValue(persona);
        pController.mostrarArreglo(persona);
    }
}
