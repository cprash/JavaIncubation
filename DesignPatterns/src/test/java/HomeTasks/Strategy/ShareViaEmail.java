package HomeTasks.Strategy;

public class ShareViaEmail implements ShareVia{
    @Override
    public void shareTo() {
        System.out.println("Sharing Photos Via Email");
    }
}
