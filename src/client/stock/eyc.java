// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.util.SFGUID;

public class eyc
extends eyg {
    public int agle = -1;
    public int agld = -1;
    public SFCityBuildingOperationType aglf;

    eyc() {
        super(22022);
    }

    public static eyc aaa(ndj ndj2, SFGUID sFGUID, int n, int n2, SFCityBuildingOperationType sFCityBuildingOperationType) {
        eyc eyc2 = (eyc)ndj2.atl(22022);
        eyc2.bfa(sFGUID);
        eyc2.agle = n;
        eyc2.agld = n2;
        eyc2.aglf = sFCityBuildingOperationType;
        return eyc2;
    }
}

