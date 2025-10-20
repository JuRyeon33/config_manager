public class Application {
    private String appName;

    public Application(String appName) {
        this.appName = appName;
    }

    public void start() {
        System.out.println(appName + " 시작");

        ConfigManager config = ConfigManager.getInstance();

        System.out.println("초기 설정 확인: ");
        config.printSettings();

        connectToDatabase();
    }

    private void connectToDatabase() {
        ConfigManager config = ConfigManager.getInstance();

        System.out.println("데이터베이스 연결 중...");
        System.out.println("URL: " + config.getDatabaseUrl());
        System.out.println("최대 연결 수: " + config.getMaxConnections());
        System.out.println("데이터베이스 연결 완료");
    }

    public void updateSettings() {
        System.out.println(appName + "에서 설정 변경");

        ConfigManager config = ConfigManager.getInstance();
        config.setDebugMode(true);
        config.setMaxConnections(20);

        System.out.println("변경된 설정:");
        config.printSettings();
    }
}
