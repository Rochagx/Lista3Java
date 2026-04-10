public class Veiculo {

    // Atributos públicos (acesso direto)
    public String modelo;
    public String marca;

    // Atributo privado (só acessa via métodos)
    private int velocidade;

    // Getter → retorna o valor da velocidade
    public int getVelocidade() {
        return velocidade;
    }

    // Setter → define o valor da velocidade
    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }
}