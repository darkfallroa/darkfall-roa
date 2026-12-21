package dfhost.quests;





















public final class QuestMain {
    private QuestMain() {
    }

    public static void main(String[] args) throws Exception {
        if (!"false".equalsIgnoreCase(System.getProperty("dfhost.xstreamVendorFix", "true"))) {
            String vendor = System.getProperty("java.vm.vendor", "");
            if (vendor.indexOf("Sun") < 0 && vendor.indexOf("IBM") < 0 && vendor.indexOf("Apple") < 0) {
                System.setProperty("java.vm.vendor", "Sun Microsystems Inc. (" + vendor + ")");
                System.out.println("dfhost.quests.QuestMain: java.vm.vendor set to '" + System.getProperty("java.vm.vendor")
                        + "' so XStream 1.2.2 uses Sun14ReflectionProvider (quest files need it)");
            }
        }
        dfhost.Main.main(args);
    }
}
