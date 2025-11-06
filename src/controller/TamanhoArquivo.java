package controller;

import java.io.File;
import java.io.IOException;

public class TamanhoArquivo {

	public TamanhoArquivo() {
		super();
	}
	
	public void mostraArquivos(String path) throws IOException {
		File dir = new File(path);
		if (!dir.exists() || !dir.isDirectory()) {
			throw new IOException("Diretorio invalido.");
		}
		
		File[] arquivos = dir.listFiles();
		File[] arquivosOrganizados = new File[arquivos.length];
		double[] tamanhos = new double[arquivos.length];
		int i, j = 0;
		
		for (i = 0; i < arquivos.length; i++) {
			if (arquivos[i].isFile()) {
				arquivosOrganizados[j] = arquivos[i];
				tamanhos[j] = (arquivos[i].length() / 1024.0) / 1024.0;
				j++;
			}
		}
		
		File auxiliar;
		double tamanhoAuxiliar = 0;
		
		for (i = 0; i < arquivos.length; i++) {
			j = i + 1;
			for (j = i + 1; j < arquivos.length; j++) {
				if (tamanhos[j] > tamanhos[i]) {
					auxiliar = arquivosOrganizados[i];
					arquivosOrganizados[i] = arquivosOrganizados[j];
					arquivosOrganizados[j] = auxiliar;
					
					tamanhoAuxiliar = tamanhos[i];
					tamanhos[i] = tamanhos[j];
					tamanhos[j] = tamanhoAuxiliar;
				}
				
				if (arquivosOrganizados[j] == null)
					break;
			}
		}
		
		System.out.println("<DIR> " + dir.getName());
		for (i = 0; i < arquivos.length; i++) {
			if (arquivosOrganizados[i] == null) 
				break;
			System.out.println("\t" + arquivosOrganizados[i].getName() + " -> " + String.format("%.4f", tamanhos[i]) + " MB.");
		}
	}
}
