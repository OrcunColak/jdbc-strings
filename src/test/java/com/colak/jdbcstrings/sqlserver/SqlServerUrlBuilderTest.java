package com.colak.jdbcstrings.sqlserver;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SqlServerUrlBuilderTest {

    @Test
    void build() {
        String jdbcUrl = new SqlServerUrlBuilder("localhost", "testdb").buildUrl();
        String expected = "jdbc:sqlserver://localhost;databaseName=testdb;encrypt=false;trustServerCertificate=true;";
        assertEquals(expected, jdbcUrl);
    }

    @Test
    void buildWithPort() {
        String jdbcUrl = new SqlServerUrlBuilder("localhost", "testdb")
                .setPort(1433)
                .buildUrl();

        String expected = "jdbc:sqlserver://localhost:1433;databaseName=testdb;encrypt=false;trustServerCertificate=true;";
        assertEquals(expected, jdbcUrl);
    }

    @Test
    void buildWithAdditionalParams() {
        String jdbcUrl = new SqlServerUrlBuilder("localhost", "testdb")
                .setEncrypt(true)
                .setTrustServerCertificate(false)
                .addParam("applicationName", "MyApp")
                .addParam("loginTimeout", 10)
                .buildUrl();
        String expected
                = "jdbc:sqlserver://localhost;databaseName=testdb;encrypt=true;trustServerCertificate=false;applicationName=MyApp;loginTimeout=10;";
        assertEquals(expected, jdbcUrl);
    }
}