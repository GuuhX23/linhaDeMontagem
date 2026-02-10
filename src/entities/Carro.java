package entities;

public class Carro {
    private String marca;
    private String modelo;
    private String cor; // Novo atributo para testar Setters
    private int velocidade;
    private boolean ligado;

    public Carro(String marca, String modelo, String cor) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.velocidade = 0;
        this.ligado = false;
    }


    public void ligar() {
        this.ligado = true;
        System.out.println("Sistema iniciado: O " + modelo + " está ligado.");
    }

    public void acelerar(int quanto) {
        if (ligado) {
            this.velocidade += quanto;
            System.out.println(modelo + " acelerou! Velocidade atual: " + velocidade + " km/h.");
        } else {
            System.out.println("ERRO: Não é possível acelerar, o carro está desligado!");
        }
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public int getVelocidade() { return velocidade; }

}