// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public final class DfFigurineReturn {
    private static final Map<ft, Integer> returns = new WeakHashMap<ft, Integer>();

    static boolean fromVehicleManager(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        return sFGUID != null && (sFGUID.equalsWithoutNodeID(sFGUID2) || sFGUID.equalsWithoutNodeID(sFGUID3));
    }

    public static void classify(ceu ceu2, itz itz2) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) {
            return;
        }
        if (!DfFigurineReturn.fromVehicleManager(ceu2.cC(), bvd.cWy, bvd.cWt) || itz2.ctM == null || itz2.ctM.length != 1) {
            return;
        }
        ft ft2 = itz2.ctM[0];
        if (ft2 != null && ft2.ResourceType > 0 && ft2.jW == 1) {
            returns.put(ft2, ft2.ResourceType);
        }
    }

    public static void afterCommit(hzx hzx2, itz itz2, SFGUID sFGUID, buk[] bukArray) {
        if (itz2 == null || itz2.ctM == null || itz2.ctM.length != 1) {
            return;
        }
        Integer n = returns.remove(itz2.ctM[0]);
        if (n == null || sFGUID == null || bukArray == null || bukArray.length != 1 || bukArray[0] == null) {
            return;
        }
        try {
            kgb kgb2;
            kof kof2 = hzx2.getMessageDelegator().br(sFGUID);
            if (!(kof2 instanceof jua)) {
                return;
            }
            jua jua2 = (jua)kof2;
            SFGUID sFGUID2 = bukArray[0].getGUID();
            if (sFGUID2 == null) {
                return;
            }
            buk buk2 = jua2.e(sFGUID2);
            if (buk2 == null || buk2.br() != n.intValue() || buk2.eo() != 1 || buk2.Xa()) {
                return;
            }
            SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.valueOf("LAYER_FIGURINE");
            if (buk2.zr() != sFPaperdollConstants$LayerTypes || jua2.c(sFPaperdollConstants$LayerTypes) != null || jua2.ccX() == null || !jua2.ccX().ix(sFGUID2)) {
                return;
            }
            gan gan2 = (gan)jua2.bUF().get((Object)sFPaperdollConstants$LayerTypes);
            kgb kgb3 = kgb2 = gan2 == null ? null : gan2.uZ(0);
            if (kgb2 == null || kgb2.kqF != null) {
                return;
            }
            if (jua2.a(buk2, 0, true, false)) {
                HostBridge.hostLog("Figurine return: equipped " + sFGUID2 + " in its empty slot");
            }
        }
        catch (RuntimeException runtimeException) {
            HostBridge.hostLog("Figurine return: kept original inventory result: " + runtimeException);
        }
    }

    private DfFigurineReturn() {
    }
}

