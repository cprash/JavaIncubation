package Practice.DbConnectionFactoryPattern;

public class OracleConnection implements Connection{
    @Override
    public void doSomeOps() {
        System.out.println("Do some Operation on Oracle Connection...");
    }
}
