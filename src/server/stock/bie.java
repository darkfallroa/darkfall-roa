// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiItemClass$Kind;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public class bie
extends inm {
    public static final ije biK = new ije();
    public static final bie ctP = bie.hP(arc.aSK);
    public static final bie ctQ = bie.hP(arc.aSL);
    public static final bie ctR = bie.hP(arc.aSD);
    public static final bie ctS = bie.hP(arc.aSM);

    public static bie hP(int n2) {
        assert (hsj.bvK().contains(n2));
        return (bie)bie.b(n2, SFGuiItemClass$Kind.Skill);
    }

    protected bie(int n2) {
        super(n2);
    }

    @Override
    public SFGuiItemClass$Kind ET() {
        return SFGuiItemClass$Kind.Skill;
    }

    public final boolean Nl() {
        return this.Np().Nl();
    }

    public final bie Nm() {
        fcv fcv2 = hsj.bvL().d(this.Np());
        if (fcv2 == null) {
            return null;
        }
        return new bie(fcv2.getType());
    }

    public final bie Nn() {
        fcv fcv2 = hsj.bvL().e(this.Np());
        if (fcv2 == null) {
            return null;
        }
        return new bie(fcv2.getType());
    }

    public final boolean No() {
        return hsj.bvL().contains(this.Type);
    }

    @Override
    public lzk kS() {
        return this.Np().kS();
    }

    @Override
    public lzk EZ() {
        return this.Np().kS();
    }

    @Override
    public boolean kT() {
        return this.Np().kT();
    }

    @Override
    public kyi kU() {
        return hip.bqF();
    }

    @Override
    public SFRectangle kV() {
        return this.Np().kV();
    }

    @Override
    public SFRectangle kW() {
        return this.Np().kW();
    }

    @Override
    public boolean l(int n2, int n3) {
        assert (kax.Gm(n2 + n3));
        return false;
    }

    @Override
    public lqj a(dow dow2, SFGUID sFGUID) {
        return new gft(dow2, sFGUID, this);
    }

    @Override
    public inm by(int n2) {
        return new bie(n2);
    }

    @Override
    protected dux kX() {
        return hsj.bvK();
    }

    private big Np() {
        return (big)hsj.bvK().pi(this.Type);
    }
}

