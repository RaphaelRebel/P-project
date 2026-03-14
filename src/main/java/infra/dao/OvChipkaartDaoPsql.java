package infra.dao;

import domain.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.math.BigInteger;
import java.math.BigDecimal;
import domain.IReizigerDao;

public class OvChipkaartDaoPsql implements IOvChipkaartDao {
    private Connection connection = null;
    private IReizigerDao reizigerDao = null;
    private IProductDao productDao = null;

    public OvChipkaartDaoPsql(Connection connection) {
        this.connection = connection;
    }

    public void setReizigerDao(IReizigerDao reizigerDao){
        this.reizigerDao = reizigerDao;
    }

    public void setProductDao(IProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public void save(OvChipkaart ovChipkaart) throws SQLException {
        String sql = "INSERT INTO ov_chipkaart (kaart_nummer, geldig_tot, klasse, saldo, reiziger_id) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, ovChipkaart.getKaartNummer());
            statement.setDate(2, ovChipkaart.getGeldigTot());
            statement.setInt(3, ovChipkaart.getKlasse().intValue());
            statement.setBigDecimal(4, ovChipkaart.getSaldo());
            statement.setInt(5, ovChipkaart.getReiziger().getReizigerId());
            statement.executeUpdate();
        }

    }

    @Override
    public void update(OvChipkaart ovChipkaart) throws SQLException {
        String sql = "UPDATE ov_chipkaart SET kaart_nummer = ?, geldig_tot = ?, klasse = ?, saldo = ?, reiziger_id = ? WHERE kaart_nummer = ?";
        try(PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, ovChipkaart.getKaartNummer());
            statement.setDate(2, ovChipkaart.getGeldigTot());
            statement.setInt(3, ovChipkaart.getKlasse().intValue());
            statement.setBigDecimal(4, ovChipkaart.getSaldo());
            statement.setInt(5, ovChipkaart.getReiziger().getReizigerId());
            statement.setInt(6, ovChipkaart.getKaartNummer());
            statement.executeUpdate();
        }
    }

    @Override
    public void delete(OvChipkaart ovChipkaart) throws SQLException {
        String sql = "delete from ov_chipkaart where kaart_nummer = ?";

        try(PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1,  ovChipkaart.getKaartNummer());

            statement.executeUpdate();
        }
    }

    @Override
    public OvChipkaart findById(int id) throws SQLException {
        String sql = "select kaart_nummer, geldig_tot, klasse, saldo, reiziger_id from ov_chipkaart where kaart_nummer = ?";

        try(PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, id);
            try(ResultSet result = statement.executeQuery()){
                if(result.next()){
                    OvChipkaart ovChipkaart = new OvChipkaart();
                    ovChipkaart.setKaartNummer(result.getInt("kaart_nummer"));
                    ovChipkaart.setGeldigTot(result.getDate("geldig_tot"));
                    ovChipkaart.setKlasse(BigInteger.valueOf(result.getInt("klasse")));
                    ovChipkaart.setSaldo(result.getBigDecimal("saldo"));

                    if (this.reizigerDao != null) {
                        Reiziger reiziger = this.reizigerDao.findById(result.getInt("reiziger_id"));
                        ovChipkaart.setReiziger(reiziger);
                    }

                    return ovChipkaart;
                }

                return null;
            }
        }
    }


    @Override
    public List<OvChipkaart> findByReiziger(Reiziger reiziger) throws SQLException {
        String sql = "select kaart_nummer, geldig_tot, klasse, saldo, reiziger_id from ov_chipkaart where reiziger_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, reiziger.getReizigerId());
            try (ResultSet result = statement.executeQuery()) {
                List<OvChipkaart> ovChipkaarten = new ArrayList<>();
                while(result.next()){
                    OvChipkaart ovChipkaart = new OvChipkaart();
                    ovChipkaart.setKaartNummer(result.getInt("kaart_nummer"));
                    ovChipkaart.setGeldigTot(result.getDate("geldig_tot"));
                    ovChipkaart.setKlasse(BigInteger.valueOf(result.getInt("klasse")));
                    ovChipkaart.setSaldo(result.getBigDecimal("saldo"));
                    if (this.reizigerDao != null) {
                        ovChipkaart.setReiziger(reiziger);
                    }

                    ovChipkaarten.add(ovChipkaart);
                }

                return ovChipkaarten;
            }
        }
    }

    @Override
    public List<OvChipkaart> findAll() throws SQLException {
        String sql = "select kaart_nummer, geldig_tot, klasse, saldo, reiziger_id from ov_chipkaart";
        try(PreparedStatement statement = connection.prepareStatement(sql)){
            try(ResultSet result = statement.executeQuery()){

                List<OvChipkaart> ovChipkaarten = new ArrayList<>();

                while(result.next()){
                    OvChipkaart ovChipkaart = new OvChipkaart();
                    ovChipkaart.setKaartNummer(result.getInt("kaart_nummer"));
                    ovChipkaart.setGeldigTot(result.getDate("geldig_tot"));
                    ovChipkaart.setKlasse(BigInteger.valueOf(result.getInt("klasse")));
                    ovChipkaart.setSaldo(result.getBigDecimal("saldo"));
                    if (this.reizigerDao != null) {

                        Reiziger reiziger = this.reizigerDao.findById(result.getInt("reiziger_id"));
                        ovChipkaart.setReiziger(reiziger);
                    }

                    ovChipkaarten.add(ovChipkaart);
                }

                return ovChipkaarten;
            }
        }
    }

}
