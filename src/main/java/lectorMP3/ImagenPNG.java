package lectorMP3;

import java.io.Serializable;

public class ImagenPNG implements Serializable {
	private static final long serialVersionUID = 1L;
	String nombre = "";
	int ancho = 0;
	int alto = 0;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getAncho() {
		return ancho;
	}
	public void setAncho(int ancho) {
		this.ancho = ancho;
	}
	public int getAlto() {
		return alto;
	}
	public void setAlto(int alto) {
		this.alto = alto;
	}
	public ImagenPNG(String nombre, int ancho, int alto) {
		this.nombre = nombre;
		this.ancho = ancho;
		this.alto = alto;
	}
	@Override
	public String toString() {
		return "ImagenPNG [nombre=" + nombre + ", ancho=" + ancho + ", alto=" + alto + "]";
	}
}

