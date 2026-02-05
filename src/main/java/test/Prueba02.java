package test;

import dao.DocumentoDao;
import dao.DocumentoDaoImpl;

import model.Documento;


public class Prueba02 {

	public static void main(String[] args) {
		

		
DocumentoDao dao= new DocumentoDaoImpl();
		
		for (Documento r:dao.findAll()) {
			System.out.println(r.getIdTipo());
			System.out.println(r.getNombreDocumento());
			System.out.println(r.getDocumentoStatus());
		}
		
	}

}
