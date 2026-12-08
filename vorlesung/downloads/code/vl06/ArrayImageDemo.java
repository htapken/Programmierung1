// Week 6: loops, arrays and images: a grey gradient and normalised audio samples.
// Run: java ArrayImageDemo.java   (Java 25, no further setup needed)

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import javax.imageio.ImageIO;

class ArrayImageDemo {
    void main() throws IOException {
        System.setProperty("java.awt.headless", "true");

        int[] seconds = {215, 372, 198, 241};
        Arrays.sort(seconds);
        for (int i = 0; i < seconds.length; i++) {
            System.out.println(i + ": " + seconds[i]);
        }

        double[] samples = {0.1, -0.4, 0.25, -0.2};
        double peak = 0;
        for (double s : samples) {
            peak = Math.max(peak, Math.abs(s));
        }
        for (int i = 0; i < samples.length; i++) {
            samples[i] = samples[i] / peak;             // loudest sample becomes +-1.0
        }
        System.out.println(Arrays.toString(samples));

        int width = 256, height = 64;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int grey = x;                           // 0..255 from left to right
                int rgb = (grey << 16) | (grey << 8) | grey;
                image.setRGB(x, y, rgb);
            }
        }

        Path target = Files.createTempFile("gradient", ".png");
        ImageIO.write(image, "png", target.toFile());
        System.out.println("Bild geschrieben: " + target);
    }
}
