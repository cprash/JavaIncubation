package Practice.DbConnectionFactoryPattern;

public class SecuredSqlConnection implements Connection{

    @Override
    public void doSomeOps() {
        System.out.println("Do some Operation on Secured Sql Connection...");
    }
}
