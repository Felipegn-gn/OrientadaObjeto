// Classe abstrata para a Conta Bancária
abstract class ContaBancaria {
    // Métodos abstratos que devem ser implementados pelas classes filhas
    public abstract void sacar(double valor);
    public abstract void depositar(double valor);
}

// Classe que implementa a Conta Corrente
class ContaCorrente extends ContaBancaria {
    @Override
    public void sacar(double valor) {
        System.out.println("Saque de R$" + valor + " em uma Conta Corrente.");
    }
    
    @Override
    public void depositar(double valor) {
        System.out.println("Depósito de R$" + valor + " em uma Conta Corrente.");
    }
}

// Classe que implementa a Conta Poupança
class ContaPoupanca extends ContaBancaria {
    @Override
    public void sacar(double valor) {
        System.out.println("Saque de R$" + valor + " em uma Conta Poupança.");
    }

    @Override
    public void depositar(double valor) {
        System.out.println("Depósito de R$" + valor + " em uma Conta Poupança.");
    }
}





public class App {
    public static void main(String[] args) throws Exception {
              // Criando instâncias das classes
        ContaBancaria cc = new ContaCorrente();
        ContaBancaria cp = new ContaPoupanca();

        // Usando os métodos
        System.out.println("--- Operações na Conta Corrente ---");
        cc.depositar(500.0);
        cc.sacar(200.0);
        
        System.out.println("\n--- Operações na Conta Poupança ---");
        cp.depositar(300.0);
        cp.sacar(100.0);
    }
}
