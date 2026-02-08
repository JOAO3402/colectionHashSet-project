package services;
import entities.Aluno;
import entities.Course;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Set;

public class CountService {

    public static void count(List<Course> courses, Set<Aluno> alunos){
        try{
            for(Course c : courses){
                alunos.addAll(c.getAlunos());
            }
        }
        catch(InputMismatchException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
