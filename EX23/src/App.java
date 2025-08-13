abstract class Dispositivo {
    // Métodos abstratos que devem ser implementados pelas classes filhas
    public abstract void conectarInternet();
    
}

class Smartphone extends Dispositivo {
    @Override
    public void conectarInternet() {
        System.out.println("Smartphone conectou-se à internet via Wi-Fi ou dados móveis.");
    }
}

// Implementação da classe SmartTV
class SmartTV extends Dispositivo {
    @Override
    public void conectarInternet() {
        System.out.println("SmartTV conectou-se à internet via cabo de rede ou Wi-Fi.");
    }
}




public class App {
    public static void main(String[] args) throws Exception {
        // Criando instâncias das classes
        Dispositivo meuSmartphone = new Smartphone();
        Dispositivo minhaSmartTV = new SmartTV();

        // Chamando o método conectarInternet() de cada objeto
        System.out.println("--- Conectando Dispositivos ---");
        meuSmartphone.conectarInternet();
        minhaSmartTV.conectarInternet();
    }
}
