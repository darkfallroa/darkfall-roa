// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.util.SFGUID;

public class efh {
    public SFGUID GUID = null;
    public int SpecialEffectType = 0;
    public boolean MainEffect = false;
    public double Duration = -2.0;
    public SFSpecialEffectConfig fio = null;

    public final efh aBG() {
        efh efh2 = new efh();
        efh2.SpecialEffectType = this.SpecialEffectType;
        efh2.MainEffect = this.MainEffect;
        efh2.Duration = this.Duration;
        return efh2;
    }

    public final String getSpecialEffectName() {
        return lut.N(this.SpecialEffectType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpecialEffectServer: '");
        stringBuilder.append(this.getSpecialEffectName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

