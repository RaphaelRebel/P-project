package org.example;

import domain.Reiziger;
import infra.dao.ReizigerDaoPsql;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {

    ReizigerDaoPsql reizigerDao;

     static void main(String[] args) throws SQLException {

        // Eerst een connectie opzetten
        Connection connection = DriverManager.getConnection(
                "jdbc:postgresql://localhost/ovchip",  // jouw db naam
                "raphaelrebel",                             // gebruikersnaam
                "root"                              // wachtwoord
        );

        ReizigerDaoPsql reizigerDao = new ReizigerDaoPsql(connection);

        Reiziger r1 = reizigerDao.findById(5);

        if (r1 != null) {
            System.out.println(r1.toString());
        } else {
            System.out.println("Geen reiziger gevonden met id 5");
        }

        connection.close();
    }
}
