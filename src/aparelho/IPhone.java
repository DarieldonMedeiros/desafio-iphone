package aparelho;

import funcoes.AparelhoTelefonico;
import funcoes.NavegadorInternet;
import funcoes.ReprodutorMusical;

public class IPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {
    @Override
    public void tocar() {
        System.out.println("Tocando música atual!");
    }

    @Override
    public void pausar() {
        System.out.println("Pausando música atual!");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("Tocando a música " + musica + "!");
    }

    @Override
    public void ligar(String numero) {
        System.out.println("Fazendo uma ligação para " + numero + "!");
    }

    @Override
    public void atender() {
        System.out.println("Atendendo Ligação!");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando um correio de voz!");
    }

    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo a página " + url + "!");
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Abrindo uma nova aba no navegador!");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Atualizando a página atual!");
    }
}
