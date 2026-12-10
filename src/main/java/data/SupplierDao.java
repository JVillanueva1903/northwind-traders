package data;

import Models.Supplier;

import java.sql.*;

public class SupplierDao {
}
public Supplier getById(int supplierId)
{
    String sql = """
            SELECT SupplierID, CompanyName, ContactName, Country
            FROM Suppliers
            WHERE SupplierID = ?
            """;

    try
    {
        DatabaseMetaData dataSource;
        Connection connection = dataSource.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, supplierId);

        ResultSet row = statement.executeQuery();

        if (row.next())
        {
            int id = row.getInt("SupplierID");
            String companyName = row.getString("CompanyName");
            String contactName = row.getString("ContactName");
            String country = row.getString("Country");

            return new Supplier(id, companyName, contactName, country);
        }

        connection.close();
    }
    catch (SQLException e)
    {
        e.printStackTrace();
    }

    return null;
}