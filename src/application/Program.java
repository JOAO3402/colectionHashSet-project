package application;

import entities.Aluno;
import entities.Course;
import entities.Professor;
import services.AlunosService;
import services.CountService;

import java.util.*;

public class Program {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        Set<Aluno> alunos = new HashSet<>();

        try{
            System.out.print("Digite o nome do professor: ");
            String nameProf = sc.nextLine();

            Professor prof = new Professor(nameProf);

            AlunosService.aluCount(prof);

            CountService.count(prof.getCourses(), alunos);

            imprimir(prof, prof.getCourses());

            System.out.println("Total de alunos: " + alunos.size());
        }
        catch(InputMismatchException e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void imprimir(Professor prof, List<Course> courses){
        System.out.println(prof);
        System.out.println();
        for(Course c: courses){
            System.out.println(c);
            System.out.println();
            for(Aluno a: c.getAlunos()){
                System.out.println(a);
            }
            System.out.println();
            System.out.println();
        }
    }
}
