public class ConfigManager {
    private String databaseUrl;
    private int maxConnections;
    private boolean debugMode;

    private ConfigManager() {
        System.out.println("ConfigManager 인스턴스 생성됨");
        loadDefaultSettings();
    }

    private static class ConfigHolder {
        private static final ConfigManager INSTANCE = new ConfigManager();
    }

    public static ConfigManager getInstance() {
        return ConfigHolder.INSTANCE;
    }

    private void loadDefaultSettings() {
        this.databaseUrl = "jdbc://mysql://localhost:3306/myapp";
        this.maxConnections = 10;
        this.debugMode = false;
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public int getMaxConnections() {
        return maxConnections;
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    public void setDatabaseUrl(String databaseUrl) {
        this.databaseUrl = databaseUrl;
        System.out.println("데이터베이스 URL 변경: " + databaseUrl);
    }

    public void setMaxConnections(int maxConnections) {
        this.maxConnections = maxConnections;
        System.out.println("최대 연결 수 변경: " + maxConnections);
    }

    public void setDebugMode(boolean debugMode) {
        this.debugMode = debugMode;
        System.out.println("디버그 모드 " + (debugMode ? "활성화" : "비활성화"));
    }

    public void printSettings() {
        System.out.println("=== 애플리케이션 설정 ===");
        System.out.println("Database URL: " + databaseUrl);
        System.out.println("Max Connections " + maxConnections);
        System.out.println("Debug Mode: " + debugMode);
        System.out.println("========================");
    }
}
