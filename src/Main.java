public class Main {
    public static void main(String[] args) {
        System.out.println("Singleton 패턴 실습 시작\n");

        demonstrateSingleInstance();

        useInApplication();

        verifySharedState();
    }

    private static void demonstrateSingleInstance() {
        System.out.println("=== 1. 인스턴스 유일성 확인 ===");

        ConfigManager config1 = ConfigManager.getInstance();
        ConfigManager config2 = ConfigManager.getInstance();
        ConfigManager config3 = ConfigManager.getInstance();

        System.out.println("config1 주소: " + config1.hashCode());
        System.out.println("config2 주소: " + config2.hashCode());
        System.out.println("config3 주소: " + config3.hashCode());
        System.out.println("모두 동일한 인스턴스: " + (config1 == config2 && config2 == config3));
        System.out.println();
    }

    private static void useInApplication() {
        System.out.println("=== 2. 애플리케이션에서 사용 ===");

        Application webApp = new Application("웹 애플리케이션");
        webApp.start();
        System.out.println();

        Application mobileApp = new Application("모바일 앱");
        mobileApp.start();
        System.out.println();
    }

    private static void verifySharedState() {
        System.out.println("=== 3. 설정 공유 확인 ===");

        Application adminApp = new Application("관리자 앱");
        adminApp.updateSettings();
        System.out.println();

        // 다른 애플리케이션에서도 변경된 설정이 적용되는지 확인
        Application userApp = new Application("사용자 앱");
        ConfigManager userConfig = ConfigManager.getInstance();
        System.out.println("사용자 앱에서 확인한 설정:");
        userConfig.printSettings();
    }
}