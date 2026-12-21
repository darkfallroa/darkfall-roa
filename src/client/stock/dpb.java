// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;

public class dpb {
    public SFGUID GUID = null;
    public int SpecialEffectType = 0;
    public boolean MainEffect = false;
    public double Duration = -2.0;
    public SFSpecialEffectConfig gys = null;

    public final dpb jdp() {
        dpb dpb2 = new dpb();
        dpb2.SpecialEffectType = this.SpecialEffectType;
        dpb2.MainEffect = this.MainEffect;
        dpb2.Duration = this.Duration;
        return dpb2;
    }

    public final String jdq() {
        return SFSpecialEffectConstants.cch(this.SpecialEffectType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSpecialEffectServer: '");
        stringBuilder.append(this.jdq());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

