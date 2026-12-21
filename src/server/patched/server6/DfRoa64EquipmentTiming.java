import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;


public final class DfRoa64EquipmentTiming {
    private DfRoa64EquipmentTiming() { }
    public static double scale(double seconds) {
        return unlocked()?0.0:seconds;
    }
    public static boolean unlocked(){return "roa64".equals(System.getProperty("dfhost.clientProfile"));}
    static boolean handLayer(SFPaperdollConstants$LayerTypes layer) {
        return layer==SFPaperdollConstants$LayerTypes.LAYER_WEAPON || layer==SFPaperdollConstants$LayerTypes.LAYER_SHIELD;
    }
    public static boolean instantHands(buk item) {
        return "roa64".equals(System.getProperty("dfhost.clientProfile")) && item!=null && handLayer(item.zr());
    }

    public static boolean fastAttach(cyg manager, buk item) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || item == null || manager == null
                || manager.egI == null || !manager.egI.isServerObject()) return false;
        SFPaperdollConstants$LayerTypes layer = item.zr();
        if (layer == null || !(manager.egI.rK() instanceof jua)) return false;
        boolean armor = hsj.bvJ().isDescendant(item.br(), lft.kZU);
        boolean clothing = !hsj.bvJ().isDescendant(item.br(), lft.kZV)
                && hsj.bvJ().isDescendant(item.br(), lft.lah);
        return (armor || clothing) && ((jua) manager.egI.rK()).c(layer) == null;
    }
}
