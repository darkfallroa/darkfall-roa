// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;

public class hgz
extends fli {
    private SFSpecialEffectConfig fio = null;

    public hgz() {
        super(2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.SPECIAL_EFFECT;
    }

    public SFSpecialEffectConfig bpM() {
        return this.fio;
    }

    public void a(SFSpecialEffectConfig sFSpecialEffectConfig) {
        this.fio = sFSpecialEffectConfig;
    }

    public final double getDuration() {
        return this.fio.Duration;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "SpecialEffectConfig";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.fio.getSpecialEffectName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                izl izl2 = new izl();
                izl2.tj = n2;
                izl2.jqx = this.fio;
                return izl2;
            }
        }
        return super.h(n2, n3);
    }
}

