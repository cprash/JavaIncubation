package HomeTasks.Strategy;

public class ShareViaContext {
    ShareVia shareVia;

    public void setShareVia(ShareVia sharevia){
        this.shareVia=sharevia;
    }

    public void shareToRequired(){
        shareVia.shareTo();
    }
}
