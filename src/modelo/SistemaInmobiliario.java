package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaInmobiliario {

	private List<Inmueble> lstInmuebles;
	private List<Operacion> lstOperaciones;
	public SistemaInmobiliario() {
		this.lstInmuebles = new ArrayList<Inmueble>();
		this.lstOperaciones = new ArrayList<Operacion>();
	}
	
	public boolean agregarAlquiler(int cantAmbientes, String localidad, LocalDate fechaInicioContrato,
			int cantMesesContrato, int frecuenciaMesesActualizacion, double alquilerMensual, float iCL0,
			LocalDate fechaUlActualizacion) {
		int id = 1;
		if(!lstInmuebles.isEmpty()) id = lstInmuebles.get(lstInmuebles.size()-1).getIdInmueble()+1;
		return lstInmuebles.add(new Alquiler(id, cantAmbientes, localidad, fechaInicioContrato, id, frecuenciaMesesActualizacion, alquilerMensual, iCL0, fechaUlActualizacion));
	}
	
	public boolean agregarVenta(int cantAmbientes, String localidad, double precioVenta, boolean enDolares) {
		int id = 1;
		if(!lstInmuebles.isEmpty()) id = lstInmuebles.get(lstInmuebles.size()-1).getIdInmueble()+1;
		return lstInmuebles.add(new Venta(id, cantAmbientes, localidad, precioVenta, enDolares));
	}
	
	public boolean agregarOperacion(LocalDate fecha, Venta venta, String detalle, double monto) {
		int id = 1;
		if(!lstOperaciones.isEmpty()) id = lstOperaciones.get(lstOperaciones.size()-1).getIdOperacion()+1;
		return lstOperaciones.add(new Operacion(id, fecha, venta, detalle, monto));
	}
	
	public boolean agregarOperacion(LocalDate fecha, Alquiler alquier, String detalle, float ICL1) {
		alquier.actualizarAlquier(fecha, ICL1);
		int id = 1;
		if(!lstOperaciones.isEmpty()) id = lstOperaciones.get(lstOperaciones.size()-1).getIdOperacion()+1;
		return lstOperaciones.add(new Operacion(id, fecha, alquier, detalle, alquier.getAlquilerMensual()));
	}
	
	public List<Inmueble> traerInmueble(boolean enDolares){
		List<Inmueble> inmubles = new ArrayList<Inmueble>();
		for(Inmueble i : lstInmuebles) {
			if(i instanceof Venta && ((Venta)i).isEnDolares() == enDolares) {
				inmubles.add(i);
			}
		}
		return inmubles;
	}
	
	
	public Inmueble traerInmueble(int idInmueble) {
		Inmueble in = null;
		int i = 0;
		while(in == null && i < lstInmuebles.size()) {
			if(lstInmuebles.get(i).getIdInmueble() == idInmueble) {
				in = lstInmuebles.get(i);
			}
			i++;
		}
		return in;
	}
	
	
	public List<Inmueble> getLstInmuebles() {
		return lstInmuebles;
	}
	public void setLstInmuebles(List<Inmueble> lstInmuebles) {
		this.lstInmuebles = lstInmuebles;
	}
	public List<Operacion> getLstOperaciones() {
		return lstOperaciones;
	}
	public void setLstOperaciones(List<Operacion> lstOperaciones) {
		this.lstOperaciones = lstOperaciones;
	}
	
}
