package util;

import java.io.File;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;
import javax.imageio.ImageIO;

public class ResimUtil {

    // Proje klasöründen /kitapresimleri dizinine kaydet
    private static final String KITAP_RESIM_KLASORU = System.getProperty("user.dir") + File.separator + "src" + File.separator + "kitapresimleri" + File.separator;

    public static String kaydet(Image image, String dosyaAdi) {
        try {
            File dir = new File(KITAP_RESIM_KLASORU);
            if (!dir.exists()) {
                dir.mkdirs(); // klasör yoksa oluştur
            }

            File destinationFile = new File(dir, dosyaAdi);
            ImageIO.write(SwingFXUtils.fromFXImage(image, null), "png", destinationFile);
            return destinationFile.getName();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
