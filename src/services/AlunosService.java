package services;

import entities.Aluno;
import entities.Course;
import entities.Professor;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AlunosService {

    public static void aluCount(Professor prof){

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos cursos o professor terá? ");

        try{
            Integer cSize = Integer.parseInt(sc.nextLine());

            for(int i = 0; i < cSize; i++){

                System.out.println();
                System.out.print("Digite o nome do curso: ");
                String courseName = sc.nextLine();
                Course course = new Course(courseName);
                prof.addCourseList(course);

                System.out.print("Digite a quantidade de Alunos no curso: ");
                Integer aSize = Integer.parseInt(sc.nextLine());
                System.out.println();

                for(int n = 0; n < aSize; n++){

                    System.out.print("Digite o nome do aluno: ");
                    String alunoName = sc.nextLine();
                    System.out.print("Digite o código do aluno: ");
                    Long code = Long.parseLong(sc.nextLine());
                    System.out.println();

                    Aluno aluno = new Aluno(code, alunoName);
                    course.addAlunoList(aluno);
                }
            }
        }
        catch(InputMismatchException e){
            System.out.println("Erro: " + e.getMessage());
        }
        catch(NumberFormatException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
