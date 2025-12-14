package main;

import java.io.InputStream;

import javafx.scene.text.Font;

public class FontLoader {
	public static Font loadPixelFont(double size) {
        try {
            InputStream fontStream = FontLoader.class.getResourceAsStream("/Fonts/PressStart2P-Regular.ttf");
            return Font.loadFont(fontStream, size);
        } catch (Exception e) {
            e.printStackTrace();
            return Font.font("Arial", size); // ใช้ Arial แทนถ้าโหลดฟอนต์ไม่สำเร็จ
        }
    }
}
