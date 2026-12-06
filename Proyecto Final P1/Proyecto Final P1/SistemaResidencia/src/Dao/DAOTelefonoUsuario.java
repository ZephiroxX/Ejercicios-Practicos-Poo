package Dao;

import Logica.TelefonoUsuario;
import java.sql.SQLException;
import java.util.List;

public interface DAOTelefonoUsuario {

    int registrar(TelefonoUsuario telefono) throws SQLException;

    //Modifica el el telefono mediante el objeto del usuario
    boolean modificar(TelefonoUsuario telefono) throws SQLException;

    //Elimina un telefono mediante el id.
    boolean eliminar(int idTelefonoUsuario) throws SQLException;

    //Busca el telefono por el id.
    TelefonoUsuario buscarPorId(int idTelefonoUsuario) throws SQLException;

    //Metodo para enlistar todos lo telefonos de un mismo usuario.
    List<TelefonoUsuario> listarPorUsuario(int idUsuario) throws SQLException;

}
