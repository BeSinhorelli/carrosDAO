package exerciciodao.classes;

public class carro {

    int id;
    String marca;
    String modelo;
    String cor;
    char tipo;
    int ano;
    float preco;
    int quilometragem;
    String placa;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public char getTipo() {
        return tipo;
    }

    public void setTipo(char tipo) {
        this.tipo = tipo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public int getQuilometragem() {
        return quilometragem;
    }

    public void setQuilometragem(int quilometragem) {
        this.quilometragem = quilometragem;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public carro() {
    }

    public carro(int id, String marca, String modelo, String cor, char tipo,String placa, int ano, float preco, int quilometragem) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.tipo = tipo;
        this.ano = ano;
        this.preco = preco;
        this.quilometragem = quilometragem;
        this.placa = placa;
    }

    public carro(String marca, String modelo, String cor, char tipo,String placa, int ano, float preco, int quilometragem) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.tipo = tipo;
        this.ano = ano;
        this.preco = preco;
        this.quilometragem = quilometragem;
        this.placa = placa;
    }
    

}
