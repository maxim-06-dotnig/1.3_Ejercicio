package default1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class FacturaTest {

		Factura miFactura;

		@BeforeEach
		void setUp() throws Exception {
			miFactura = new Factura();
			miFactura.meterProducto(new Producto("pan",    0.50f, 3));  // 1.50
			miFactura.meterProducto(new Producto("leche",  1.20f, 2));  // 2.40
			miFactura.meterProducto(new Producto("huevos", 2.00f, 1));  // 2.00
		}

		@Test
		void testTotalFactura() {
			assertEquals(5.90f, miFactura.totalFactura(), 0.01f);
		}

		@Test
		void testAplicarIva() {
			assertEquals(7.139f, miFactura.aplicarIva(21), 0.01f);
		}

	}

	
	
