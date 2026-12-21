














public final class DfInventoryRules {
    private static final boolean CLEAR_DEV_ITEMS = !"false".equalsIgnoreCase(System.getProperty("dfhost.gmClearDevItems", "true"));

    private DfInventoryRules() {
    }


    public static boolean keep(int resourceType, boolean gmClear) {
        if (!lft.Km(resourceType)) {
            return false;
        }
        if (!gmClear || !CLEAR_DEV_ITEMS) {
            return true;
        }
        return !isDevItem(resourceType);
    }


    public static boolean isDevItem(int resourceType) {
        int antiTank = lft.kZY;
        if (antiTank <= 0 || resourceType <= 0) {
            return false;
        }
        return resourceType == antiTank || hsj.bvJ().isDescendant(resourceType, antiTank);
    }
}
