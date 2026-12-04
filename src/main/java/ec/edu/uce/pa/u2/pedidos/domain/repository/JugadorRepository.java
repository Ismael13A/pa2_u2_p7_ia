package ec.edu.uce.pa.u2.pedidos.domain.repository;

import java.util.Optional;

import ec.edu.uce.pa.u2.pedidos.domain.model.Jugador;

public interface JugadorRepository {
    //Cread
    public void create (Jugador jugador);
    //Read por id
    public Jugador read (Integer id);
    //Update
    public void update (Jugador jugador);
    //Delete
    public void delete (Integer id);
    public Optional <Jugador> readByNombreNamed (String nombre );
    public Optional <Jugador> readByPosicionNamed (String posicion );

}
