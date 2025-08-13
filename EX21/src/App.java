// Classe base para a Rede Social
class RedeSocial {
    String nomeRede;

    public RedeSocial(String nomeRede) {
        this.nomeRede = nomeRede;
    }

    public void postar(String mensagem) {
        System.out.println("Postando na " + nomeRede + ": " + mensagem);
    }

    public void curtir() {
        System.out.println("Você curtiu uma postagem na " + nomeRede + ".");
    }
}

// Classe que implementa o Facebook
class Facebook extends RedeSocial {
    public Facebook() {
        super("Facebook");
    }

    @Override
    public void postar(String mensagem) {
        System.out.println("Publicando no Facebook: " + mensagem);
    }

    @Override
    public void curtir() {
        System.out.println("Você deu 'Joinha' em uma publicação no Facebook!");
    }
}

// Classe que implementa o Twitter
class Twitter extends RedeSocial {
    public Twitter() {
        super("Twitter");
    }

    @Override
    public void postar(String mensagem) {
        if (mensagem.length() > 280) {
            System.out.println("Erro: O tweet é muito longo. O limite é de 280 caracteres.");
        } else {
            System.out.println("Twittando: " + mensagem);
        }
    }

    @Override
    public void curtir() {
        System.out.println("Você deu um 'Coração' em um tweet!");
    }
}

// Classe principal para testar

public class App {
    public static void main(String[] args) throws Exception {

        RedeSocial facebook = new Facebook();
        RedeSocial twitter = new Twitter();

        System.out.println("--- Usando o Facebook ---");
        facebook.postar("Olá, mundo do Facebook!");
        facebook.curtir();

        System.out.println("\n--- Usando o Twitter ---");
        twitter.postar("Olá, mundo do Twitter!");
        twitter.curtir();

        
    }
}
