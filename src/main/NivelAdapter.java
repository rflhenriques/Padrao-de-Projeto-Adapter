package main;

public class NivelAdapter extends Salario {

    private INivel nivelProfissional;

    public NivelAdapter(INivel nivelProfissional) {
        this.nivelProfissional = nivelProfissional;
    }

    public String recuperarNivel() {
        if (this.getValor() >= 9000.0f)
            nivelProfissional.setNivel("Senior");
        else
        if (this.getValor() >= 6000.0f)
            nivelProfissional.setNivel("Pleno");
        else
        if (this.getValor() >= 3000.0f)
            nivelProfissional.setNivel("Junior");
        else
            nivelProfissional.setNivel("Trainee");
        return nivelProfissional.getNivel();
    }

    public void salvarNivel() {
        if (nivelProfissional.getNivel().equals("Senior"))
            this.setValor(9000.0f);
        else
        if (nivelProfissional.getNivel().equals("Pleno"))
            this.setValor(6000.0f);
        else
        if (nivelProfissional.getNivel().equals("Junior"))
            this.setValor(3000.0f);
        else
            this.setValor(1500.0f);
    }
}