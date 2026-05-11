package models;

import java.util.Arrays;

public class Person {
    private String name;
    private int age;
    private int[] notas;
   
    public Person(String name, int age, int[] notas) {
        this.name = name;
        this.age = age;
        this.notas = notas;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
    public int[] getNotas() {
        return notas;
    }
    public void setNotas(int[] notas) {
        this.notas = notas;
    }
    public int getPromedio(){
        int sum=0;
        for (int i : notas) {
            sum+=i;
        }
        return sum/notas.length;
     }
     public int getValorNombre(){
        String nameComparacion = name.toLowerCase();
        int tamañoNombre = name.length();
        int valor=0;
        for (int i = 0; i < tamañoNombre; i++) {
            
            if (nameComparacion.charAt(i)=='a'||nameComparacion.charAt(i)=='e'||nameComparacion.charAt(i)=='i'||nameComparacion.charAt(i)=='o'||nameComparacion.charAt(i)=='u') {
                valor+=5;
            }else{
                valor+=age;
            }
        }
        
        return valor;
     }
     @Override
     public String toString() {
        return "Person [name=" + name + ", age=" + age + ", notas=" + Arrays.toString(notas) + ", getPromedio()="
                + getPromedio() + ", getValorNombre()=" + getValorNombre() + "]";
     }
    

     
    
}
