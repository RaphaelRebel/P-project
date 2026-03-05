package infra.dao;

import domain.IAdresDao;
import domain.IOvChipkaartDao;
import domain.IReizigerDao;
import domain.Reiziger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class ReizigerDaoPsql implements IReizigerDao {

    private Connection connection = null;

    private IOvChipkaartDao ovChipkaartDao;
    private IAdresDao adresDao;

    public ReizigerDaoPsql(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Reiziger reiziger) throws SQLException {
        PreparedStatement  statement = connection.prepareStatement("INSERT INTO reiziger (reiziger_id, voorletters, tussenvoegsel, achternaam, geboortedatum) VALUES (?, ?, ?, ?, ?)");
        statement.setInt(1, reiziger.getReizigerId());
        statement.setString(2, reiziger.getVoorletters());
        statement.setString(3, reiziger.getTussenvoegsel());
        statement.setString(4, reiziger.getAchternaam());
        statement.setDate(5, reiziger.getGeboortedatum());

        statement.executeUpdate();

        statement.close();
    }

    @Override
    public void update(Reiziger reiziger) throws SQLException {
        String updateReizigers = "UPDATE reiziger SET reiziger_id = ?, voorletters = ?, tussenvoegsel = ?, achternaam = ?, geboortedatum = ? WHERE reiziger_id = ?";
        try(PreparedStatement statement = connection.prepareStatement(updateReizigers)){
            statement.setInt(1, reiziger.getReizigerId());
            statement.setString(2, reiziger.getVoorletters());
            statement.setString(3, reiziger.getTussenvoegsel());
            statement.setString(4, reiziger.getAchternaam());
            statement.setDate(5, reiziger.getGeboortedatum());
            statement.setInt(6, reiziger.getReizigerId());

            statement.executeUpdate();

            statement.close();
        }
    }

    @Override
    public void delete(Reiziger reiziger) throws SQLException {
        String verwijderReiziger = "delete from reiziger where reiziger_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(verwijderReiziger)){
            statement.setInt(1, reiziger.getReizigerId());

            statement.executeUpdate();
        }
    }

    @Override
    public Reiziger findById(int id) throws SQLException {

        String vindReizigerDoorId = "SELECT reiziger_id, voorletters, tussenvoegsel, achternaam, geboortedatum FROM reiziger where reiziger_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(vindReizigerDoorId)){
            statement.setInt(1, id);
            try(ResultSet result = statement.executeQuery()){
                if(result.next()){
                    Reiziger reiziger = configureReiziger(result);

                    return reiziger;
                }

                return null;
            }
        }

    }

    @Override
    public List<Reiziger> findByGeboorteDatum(Date date) throws SQLException {
        String vindReizigerDoorGeboortdatum = "select reiziger_id, voorletters, tussenvoegsel, achternaam, geboortedatum from reiziger where geboortedatum = ?";
        try(PreparedStatement statement = connection.prepareStatement(vindReizigerDoorGeboortdatum)){
            statement.setDate(1, date);

            try(ResultSet result = statement.executeQuery()){
                List<Reiziger> reizigers = new ArrayList<>();

                while(result.next()){
                    Reiziger reiziger = configureReiziger(result);

                    reizigers.add(reiziger);
                }

                return reizigers;
            }

        }
    }

    @Override
    public List<Reiziger> findAll() throws SQLException {
        String alleReizigers = "select reiziger_id, voorletters, tussenvoegsel, achternaam, geboortedatum from reiziger";
        try(PreparedStatement statement = connection.prepareStatement(alleReizigers)){
            try(ResultSet result = statement.executeQuery()){

                List<Reiziger> reizigers = new ArrayList<>();

                while(result.next()){
                    Reiziger reiziger = configureReiziger(result);

                    reizigers.add(reiziger);
                }

                return reizigers;
            }
        }
    }

    public void setAdresDao(IAdresDao adresDaoPsql) {
        this.adresDao = adresDaoPsql;
    }

    public void setOvChipkaartDao(IOvChipkaartDao ovChipkaartDaoPsql) {
        this.ovChipkaartDao = ovChipkaartDaoPsql;
    }

    private Reiziger configureReiziger(ResultSet rs) throws SQLException{
        Reiziger reiziger = new Reiziger();
        reiziger.setReizigerId(rs.getInt("reiziger_id"));
        reiziger.setVoorletters(rs.getString("voorletters"));
        reiziger.setTussenvoegsel(rs.getString("tussenvoegsel"));
        reiziger.setAchternaam(rs.getString("achternaam"));
        reiziger.setGeboortedatum(rs.getDate("geboortedatum"));

        return reiziger;
    }

}
