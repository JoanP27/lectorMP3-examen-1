package lectorMP3;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {
	public static void main(String[] args)
	{	
		try
		{	
			ConexionBD conexion = new ConexionBD("jdbc:postgresql://localhost:5432", "examen", "postgres", "1234");
			conexion.comprobarConexion();


			if(args.length < 1) { throw new IllegalArgumentException("Uso: lectorMp3.Main opcion");}
			switch(args[0])
			{
				case "E":
					if(args.length < 3) { throw new IllegalArgumentException("Uso: lectorMp3.Main E ruta_de_archivo_de_rutas ruta_para_guardar"); }
					escribirFicheros(args[1], args[2]); break;
				case "L": 
					if(args.length < 2) { throw new IllegalArgumentException("Uso: lectorMp3.Main L ruta_archivo_canciones_guardadas"); }
					leerFicheros(args[1]); break;
				case "J":
					if(args.length < 3) { throw new IllegalArgumentException("Uso: lectorMp3.Main L ruta_archivo_canciones_guardadas"); }
					crearJson(args[1], args[2]); break;
				case "C":
					prepararBD(conexion);
					break;
				case "I":
					if(args.length < 2) { throw new IllegalArgumentException("Uso: lectorMp3.Main I ruta_archivo_json_canciones"); }
					importarDatos(args[1], conexion); break;
				case "S":
					listarBD(conexion);
					break;
				default: System.out.println("Uso: lectorMp3.Main opcion");
			}
		}
		catch(Exception e)
		{
			System.err.println(e.getMessage());
		}
	}
	public static void escribirFicheros(String archivoDeRutas, String archivoGuardar) throws IOException, InterruptedException
	{
		
		ExploradorMP3 exploradorMP3 = new ExploradorMP3(archivoDeRutas);
		exploradorMP3.obtenerDirectorios();
		exploradorMP3.buscarMP3();

		LectorID3 lectorID3 = new LectorID3(exploradorMP3.getResultadoBusqueda());
		System.out.println(exploradorMP3.getResultadoBusqueda());
		lectorID3.comprobarCabeceraPNGEnLista();	
		
		List<ImagenPNG> imagenes = new ArrayList<ImagenPNG>();
		imagenes.add(new ImagenPNG("hola", 10, 10)); //TODO borrar si llego a hacer lo de las cabeceras
		imagenes.add(new ImagenPNG("hola2", 10, 10)); //TODO borrar si llego a hacer lo de las cabeceras
		
		System.out.println("Guardando imagenes:");
		
		
		exploradorMP3.escribirFicheros(imagenes, archivoGuardar);
	}
	public static void leerFicheros(String archivoDeCanciones) throws ClassNotFoundException, IOException
	{
		List<ImagenPNG> imagenes = ExploradorMP3.leerImagenes(archivoDeCanciones);
		imagenes.forEach(i -> System.out.println(i));
	}
	public static void crearJson(String binario, String archivoJson) throws ClassNotFoundException, IOException
	{
		System.out.println("guardando json: ");

		List<ImagenPNG>  imagenes = ExploradorMP3.leerImagenes(binario);

		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		
		String json = gson.toJson(imagenes);
		System.out.println(json);

		try (FileWriter writer = new FileWriter(archivoJson + ".json")) {
		    writer.write(json);
		}
		catch (IOException e) {
		    System.err.println("Error al escribir el archivo JSON");
		}
	}
	public static void prepararBD(ConexionBD conexion) throws SQLException {
		if(conexion.comprobarSiExiste("examen")) {
			conexion.eliminarBD("examen");
		}

		System.out.println("BBDD: Creando base de datos: ....");
		conexion.crearNuevaBD();
		System.out.println("BBDD: Creando tablas: ....");
		conexion.crearTablasBD();
	}
	public static void importarDatos(String rutaJson, ConexionBD conexion) {
		GestorJson gj = new GestorJson(rutaJson);
		
		System.out.println("Cargando canciones del fichero " + rutaJson + ": ....");
		gj.cargarCanciones();
		System.out.println("Canciones cargadas: ");
		gj.getCanciones().forEach(c -> System.out.println(c));
		System.out.println("----");
		System.out.println("Guardando canciones a la base de datos: ....");
		conexion.guardarImagenes(gj.getCanciones());
	}
	public static void listarBD(ConexionBD conexion)
	{
		System.out.println("Imagenes guardadas: ");
		conexion.listarImagenes().forEach(i -> {
			System.out.println("Imagen " + i.getNombre() + " encontrada!");

		});;
	}
	
}