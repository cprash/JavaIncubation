package Practice.DbConnectionFactoryPattern;

public class SecuredConnectionFactory implements BaseConnectionFactory{
    String conType=null;

    public SecuredConnectionFactory(String type) {
        this.conType=type;
    }

    @Override
    public Connection createConnection() {
        Connection con=null;
        if(conType.equalsIgnoreCase("sql"))
            con=new SecuredSqlConnection();
        else if (conType.equalsIgnoreCase("oracle"))
            con=new SecuredOracleConnection();
        else throw  new RuntimeException("Wrong Input : "+conType);

        return con;
    }
}
