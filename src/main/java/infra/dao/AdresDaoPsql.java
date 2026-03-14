package infra.dao;

import domain.Adres;
import domain.IAdresDao;
import domain.IReizigerDao;
import domain.Reiziger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdresDaoPsql implements IAdresDao {
    private IReizigerDao reizigerDao;
    private Connection connection = null;
    public AdresDaoPsql(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Adres adres) throws SQLException {
        String sql = "INSERT INTO adres (adres_id, postcode, huisnummer, straat, woonplaats, reiziger_id) VALUES (?, ?, ?, ?, ?, ?)";
        try(PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, adres.getAdresId());
            statement.setString(2, adres.getPostcode());
            statement.setString(3, adres.getHuisnummer());
            statement.setString(4, adres.getStraat());
            statement.setString(5, adres.getWoonplaats());
            statement.setInt(6, adres.getReiziger().getReizigerId());

            statement.executeUpdate();
        }

    }

    @Override
    public void update(Adres adres) throws SQLException {
        String updateReizigers = "UPDATE adres SET adres_id = ?, postcode = ?, huisnummer = ?, straat = ?, woonplaats = ?, reiziger_id = ? WHERE adres_id = ?";
        try(PreparedStatement statement = connection.prepareStatement(updateReizigers)){
            statement.setInt(1, adres.getAdresId());
            statement.setString(2, adres.getPostcode());
            statement.setString(3, adres.getHuisnummer());
            statement.setString(4, adres.getStraat());
            statement.setString(5, adres.getWoonplaats());
            statement.setInt(6, adres.getReiziger().getReizigerId());
            statement.setInt(7, adres.getAdresId());

            statement.executeUpdate();
        }
    }

    @Override
    public void delete(Adres adres) throws SQLException {
        String verwijderAdres = "delete from adres where adres_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(verwijderAdres)){
            statement.setInt(1, adres.getAdresId());

            statement.executeUpdate();
        }
    }

    @Override
    public Adres findById(int id) throws SQLException {
        String vindReizigerDoorId = "SELECT adres_id, postcode, huisnummer, straat, woonplaats, reiziger_id FROM adres where adres_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(vindReizigerDoorId)){
            statement.setInt(1, id);
            try(ResultSet result = statement.executeQuery()){
                if(result.next()){

                    Adres adres = new Adres();
                    adres.setAdresId(result.getInt("adres_id"));
                    adres.setPostcode(result.getString("postcode"));
                    adres.setHuisnummer(result.getString("huisnummer"));
                    adres.setStraat(result.getString("straat"));
                    adres.setWoonplaats(result.getString("woonplaats"));

                    if (this.reizigerDao != null) {
                        Reiziger reiziger = this.reizigerDao.findById(result.getInt("reiziger_id"));
                        adres.setReiziger(reiziger);
                    }

                    return adres;
                }

                return null;
            }
        }
    }

    @Override
    public Adres findByReiziger(Reiziger reiziger) throws SQLException {
        String sql = "select adres_id, postcode, huisnummer, straat, woonplaats, reiziger_id from adres where reiziger_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, reiziger.getReizigerId());
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()){
                    Adres adres = new Adres();
                    adres.setAdresId(rs.getInt("adres_id"));
                    adres.setPostcode(rs.getString("postcode"));
                    adres.setHuisnummer(rs.getString("huisnummer"));
                    adres.setStraat(rs.getString("straat"));
                    adres.setWoonplaats(rs.getString("woonplaats"));


                    if (this.reizigerDao != null) {
                        adres.setReiziger(reiziger);
                    }

                    return adres;
                }

                return null;
            }
        }
    }

    @Override
    public List<Adres> findAll() throws SQLException {
        String alleAdressen = "select adres_id, postcode, huisnummer, straat, woonplaats, reiziger_id from adres";
        try(PreparedStatement statement = connection.prepareStatement(alleAdressen)){
            try(ResultSet result = statement.executeQuery()){

                List<Adres> adressen = new ArrayList<>();

                while(result.next()){
                    Adres adres = new Adres();
                    adres.setAdresId(result.getInt("adres_id"));
                    adres.setPostcode(result.getString("postcode"));
                    adres.setHuisnummer(result.getString("huisnummer"));
                    adres.setStraat(result.getString("straat"));
                    adres.setWoonplaats(result.getString("woonplaats"));
                    if (this.reizigerDao != null) {
                        Reiziger reiziger = this.reizigerDao.findById(result.getInt("reiziger_id"));
                        adres.setReiziger(reiziger);
                    }

                    adressen.add(adres);
                }

                return adressen;
            }
        }
    }
}
