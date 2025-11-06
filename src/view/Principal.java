package view;

import java.io.IOException;

import controller.TamanhoArquivo;

public class Principal {

	public static void main(String[] args) {
		try {
			TamanhoArquivo controle = new TamanhoArquivo();
			controle.mostraArquivos("C:\\TEMP");
		} catch(IOException e) {
			System.err.println(e.getMessage());
		}
	}

}
