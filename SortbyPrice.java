package techstore;
import java.util.Comparator;
public class SortbyPrice implements Comparator<element> {
    @Override
    public int compare(element a, element b) {
        return Double.compare(
            a.getPrixArticle(),
            b.getPrixArticle()
        );
    }
}

