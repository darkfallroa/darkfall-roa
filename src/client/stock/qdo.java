// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class qdo {
    private final Map cdxv = new HashMap();
    private SFGUID cdxw;
    private double cdxx;

    private static float aaa(qdq qdq2, double d) {
        double d2 = d - qdq2.nly;
        if (d2 <= 0.0) {
            return qdq2.cdya;
        }
        double d3 = Math.pow(0.5, d2 / (double)SFAIConstants.cdyp);
        return (float)((double)qdq2.cdya * d3);
    }

    private qdq aaa(SFGUID sFGUID, SFAIMonsterTarget sFAIMonsterTarget, double d) {
        qdq qdq2 = (qdq)this.cdxv.get(sFGUID);
        if (qdq2 == null) {
            qdq2 = new qdq();
            qdq2.cdxy = sFGUID;
            qdq2.nly = d;
            qdq2.cdyb = d;
            this.cdxv.put(sFGUID, qdq2);
        }
        if (sFAIMonsterTarget != null) {
            qdq2.cdxz = sFAIMonsterTarget;
        }
        return qdq2;
    }

    public void aaa(SFGUID sFGUID, SFAIMonsterTarget sFAIMonsterTarget, float f, double d) {
        if (sFGUID == null || f <= 0.0f) {
            return;
        }
        qdq qdq2 = this.aaa(sFGUID, sFAIMonsterTarget, d);
        qdq2.cdya = qdo.aaa(qdq2, d) + f;
        qdq2.nly = d;
    }

    public float aaf(SFGUID sFGUID, double d) {
        qdq qdq2 = (qdq)this.cdxv.get(sFGUID);
        if (qdq2 == null) {
            return 0.0f;
        }
        return qdo.aaa(qdq2, d);
    }

    public boolean bpp(SFGUID sFGUID) {
        return sFGUID != null && this.cdxv.containsKey(sFGUID);
    }

    public boolean aaa(SFGUID sFGUID, double d, float f) {
        if (sFGUID == null) {
            return false;
        }
        qdq qdq2 = (qdq)this.cdxv.get(sFGUID);
        if (qdq2 == null) {
            return false;
        }
        return d - qdq2.nly <= (double)f;
    }

    public boolean isEmpty() {
        return this.cdxv.isEmpty();
    }

    public void bqx(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.cdxv.remove(sFGUID);
        if (sFGUID.equals(this.cdxw)) {
            this.cdxw = null;
            this.cdxx = 0.0;
        }
    }

    public void aaa(SFGUID sFGUID, SFVector3 sFVector3, double d) {
        qdq qdq2 = (qdq)this.cdxv.get(sFGUID);
        if (qdq2 == null) {
            return;
        }
        qdq2.cdyb = d;
        if (sFVector3 != null) {
            qdq2.cdyc.copyFrom(sFVector3);
        }
    }

    public void aab(SFGUID sFGUID, SFAIMonsterTarget sFAIMonsterTarget, double d) {
        float f;
        if (sFGUID == null) {
            return;
        }
        float f2 = 0.0f;
        for (qdq qdq2 : this.cdxv.values()) {
            if (qdq2.cdxy != null && qdq2.cdxy.equals(sFGUID) || !((f = qdo.aaa(qdq2, d)) > f2)) continue;
            f2 = f;
        }
        qdq qdq3 = this.aaa(sFGUID, sFAIMonsterTarget, d);
        float f3 = f2 * SFAIConstants.chwz + SFAIConstants.cdys;
        f = qdo.aaa(qdq3, d);
        qdq3.cdya = f > f3 ? f : f3;
        qdq3.nly = d;
        this.cdxw = sFGUID;
        this.cdxx = d + (double)SFAIConstants.cdyt;
    }

    public void clear() {
        this.cdxv.clear();
        this.cdxw = null;
        this.cdxx = 0.0;
    }

    public void aaa(double d, qdp qdp2) {
        Iterator iterator = this.cdxv.entrySet().iterator();
        while (iterator.hasNext()) {
            boolean bl;
            Map.Entry entry = iterator.next();
            qdq qdq2 = (qdq)entry.getValue();
            boolean bl2 = qdp2 != null && qdp2.aab(qdq2);
            boolean bl3 = bl = !bl2 && (qdp2 == null || qdp2.aaa(qdq2));
            if (bl) {
                qdq2.cdyb = d;
                if (qdq2.cdxz != null && qdq2.cdxz.getPosition() != null) {
                    qdq2.cdyc.copyFrom(qdq2.cdxz.getPosition());
                }
            }
            boolean bl4 = bl2;
            if (qdo.aaa(qdq2, d) < SFAIConstants.cdyw) {
                bl4 = true;
            } else if (!bl && d - qdq2.cdyb > (double)SFAIConstants.cdyv) {
                bl4 = true;
            }
            if (!bl4) continue;
            if (qdq2.cdxy != null && qdq2.cdxy.equals(this.cdxw)) {
                this.cdxw = null;
                this.cdxx = 0.0;
            }
            iterator.remove();
        }
    }

    public qdq aaa(double d, SFGUID sFGUID, qdp qdp2) {
        qdq qdq2;
        if (this.cdxw != null && d < this.cdxx && (qdq2 = (qdq)this.cdxv.get(this.cdxw)) != null && this.aaa(qdq2, d, qdp2)) {
            return qdq2;
        }
        qdq2 = null;
        float f = 0.0f;
        Object object = this.cdxv.values().iterator();
        while (object.hasNext()) {
            qdq qdq3 = (qdq)object.next();
            if (!this.aaa(qdq3, d, qdp2)) continue;
            float f2 = qdo.aaa(qdq3, d);
            if (qdq2 != null && !(f2 > f)) continue;
            qdq2 = qdq3;
            f = f2;
        }
        if (qdq2 == null) {
            return null;
        }
        if (sFGUID != null && !sFGUID.equals(qdq2.cdxy) && (object = (qdq)this.cdxv.get(sFGUID)) != null && this.aaa((qdq)object, d, qdp2) && f <= qdo.aaa((qdq)object, d) * SFAIConstants.cdyq) {
            return object;
        }
        return qdq2;
    }

    private boolean aaa(qdq qdq2, double d, qdp qdp2) {
        if (qdp2 == null) {
            return true;
        }
        if (qdp2.aab(qdq2)) {
            return false;
        }
        if (qdp2.aaa(qdq2)) {
            return true;
        }
        return d - qdq2.cdyb <= (double)SFAIConstants.cdyv;
    }
}

