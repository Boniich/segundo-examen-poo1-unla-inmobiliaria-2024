package modelo;

import java.time.LocalDate;
import java.time.Period;

public class Alquiler extends Inmueble {

	private LocalDate fechaInicioContrado;
	private int cantMesasContrados;
	private int frecuenciaMesesActualizacion;
	private double alquilerMensual;
	private float ICL0;
	private LocalDate fechaActualizacion;
	public Alquiler(int idInmueble, int cantAmbientes, String localidad, LocalDate fechaInicioContrado,
			int cantMesasContrados, int frecuenciaMesesActualizacion, double alquilerMensual, float iCL0,
			LocalDate fechaActualizacion) {
		super(idInmueble, cantAmbientes, localidad);
		this.fechaInicioContrado = fechaInicioContrado;
		this.cantMesasContrados = cantMesasContrados;
		this.frecuenciaMesesActualizacion = frecuenciaMesesActualizacion;
		this.alquilerMensual = alquilerMensual;
		ICL0 = iCL0;
		this.fechaActualizacion = fechaActualizacion;
	}
	
	public void actualizarAlquier(LocalDate fecha, float ICL1) {
		int diferenciaMeses = Period.between(fechaActualizacion, fecha).getYears()*12
				+Period.between(fechaActualizacion, fecha).getMonths();
		
		if(diferenciaMeses == frecuenciaMesesActualizacion) {
			this.setAlquilerMensual(this.getAlquilerMensual()*ICL1/ICL0);
			this.setICL0(ICL1);
			this.setFechaActualizacion(fecha);
		}
		
	}
	
	public LocalDate getFechaInicioContrado() {
		return fechaInicioContrado;
	}
	public void setFechaInicioContrado(LocalDate fechaInicioContrado) {
		this.fechaInicioContrado = fechaInicioContrado;
	}
	public int getCantMesasContrados() {
		return cantMesasContrados;
	}
	public void setCantMesasContrados(int cantMesasContrados) {
		this.cantMesasContrados = cantMesasContrados;
	}
	public int getFrecuenciaMesesActualizacion() {
		return frecuenciaMesesActualizacion;
	}
	public void setFrecuenciaMesesActualizacion(int frecuenciaMesesActualizacion) {
		this.frecuenciaMesesActualizacion = frecuenciaMesesActualizacion;
	}
	public double getAlquilerMensual() {
		return alquilerMensual;
	}
	public void setAlquilerMensual(double alquilerMensual) {
		this.alquilerMensual = alquilerMensual;
	}
	public float getICL0() {
		return ICL0;
	}
	public void setICL0(float iCL0) {
		ICL0 = iCL0;
	}
	public LocalDate getFechaActualizacion() {
		return fechaActualizacion;
	}
	public void setFechaActualizacion(LocalDate fechaActualizacion) {
		this.fechaActualizacion = fechaActualizacion;
	}
	@Override
	public String toString() {
		return "Alquiler ["+super.toString()+ ",fechaInicioContrado=" + fechaInicioContrado + ", cantMesasContrados=" + cantMesasContrados
				+ ", frecuenciaMesesActualizacion=" + frecuenciaMesesActualizacion + ", alquilerMensual="
				+ alquilerMensual + ", ICL0=" + ICL0 + ", fechaActualizacion=" + fechaActualizacion + "]\n";
	}

}
