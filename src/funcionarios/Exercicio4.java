package funcionarios;

import java.util.ArrayList;

abstract class Funcionario {
    protected String nome;
    protected String matricula;

    public Funcionario(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public abstract double calcularSalario();
    public abstract void realizarTarefa();
}

class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, String matricula, double bonus) {
        super(nome, matricula);
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return 5000 + bonus;
    }

    @Override
    public void realizarTarefa() {
        System.out.println("Gerente " + nome + " está gerenciando a equipe.");
    }
}

class Desenvolvedor extends Funcionario {
    private String linguagemPreferida;
    private int anosExperiencia;

    public Desenvolvedor(String nome, String matricula, String linguagemPreferida, int anosExperiencia) {
        super(nome, matricula);
        this.linguagemPreferida = linguagemPreferida;
        this.anosExperiencia = anosExperiencia;
    }

    @Override
    public double calcularSalario() {
        double base = 4000;
        return base + (base * 0.1 * anosExperiencia);
    }

    @Override
    public void realizarTarefa() {
        System.out.println("Desenvolvedor " + nome + " está codificando em " + linguagemPreferida + ".");
    }
}

class Estagiario extends Funcionario {
    private double bolsaAuxilio;

    public Estagiario(String nome, String matricula, double bolsaAuxilio) {
        super(nome, matricula);
        this.bolsaAuxilio = bolsaAuxilio;
    }

    @Override
    public double calcularSalario() {
        return bolsaAuxilio;
    }

    @Override
    public void realizarTarefa() {
        System.out.println("Estagiário " + nome + " está aprendendo e auxiliando.");
    }
}

public class Exercicio4 {
    public static void executar() {
        System.out.println("\n=== Exercício 4: Sistema de Funcionários ===");

        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Gerente("Carla", "001", 2000));
        funcionarios.add(new Desenvolvedor("Pedro", "002", "Java", 2));
        funcionarios.add(new Estagiario("Ana", "003", 1200));

        for (Funcionario f : funcionarios) {
            f.realizarTarefa();
            System.out.printf("Salário de %s: R$%.2f\n", f.nome, f.calcularSalario());
            System.out.println("-------------------------");
        }
    }
}
