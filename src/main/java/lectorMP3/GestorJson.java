package lectorMP3;

import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorJson {

	private List<ImagenPNG> imagenes = new ArrayList<ImagenPNG>();
	private String archivoGuardado = "";
	
	
	
	public String getArchivoGuardado() {
		return archivoGuardado;
	}

	public void setArchivoGuardado(String archivoGuardado) {
		this.archivoGuardado = archivoGuardado;
	}

	public List<ImagenPNG> getCanciones() {
		return imagenes;
	}

	public void setCanciones(List<ImagenPNG> canciones) {
		this.imagenes = canciones;
	}

	public GestorJson(List<ImagenPNG> canciones, String archivoGuardado) {
		this.imagenes = canciones;
		this.archivoGuardado = archivoGuardado;
	}
	
	public GestorJson(String archivoGuardado) {
		this.archivoGuardado = archivoGuardado;

	}
	
	public void guardarLista() 
	{
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		
		String json = gson.toJson(imagenes);
		imagenes.forEach(c -> System.out.println(c));
		System.out.println(json);

		try (FileWriter writer = new FileWriter(archivoGuardado + ".json")) {
		    writer.write(json);
		}
		catch (IOException e) {
		    System.err.println("Error al escribir el archivo JSON");
		}
	}
	public void cargarCanciones()
	{
		imagenes.clear();
		Gson gson = new Gson();
        try (FileReader reader = new FileReader(archivoGuardado)) {
        	JsonElement json = JsonParser.parseReader(reader);
        	
        	if(json.isJsonArray()){
        		JsonArray cancionesJson = json.getAsJsonArray();
        		
        		for (JsonElement cancionJson : cancionesJson)
        		{
        			ImagenPNG imagen = gson.fromJson(cancionJson, ImagenPNG.class);
        			imagenes.add(imagen);
        		}
        	}
        	
        }
        catch (Exception ex){
        	System.err.println(ex.getMessage());
        }
	}
}
