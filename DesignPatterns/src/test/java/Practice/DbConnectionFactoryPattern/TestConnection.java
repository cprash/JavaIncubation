package Practice.DbConnectionFactoryPattern;

public class TestConnection {
    public static void main(String[] args) {
        ConnectionFactory conFac = new ConnectionFactory("oracle");
        Connection connection = conFac.createConnection();
        connection.doSomeOps();


        BaseConnectionFactory baseConnectionFactory1 = new NormalConnectionFactory("oracle");
        Connection connection1 = baseConnectionFactory1.createConnection();
        connection1.doSomeOps();

        BaseConnectionFactory baseConnectionFactory2 = new SecuredConnectionFactory("oracle");
        Connection connection2 = baseConnectionFactory2.createConnection();
        connection2.doSomeOps();

        BaseConnectionFactory baseConnectionFactory3 = new NormalConnectionFactory("sql");
        Connection connection3 = baseConnectionFactory3.createConnection();
        connection3.doSomeOps();

        BaseConnectionFactory baseConnectionFactory4 = new SecuredConnectionFactory("sql");
        Connection connection4 = baseConnectionFactory4.createConnection();
        connection4.doSomeOps();
    }
}
