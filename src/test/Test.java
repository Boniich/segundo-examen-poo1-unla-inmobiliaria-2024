package test;

import java.time.LocalDate;

import modelo.Alquiler;
import modelo.SistemaInmobiliario;
import modelo.Venta;

//Parcial 2024 (creo)
//Realizado 20-10-2025
//Tiempo utilizado: 1:00 de 2 horas
//Dificultades:
//Nota estimada: 7-10

public class Test {

	public static void main(String[] args) {
		SistemaInmobiliario s = new SistemaInmobiliario();
		
		System.out.println("Test 1");
		s.agregarVenta(5, "Banfield", 150000.0, true);
		s.agregarAlquiler(2, "Temperley", LocalDate.of(2024, 2, 1), 24, 4, 200000.0, 8.13f, LocalDate.of(2024, 2, 1));
		s.agregarVenta(4, "Remedios de escalada", 220000.0, true);
		s.agregarAlquiler(3, "Lomas de Zamora", LocalDate.of(2024, 4, 1), 24, 3, 200000.0, 10.8f, LocalDate.of(2024, 4, 1));
		s.agregarVenta(1, "Avellaneda", 9.0E7, false);
		System.out.println(s.getLstInmuebles());
		
		System.out.println("Test 2");
		System.out.println(s.traerInmueble(3));
		
		System.out.println("Test 3");
		s.agregarOperacion(LocalDate.of(2024, 3, 1),(Venta)s.traerInmueble(1), "ALTA inmueble para la venta", 0.0);
		s.agregarOperacion(LocalDate.of(2024, 2, 1),(Alquiler)s.traerInmueble(2), "ALTA contrato alquiler", 200000);
		s.agregarOperacion(LocalDate.of(2024, 3, 1),(Venta)s.traerInmueble(3), "ALTA inmueble para la venta", 0.0);
		s.agregarOperacion(LocalDate.of(2024, 4, 1),(Alquiler)s.traerInmueble(4), "ALTA contrato alquiler", 200000);
		s.agregarOperacion(LocalDate.of(2024, 3, 1),(Venta)s.traerInmueble(5), "ALTA inmueble para la venta", 0.0);
		System.out.println(s.getLstOperaciones());
		
		System.out.println("Test 4");
		s.agregarOperacion(LocalDate.of(2024, 7, 1),(Alquiler)s.traerInmueble(4), "Cobro alquiler", 15.67f);
		System.out.println(s.getLstOperaciones());
		
		System.out.println("Test 5");
		s.agregarOperacion(LocalDate.of(2024, 10, 15),(Venta)s.traerInmueble(5), "Inmueble vendido", ((Venta)s.traerInmueble(5)).getPrecioVenta());
		System.out.println(s.getLstOperaciones());
		
		System.out.println("Test 6");
		System.out.println(s.traerInmueble(false));

	}

}
