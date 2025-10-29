import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Usuario implements Comparable<Usuario> {
    private String nombreUsuario;
    private String nombreCompleto;
    private LocalDate fechaRegistro;
    private char genero;
    private Set<Usuario> amigos;
    private Set<Grupo> gruposPertenece;
    
    public Usuario(String nombreUsuario, String nombreCompleto, LocalDate fechaRegistro, char genero) {
        this.nombreUsuario = nombreUsuario;
        this.nombreCompleto = nombreCompleto;
        this.fechaRegistro = fechaRegistro;
        this.genero = genero;
        this.amigos  = new TreeSet<>();
        this.gruposPertenece = new LinkedHashSet<>();
    }



    public Usuario(String nombreUsuario, String nombreCompleto) {
        this(nombreUsuario, nombreCompleto,LocalDate.of(2004, 2, 4),'o');

    }

    public boolean esAmigo(Usuario u) {
        boolean amigo = false;
        if (amigos.contains(u))
            amigo = true;
        
        return amigo;
    }

    public Set<Usuario> amigosDeGenero (char genero) {
        Set<Usuario> amigosGenero = new TreeSet<>();
        for (Usuario u : amigos) {
            if (u.genero == genero)
                amigosGenero.add(u);
        }
        return amigosGenero;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((nombreUsuario == null) ? 0 : nombreUsuario.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Usuario other = (Usuario) obj;
        if (nombreUsuario == null) {
            if (other.nombreUsuario != null)
                return false;
        } else if (!nombreUsuario.equals(other.nombreUsuario))
            return false;
        return true;
    }



    @Override
    public int compareTo(Usuario u2) {
        return this.nombreCompleto.compareTo(u2.nombreCompleto);
    }

    @Override
    public String toString() {
        return "" + nombreUsuario + " (" + nombreCompleto + " -"  + genero  + ")";
    }



    public String getNombreUsuario() {
        return nombreUsuario;
    }



    public String getNombreCompleto() {
        return nombreCompleto;
    }



    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }



    public char getGenero() {
        return genero;
    }



    public Set<Usuario> getAmigos() {
        return amigos;
    }



    public Set<Grupo> getGruposPertenece() {
        return gruposPertenece;
    }



    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }



    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }



    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }



    public void setGenero(char genero) {
        this.genero = genero;
    }

    public void aniadirGrupo(Grupo g1) {
        if (!gruposPertenece.contains(g1))
            this.gruposPertenece.add(g1);
    }
    
    public void aniadirAmigo(Usuario u1) {
        if (!amigos.contains(u1))
            amigos.add(u1);
    }

    public int getNumeroAmigosMujer(Usuario u1) {
        int resultado  = 0;
        for (Usuario u2 : amigos) {
            if (u2.genero == 'm')
                resultado++;
        }
        return resultado;
    }


}
