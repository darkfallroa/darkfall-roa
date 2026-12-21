// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;

public class apy {
    private int aOq;
    private SFEnvironmentObjectTypes aOr;
    private int aOs;
    private int aOt;
    private boolean aOu = true;
    private Object aOv;
    private Object aOw;
    private Object aOx;

    public final int Bp() {
        return this.aOt;
    }

    public final void eP(int n2) {
        this.aOt = n2;
    }

    public final Object Bq() {
        return this.aOw;
    }

    public final void u(Object object) {
        this.aOw = object;
    }

    public final int Br() {
        return this.aOq;
    }

    public final void eQ(int n2) {
        this.aOq = n2;
    }

    public final int Bs() {
        return this.aOs;
    }

    public final void eR(int n2) {
        this.aOs = n2;
    }

    public final Object Bt() {
        return this.aOv;
    }

    public final void v(Object object) {
        this.aOv = object;
    }

    public SFEnvironmentObjectTypes Bu() {
        return this.aOr;
    }

    public int Bv() {
        return this.aOr.ordinal() << 16 | this.aOq;
    }

    public void a(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        this.aOr = sFEnvironmentObjectTypes;
    }

    public String toString() {
        return "Env = " + (Object)((Object)this.aOr) + ", Property = " + this.aOq + ", StartTime = " + this.aOs + ", StartValue = " + this.aOv + ", EndValue = " + this.aOw;
    }

    public boolean Bw() {
        return this.aOu;
    }

    public void bs(boolean bl2) {
        this.aOu = bl2;
    }

    public Object Bx() {
        return this.aOx;
    }

    public void w(Object object) {
        this.aOx = object;
    }
}

