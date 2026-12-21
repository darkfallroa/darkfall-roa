// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class iqm {
    public final SFGUID abu;
    public final aur fqV;
    private final eys jdQ = new eys();
    private final eys jdR = new eys();
    private final SFVector2 jdS = new SFVector2();
    private final SFVector2 auR = new SFVector2();
    private hbe Ou = lns.loC;
    private float Rotation = 0.0f;

    public iqm(SFGUID sFGUID, aur aur2) {
        this.abu = sFGUID;
        this.fqV = aur2;
    }

    public final gve bIh() {
        return this.jdQ;
    }

    public final gve bIi() {
        return this.jdR;
    }

    public final hbe bIj() {
        return this.Ou;
    }

    public final void a(hbe hbe2) {
        if (hbe2.k(this.Ou)) {
            return;
        }
        this.Ou = hbe2;
        this.jdR.aKM();
    }

    public final SFVector2 bIk() {
        return new SFVector2(this.jdS);
    }

    public final void g(SFVector2 sFVector2) {
        if (sFVector2.equals(this.jdS)) {
            return;
        }
        this.jdS.copyFrom(sFVector2);
        this.jdQ.aKM();
    }

    public final float getRotation() {
        return this.Rotation;
    }

    public final void setRotation(float f2) {
        if (koz.E(f2, this.Rotation)) {
            return;
        }
        this.Rotation = f2;
        this.jdR.aKM();
    }

    public final SFVector2 Ef() {
        return new SFVector2(this.auR);
    }

    public final void a(SFVector2 sFVector2) {
        if (sFVector2.equals(this.auR)) {
            return;
        }
        this.auR.copyFrom(sFVector2);
        this.jdR.aKM();
    }

    public final String toString() {
        return null;
    }
}

