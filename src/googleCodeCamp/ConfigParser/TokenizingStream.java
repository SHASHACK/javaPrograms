package googleCodeCamp.ConfigParser;

public interface TokenizingStream {
    boolean hasNext();
    String nextToken();
}