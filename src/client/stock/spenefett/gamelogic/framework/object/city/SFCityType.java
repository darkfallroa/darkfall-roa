// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public final class SFCityType
extends Enum {
    public static final /* enum */ SFCityType Unknown = new SFCityType("Unknown", 0, true, false, -1);
    public static final /* enum */ SFCityType City = new SFCityType("City", 1, true, false, -1);
    public static final /* enum */ SFCityType Hamlet = new SFCityType("Hamlet", 2, true, false, -1);
    public static final /* enum */ SFCityType ClanCity = new SFCityType("ClanCity", 3, false, false, SFResourceConstants.uoj);
    public static final /* enum */ SFCityType ClanHamlet = new SFCityType("ClanHamlet", 4, false, false, SFResourceConstants.uok);
    public static final /* enum */ SFCityType FactionCity = new SFCityType("FactionCity", 5, false, true, SFResourceConstants.uom);
    public static final /* enum */ SFCityType FactionHamlet = new SFCityType("FactionHamlet", 6, false, true, SFResourceConstants.uon);
    private final boolean laa;
    private final boolean lab;
    private final int lac;
    public static SFCityType[] Values;
    private static final /* synthetic */ SFCityType[] lad;

    public static SFCityType[] values() {
        return (SFCityType[])lad.clone();
    }

    public static SFCityType valueOf(String string) {
        return Enum.valueOf(SFCityType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityType(int n) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.laa = n;
        this.lab = var4_2;
        this.lac = var5_3;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFCityType.getValueCount();
    }

    public static final SFCityType getValueByOrdinal(int n) {
        return Values[n];
    }

    public static SFCityType fromBindStoneResourceTypeAndPosition(int n, SFVector3 sFVector3) {
        if (n == SFResourceConstants.usb) {
            return SFCityType.acn(sFVector3);
        }
        if (n == SFResourceConstants.usc) {
            return SFCityType.aco(sFVector3);
        }
        nhv.acz("SFCityType", "fromBindStoneResourceTypeAndPosition: Could not determine type. RT: " + n + "; Pos: " + String.valueOf(sFVector3));
        assert (false);
        return Unknown;
    }

    public static SFCityType fromBindStoneResourceNameAndPosition(String string, SFVector3 sFVector3) {
        if (string.equalsIgnoreCase("r_Clanstone City")) {
            return SFCityType.acn(sFVector3);
        }
        if (string.equalsIgnoreCase("r_clanstone hamlet")) {
            return SFCityType.aco(sFVector3);
        }
        nhv.acz("SFCityType", "fromBindStoneResourceTypeAndPosition: Could not determine type. RT: " + string + "; Pos: " + String.valueOf(sFVector3));
        assert (false);
        return Unknown;
    }

    private static SFCityType acn(SFVector3 sFVector3) {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        return sFGamelogicInfo$TileRating.isLawful() ? FactionCity : ClanCity;
    }

    private static SFCityType aco(SFVector3 sFVector3) {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        return sFGamelogicInfo$TileRating.isLawful() ? FactionHamlet : ClanHamlet;
    }

    public boolean isGenericType() {
        return this.laa;
    }

    public boolean isFaction() {
        return !this.laa && this.lab;
    }

    public boolean isClan() {
        return !this.laa && !this.lab;
    }

    public int getMapMarkerResourceType() {
        return this.lac;
    }

    private static /* synthetic */ SFCityType[] ecj() {
        return new SFCityType[]{Unknown, City, Hamlet, ClanCity, ClanHamlet, FactionCity, FactionHamlet};
    }

    static {
        lad = SFCityType.ecj();
        Values = (SFCityType[])SFCityType.class.getEnumConstants();
    }
}

