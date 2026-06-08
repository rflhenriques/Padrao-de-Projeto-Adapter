package test;

import main.Funcionario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioTest {

    @Test
    void deveRetornarNivelFuncionario() {
        Funcionario funcionario = new Funcionario();
        funcionario.setNivel("Senior");

        assertEquals("Senior", funcionario.getNivel());
    }

    @Test
    void deveRetornarSalarioFuncionario() {
        Funcionario funcionario = new Funcionario();
        funcionario.setNivel("Senior");

        assertEquals(9000.0f, funcionario.getSalario());
    }

    @Test
    void deveRetornarNivelPlenoFuncionario() {
        Funcionario funcionario = new Funcionario();
        funcionario.setNivel("Pleno");

        assertEquals(6000.0f, funcionario.getSalario());
    }
}