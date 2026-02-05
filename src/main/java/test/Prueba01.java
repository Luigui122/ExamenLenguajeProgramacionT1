package test;

import dao.ClienteDao;
import dao.ClienteImpl;
import model.Cliente;

public class Prueba01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ClienteDao dao= new ClienteImpl();
		
		for (Cliente r:dao.findAll()) {
			System.out.println(r.getNombres());
			System.out.println(r.getApellidos());
			System.out.println(r.getDni());
			System.out.println(r.getTelefono());
			System.out.println(r.getCorreo());
		}
		
		
	}

}
