package googleCodeCamp.ConfigParser2;

import java.util.Iterator;
import java.util.List;

public class ListTokens implements StringTokenizer{
    private final Iterator<String> tokenIterator;

    ListTokens(List<String> tokens) {
        this.tokenIterator = tokens.iterator();
    }

    public Boolean hasNext() {
        return tokenIterator.hasNext();
    }

    public String nextToken() {
        return tokenIterator.next();
    }
}
