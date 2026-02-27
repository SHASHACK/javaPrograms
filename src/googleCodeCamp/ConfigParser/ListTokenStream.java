package googleCodeCamp.ConfigParser;

import java.util.Iterator;
import java.util.List;

public class ListTokenStream implements TokenizingStream {
    private final Iterator<String> it;

    ListTokenStream(List<String> tokens) {
        this.it = tokens.iterator();
    }

    public boolean hasNext() {
        return it.hasNext();
    }

    public String nextToken() {
        return it.next();
    }
}