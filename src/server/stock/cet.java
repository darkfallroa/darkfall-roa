// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.util.SFGUID;

public class cet
extends gjq {
    public int dBx = -1;
    public int dBy = -1;
    public SFCityBuildingOperationType dBz;

    cet() {
        super(22022);
    }

    public static cet a(sf sf2, SFGUID sFGUID, int n2, int n3, SFCityBuildingOperationType sFCityBuildingOperationType) {
        cet cet2 = (cet)sf2.bR(22022);
        cet2.hD(sFGUID);
        cet2.dBx = n2;
        cet2.dBy = n3;
        cet2.dBz = sFCityBuildingOperationType;
        return cet2;
    }
}

