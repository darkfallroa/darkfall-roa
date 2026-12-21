// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;
import spenefett.util.SFGUID;

public class eyi
extends eyg {
    public SFCityBuildingOperationType aglf;

    eyi() {
        super(22028);
    }

    public static eyi aaa(ndj ndj2, SFGUID sFGUID, SFCityBuildingOperationType sFCityBuildingOperationType) {
        eyi eyi2 = (eyi)ndj2.atl(22028);
        eyi2.bfa(sFGUID);
        eyi2.aglf = sFCityBuildingOperationType;
        return eyi2;
    }
}

