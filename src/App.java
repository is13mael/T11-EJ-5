import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class App {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.out.println("Uso: java quita_comentarios <fichero_entrada>");
            return;
        }

        String entrada = args[0];
        String salida = args[1];

        Path rutaEntrada = Paths.get(entrada);
        Path rutaSalida = Paths.get(salida);

        if (!Files.exists(rutaEntrada)) {
            System.out.println("El fichero no existe: " + entrada);
            return;
        }

        try{
            String codigo = Files.readString(rutaEntrada);
            String limpio = quitarComentarios(codigo);
            Files.writeString(rutaSalida, limpio);

            System.out.println("Fichero generado: " + salida);
        }catch(IOException e){
            System.out.println("Error procaesado en el fichero " + e.getMessage());
        }
    }

    private static String quitarComentarios(String codigo){
        StringBuilder resultado = new StringBuilder();
        boolean enComentarioLinea = false;
        boolean enComentarioBloque = false;

        for(int i = 0; i < codigo.length(); i++){
            char c = codigo.charAt(i);

            if (!enComentarioBloque && !enComentarioLinea && c == '/' && i + 1 < codigo.length() && codigo.charAt(i + 1) == '/') {
                enComentarioLinea = true;
                i++;
                continue;
            }

            if (!enComentarioBloque && !enComentarioLinea && c == '/' && i + 1 < codigo.length() && codigo.charAt(i + 1) == '*') {
                enComentarioBloque = true;
                i++;
                continue;
            }

            if (enComentarioLinea && c == '\n') {
                enComentarioLinea = false;
                resultado.append(c);
                continue;
            }

            if (enComentarioBloque && c == '*' && i + 1 < codigo.length() && codigo.charAt(i + 1) == '/') {
                enComentarioBloque = false;
                i++;
                continue;
            }

            if (!enComentarioLinea && !enComentarioBloque) {
                resultado.append(c);
            }
        }
        return resultado.toString();
    }
}
