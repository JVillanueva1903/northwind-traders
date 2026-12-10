package Models;

public class Supplier
{
    private int supplierId;
    private String companyName;
    private String contactName;
    private String country;

    // Default Constructor
    public Supplier()
    {
    }

    // Full Constructor
    public Supplier(int supplierId, String companyName,
                    String contactName, String country)
    {
        this.supplierId = supplierId;
        this.companyName = companyName;
        this.contactName = contactName;
        this.country = country;
    }

    // Getters
    public int getSupplierId()
    {
        return supplierId;
    }

    public String getCompanyName()
    {
        return companyName;
    }

    public String getContactName()
    {
        return contactName;
    }

    public String getCountry()
    {
        return country;
    }

    // Setters
    public void setSupplierId(int supplierId)
    {
        this.supplierId = supplierId;
    }

    public void setCompanyName(String companyName)
    {
        this.companyName = companyName;
    }

    public void setContactName(String contactName)
    {
        this.contactName = contactName;
    }

    public void setCountry(String country)
    {
        this.country = country;
    }

    // Display Supplier Information
    @Override
    public String toString()
    {
        return "Supplier ID: " + supplierId +
                "\nCompany Name: " + companyName +
                "\nContact Name: " + contactName +
                "\nCountry: " + country;
    }
}