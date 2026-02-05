package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="cliente")
@NamedQuery(name="Cliente.findAll", query="SELECT r FROM Cliente r")

public class Cliente {

	@Id
	@Column(name=" id_cliente")
	private int  id_cliente;
	
	@Column(name="nombres")
	private String nombres;
	
	@Column(name="apellidos")
	private String apellidos;
	
	@Column(name="dni")
	private int dni;
	
	@Column(name="telefono")
	private int telefono;
	
	@Column(name="correo")
	private int correo;
	
	private Cliente() {}
	

	public int getId_cliente() {
		return id_cliente;
	}

	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public int getDni() {
		return dni;
	}

	public void setDni(int dni) {
		this.dni = dni;
	}

	public int getTelefono() {
		return telefono;
	}

	public void setTelefono(int telefono) {
		this.telefono = telefono;
	}

	public int getCorreo() {
		return correo;
	}

	public void setCorreo(int correo) {
		this.correo = correo;
	}
	
	
	
}
