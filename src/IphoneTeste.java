import aparelho.IPhone;

public class IphoneTeste {
    public static void main(String[] args) {
        IPhone iPhone = new IPhone();

        System.out.println("Acessando as funções do Reprodutor Musical");
        iPhone.tocar();
        iPhone.pausar();
        iPhone.selecionarMusica("Counting Stars - One Republic");

        System.out.println("\nAcessando as funções do Aparelho Telefônico");
        iPhone.ligar("(99) 99999-9999");
        iPhone.atender();
        iPhone.iniciarCorreioVoz();

        System.out.println("\nAcessando as funções do Navegador de Internet");
        iPhone.exibirPagina("https://www.google.com");
        iPhone.atualizarPagina();
        iPhone.adicionarNovaAba();
    }
}
