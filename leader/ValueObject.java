package leader;

public class ValueObject {
    public String value;
    public long version;
    public long lastUpdated;

    public ValueObject(String value) {
        this.value = value;
        this.version = System.nanoTime();
        this.lastUpdated = System.currentTimeMillis();
    }
}
