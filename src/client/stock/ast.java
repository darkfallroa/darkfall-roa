// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;

public class ast
extends asq {
    public SFSpecialEffectConfig gno = null;

    public ast() {
        super(14);
    }

    @Override
    public Object bzj() {
        return this.gno;
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ast ast2 = (ast)asq2;
        ast2.gno = this.gno;
    }
}

