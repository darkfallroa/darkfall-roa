// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class awi
extends awr {
    private float SkillLevel = 0.0f;

    public awi() {
        super(2);
        this.gyt = SFStateObjectConstants$StateObjectTypes.SKILL;
    }

    public float cce() {
        return this.SkillLevel;
    }

    public void abx(float f) {
        this.SkillLevel = f;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "SkillLevel";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2.kor() != 12048) {
            return;
        }
        hem hem2 = (hem)hec2;
        boolean bl = false;
        if ((hem2.afnn & 1) > 0 && this.SkillLevel != hem2.SkillLevel) {
            this.SkillLevel = hem2.SkillLevel;
            this.abo(1, n);
            bl = true;
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                ask ask2 = new ask();
                ask2.dhv = n;
                ask2.cxp = this.SkillLevel;
                return ask2;
            }
        }
        return super.abi(n, n2);
    }
}

