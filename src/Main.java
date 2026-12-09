import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    private final List<Media> samling = new ArrayList<>();

    public void laggTill(Media media) {
        if (media != null) {
            samling.add(media);
        }
    }

    public List<Media> hamtaAlla() {
        return Collections.unmodifiableList(samling);
    }

    public void visaAlla() {
        for (Media media : samling) {
            System.out.println(media);
        }
    }

    public static void main(String[] args) {
        Main bibliotek = new Main();
        bibliotek.laggTill(new Tidning("Exempeltidningen", 1, "2026-12-09", "Exempelförlaget"));
        bibliotek.visaAlla();
    }
}
