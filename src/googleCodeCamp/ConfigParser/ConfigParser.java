package googleCodeCamp.ConfigParser;

import java.util.LinkedHashMap;
import java.util.Map;

interface ConfigValue {}

class PrimitiveValue implements ConfigValue {
    final String value;

    PrimitiveValue(String value) {
        this.value = value;
    }

    public String toString() {
        return value;
    }
}

class ObjectValue implements ConfigValue {
    final Map<String, ConfigValue> entries = new LinkedHashMap<>();

    public String toString() {
        return entries.toString();
    }
}

public class ConfigParser {
    private final TokenizingStream tokens;
    private String lookahead;

    public ConfigParser(TokenizingStream tokens) {
        this.tokens = tokens;
        advance();
    }

    private void advance() {
        lookahead = tokens.hasNext() ? tokens.nextToken() : null;
    }

    private void expect(String token) {
        if (!token.equals(lookahead)) {
            throw new RuntimeException("Expected '" + token + "' but found '" + lookahead + "'");
        }
        advance();
    }

    public ObjectValue parse() {
        return parseObject();
    }

    private ObjectValue parseObject() {
        expect("{");
        ObjectValue obj = new ObjectValue();

        while (!"}".equals(lookahead)) {
            String key = parseKey();
            expect(":");
            ConfigValue value = parseValue();
            obj.entries.put(key, value);
        }

        expect("}");
        return obj;
    }

    private String parseKey() {
        String key = lookahead;
        advance();
        return key;
    }

    private ConfigValue parseValue() {
        if ("{".equals(lookahead)) {
            return parseObject();
        } else {
            String val = lookahead;
            advance();
            return new PrimitiveValue(val);
        }
    }
}