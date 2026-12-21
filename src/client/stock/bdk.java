// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashSet;
import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFVector3;

public class bdk {
    private final float ini = 0.5f;
    private final float inj = 5.0f;
    private final float ink = 30.0f;
    private SFAIMonster ikg;
    private SFVector3 ikq;
    private SFVector3 inl;
    private LinkedHashSet inm = new LinkedHashSet();
    private LinkedHashSet inn = new LinkedHashSet();

    public bdk(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.ikq = new SFVector3(0.0f, 0.0f, 0.0f);
        this.inl = new SFVector3(0.0f, 0.0f, 0.0f);
    }

    public static float aeh(float f) {
        float f2 = f;
        if ((double)f2 > Math.PI) {
            f2 = (float)((double)f2 - Math.PI * 2);
        } else if ((double)f2 < -Math.PI) {
            f2 = (float)((double)f2 + Math.PI * 2);
        }
        return f2;
    }

    public float aad(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        SFVector3.subtract(sFVector32, sFVector3, this.ikq);
        float f2 = SFAIConstants.aci(this.ikq);
        float f3 = bdk.aeh(f - f2);
        float f4 = 1.0f;
        if ((double)f3 < -0.0) {
            f4 = -1.0f;
        }
        float f5 = 1.5707964f;
        if (Math.abs(f3) > f5) {
            return f;
        }
        return bdk.aeh(f2 + f4 * f5);
    }

    public void clear() {
        for (bdl bdl2 : this.inn) {
            this.inm.remove(bdl2);
        }
        this.inn.clear();
    }

    public float aaa(double d, SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        this.clear();
        if (this.ikg.ifr == null) {
            return f;
        }
        if (sFVector3 == null) {
            return f;
        }
        if (this.inm.size() == 0) {
            return f;
        }
        float f2 = Float.MAX_VALUE;
        for (bdl bdl2 : this.inm) {
            float f3 = (float)Math.abs(bdl2.inp - d);
            float f4 = bdl2.ino.distanceLength(sFVector3);
            if (f4 < 0.5f) continue;
            if (f3 > 30.0f) {
                this.inn.add(bdl2);
                continue;
            }
            if (!((f4 *= 1.0f + f3 / 30.0f) < f2)) continue;
            this.inl.copyFrom(bdl2.ino);
            f2 = f4;
        }
        if (f2 > 5.0f) {
            return f;
        }
        float f5 = 1.0f - f2 / 5.0f;
        float f6 = this.aad(sFVector3, this.inl, SFAIConstants.aci(sFVector32));
        return bdk.aeh(f + f5 * bdk.aeh(f6 - f));
    }

    public boolean aaa(SFVector3 sFVector3, double d) {
        if (this.ikg.ifr == null) {
            return false;
        }
        for (bdl bdl2 : this.inm) {
            if (!(bdl2.ino.distanceLength(sFVector3) < 0.25f)) continue;
            bdl2.inp = d;
            return false;
        }
        bdl bdl3 = new bdl(this);
        bdl3.ino = sFVector3.createCopy();
        bdl3.inp = d;
        this.inm.add(bdl3);
        return true;
    }

    public void cww() {
        this.ikg = null;
        this.inm.clear();
        this.inm = null;
        this.inn.clear();
        this.inn = null;
    }
}

