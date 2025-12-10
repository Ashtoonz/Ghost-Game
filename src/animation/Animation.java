package animation;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Animation {
    public String name;
    public boolean loop;
    public int fps;

    public BufferedImage[] frames;

    public Animation(String animPath, boolean loop, int fps, String name) {
        this.loop = loop;
        this.fps = fps;
        this.name = name;

        try {
            InputStream isM = getClass().getClassLoader().getResourceAsStream(animPath);
            BufferedReader brM = new BufferedReader(new InputStreamReader(isM));
            InputStream is = getClass().getClassLoader().getResourceAsStream(animPath);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            int maxFrames = 0;

            String line;
            line = brM.readLine();
            while(line != null) {
                maxFrames ++;
                line = brM.readLine();
            }

            frames = new BufferedImage[maxFrames];

            for (int i = 0; i < frames.length; i++) {
                line = br.readLine();
                frames[i] = ImageIO.read(getClass().getClassLoader().getResourceAsStream(line));
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
