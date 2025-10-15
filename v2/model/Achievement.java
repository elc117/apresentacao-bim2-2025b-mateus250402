package model;

public class Achievement {
    private final String name;
    private final String title;
    private final String reason;
    private final String type;

    public Achievement(String name, String title, String reason, String type) {
        this.name = name;
        this.title = title;
        this.reason = reason;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public String getReason() {
        return reason;
    }

    public String getType() {
        return type;
    }
}
