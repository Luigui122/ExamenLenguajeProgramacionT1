package model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name="habitacion")
@NamedQuery(name="Habitacion.findAll", query="SELECT r FROM Habitacion r")

public class Habitación {
	
	@Id
	@Column(name=" idHabitacion")
	private int  idHabitacion;
	
	@Column(name=" idCliente")
	private int  idCliente;
	
	@Column(name="fecha_inicio")
	private Date fecha_inicio;
	
	private Habitación() {}

	public int getIdHabitacion() {
		return idHabitacion;
	}

	public void setIdHabitacion(int idHabitacion) {
		this.idHabitacion = idHabitacion;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public Date getFecha_inicio() {
		return fecha_inicio;
	}

	public void setFecha_inicio(Date fecha_inicio) {
		this.fecha_inicio = fecha_inicio;
	}
	
	

}
