package HomeTasks.Strategy;

public abstract class PhoneCameraApp {
    void takePhoto(){
        System.out.println("Taking a Photo");
    }

    abstract void editPhoto();

    void savePhoto(){
        System.out.println("Saving a Photo");
    }

    void sharePhoto(ShareViaContext shareViaContext){shareViaContext.shareToRequired();}
}
