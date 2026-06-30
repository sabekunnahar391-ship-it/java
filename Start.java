import java.lang.*;
import javax.swing.*;
import Entities.*;
import Frames.*;
public class Start {
    public static void main(String[] args) {
       
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            FrameIntro frame = new FrameIntro();
            frame.setVisible(true);
        });
    }
}