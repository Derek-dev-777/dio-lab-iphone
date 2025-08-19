package entities;

import interfaces.AparelhoTelefonico;
import interfaces.NavegadorNaInternet;
import interfaces.ReprodutorMusical;

public class Iphone2007 implements AparelhoTelefonico, NavegadorNaInternet, ReprodutorMusical{
	
	private String cor;
	
	public Iphone2007() {
	}
	
	public Iphone2007(String cor) {
		super();
		this.cor = cor;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	@Override
	public void tocar() {
		System.out.println("Tocando musica");		
	}

	@Override
	public void pausar() {
		System.out.println("Pausando musica");
	}

	@Override
	public void selecionarMusica(Integer idMusic) {
		System.out.println("Selecionando a musica do id: " + idMusic);
	}

	@Override
	public void exibirPagina() {
		System.out.println("Exibindo pagina");
	}

	@Override
	public void adicionarNovaAba(String abaName) {
		System.out.println("Adicionando aba:  " + abaName);
	}

	@Override
	public void atualizarPagina() {
		System.out.println("Atualizando pagina");
	}
	
	@Override
	public void ligar() {
		System.out.println("Ligando");
	}
	
	@Override
	public void atender() {
		System.out.println("Atendendo chamada");
	}
	

	@Override
	public void iniciarCorreioDeVoz() {
		System.out.println("Iniciando correio de voz");	
	}

	
	
	
}
