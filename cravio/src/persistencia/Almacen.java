package persistencia;

import java.io.*;

/**
 * Gestiona la lectura y escritura del archivo binario datos.dat mediante serializacion de objetos.
 */
public class Almacen {
    private String archivo;

    public Almacen(String archivo) { this.archivo = archivo; }

    public String getArchivo() { return archivo; }
    public void setArchivo(String archivo) { this.archivo = archivo; }

    public void guardar(Datos datos) {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(archivo))) {
            out.writeObject(datos);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public Datos cargar() {
        File f = new File(archivo);
        if (f.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(f))) {
                return (Datos) in.readObject();
            } catch (Exception e) {
                File respaldo = new File(archivo + ".anterior");
                if (respaldo.exists()) respaldo.delete();
                f.renameTo(respaldo);
                System.out.println("El archivo de datos era de una version anterior. "
                        + "Se guardo una copia en " + respaldo.getName() + " y se empieza de nuevo.");
            }
        }
        return new Datos();
    }
}
