// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;

public class awj
extends awr {
    private SFSpecialEffectConfig gys = null;

    public awj() {
        super(2);
        this.gyt = SFStateObjectConstants$StateObjectTypes.SPECIAL_EFFECT;
    }

    public SFSpecialEffectConfig ccf() {
        return this.gys;
    }

    public void aaa(SFSpecialEffectConfig sFSpecialEffectConfig) {
        this.gys = sFSpecialEffectConfig;
    }

    public final double getDuration() {
        return this.gys.Duration;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "SpecialEffectConfig";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" '");
        stringBuilder.append(this.gys.getSpecialEffectName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                ast ast2 = new ast();
                ast2.dhv = n;
                ast2.gno = this.gys;
                return ast2;
            }
        }
        return super.abi(n, n2);
    }
}

