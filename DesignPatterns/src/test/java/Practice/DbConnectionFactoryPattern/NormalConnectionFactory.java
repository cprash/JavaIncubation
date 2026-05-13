package Practice.DbConnectionFactoryPattern;

public class NormalConnectionFactory implements BaseConnectionFactory{
    String conType=null;

    public NormalConnectionFactory(String type) {
        this.conType=type;
    }
    @Override
    public Connection createConnection() {
        Connection con=null;
        if(conType.equalsIgnoreCase("sql"))
            con=new SqlConnection();
        else if (conType.equalsIgnoreCase("oracle"))
            con=new OracleConnection();
        else throw  new RuntimeException("Wrong Input : "+conType);

        return con;
    }
}
