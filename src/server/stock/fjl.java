// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fjl {
    private final double gff;
    private SFVector3 gfg;
    private final double gfh;
    private SFVector3 gfi;
    private SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState gfj;
    private final ie gfk = ie.fF();
    private final float gfl;
    private final float gfm;
    private final int gfn;
    private double gfo = 0.1;
    private jei gfp;
    private jei gfq;

    public fjl(int n2, double d2, double d3, float f2, float f3) {
        this.gfn = n2;
        this.gff = d2;
        this.gfh = d3;
        this.gfm = f2;
        this.gfl = f3;
        this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING;
    }

    public boolean aQp() {
        if (this.gfj != SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE) {
            return false;
        }
        this.a(this.gfg, this.gfi, this.gfq, this.gfp, this.gff);
        this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.DEAD;
        return true;
    }

    public double getDuration() {
        return this.gff;
    }

    public SFVector3 aQq() {
        return this.gfg;
    }

    public double aQr() {
        return this.gfh;
    }

    public boolean aQs() {
        if (this.gfj != SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.DEAD) {
            return false;
        }
        this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING;
        return true;
    }

    public boolean bg(SFVector3 sFVector3) {
        return this.b(sFVector3, false);
    }

    public boolean b(SFVector3 sFVector3, boolean bl2) {
        if (sFVector3 == null) {
            return false;
        }
        if (this.gfj != SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.WAITING) {
            return false;
        }
        if (!this.gfk.ai(this.gfn)) {
            return false;
        }
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.y += this.gfm;
        SFVector3 sFVector33 = sFVector3.createCopy();
        sFVector33.y += this.gfl;
        jei jei2 = null;
        jei2 = !bl2 ? new jei(0.0f, hpf.btS() * (float)Math.PI, 0.0f) : new jei(0.0f, 0.0f, 0.0f);
        this.a(sFVector32, sFVector33, jei2, jei2, this.gff);
        return true;
    }

    public void ax(double d2) {
        this.gfo = d2;
    }

    public void a(SFVector3 sFVector3, SFVector3 sFVector32, jei jei2, jei jei3, double d2) {
        if (sFVector3 == null) {
            return;
        }
        if (sFVector32 == null) {
            return;
        }
        if (jei2 == null) {
            return;
        }
        if (jei3 == null) {
            return;
        }
        SFGUID sFGUID = this.gfk.ah(this.gfn);
        if (sFGUID == null) {
            return;
        }
        this.gfj = SFAIGenericPhysicalObjectAnimator$SFAIGenericObjectState.ACTIVE;
        this.gfi = sFVector3;
        this.gfg = sFVector32;
        this.gfp = jei2;
        this.gfq = jei3;
        tp tp2 = (tp)this.gfk.getMessageDelegator().a(1038, this.gfk.getGUID(), sFGUID);
        tp2.StartTime = this.gfk.getMessageDelegator().yx().TotalTime + this.gfo;
        tp2.Duration = d2;
        tp2.StartPosition = this.gfi;
        tp2.EndPosition = this.gfg;
        tp2.QX = this.gfp;
        tp2.QY = this.gfq;
        this.gfk.getMessageDelegator().w(tp2);
    }
}

