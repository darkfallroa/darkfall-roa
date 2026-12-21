// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$LAWLESS_SETTINGS;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$SESSIONSTATE;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iys
extends kpb {
    private static final SFSize astc = new SFSize(64, 28);
    final ndk astd;
    private final lfp aste;
    private final lfp astf;
    private final lez astg;
    private final lez asth;
    private final lez asti;
    private final SFComponentText astj;
    private final kay astk;
    private final SFComponentText astl;
    private final SFComponentText astm;
    private final SFComponentText astn;
    private final SFComponentText asto;
    private final ndn astp = new iyt(this);
    private final ndk astq = new iyu(this);
    private final ndk astr = new iyv(this);
    private final ndk asts = new iyw(this);
    private final ndk astt = new iyx(this);
    private final ndk astu = new iyy(this);
    private final ndk astv = new iyz(this);
    private boolean Initialized = false;
    boolean agkw = false;
    SFManagerForTerritoryControl$LAWLESS_SETTINGS astw;

    public iys(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axat);
        int n = 20;
        int n2 = 200;
        this.astj = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.lyt().annu, "Your clan is evil, the choice is not yours to make!");
        this.aal(this.astj);
        this.astk = new kay(this.axfv, null, new SFPoint(this.astj.ovn(), this.astj.ovu() + 10), SFSize.btwg);
        this.aal(this.astk);
        this.aste = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, astc, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Save");
        this.aste.pti().aaa(true, this.asts);
        this.aal(this.aste);
        this.astf = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, astc, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Cancel");
        this.astf.pti().aaa(true, this.astr);
        this.aal(this.astf);
        lfa lfa2 = this.lyt().awys;
        this.astg = new lez((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n2, n), lfa2, "Lawless Land and Lawless City");
        this.astg.pti().aaa(true, this.astt);
        this.astk.aal(this.astg);
        this.asth = new lez((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n2, n), lfa2, "Lawful Land and Lawless City");
        this.asth.pti().aaa(true, this.astu);
        this.astk.aal(this.asth);
        this.asti = new lez((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(lfa2.bbse.btyc.W + lfa2.bbsf + n2, n), lfa2, "Lawful Land and Lawful City");
        this.asti.pti().aaa(true, this.astv);
        this.astk.aal(this.asti);
        this.astl = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.lyt().annv, "");
        this.astk.aal(this.astl);
        this.astm = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.lyt().awur, "");
        this.astk.aal(this.astm);
        this.astn = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.lyt().awvu, "");
        this.aal(this.astn);
        this.asto = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.lyt().awvu, "");
        this.aal(this.asto);
        this.astd = ndk2;
        this.astw = this.npu().aogn.ood();
        this.map();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.psm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (this.aste != null) {
            this.aste.pti().aaa(false, this.asts);
        }
        if (this.astf != null) {
            this.astf.pti().aaa(false, this.astr);
        }
        if (this.astg != null) {
            this.astg.pti().aaa(false, this.astt);
        }
        if (this.asth != null) {
            this.asth.pti().aaa(false, this.astu);
        }
        if (this.asti != null) {
            this.asti.pti().aaa(false, this.astv);
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        assert (this.Initialized);
        this.map();
        super.lzv();
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    SFGuiManagerDarkfall npu() {
        return this.lyt().mfz();
    }

    private void map() {
        SFSize sFSize = this.ovl();
        int n = 25;
        int n2 = 0;
        int n3 = 0;
        this.astj.ahm(sFSize.W, 24);
        this.astj.ahl(n2, n3);
        this.astk.bew(false);
        this.npy();
        this.npz();
        this.astk.ahl(n2, n3 += this.astj.ovu());
        this.astk.ahm(sFSize.W, sFSize.H - this.astj.ovu());
        this.astg.ahl(n2 + n, n3);
        this.asth.ahl(n2 + n, n3 += this.astg.ovu());
        this.asti.ahl(n2 + n, n3 += this.asth.ovu());
        n2 = sFSize.W - iys.astc.W;
        n3 = sFSize.H - iys.astc.H;
        this.astf.ahl(n2, n3);
        this.aste.ahl(n2 -= iys.astc.W, n3);
        int n4 = this.npu().aogn.eff();
        this.astn.ahm(200, 22);
        this.astn.bdx("Clan Alignment: " + n4);
        this.astn.ahl(15, n3);
        this.asto.ahm(100, 22);
        this.asto.abk(new SFPoint(this.astn.ovn() + 125, this.astn.ovo()));
    }

    void npv() {
        this.astg.bgn(true);
        this.astw = SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWLESS;
        this.npy();
        this.npz();
    }

    void npw() {
        this.asth.bgn(true);
        this.astw = SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWLESS;
        this.npy();
        this.npz();
    }

    void npx() {
        this.asti.bgn(true);
        this.astw = SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWFUL;
        this.npy();
        this.npz();
    }

    private void npy() {
        switch (this.astw) {
            case LAWLESS: {
                this.asti.bgn(false);
                this.asth.bgn(false);
                this.astg.bgn(true);
                break;
            }
            case LAWFUL_LAWLESS: {
                this.asti.bgn(false);
                this.asth.bgn(true);
                this.astg.bgn(false);
                break;
            }
            case LAWFUL_LAWFUL: {
                this.asti.bgn(true);
                this.asth.bgn(false);
                this.astg.bgn(false);
            }
        }
    }

    private void npz() {
        switch (this.astw) {
            case LAWLESS: {
                this.astl.bdx("Lawless");
                this.astm.bdx("You have chosen to set your city and the land it resides on to lawless! Everyone within your cities territory and inside the city itself will be rogue and free to kill. Even you!");
                break;
            }
            case LAWFUL_LAWLESS: {
                this.astl.bdx("Lawful Land, Lawless City");
                this.astm.bdx("You have chosen to keep your land lawful, but your city is lawless. Everyone within your city is fair game!");
                break;
            }
            case LAWFUL_LAWFUL: {
                this.astl.bdx("Lawful Land, Lawful City");
                this.astm.bdx("You have chosen to set your city and the land it resides on to lawful! Be wary when making this choice as anyone who is good may enter and anyone who is not will be considered an enemy. Even the members of this very clan!");
            }
        }
        SFSize sFSize = this.ovl();
        int n = sFSize.W - 50;
        int n2 = 25;
        int n3 = this.asti.ovo() + this.asti.ovu() + 20;
        this.astl.ahm(n, 24);
        this.astl.ahl(n2, n3);
        this.astm.ahm(n, 100);
        this.astm.ahl(n2, n3 += this.astl.ovu());
        this.aste.bga(this.astw == this.npu().aogn.ood());
    }

    void nqa() {
        SFManagerForTerritoryControl$SESSIONSTATE sFManagerForTerritoryControl$SESSIONSTATE = this.npu().aogn.ooc();
        long l = System.currentTimeMillis();
        long l2 = this.npu().aogn.dxe();
        long l3 = l2 + 86400000L - l;
        String string = l3 > 0L ? SFGameTime.getFormattedDateStringFromSeconds(l3 / 1000L) : "0";
        boolean bl = false;
        switch (sFManagerForTerritoryControl$SESSIONSTATE) {
            case GOOD: {
                if (l < l2 + 86400000L) {
                    bl = true;
                }
                this.astj.bdx((String)(bl ? "** " + string + " until next change **" : "Changes can only be made once every 22 hours."));
                break;
            }
            default: {
                bl = true;
                this.astj.bdx("Your clan is Evil, you have no choice but to be lawless");
            }
        }
        this.astg.bga(bl);
        this.asth.bga(bl);
        this.asti.bga(bl);
        this.asto.aab(sFManagerForTerritoryControl$SESSIONSTATE == SFManagerForTerritoryControl$SESSIONSTATE.EVIL ? this.lyt().awvv : this.lyt().awvw);
        this.asto.bdx(sFManagerForTerritoryControl$SESSIONSTATE == SFManagerForTerritoryControl$SESSIONSTATE.EVIL ? "Evil" : "Good");
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.astp, 27, SFKeyModifier.SetOfNone);
        this.npu().bcal.rym().aaa(bl, this.astq);
    }
}

