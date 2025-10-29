import java.util.Comparator;

public class ComparatorMasAmigoMujer implements Comparator<Usuario>{

    @Override
    public int compare(Usuario u1, Usuario u2) {
        int resultado = 0;
        if (u1.amigosDeGenero('m').size() == u2.amigosDeGenero('m').size()) {
            if (u1.getFechaRegistro().compareTo(u2.getFechaRegistro()) != 0)
                resultado = u1.getFechaRegistro().compareTo(u2.getFechaRegistro());
            else
                resultado = u1.getNombreCompleto().compareTo(u2.getNombreCompleto());
        } else
            resultado = Integer.compare(u1.amigosDeGenero('m').size(), u2.amigosDeGenero('m').size()) * -1;


        return resultado;
    }

}
