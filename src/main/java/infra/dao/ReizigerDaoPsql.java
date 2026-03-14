package infra.dao;

import domain.*;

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
        String sql = "INSERT INTO reiziger (reiziger_id, voorletters, tussenvoegsel, achternaam, geboortedatum) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, reiziger.getReizigerId());
            statement.setString(2, reiziger.getVoorletters());
            statement.setString(3, reiziger.getTussenvoegsel());
            statement.setString(4, reiziger.getAchternaam());
            statement.setDate(5, reiziger.getGeboortedatum());
            statement.executeUpdate();
        }

        if (adresDao != null && reiziger.getAdres() != null) {
           this.adresDao.save(reiziger.getAdres());
        }

        if(ovChipkaartDao != null && reiziger.getOvChipkaart() != null){
            for (OvChipkaart ovChipkaart : reiziger.getOvChipkaart()) {
                ovChipkaartDao.save(ovChipkaart);
            }
        }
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

        }

        if (adresDao != null && reiziger.getAdres() != null) {
            adresDao.update(reiziger.getAdres());
        }

        if(ovChipkaartDao != null && reiziger.getOvChipkaart() != null){
            for(OvChipkaart ovChipkaart : reiziger.getOvChipkaart()){
                ovChipkaartDao.update(ovChipkaart);
            }
        }

    }

    @Override
    public void delete(Reiziger reiziger) throws SQLException {

        if(ovChipkaartDao != null && reiziger.getOvChipkaart() != null){
            for (OvChipkaart kaart : reiziger.getOvChipkaart()) {
                ovChipkaartDao.delete(kaart);
            }
        }

        if (adresDao != null && reiziger.getAdres() != null) {
            adresDao.delete(reiziger.getAdres());
        }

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
                    Reiziger reiziger = new Reiziger();
                    reiziger.setReizigerId(result.getInt("reiziger_id"));
                    reiziger.setVoorletters(result.getString("voorletters"));
                    reiziger.setTussenvoegsel(result.getString("tussenvoegsel"));
                    reiziger.setAchternaam(result.getString("achternaam"));
                    reiziger.setGeboortedatum(result.getDate("geboortedatum"));

                    if (adresDao != null) {
                        Adres adres = adresDao.findByReiziger(reiziger);
                        if (adres != null) {
                            adres.setReiziger(reiziger);
                            reiziger.setAdres(adres);
                        }
                    }

                    if(ovChipkaartDao != null){
                        List<OvChipkaart> ovChipkaarten = ovChipkaartDao.findByReiziger(reiziger);
                        reiziger.setOvChipkaart(ovChipkaarten);

                    }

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
                    Reiziger reiziger = new Reiziger();
                    reiziger.setReizigerId(result.getInt("reiziger_id"));
                    reiziger.setVoorletters(result.getString("voorletters"));
                    reiziger.setTussenvoegsel(result.getString("tussenvoegsel"));
                    reiziger.setAchternaam(result.getString("achternaam"));
                    reiziger.setGeboortedatum(result.getDate("geboortedatum"));

                    if (adresDao != null) {
                        Adres adres = adresDao.findByReiziger(reiziger);
                        if (adres != null) {
                            adres.setReiziger(reiziger);
                            reiziger.setAdres(adres);
                        }
                    }

                    if(ovChipkaartDao != null){
                        List<OvChipkaart> ovChipkaarten = ovChipkaartDao.findByReiziger(reiziger);
                        reiziger.setOvChipkaart(ovChipkaarten);

                    }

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
                    Reiziger reiziger = new Reiziger();
                    reiziger.setReizigerId(result.getInt("reiziger_id"));
                    reiziger.setVoorletters(result.getString("voorletters"));
                    reiziger.setTussenvoegsel(result.getString("tussenvoegsel"));
                    reiziger.setAchternaam(result.getString("achternaam"));
                    reiziger.setGeboortedatum(result.getDate("geboortedatum"));

                    if (adresDao != null) {
                        Adres adres = adresDao.findByReiziger(reiziger);
                        if (adres != null) {
                            adres.setReiziger(reiziger);
                            reiziger.setAdres(adres);
                        }
                    }

                    if(ovChipkaartDao != null){
                        List<OvChipkaart> ovChipkaarten = ovChipkaartDao.findByReiziger(reiziger);
                        reiziger.setOvChipkaart(ovChipkaarten);
                    }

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


}
