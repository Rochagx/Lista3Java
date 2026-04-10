import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        // Exibe o menu de opções
        System.out.println("Menu de Exercicios");
        System.out.println("1 - Exercicio 1 ");
        System.out.println("2 - Exercicio 2 ");
        System.out.println("3 - Exercicio 3 ");
        System.out.println("4 - Exercicio 4 ");
        System.out.println("5 - Exercicio 5 ");
        System.out.println("Escolha uma opção: ");

        // Cria objeto Scanner para ler dados do usuário
        Scanner sc = new Scanner (System.in);

        // Lê a opção digitada
        int opcao = sc.nextInt();

        // Estrutura de decisão para escolher qual exercício executar
        switch (opcao){

            case 1:
                ex1(); 
                break;

            case 2:
                ex2(); 
                break;

            case 3:
                ex3(); 
                break;

            case 4:
                ex4(); 
                break;

            case 5:
                ex5(); 
                break;

            default:
                System.out.println("Opção Inválida");    
        }
    }

    // ================= EXERCÍCIO 1 =================
    public static void ex1(){

        // Criando um objeto da classe Aluno
        Aluno a1 = new Aluno();

        // Atribuindo valores aos atributos do objeto
        a1.nome = "Guilherme Rocha";
        a1.idade = 18;
        a1.cidade = "Embu das Artes";

        // Exibindo os dados do objeto
        System.out.println("Nome: " + a1.nome);
        System.out.println("Idade: " + a1.idade);
        System.out.println("Cidade: " + a1.cidade);
    }

    // ================= EXERCÍCIO 2 =================
    public static void ex2(){

        // Criando dois objetos da classe Veiculo
        Veiculo v1 = new Veiculo();
        Veiculo v2 = new Veiculo();

        // Definindo valores do primeiro veículo
        v1.modelo = "458 Spider";
        v1.marca = "Ferrari";
        v1.setVelocidade(320); // usa setter (atributo private)

        // Definindo valores do segundo veículo
        v2.modelo = "Fusca";
        v2.marca = "Volkswagen";
        v2.setVelocidade(135);

        // Exibindo informações
        System.out.println("Os modelos são: " + v1.modelo + " e " + v2.modelo);
        System.out.println("As marcas são: " + v1.marca + " e " + v2.marca);

        // Mostrando uso do getter (acesso ao atributo private)
        System.out.println("Velocidade: " + v1.modelo + " = " + v1.getVelocidade() + " km/h e "
                + v2.modelo + " = " + v2.getVelocidade() + " km/h");
    }

    // ================= EXERCÍCIO 3 =================
    public static void ex3(){

        // Criando objeto da classe Calculadora
        Calculadora c1 = new Calculadora();

        // Chamando método somar
        double res = c1.somar(5, 5);
        System.out.println(res);

        // Chamando método subtrair
        res = c1.subtrair(100, 10);
        System.out.println(res);
    }

    // ================= EXERCÍCIO 4 =================
    public static void ex4(){

        // Criando objeto da classe Lampada
        Lampada l1 = new Lampada();

        // Ligando lâmpada
        l1.ligar();
        l1.mostrarEstado();

        // Desligando lâmpada
        l1.desligar();
        l1.mostrarEstado();
    }

    // ================= EXERCÍCIO 5 =================
    public static void ex5(){

        // Criando objeto da classe Pet
        Pet p1 = new Pet();

        // Definindo valores
        p1.nome = "Snoopy";
        p1.fome = 5;

        // Mostrando status inicial
        p1.status();

        // Chamando método que diminui a fome
        p1.comer();

        System.out.println();

        // Mostrando status depois de comer
        p1.status();
    }
}