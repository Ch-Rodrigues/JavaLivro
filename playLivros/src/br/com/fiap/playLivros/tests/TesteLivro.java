package br.com.fiap.playLivros.tests;


import br.com.fiap.playLivros.enums.versaoEnum;
import br.com.fiap.playLivros.model.Editora;
import br.com.fiap.playLivros.model.Livro;

import java.util.Scanner;

public class TesteLivro {


    public static void main(String[] args) {
        Scanner leitor  = new Scanner(System.in);
        Editora editora = new Editora( "Novatec");
        Editora e = new Editora("Erica", "www.erica.com", "Maria");

        //Instanciar um objeto
      //Tipo nomeObjeto   Construtor
        Livro livro = new Livro("Java 6.0");
        System.out.println(livro.titulo);
        livro.editora = editora;
        livro.versao = versaoEnum.INTEGRAL;

        System.out.println("O livro " + livro.titulo + " foi publicado pela editora " + livro.editora.nome);
        Livro livroPreferido = new Livro("UML", 50);
        System.out.println("Digite\n 1-Integral\n2-Resumida\n3-Estendida");
        int op = leitor.nextInt();
        if(op==1) {
            livroPreferido.versao = versaoEnum.INTEGRAL;
        } if (op==2){
            livroPreferido.versao = versaoEnum.RESUMIDA;
        }else {
            livroPreferido.versao = versaoEnum.ESTENDIDA;
        }
    }
}
