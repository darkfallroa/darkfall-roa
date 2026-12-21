// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bnj {
    public final SFVector3 lcw;
    public final String lcx;
    public final SFGUID lcy;
    public final SFCityType lcz;
    public final int afsf;

    public bnj(SFVector3 sFVector3, String string, SFGUID sFGUID, SFCityType sFCityType, int n) {
        this.lcw = new SFVector3(sFVector3.x, 0.0f, sFVector3.z);
        this.lcx = string;
        this.lcy = sFGUID;
        this.lcz = sFCityType;
        this.afsf = n;
    }

    public static bnj aaa(List list, SFVector3 sFVector3, float f, float f2) {
        SFVector3 sFVector32 = new SFVector3(sFVector3.x, 0.0f, sFVector3.z);
        float f3 = Float.MAX_VALUE;
        bnj bnj2 = null;
        for (bnj bnj3 : list) {
            float f4;
            float f5 = bnj3.lcz.isFaction() ? f2 : f;
            if (f5 <= 0.0f || bnj3.afsf == SFRaceAlliance.UNKNOWN.ordinal() || !((f4 = bnj3.lcw.distanceLength(sFVector32)) <= f5) || !(f4 < f3)) continue;
            bnj2 = bnj3;
            f3 = f4;
        }
        nhv.acv("SFCityInfo", "findNearest: Result is " + (bnj2 == null ? null : bnj2.lcx));
        return bnj2;
    }
}

