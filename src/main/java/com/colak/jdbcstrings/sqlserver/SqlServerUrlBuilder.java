package com.colak.jdbcstrings.sqlserver;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

@Setter
@Accessors(chain = true)
@RequiredArgsConstructor
public class SqlServerUrlBuilder {
    // Required
    private final String server;
    private final String database;

    // Optional
    Integer port;

    // Defaults
    private boolean encrypt = false;
    private boolean trustServerCertificate = true;

    // Additional parameters (order preserved)
    private final Map<String, Object> additionalParams = new LinkedHashMap<>();

    public SqlServerUrlBuilder addParam(String key, Object value) {
        this.additionalParams.put(key, value);
        return this;
    }

    public String buildUrl() {
        StringBuilder url = new StringBuilder("jdbc:sqlserver://")
                .append(server)
                .append(formatPort())
                .append(";")
                .append("databaseName=").append(database).append(";")
                .append("encrypt=").append(encrypt).append(";")
                .append("trustServerCertificate=").append(trustServerCertificate).append(";");

        appendAdditionalParams(url);

        return url.toString();
    }

    private String formatPort() {
        return port == null ? "" : ":" + port;
    }

    private void appendAdditionalParams(StringBuilder url) {
        if (additionalParams.isEmpty()) {
            return;
        }

        StringJoiner joiner = new StringJoiner(";");
        additionalParams.forEach((key, value) ->
                joiner.add(key + "=" + value)
        );

        url.append(joiner).append(";");
    }
}