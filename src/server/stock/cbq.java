// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;

public class cbq
extends evf {
    private float aaD = 0.0f;
    private float dwx = 0.0f;
    private float aaI = 0.0f;
    private boolean dwy = false;

    public float Zs() {
        return this.aaD;
    }

    public void au(float f2) {
        this.aaD = f2;
    }

    public float abf() {
        return this.dwx;
    }

    public void dv(float f2) {
        this.dwx = f2;
    }

    public float Zt() {
        return this.aaI;
    }

    public void az(float f2) {
        this.aaI = f2;
    }

    @Override
    public float D(int n2) {
        switch (n2) {
            case 2: {
                return this.aaD;
            }
            case 3: {
                return this.dwx;
            }
            case 10: {
                return this.aaI;
            }
        }
        return super.D(n2);
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        cbq cbq2 = (cbq)kor2;
        cbq2.au(this.aaD);
        cbq2.dv(this.dwx);
        cbq2.az(this.aaI);
    }

    @Override
    protected void a(cgs cgs2) {
        super.a(cgs2);
        if (this.HM.bWI().bbg() && this.HM.f(this.SkillType, SFSkillExtension$ExtensionType.ALLOW_JUMPING) == null) {
            ((ltk)this.HM.bWI().eQ()).cqI().gg(Float.MAX_VALUE);
            this.dwy = true;
        }
    }

    @Override
    protected void ce() {
        super.ce();
        if (this.dwy) {
            ((ltk)this.HM.bWI().eQ()).cqI().aPf();
            this.dwy = false;
        }
    }
}

