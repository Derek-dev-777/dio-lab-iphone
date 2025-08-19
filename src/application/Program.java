package application;

import entities.Iphone2007;

public class Program {

	public static void main(String[] args) {
		
		Iphone2007 iphone = new Iphone2007("Amarelo");
		iphone.atender();
		iphone.adicionarNovaAba("Home");
		iphone.atualizarPagina();
		iphone.exibirPagina();
		iphone.ligar();
		iphone.iniciarCorreioDeVoz();
		iphone.tocar();
		iphone.pausar();
		iphone.selecionarMusica(2);
		

	}

}
