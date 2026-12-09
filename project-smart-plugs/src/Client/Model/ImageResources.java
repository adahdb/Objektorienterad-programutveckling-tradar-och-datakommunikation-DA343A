package Client.Model;
import javax.swing.*;
import java.awt.*;

public final class ImageResources {

    public ImageIcon getLaptop() {
        String filePath = "resources/applianceImages/laptop.png";
        return scaleImage(filePath);
    }

    public ImageIcon getDesktop() {
        String filePath = "resources/applianceImages/desktop.png";
        return scaleImage(filePath);
    }

    public ImageIcon getLedLightBulb() {
        String filePath = "resources/applianceImages/ledlightbulb.png";
        return scaleImage(filePath);
    }

    public ImageIcon getTv() {
        String filePath = "resources/applianceImages/tv.png";
        return scaleImage(filePath);
    }
    public ImageIcon getMicrowave() {
        String filePath = "resources/applianceImages/microwave.png";
        return scaleImage(filePath);
    }

    public ImageIcon getRefrigerator() {
        String filePath = "resources/applianceImages/refrigerator.png";
        return scaleImage(filePath);
    }

    private ImageIcon scaleImage(String filePath) {
        ImageIcon imageIcon = new ImageIcon(filePath);
        Image scaledImage = imageIcon.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

}
