import java.time.LocalDate;
import java.util.Set;
import java.util.TreeSet;
public class UserRecommender {

    /**
	 * Método masAmigosMujer
	 * 
	 * Devuelve el usuario que tiene más amigos mujer
	 * En caso de empate, devuelve el usuario cuya fecha de registro es más antigua.
	 * En el caso de que sigan empatando, devuelve el usuario cuyo
	 * nombre completo está antes alfabéticamente 
	 * Si no existe tal usuario, devuelve null
	 */
	public static Usuario masAmigoMujer (Set<Usuario> usuarios) {
		Usuario uGanador = null;
		Set<Usuario> conjuntoOrdenado = new TreeSet<>(new ComparatorMasAmigoMujer());

		for (Usuario u : usuarios)
			conjuntoOrdenado.add(u);
		
		for (Usuario uConMas : conjuntoOrdenado) {
			uGanador = uConMas;
			break;
		}
		return uGanador;
	}



    /**
	 * Método puntuacionAmistad
	 * 
	 * Devuelve un entero que es la puntuación de amistad entre los dos 
	 * usuarios pasados como parámetro.
	 * La puntuación de amistad entre dos usuarios está basada
	 * en la cantidad de amigos en comun que tienen dichos usuarios.
	 * La puntuación de amistad de un usuario consigo mismo es 0
	 */


	 public static int puntuacionAmistad(Usuario u1, Usuario u2) {
		int puntuacion = 0;
		if (!u1.equals(u2)) {
			for (Usuario uSeleccionado  : u1.getAmigos()) {
				if (u2.getAmigos().contains(uSeleccionado))
					puntuacion++;
			} 
		}
		return puntuacion;
	 }


    /**
	 * Método puntuaciónGrupos
	 * 
	 * Devuelve un entero que es la puntuación de grupos entre los dos 
	 * usuarios pasados como parámetro.
	 * La puntuación de grupos entre dos usuarios está basada
	 * en la cantidad de grupos en comun que tienen dichos usuarios.
	 * La puntuación de grupos de un usuario consigo mismo es 0
	 */

	 public static int puntuacionGrupos (Usuario u1, Usuario u2) {
		int puntuacion = 0;
		if (!u1.equals(u2)) {
			for (Grupo grupoSeleccionado  : u1.getGruposPertenece()) {
				if (u2.getGruposPertenece().contains(grupoSeleccionado))
					puntuacion++;
			} 
		}
		return puntuacion;
	 }



    /**
    * Método recomendarMasAmigosComun
    * 
    * Recomendar un amigo del conjunto de usuarios pasado
    * como parámetro, al usuario pasado como parámetro.
    * Se recomendará como amigo a aquel usuario con el que se 
    * tenga la mayor cantidad de amigos en comun + mayor cantidad de grupos en comun.
    * En caso de empate en la cantidad de amigos en comun y grupos en comun, 
    * se recomendará a aquel usuario con la fecha de registro más antigua.
    * Por supuesto, el usuario a recomendar no puede ser amigo ya, 
    * ni puede ser el usuario al cual se le está recomendando un amigo.
    */

	public static Usuario recomendarAmigo (Usuario u1, Set<Usuario> usuarios) {
		Usuario uGanador = null;
		int contadorInicial  = 0;
		int amistadUganador = 0;
		int amistadUSeleccionado = 0;
		int grupoUganador = 0;
		int grupoUSeleccionado = 0;

		for (Usuario uSeleccionado : usuarios)  {
			amistadUSeleccionado = puntuacionAmistad(u1, uSeleccionado);
			grupoUSeleccionado = puntuacionGrupos(u1, uSeleccionado);

			if (contadorInicial == 0) {
				uGanador = uSeleccionado;
				contadorInicial++;
			} else if (amistadUSeleccionado > amistadUganador) {
				if (grupoUSeleccionado >= grupoUganador)
					uGanador = uSeleccionado;
				else if (grupoUganador > grupoUSeleccionado)
					if (uGanador.getFechaRegistro().compareTo(uSeleccionado.getFechaRegistro())< 0)
						uGanador = uSeleccionado;
			} else if (amistadUSeleccionado < amistadUganador) {
				if (grupoUSeleccionado > grupoUganador) {
					if (uSeleccionado.getFechaRegistro().compareTo(uGanador.getFechaRegistro()) > 0)
						uGanador = uSeleccionado;
				}
			} else if (amistadUSeleccionado == amistadUganador) {
				if (grupoUSeleccionado == grupoUganador) {
					if (uGanador.getFechaRegistro().compareTo(uSeleccionado.getFechaRegistro())< 0)
						uGanador = uSeleccionado;
				}

			}

			amistadUganador = puntuacionAmistad(u1, uGanador);
			grupoUganador = puntuacionGrupos(u1, uGanador);
		}
		return uGanador;
	}

    
}