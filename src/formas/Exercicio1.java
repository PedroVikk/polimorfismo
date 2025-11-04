package formas;

import java.util.ArrayList;

abstract class Forma {
    public abstract double calcularArea();
    public abstract void desenhar();
}

class Circulo extends Forma {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public void desenhar() {
        System.out.println("Desenhando um círculo de raio " + raio);
    }
}

class Quadrado extends Forma {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public void desenhar() {
        System.out.println("Desenhando um quadrado de lado " + lado);
    }
}

class Triangulo extends Forma {
    private double base, altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public void desenhar() {
        System.out.println("Desenhando um triângulo de base " + base + " e altura " + altura);
    }
}

public class Exercicio1 {
    public static void executar() {
        System.out.println("\n=== Exercício 1: Formas Geométricas ===");
        ArrayList<Forma> formas = new ArrayList<>();

        formas.add(new Circulo(5));
        formas.add(new Quadrado(4));
        formas.add(new Triangulo(6, 3));

        for (Forma f : formas) {
            f.desenhar();
            System.out.printf("Área: %.2f\n", f.calcularArea());
            System.out.println("-------------------------");
        }
    }
}
