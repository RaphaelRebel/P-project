package org.example;

import domain.Reiziger;
import domain.Adres;
import domain.OvChipkaart;
import infra.dao.ReizigerDaoPsql;
import infra.dao.AdresDaoPsql;
import infra.dao.OvChipkaartDaoPsql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {


     static void main(String[] args) throws SQLException {

        // Eerst een connectie opzetten
        Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost/ovchip",
                "raphaelrebel",
                "root"
        );

        ReizigerDaoPsql reizigerDao = new ReizigerDaoPsql(connection);
        AdresDaoPsql adresDao = new AdresDaoPsql(connection);
        OvChipkaartDaoPsql ovDao = new OvChipkaartDaoPsql(connection);
         ovDao.setReizigerDao(reizigerDao);
         reizigerDao.setOvChipkaartDao(ovDao);

        Reiziger r1 = reizigerDao.findById(5);
        Adres a1 = adresDao.findById(5);

        OvChipkaart ov1 = ovDao.findById(35283);
         System.out.println(ov1.getReiziger());

        r1.setAdres(a1);

//        if (r1 != null) {
//            System.out.println(r1.toString());
//        } else {
//            System.out.println("Geen reiziger gevonden met id 5");
//        }

        connection.close();
    }
}
