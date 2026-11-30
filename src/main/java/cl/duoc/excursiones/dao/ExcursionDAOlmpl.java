package cl.duoc.excursiones.dao;

import cl.duoc.excursiones.model.Excursion;
import cl.duoc.excursiones.model.Kayak;
import cl.duoc.excursiones.model.Trekking;
// Asegúratse de que este import apunte al paquete correcto de tu clase de conexión
import cl.duoc.excursiones.conexion.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;

import java.util.List;

public class ExcursionDAOlmpl implements ExcursionDAO{
    @Override
    public List<Excursion> obtenerTodos() throws PersistenciaException {
        throw new PersistenciaException("Operación no implementada");
    }

    @Override
    public void insertar(Excursion excursion) throws PersistenciaException {
        throw new PersistenciaException("Operación no implementada");
    }

    @Override
    public void actualizar(Excursion excursion) throws PersistenciaException {
        String sql = "UPDATE excursion SET id_tipo= ?, codigo = ?, participantes =?, distancia_km=?, desnivel_metros=?, guia_bilingue=?, seguro_incluido=?, duracion_horas=?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(2, excursion.getCodigo());
            ps.setInt(3, excursion.getParticipantes());
            ps.setDouble(4, excursion.getDistanciaKm());

            if(excursion instanceof Trekking) {
                Trekking t = (Trekking) excursion;
                ps.setInt(1, 1);
                ps.setDouble(5, t.getDesnivelMetros());
                ps.setBoolean(6, t.isGuiaBilingue());
                ps.setBoolean(7, t.isSeguroIncluido());
                ps.setNull(8, Types.DECIMAL);
            }
            else if(excursion instanceof  Kayak ){
                Kayak k = (Kayak) excursion;
                ps.setInt(1, 2);
                ps.setNull(5, Types.DECIMAL);
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.BOOLEAN);
                ps.setDouble(8, k.getDuracionHoras());
            }
            ps.setInt(9, excursion.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo actualizar la excursión: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM excursion WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();


        } catch (SQLException e){
            throw new PersistenciaException("No se pudo eliminar la excursion: " + e.getMessage(), e);
        }

    }
}
