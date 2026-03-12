package org.example;

import domain.Reiziger;
import domain.Adres;
import infra.dao.ReizigerDaoPsql;
import infra.dao.AdresDaoPsql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    ReizigerDaoPsql reizigerDao;
    AdresDaoPsql adresDao;

     static void main(String[] args) throws SQLException {

        // Eerst een connectie opzetten
        Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost/ovchip",
                "raphaelrebel",
                "root"
        );

        ReizigerDaoPsql reizigerDao = new ReizigerDaoPsql(connection);
        AdresDaoPsql adresDao = new AdresDaoPsql(connection);

        Reiziger r1 = reizigerDao.findById(5);
        Adres a1 = adresDao.findById(5);

        r1.setAdres(a1);

        if (r1 != null) {
            System.out.println(r1.toString());
        } else {
            System.out.println("Geen reiziger gevonden met id 5");
        }

        connection.close();
    }
}
