class Computador {
    String modelo;
    String marca;

    public Computador(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }

    public void processar() {
        System.out.println(marca + " " + modelo + "esta processando. ");
    }

}

class Desktop extends Computador {
    public Desktop(String marca, String modelo) {
        super(modelo, marca);
    }

    @Override

    public void processar() {
        System.out.println("O Desktop " + marca + "" + modelo + " esta processando um download de jogos");
    }

}

class Notebook extends Computador {
    public Notebook(String marca, String modelo) {
        super(modelo, marca);
    }

    @Override

    public void processar() {
        System.out.println("O Notebook " + marca + "" + modelo + " esta rodando um video de jogos");
    }

}

public class App {
    public static void main(String[] args) throws Exception {
        Computador desktop = new Desktop("Dell", " OptiPlex");
        Computador notebook = new Notebook("HP", " Pavilion");

        // Chamando o método processar() de cada objeto
        desktop.processar();
        notebook.processar();
    }
}
