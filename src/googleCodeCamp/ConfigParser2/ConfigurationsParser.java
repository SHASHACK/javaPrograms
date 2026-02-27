package googleCodeCamp.ConfigParser2;

import java.util.LinkedHashMap;

abstract class Configurations {

}

class PrimitiveValue extends Configurations {
    final String token;

    PrimitiveValue(String token) {
        this.token = token;
    }
    public String toString() {
        return token;
    }
}

class ObjectValue extends Configurations {
    LinkedHashMap<String , Configurations> hm = new LinkedHashMap<>();

    public String toString() {
       return hm.toString();
    }
}

public class ConfigurationsParser {

    private final StringTokenizer tokenStream;
    private String currToken;

    ConfigurationsParser(StringTokenizer tokenizer) {
        this.tokenStream = tokenizer;
        getToken();
    }

    private void getToken() {
        currToken = tokenStream.hasNext()? tokenStream.nextToken() : null;
    }

    private void validate(String token) {
        if(token.equals(currToken)) {
            getToken();
        } else {
            throw new RuntimeException("Expected token not found");
        }
    }

    public ObjectValue parse(){
        return parseObject();
    }

    private ObjectValue parseObject() {

        validate("{");
        ObjectValue objectValue = new ObjectValue();
        while(!("}").equals(currToken)) {
            String key = parseKey();
            validate (":");
            Configurations value = parseValue();
            objectValue.hm.put(key,value);
        }
        validate("}");
        return objectValue;
    }

    public String parseKey() {
        String key = currToken;
        getToken();
        return key;
    }

    public Configurations parseValue(){
        if(("{").equals(currToken)) {
            return parseObject();
        } else {
            String value = currToken;
            getToken();
            return new PrimitiveValue(value);
        }

    }


}
