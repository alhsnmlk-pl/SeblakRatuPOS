package posseblakratu.config;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;

public class FontManager {

    private static final String[] FONT_FILES = {
        "PlusJakartaSans-Regular.ttf",
        "PlusJakartaSans-Medium.ttf",
        "PlusJakartaSans-SemiBold.ttf",
        "PlusJakartaSans-Bold.ttf",
        "PlusJakartaSans-ExtraBold.ttf",
        "PlusJakartaSans-Light.ttf",
        "PlusJakartaSans-ExtraLight.ttf",
        "PlusJakartaSans-Italic.ttf",
        "PlusJakartaSans-MediumItalic.ttf",
        "PlusJakartaSans-SemiBoldItalic.ttf",
        "PlusJakartaSans-BoldItalic.ttf",
        "PlusJakartaSans-ExtraBoldItalic.ttf",
        "PlusJakartaSans-LightItalic.ttf",
        "PlusJakartaSans-ExtraLightItalic.ttf"
    };

    public static void registerAll() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        for (String fileName : FONT_FILES) {
            try (InputStream is = FontManager.class.getResourceAsStream(
                    "/posseblakratu/asset/" + fileName)) {
                if (is == null) {
                    System.err.println("[Font] Tidak ditemukan: " + fileName);
                    continue;
                }
                Font font = Font.createFont(Font.TRUETYPE_FONT, is);
                ge.registerFont(font);
                System.out.println("[Font] Registered: " + font.getName());
            } catch (FontFormatException | IOException e) {
                System.err.println("[Font] Gagal load " + fileName + ": " + e.getMessage());
            }
        }
    }
}
