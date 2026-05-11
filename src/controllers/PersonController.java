package controllers;

import models.Person;

public class PersonController {
    // Metodo que ordena un arreglo de persona
    // Por su EDAD (age), con metodo insercion

    public void sortPersonByAge(Person[] personas) {
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i-1;

            while (j >= 0 && personas[j].getAge() > aux.getAge()) {
                personas[j+1] = personas[j];
                j--;
            }

            personas[j+1] = aux;
        }
    }

    public void sortPersonByName(Person[] personas) {
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i-1;

            while (j >= 0 && personas[j].getName().compareTo(aux.getName()) > 0) {
                personas[j+1] = personas[j];
                j--;
            }

            personas[j+1] = aux;
            
        }
    }

    public void mostrarArreglo(Person[] personas){
        for (Person person : personas) {
            System.out.println(person);
        }
    }

     public void sortPersonByAvrNotas(Person[] personas){
        for (int i = 0; i < personas.length-1; i++) {
            int index = i;
            for (int j =i+1; j < personas.length; j++) {
                // Comparacion para actualizar el indice
                if (personas[j].getPromedio()<personas[index].getPromedio()) {
                    index=j;
                }
            }
            //Pregunto si el inde es != de i
            if (i!=index) {
                Person aux = personas[i];
                personas[i]=personas[index];
                personas[index]=aux;
                
            }
        }
     }
     // 
     //Ordenas el arreglo de personas por un valor de su nombre
     // el valor del nombre sera la cantidad de letras
     // donde las vocales valen 5 y consonantes valen el valor de la edad
     public void sortPersonByNameValue(Person[] personas){
        for (int i = 0; i < personas.length-1; i++) {
            int index = i;
            for (int j =i+1; j < personas.length; j++) {
                // Comparacion para actualizar el indice
                if (personas[j].getValorNombre()<personas[index].getValorNombre()) {
                    index=j;
                }
            }
            //Pregunto si el inde es != de i
            if (i!=index) {
                Person aux = personas[i];
                personas[i]=personas[index];
                personas[index]=aux;
                
            }
        }


     }
     
}
