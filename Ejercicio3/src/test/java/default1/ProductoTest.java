package default1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ProductoTest {

		Producto miProducto;

		@BeforeEach
		void setUp() throws Exception {
			miProducto = new Producto("pan", 0.50f, 3);
		}

		@Test
		void testNuevo() {
			assertEquals("pan", miProducto.getNombre());
			assertEquals(0.50f, miProducto.getPrecio());
			assertEquals(3, miProducto.getCantidad());
		}

		@Test
		void testPrecioTotal() {
			assertEquals(1.50f, miProducto.precioTotal());
		}

	}

