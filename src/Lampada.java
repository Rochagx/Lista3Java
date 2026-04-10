public class Lampada {

    // Atributo que guarda o estado (ligada ou desligada)
    boolean ligada;

    // Método para ligar a lâmpada
    public void ligar(){
        this.ligada = true;
    }

    // Método para desligar
    public void desligar(){
        this.ligada = false;
    }

    // Método para mostrar o estado atual
    public void mostrarEstado(){

        if (this.ligada){
            System.out.println("A Lampada está ligada");
        } else {
            System.out.println("A Lampada está Desligada");
        }
    }
}