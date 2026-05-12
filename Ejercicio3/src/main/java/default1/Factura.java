package default1;

import java.util.Vector;

public class Factura {



		private Vector<Producto> productos;

		public Factura() {
			productos = new Vector<Producto>();
		}

		public void meterProducto(Producto p) {
			productos.add(p);
		}

		public float totalFactura() {
			float total = 0;
			for (int i = 0; i < productos.size(); i++) {
				total = total + productos.get(i).precioTotal();
			}
			return total;
		}

		public float aplicarIva(float iva) {
			float total = totalFactura();
			float totalConIva = total + (total * iva / 100);
			return totalConIva;
		}

	}

	

