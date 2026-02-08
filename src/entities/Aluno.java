package entities;

import java.util.Objects;

public class Aluno {

    private String name;
    private Long code;

    public Aluno(Long code, String name) {
        this.code = code;
        this.name = name;
    }

    public Long getCode() {
        return code;
    }
    public void setCode(Long code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Aluno aluno)) return false;
        return Objects.equals(name, aluno.name) && Objects.equals(code, aluno.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, code);
    }

    public String toString(){
        return "Nome do Aluno: " + name + " ||=========|| " + "Codigo do Aluno: " + code;
    }
}
