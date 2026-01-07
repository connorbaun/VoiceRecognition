import org.vosk.Model;
import org.vosk.Recognizer;

import javax.sound.sampled.*;

public class VoskMicDemo {
    public static void main(String[] args) throws Exception {
        Model model = new Model("C:\\Users\\cbaun\\Downloads\\vosk-model-small-en-us-0.15");
        Recognizer recognizer = new Recognizer(model, 16000);

        AudioFormat format = new AudioFormat(16000.0f, 16, 1, true, false);
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        TargetDataLine microphone = (TargetDataLine) AudioSystem.getLine(info);
        microphone.open(format);
        microphone.start();

        System.out.println("🎤 Speak now... (Ctrl+C to stop)");

        byte[] buffer = new byte[4096];

        while (true) {
            int bytesRead = microphone.read(buffer, 0, buffer.length);
            if (recognizer.acceptWaveForm(buffer, bytesRead)) {
                System.out.println("Result: " + recognizer.getResult());
            } else {
                System.out.println("Partial: " + recognizer.getPartialResult());
            }
        }
    }
}
