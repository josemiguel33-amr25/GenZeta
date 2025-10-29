import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.LinkedHashSet;
import java.util.Scanner;

public class GenZeta {
    private Map<String,Grupo> mapGrupos;
    private Map<String, Usuario> mapUsuarios;

    public GenZeta() {
        this.mapGrupos = new LinkedHashMap<>();
        this.mapUsuarios = new LinkedHashMap<>();
        cargaUsuariosGrupos();
        cargaRelacionesAmistad();
    }

    private void cargaUsuariosGrupos() {
       Scanner entrada = new Scanner(System.in);
       String datosInsertados = "";

       while (true) {
          boolean generoDetectado = false;
          Set<String> grupos = new LinkedHashSet<>();
          datosInsertados = entrada.nextLine();
          
          if (datosInsertados.equals("FIN"))
            break;
        
          String [] datos = datosInsertados.split(";");
          String nombreUsuario = datos[0];
          String nombreCompleto = datos[1];
          String generoSinConvertir = "";
          String anio = "";
          String mes = "";
          String dia =  "";
          for (int i = 2; i < datos.length; i++) {
            if (i == datos.length-4) {
                generoDetectado =  true;
                generoSinConvertir = datos[i];
            } else if (!generoDetectado)
                grupos.add(datos[i]);
            else if (generoDetectado) {
                anio = datos[i];
                mes = datos[i+1];
                dia = datos[i+2];
                break;
            }
          }
          LocalDate fechaRegistro = getFecha(anio, mes, dia);
          char genero = generoSinConvertir.charAt(0);
          Usuario u1 = new Usuario(nombreUsuario, nombreCompleto, fechaRegistro, genero);
          Grupo g = null;
          if (!mapUsuarios.containsKey(nombreUsuario))
            mapUsuarios.put(nombreUsuario, u1);

           for (String group : grupos) {
                g = new Grupo(group);
                u1.aniadirGrupo(g);
                this.agregaGrupo(g);
           }

       }
    }

    private void cargaRelacionesAmistad() {
        Scanner entrada = new Scanner(System.in);
        String datos = "";
        
        while (true) {
            datos = entrada.nextLine();
            if (datos.equals("FIN"))
                break;
            String [] arrayDatos = datos.split(":");
            String [] arrayAmigos = arrayDatos[1].split(";");
            
            Usuario uPrincipal = this.buscaUsuario(arrayDatos[0]);

            for (String nombreUsuario : arrayAmigos) {
                Usuario uAmigo = this.buscaUsuario(nombreUsuario.trim());
                uPrincipal.aniadirAmigo(uAmigo);
            }
        }
    }

    private LocalDate getFecha(String anio, String mes, String dia) {
        return LocalDate.of(Integer.parseInt(anio),Integer.parseInt(mes),Integer.parseInt(dia));
    }

    public Usuario buscaUsuario(String nombreUsuario) {
        Usuario usuarioEncontrado = mapUsuarios.get(nombreUsuario);

        return usuarioEncontrado;
    }

    public Grupo buscaGrupo(String nombreGrupo) {
        Grupo grupoEncontrado = mapGrupos.get(nombreGrupo);
        return grupoEncontrado;
    }

    public void agregaUsuario(Usuario unUsuario) {
        if (!mapUsuarios.containsKey(unUsuario.getNombreUsuario()))
            this.mapUsuarios.put(unUsuario.getNombreUsuario(), unUsuario);
    }

    public void agregaGrupo(Grupo unGrupo) {
        if (!mapGrupos.containsKey(unGrupo.getNombre()))
            this.mapGrupos.put(unGrupo.getNombre(), unGrupo);
    }

    public Set<Usuario> getUsuarios() {
        Set<Usuario> conjuntoUsuarios = new TreeSet<>();
        for (String clave : mapUsuarios.keySet()) 
            conjuntoUsuarios.add(mapUsuarios.get(clave));
        return conjuntoUsuarios;
    }

    public Set<Grupo> getGrupos() {
        Set<Grupo> conjuntoGrupos = new TreeSet<>();
        for (String clave : mapGrupos.keySet()) 
            conjuntoGrupos.add(mapGrupos.get(clave));
        return conjuntoGrupos;
    }

    public static void main(String[] args) {
        GenZeta gen1 = new GenZeta();

        // 1. Usuario con más amigas mujeres
        Usuario uConMasAmigas = UserRecommender.masAmigoMujer(gen1.getUsuarios());
        Usuario nico = gen1.buscaUsuario("nico");
        System.out.println("Usuario  que tiene más amigos mujer: " + uConMasAmigas);
        System.out.println();

        // 2. Amigos de Nico
        System.out.println("Amigos de Nico: ");
        for (Usuario uSeleccionado : nico.getAmigos()) 
            System.out.println(uSeleccionado.getNombreUsuario());
        
        // 3. Puntuaciones de amigos y grupos en común entre Nico y otros usuarios
        System.out.println("Amigos en comun entre Nico y: ");
        for (Usuario uSeleccionado : gen1.getUsuarios()) 
            System.out.println("- " + uSeleccionado.getNombreUsuario() + ": " + UserRecommender.puntuacionAmistad(nico, uSeleccionado));
        
        System.out.println("Grupos en comun entre Nico  y :" );
        for (Usuario uSeleccionado : gen1.getUsuarios()) 
            System.out.println("- " + uSeleccionado.getNombreUsuario() + ": " + UserRecommender.puntuacionGrupos(nico, uSeleccionado));

        System.out.println("Amigo recomendado a Nico: " + UserRecommender.recomendarAmigo(gen1.buscaUsuario("nico"), gen1.getUsuarios()));

    }
}
