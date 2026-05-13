package HomeTasks.Strategy;

public class TestStrategyPatternCameraApp {
    public static void main(String[] args) {
        PhoneCameraApp basicCameraApp = new BasicCameraApp();
        basicCameraApp.takePhoto();
        basicCameraApp.editPhoto();
        basicCameraApp.savePhoto();
        ShareViaContext shareViaContext=new ShareViaContext();
        shareViaContext.setShareVia(new ShareViaEmail());
        basicCameraApp.sharePhoto(shareViaContext);
        shareViaContext.setShareVia(new ShareViaText());
        basicCameraApp.sharePhoto(shareViaContext);
        shareViaContext.setShareVia(new ShareViaSocial());
        basicCameraApp.sharePhoto(shareViaContext);

        System.out.println("");

        PhoneCameraApp cameraAppPlus = new CameraPlusApp();
        cameraAppPlus.takePhoto();
        cameraAppPlus.editPhoto();
        cameraAppPlus.savePhoto();
        ShareViaContext shareViaContext1=new ShareViaContext();
        shareViaContext1.setShareVia(new ShareViaEmail());
        cameraAppPlus.sharePhoto(shareViaContext1);
        shareViaContext1.setShareVia(new ShareViaText());
        cameraAppPlus.sharePhoto(shareViaContext1);
        shareViaContext1.setShareVia(new ShareViaSocial());
        cameraAppPlus.sharePhoto(shareViaContext1);
    }
}
