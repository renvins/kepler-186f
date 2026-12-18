package kepler186f.view;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;

// Carica le immagini che stanno nella cartella images, anche dentro il jar
public class Images {

    public static BufferedImage load(String name) {
        try {
            return ImageIO.read(Images.class.getResource("images/" + name + ".png"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
