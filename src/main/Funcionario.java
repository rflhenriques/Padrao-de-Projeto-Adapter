package main;

public class Funcionario {

    INivel nivel;
    NivelAdapter persistencia;

    public Funcionario() {
        nivel = new NivelProfissional();
        persistencia = new NivelAdapter(nivel);
    }

    public void setNivel(String nivelProfissional) {
        nivel.setNivel(nivelProfissional);
        persistencia.salvarNivel();
    }

    public String getNivel() {
        return persistencia.recuperarNivel();
    }

    public float getSalario() {
        return persistencia.getValor();
    }

}