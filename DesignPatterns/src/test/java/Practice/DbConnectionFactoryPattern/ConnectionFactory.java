package Practice.DbConnectionFactoryPattern;

public class ConnectionFactory {

    String conType=null;

    public ConnectionFactory(String type) {
        this.conType=type;
    }

    public Connection createConnection(){
        Connection con=null;
        if(conType.equalsIgnoreCase("sql"))
            con=new SqlConnection();
        else if (conType.equalsIgnoreCase("oracle"))
            con=new OracleConnection();
        else throw  new RuntimeException("Wrong Input : "+conType);

        return con;
    }

}
