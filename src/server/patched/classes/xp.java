// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.target.SFAIMonsterTarget;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class xp {
    public static final float WR = 0.95f;
    public static final float WS = 0.6f;
    public static final float WT = 0.15f;
    protected lzi WU;
    private final boolean WV;
    protected kfz WW;
    private boolean WX;
    protected kfz WY;
    protected kfz WZ;
    protected kfz Xa;

    public void terminate() {
    }

    public boolean ah(boolean bl) {
        return true;
    }

    public boolean pn() {
        return true;
    }

    public boolean ai(boolean bl) {
        return true;
    }

    public boolean aj(boolean bl) {
        return true;
    }

    public boolean ak(boolean bl) {
        return true;
    }

    public boolean po() {
        return true;
    }

    public boolean pp() {
        return true;
    }

    public boolean pq() {
        return true;
    }

    public boolean pr() {
        return true;
    }

    public boolean a(kfz kfz2) {
        return kfz2 != null;
    }

    public float b(kfz kfz2) {
        return 0.6f;
    }

    public float c(kfz kfz2) {
        if (kfz2.bZW() || this.WU.cua()) {
            return 0.95f;
        }
        return 0.15f;
    }

    public boolean ps() {
        return this.WW != null;
    }

    public boolean pt() {
        return false;
    }

    public boolean pu() {
        return false;
    }

    public boolean al(boolean bl) {
        return false;
    }

    public void g(SFGameTime sFGameTime) {
        this.WW = null;
        this.WY = null;
        this.WZ = null;
        this.Xa = null;
        float f = Float.MAX_VALUE;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        for (kfz kfz2 : this.WU.cth()) {
            if (kfz2.equals(this.WU.cts()) || kfz2.bZV() || !this.j(kfz2)) continue;
            float f4 = this.e(kfz2);
            float f5 = kfz2.Fi() / f4;
            if (this.WU.cua() && this.WU.getPosition().y - kfz2.getPosition().y > 40.0f) continue;
            if (this.i(kfz2)) {
                float f6 = SFVector3.distance((SFVector3)kfz2.getPosition(), (SFVector3)this.WU.getPosition());
                f6 -= kfz2.bZA();
                if ((f6 /= f4) <= f3 && (!kfz2.bbc() || Math.random() < 0.2)) {
                    this.WZ = kfz2;
                    f3 = f6;
                }
                if (!(f5 <= f) || kfz2.bbc()) continue;
                this.WY = kfz2;
                f = f5;
                continue;
            }
            if (!(f5 <= f2)) continue;
            this.Xa = kfz2;
            f2 = f5;
        }
        this.WZ = DfMasteryTaunt.target(this, this.WU, this.WZ);
    }

    public void pv() {
        this.WW = null;
    }

    public void d(kfz kfz2) {
        this.WW = kfz2;
    }

    public void pw() {
        this.WW = this.WZ;
    }

    private float e(kfz kfz2) {
        float f = 0.0f;
        if (kfz2 != null) {
            f = (float)kfz2.getPriority() / (float)SFAIMonsterTarget.SFAITargetPriority.getMaxPriorityValue();
            if (!this.WU.di(kfz2.getPosition())) {
                f /= 4.0f;
            }
        }
        return 1.0f + 7.0f * f;
    }

    public xp(lzi lzi2) {
        this.WU = lzi2;
        this.WV = true;
        this.WW = null;
        this.WX = false;
        this.WY = null;
        this.Xa = null;
        this.WZ = null;
    }

    public boolean px() {
        return this.WV;
    }

    public kfz py() {
        return this.WW;
    }

    public float pz() {
        return this.f(this.WW);
    }

    public boolean pA() {
        if (this.WW == null) {
            return false;
        }
        return this.WW.bbc();
    }

    public SFVector3 pB() {
        if (this.WW == null) {
            return null;
        }
        return this.WW.getPosition();
    }

    public SFVector2 pC() {
        if (this.WW == null) {
            return null;
        }
        return this.WW.bZN();
    }

    public boolean pD() {
        if (this.WW == null) {
            return false;
        }
        return this.WW.bZX();
    }

    public float pE() {
        if (this.WW == null) {
            return 1.0f;
        }
        return this.WW.bZF();
    }

    public float pF() {
        if (this.WW == null) {
            return 0.0f;
        }
        return xp.a(this.WU.getPosition(), this.WU.bZC(), this.WW.getPosition());
    }

    public SFVector3 pG() {
        if (this.WW == null) {
            return null;
        }
        return this.WW.getVelocity();
    }

    public float f(kfz kfz2) {
        if (kfz2 == null) {
            return Float.MAX_VALUE;
        }
        return SFVector3.distance((SFVector3)this.WU.getPosition(), (SFVector3)kfz2.getPosition());
    }

    public float pH() {
        if (this.WW == null) {
            return 0.0f;
        }
        return xp.a(this.WW.getPosition(), this.WW.bZC(), this.WU.getPosition());
    }

    public float g(kfz kfz2) {
        return xp.a(kfz2.getPosition(), kfz2.bZC(), this.WU.getPosition());
    }

    public float h(kfz kfz2) {
        return xp.a(this.WU.getPosition(), this.WU.bZC(), kfz2.getPosition());
    }

    public static float a(SFVector3 sFVector3, float f, SFVector3 sFVector32) {
        float f2;
        float f3 = (float)(-Math.atan2(sFVector32.x - sFVector3.x, -(sFVector32.z - sFVector3.z)));
        float f4 = Math.signum(f) != Math.signum(f3) ? ((double)(f2 = Math.abs(f) + Math.abs(f3)) > Math.PI ? (float)(Math.PI * 2 - (double)f2) : f2) : Math.abs(f - f3);
        return f4;
    }

    public boolean i(kfz kfz2) {
        if (hpf.iuc) {
            return true;
        }
        boolean bl = this.WU.cto().EH().contains(kfz2.br());
        return this.WX ? !bl : bl;
    }

    public void pI() {
        this.WX = !this.WX;
    }

    public boolean pJ() {
        if (this.WW == null) {
            return false;
        }
        if (this.WW.bZV()) {
            return false;
        }
        return this.WU.x(this.WW);
    }

    public boolean ao(float f) {
        for (kfz kfz2 : this.WU.cth()) {
            if (!kfz2.bZY() || !(SFVector3.distance((SFVector3)kfz2.getPosition(), (SFVector3)this.WU.getPosition()) < f)) continue;
            return true;
        }
        return false;
    }

    public kfz pK() {
        kfz kfz2 = this.WU.cts();
        for (kfz kfz3 : this.WU.cth()) {
            if (kfz3.bZV() || this.i(kfz3) || !this.a(kfz3, kfz2)) continue;
            kfz2 = kfz3;
        }
        if (kfz2.equals(this.WU.cts())) {
            return null;
        }
        return kfz2;
    }

    public void pL() {
        this.WW = this.Xa;
    }

    public boolean pM() {
        if (this.Xa == null) {
            return false;
        }
        return this.Xa.bbc();
    }

    public float pN() {
        if (this.Xa == null) {
            return 1.0f;
        }
        return this.Xa.bZF();
    }

    private boolean a(kfz kfz2, kfz kfz3) {
        long l;
        if (kfz3 == null) {
            return true;
        }
        if (kfz2 == null) {
            return false;
        }
        if (kfz2.bZE() > kfz3.bZE()) {
            return true;
        }
        if (kfz2.bZE() < kfz3.bZE()) {
            return false;
        }
        long l2 = kfz2.cp().getGUID();
        return l2 > (l = kfz3.cp().getGUID());
    }

    public kfz ap(float f) {
        float f2 = f * f;
        SFVector3 sFVector3 = this.WU.getPosition();
        float f3 = this.WU.bZC();
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.equals(this.WU.cts()) || kfz2.bZV() || !(sFVector3.distanceLengthSquared(kfz2.getPosition()) < f2) || !(Math.abs(xp.a(sFVector3, f3, kfz2.getPosition())) < 1.0f)) continue;
            return kfz2;
        }
        return null;
    }

    public boolean a(SFVector3 sFVector3, float f, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        float f2 = f * f;
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.bZV() || kfz2.equals(this.WU.cts()) || kfz2 == this.WW && bl || !(sFVector3.distanceLengthSquared(kfz2.getPosition()) < f2)) continue;
            return true;
        }
        return false;
    }

    public int b(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0;
        }
        int n = 0;
        float f2 = f * f;
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.bZV() || !kfz2.bbg() || !(sFVector3.distanceLengthSquared(kfz2.getPosition()) < f2)) continue;
            ++n;
        }
        return n;
    }

    public int c(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0;
        }
        int n = 0;
        float f2 = f * f;
        for (kfz kfz2 : this.WU.cth()) {
            if (kfz2.equals(this.WU.cts()) || kfz2.bZV() || !(sFVector3.distanceLengthSquared(kfz2.getPosition()) < f2)) continue;
            ++n;
        }
        return n;
    }

    public int d(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return 0;
        }
        int n = 0;
        float f2 = f * f;
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.bZV() || !kfz2.KO() || !(sFVector3.distanceLengthSquared(kfz2.getPosition()) < f2)) continue;
            ++n;
        }
        return n;
    }

    public kfz e(SFVector3 sFVector3, float f) {
        kfz kfz2 = null;
        if (sFVector3 == null) {
            return kfz2;
        }
        float f2 = f * f;
        for (kfz kfz3 : this.WU.cth()) {
            float f3;
            if (!this.i(kfz3) || kfz3.bZV() || !((f3 = sFVector3.distanceLengthSquared(kfz3.getPosition())) < f2)) continue;
            f2 = f3;
            kfz2 = kfz3;
        }
        return kfz2;
    }

    public boolean pO() {
        for (kfz kfz2 : this.WU.cth()) {
            if (this.i(kfz2) || kfz2.equals(this.WU.cts()) || kfz2.bZV()) continue;
            return true;
        }
        return false;
    }

    public boolean b(SFVector3 sFVector3, float f, boolean bl) {
        if (sFVector3 == null) {
            return false;
        }
        for (kfz kfz2 : this.WU.cth()) {
            if (this.i(kfz2) || kfz2.equals(this.WU.cts()) || kfz2.bZV() || kfz2 == this.WW && bl || !(sFVector3.distanceLength(kfz2.getPosition()) < f)) continue;
            return true;
        }
        return false;
    }

    public boolean b(float f, float f2) {
        return this.b(f, (float)Math.sqrt(f2), this.WW.bZA() * 3.0f);
    }

    public boolean c(float f, float f2) {
        return this.b(f, f2, this.WU.cts().bZA() * 4.0f);
    }

    public boolean b(float f, float f2, float f3) {
        float f4 = f3 / f2;
        double d = Math.atan(f4);
        return (double)f <= d;
    }

    protected boolean j(kfz kfz2) {
        if (kfz2 == null) {
            return false;
        }
        return !kfz2.bZS() || this.WU.csL();
    }

    public float pP() {
        if (this.WW == null) {
            return 0.0f;
        }
        return this.WW.bZC();
    }

    public float pQ() {
        if (this.WW == null) {
            return 0.0f;
        }
        return this.WW.bZA();
    }

    public Collection a(SFVector3 sFVector3, float f, boolean bl, kfz kfz2) {
        Set set = kvs.cgA();
        float f2 = f * f;
        for (kfz kfz3 : this.WU.cth()) {
            if (kfz3.bZV() || !this.i(kfz3) || bl && !this.j(kfz3) || kfz3 == kfz2 || kfz3.equals(this.WU.cts()) || !(SFVector3.distanceSquared((SFVector3)kfz3.getPosition(), (SFVector3)sFVector3) <= f2)) continue;
            set.add(kfz3);
        }
        return set;
    }

    public Collection f(SFVector3 sFVector3, float f) {
        Set set = kvs.cgA();
        float f2 = f * f;
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.bZV() && !kfz2.Xa() || kfz2.equals(this.WU.cts()) || !(SFVector3.distanceSquared((SFVector3)kfz2.getPosition(), (SFVector3)sFVector3) <= f2)) continue;
            set.add(kfz2);
        }
        return set;
    }

    public boolean am(boolean bl) {
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.equals(this.WU.cts()) || kfz2.bZV() || bl && !this.j(kfz2)) continue;
            return true;
        }
        return false;
    }

    public boolean an(boolean bl) {
        for (kfz kfz2 : this.WU.cth()) {
            if (!this.i(kfz2) || kfz2.bbc() || kfz2.equals(this.WU.cts()) || kfz2.bZV() || bl && !this.j(kfz2)) continue;
            return true;
        }
        return false;
    }
}

