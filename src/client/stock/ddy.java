// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class ddy {
    public final int uaj;
    public final float uak;
    public final int ual;
    public final int uam;

    public ddy(int n, float f, int n2, int n3) {
        this.uaj = n;
        this.uak = f;
        this.ual = n2;
        this.uam = n3;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.uaj);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFHostileLiquidInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' DamageMagnitude=");
        stringBuilder.append(this.uak);
        stringBuilder.append(" EffectType='");
        stringBuilder.append(SFGamelogicInfo.sbv().dww(this.ual));
        stringBuilder.append("' SpecialEffectType='");
        stringBuilder.append(SFSpecialEffectConstants.cch(this.uam));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

