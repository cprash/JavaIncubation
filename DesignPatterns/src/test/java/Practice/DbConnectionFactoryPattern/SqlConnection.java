package Practice.DbConnectionFactoryPattern;

public class SqlConnection implements Connection{

    @Override
    public void doSomeOps() {
        System.out.println("Do some Operation on Sql Connection...");
    }
}
