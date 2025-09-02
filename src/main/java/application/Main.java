package application;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Set <String> alunos = new TreeSet<>();
        alunos.add("Bia");
        alunos.add("Bárbara");
        alunos.add("Bruno");
        alunos.add("Bia");
        alunos.add("Pri");
        System.out.println("Os alunos são: " + alunos);
        Map <String, Double> notas = new TreeMap<>();
        notas.put("Bia",0.0);
        notas.put("Bárbara",1.0);
        notas.put("Bruno",8.0);
        notas.put("Pri",9.0);
        notas.put("Bia",10.0);
        for (String n : notas.keySet()){
        System.out.println("As notas de " + n + " são: " + notas.get(n));
        }
    }
}