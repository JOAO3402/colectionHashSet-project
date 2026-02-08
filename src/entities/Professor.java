package entities;

import java.util.ArrayList;
import java.util.List;

public class Professor {

    private String name;
    private List<Course> courses = new ArrayList<>();

    public Professor(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourseList(Course course){
        try{
            courses.add(course);
        }
        catch(RuntimeException e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public String toString(){
        return "Nome do Professor: " + name;
    }
}
