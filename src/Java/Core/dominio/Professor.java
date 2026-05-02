package Java.Core.dominio;

public class Professor extends  Aluno {
    private String materia;

    public Professor(String materia) {
        
        primeiroMethod();
        this.materia = materia;
    }



    public void primeiroMethod(){
        System.out.println("Funcionou hihihi");
    }
}
