import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 1. Objeto MetadatosVideo que representa la informacion del video
class MetadatosVideo {
    private String idCanal;
    private String tituloVideo;
    private int duracionSegundos;

    public MetadatosVideo(String idCanal, String tituloVideo, int duracionSegundos) {
        this.idCanal = idCanal;
        this.tituloVideo = tituloVideo;
        this.duracionSegundos = duracionSegundos;
    }

    public String getIdCanal() {
        return idCanal;
    }

    public String getTituloVideo() {
        return tituloVideo;
    }

    public int getDuracionSegundos() {
        return duracionSegundos;
    }
}

// 2. Interfaz del Observador
interface ObservadorCanal {
    void recibirNotificacionVideo(MetadatosVideo video);
}

// 3. Sujeto Concreto / Gestor de Eventos Indexado por Canal
class PlataformaStreaming {
    private Map<String, List<ObservadorCanal>> suscripcionesPorCanal;

    public PlataformaStreaming() {
        this.suscripcionesPorCanal = new HashMap<>();
    }

    public void suscribir(String idCanal, ObservadorCanal o) {
        String canalKey = idCanal.toUpperCase();
        suscripcionesPorCanal.putIfAbsent(canalKey, new ArrayList<>());
        suscripcionesPorCanal.get(canalKey).add(o);
        System.out.println("[PLATAFORMA] Usuario suscrito al canal: " + canalKey);
    }

    public void desvincular(String idCanal, ObservadorCanal o) {
        String canalKey = idCanal.toUpperCase();
        if (suscripcionesPorCanal.containsKey(canalKey)) {
            suscripcionesPorCanal.get(canalKey).remove(o);
            System.out.println("[PLATAFORMA] Usuario desvinculado del canal: " + canalKey);
        }
    }

    public void publicarVideo(String idCanal, String tituloVideo, int duracionSegundos) {
        String canalKey = idCanal.toUpperCase();
        MetadatosVideo nuevoVideo = new MetadatosVideo(canalKey, tituloVideo, duracionSegundos);
        System.out.println("\n[NUEVO VIDEO] Canal: " + canalKey + " | Titulo: '" + tituloVideo + "' (" + duracionSegundos + "s)");

        List<ObservadorCanal> suscriptores = suscripcionesPorCanal.get(canalKey);
        if (suscriptores != null && !suscriptores.isEmpty()) {
            for (ObservadorCanal suscriptor : suscriptores) {
                suscriptor.recibirNotificacionVideo(nuevoVideo);
            }
        } else {
            System.out.println("[PLATAFORMA] No hay seguidores suscritos al canal: " + canalKey);
        }
    }
}

// 4. Observador Concreto
class UsuarioSuscriptor implements ObservadorCanal {
    private String nombreUsuario;

    public UsuarioSuscriptor(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    @Override
    public void recibirNotificacionVideo(MetadatosVideo video) {
        System.out.println("[ALERTA EMERGENTE - " + nombreUsuario.toUpperCase() + "] Nuevo video en canal "
                + video.getIdCanal() + ": '" + video.getTituloVideo() + "' (" + video.getDuracionSegundos() + " seg)");
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   SUSCRIPCION A CANALES DE VIDEO STREAMING       ");
        System.out.println("==================================================\n");

        PlataformaStreaming plataforma = new PlataformaStreaming();

        UsuarioSuscriptor lucas = new UsuarioSuscriptor("Lucas");
        UsuarioSuscriptor sofia = new UsuarioSuscriptor("Sofia");
        UsuarioSuscriptor mateo = new UsuarioSuscriptor("Mateo");

        System.out.println("--- Gestionando suscripciones a canales ---");
        plataforma.suscribir("CANAL_GAMING", lucas);
        plataforma.suscribir("CANAL_GAMING", sofia);
        plataforma.suscribir("CANAL_COCINA", sofia);
        plataforma.suscribir("CANAL_COCINA", mateo);
        plataforma.suscribir("CANAL_TECH", lucas);

        // Publicacion 1: Canal Gaming (Notifica a Lucas y Sofia)
        plataforma.publicarVideo("CANAL_GAMING", "Gameplay Final Boss - Nivel 50", 720);

        // Publicacion 2: Canal Cocina (Notifica a Sofia y Mateo)
        plataforma.publicarVideo("CANAL_COCINA", "Receta de Pasta Casera Facil", 450);

        // Desvincular a Sofia de Canal Gaming
        System.out.println("\n--- Cancelando suscripcion de Sofia en CANAL_GAMING ---");
        plataforma.desvincular("CANAL_GAMING", sofia);

        // Publicacion 3: Canal Gaming (Notifica solo a Lucas)
        plataforma.publicarVideo("CANAL_GAMING", "Top 10 Juegos del Ano", 600);

        // Publicacion 4: Canal Tech (Notifica a Lucas)
        plataforma.publicarVideo("CANAL_TECH", "Analisis del Nuevo Smartphone", 900);
    }
}