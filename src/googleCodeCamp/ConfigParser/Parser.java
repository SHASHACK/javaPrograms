package googleCodeCamp.ConfigParser;

import java.util.List;

public class Parser {
    public static void main(String[] args) {
        List<String> tokens = List.of(
                "{", "Input", ":", "{", "Type", ":", "file", "Filename", ":", "in.txt", "}",
                "Mode", ":", "strict",
                "Output", ":", "{", "Type", ":", "service", "server", ":", "{", "HostName", ":", "myserver.com", "}", "}",
                "}"
        );

        TokenizingStream stream = new ListTokenStream(tokens);
        ConfigParser parser = new ConfigParser(stream);
        ObjectValue config = parser.parse();

        System.out.println(config);
    }
}
