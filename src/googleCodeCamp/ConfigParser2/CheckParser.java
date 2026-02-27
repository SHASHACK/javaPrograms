package googleCodeCamp.ConfigParser2;

import java.util.List;

public class CheckParser {
    public static void main(String[] args) {
        List<String> tokens = List.of(
                "{", "Input", ":", "{", "Type", ":", "file", "Filename", ":", "in.txt", "}",
                "Mode", ":", "strict",
                "Output", ":", "{", "Type", ":", "service", "server", ":", "{", "HostName", ":", "myserver.com", "}", "}",
                "}"
        );

        StringTokenizer tokenStream = new ListTokens(tokens); // have the stream of token iterator

        ConfigurationsParser configureTokens = new ConfigurationsParser(tokenStream);
        ObjectValue config = configureTokens.parse();
        System.out.println(config);
    }
}
