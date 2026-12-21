// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ivg
extends kuh {
    private final nkq asgg;
    private final ivj asgh;
    private final SFComponentText asgi;
    private final nlg asgj;
    private final Object asgk;
    private final ndk asgl = new ivh(this);
    private final ndf asgm = new ivi(this);
    private boolean Initialized;
    int asgn;
    private boolean fft;
    lmn alqn;

    public ivg(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ivj ivj2, nlg nlg2, Object object) {
        super(kbr2, string, sFPoint, sFSize, ivj2.asgs);
        assert (nlg2 != null);
        this.asgh = ivj2;
        this.asgj = nlg2;
        this.asgk = object;
        this.asgg = new nkq(kbr2.axkk, true);
        this.asgn = this.asgh.asgv;
        this.asgi = new SFComponentText(this.axfv, null, SFPoint.ZERO, sFSize, this.asgh.asgt, "");
        this.aal(this.asgi);
    }

    public lmn nno() {
        return this.alqn;
    }

    public final boolean nnp() {
        return this.fft;
    }

    public final Object nnq() {
        assert (this.fft);
        return this.asgk;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.asgg.aiw(1.0);
        this.bal(true);
        this.nnr();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.asgg.slc();
        this.Initialized = false;
        super.cne();
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (nfe.dwt(n));
        assert (nfe.bpc(bl));
        assert (nfe.ahn(set2));
        return false;
    }

    protected lmn aaa(lng lng2) {
        return null;
    }

    protected lmn aaa(lnf lnf2) {
        if (lnf2.bdlr.getName().contains("AXIS_Z_0")) {
            return new lmn(this.lyu().bcap, lnf2.bdlr, SFModifierOfAction.SetOfNone);
        }
        return null;
    }

    void nnr() {
        Object object = this.asgj.fjh();
        if (this.asgh.asgu != null) {
            object = (String)object + this.asgh.asgu.aad(new nls(this.asgn)).fjh();
        }
        this.asgi.bdx((String)object);
    }

    void nns() {
        this.fft = true;
        kdw kdw2 = (kdw)this.ovj();
        this.axfv.aav(kdw2);
    }

    protected SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    private void bal(boolean bl) {
        this.asgg.slb().aaa(bl, this.asgl);
        this.lyu().bhl(bl);
        this.lyu().aoin.aaa(bl, this.asgm);
    }
}

