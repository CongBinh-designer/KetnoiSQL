package data;

import util.DBConnection;
import util.SQLUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDAO {

    public String executeSql(String sqlStatement) throws SQLException {
        String sqlResult = "";
        sqlStatement = sqlStatement.trim();

        try (Connection connection = DBConnection.getConnection();
             Statement statement = connection.createStatement()) {

            if (sqlStatement.length() >= 6) {
                String sqlType = sqlStatement.substring(0, 6);
                if (sqlType.equalsIgnoreCase("select")) {
                    try (ResultSet resultSet = statement.executeQuery(sqlStatement)) {
                        sqlResult = SQLUtil.getHtmlTable(resultSet);
                    }
                } else {
                    int i = statement.executeUpdate(sqlStatement);
                    if (i == 0) {
                        sqlResult = "<p>The statement executed successfully.</p>";
                    } else {
                        sqlResult = "<p>The statement executed successfully.<br>"
                                + i + " row(s) affected.</p>";
                    }
                }
            }
        }
        return sqlResult;
    }
}