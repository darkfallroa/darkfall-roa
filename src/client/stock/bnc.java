// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityType;

public class bnc {
    public static SFCityServer abo(List list) {
        bmk bmk2 = bnc.abp(list);
        SFCityType sFCityType = SFCityType.fromBindStoneResourceTypeAndPosition(bmk2.dyx(), bmk2.getPosition());
        if (sFCityType.isFaction()) {
            return new bnh(sFCityType);
        }
        return new bna(sFCityType);
    }

    private static bmk abp(List list) {
        for (bmk bmk2 : list) {
            if (!bmk2.dyv()) continue;
            return bmk2;
        }
        return null;
    }
}

