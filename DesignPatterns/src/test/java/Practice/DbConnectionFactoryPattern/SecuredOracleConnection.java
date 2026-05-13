package Practice.DbConnectionFactoryPattern;

public class SecuredOracleConnection implements Connection{
    @Override
    public void doSomeOps() {
        System.out.println("Do some Operation on Secured Oracle Connection...");
    }
}
