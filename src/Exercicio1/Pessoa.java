package Exercicio1;

public class Pessoa {
    private String nome;
    private double peso;
    private double altura;
    private String sexo;


    public Pessoa(String nome, double peso, double altura, String sexo) {
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
        this.sexo = sexo;
    }


    public double calcularIMC() {
        return peso / (altura * altura);
    }


    @Override
    public String toString() {
        return "Nome: " + nome +
                ", Sexo: " + sexo +
                ", IMC: " + String.format("%.2f", calcularIMC());
    }
}

