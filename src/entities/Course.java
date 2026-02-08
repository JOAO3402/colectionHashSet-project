package entities;

import java.util.HashSet;
import java.util.Set;

public class Course {

    private String courseName;
    private Set<Aluno> alunos = new HashSet<>();

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Set<Aluno> getAlunos() {
        return alunos;
    }

    public void addAlunoList(Aluno aluno){
        try{
            alunos.add(aluno);
        }
        catch(RuntimeException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public String toString(){
        return "Curso: " + courseName;
    }
}
