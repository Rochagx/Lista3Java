public class Pet {

    // Atributo público: pode ser acessado diretamente fora da classe
    public String nome;

    // Atributo público que representa o nível de fome do pet
    public int fome;

    // Método que faz o pet "comer"
    public void comer(){

        // Verifica se a fome é maior que 0
        // (evita que fique negativa)
        if (fome > 0) {
            fome--; // diminui 1 da fome
        }
    }

    // Método para exibir o estado atual do pet
    public void status(){

        // Mostra o nome do pet
        System.out.println("Nome: " + nome);

        // Mostra o nível de fome
        System.out.println("Fome: " + fome); 
    }
}