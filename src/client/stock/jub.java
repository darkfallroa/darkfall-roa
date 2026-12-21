// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentEmotePanel$Tab;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jub
extends hpd {
    private static final SFSize avww = new SFSize(620, 540);
    final SFGuiDarkfall avwx;
    private final ndk avwy = new juc(this);
    private final ndk avwz = new jud(this);
    boolean avxa = false;
    private boolean avxb = false;
    private final ndk avxc = new jue(this);
    private SFComponentEmotePanel$Tab cvyv;
    private final lmh cvyw = this.aac(SFComponentEmotePanel$Tab.SKINS);
    private final lmh cvyx = this.aac(SFComponentEmotePanel$Tab.TITLES);
    private final lmh cvyy = this.aac(SFComponentEmotePanel$Tab.EFFECTS);

    private lmh aac(SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab) {
        return new sis(this, sFComponentEmotePanel$Tab);
    }

    public jub(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "EMOTE_PANEL", 196, lll.bddr);
        this.avwx = sFGuiDarkfall;
        this.cae(true);
    }

    private void cae(boolean bl) {
        this.avwx.mfz().bcat.aaa(bl, lll.bddl, this.cvyw);
        this.avwx.mfz().bcat.aaa(bl, lll.bddd, this.cvyx);
        this.avwx.mfz().bcat.aaa(bl, lll.bddm, this.cvyy);
    }

    @Override
    protected void lxh() {
        this.cae(false);
        super.lxh();
    }

    public void aaa(SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab, boolean bl) {
        if (this.mfm() && this.mfl().pcu() instanceof ihb) {
            ihb ihb2 = (ihb)this.mfl().pcu();
            if (bl && ihb2.ycl() == sFComponentEmotePanel$Tab) {
                this.bav(false);
                return;
            }
            ihb2.aab(sFComponentEmotePanel$Tab);
            this.mfl().ovx();
            return;
        }
        this.cvyv = sFComponentEmotePanel$Tab;
        this.bav(false);
        this.cvyv = null;
    }

    public ndk aad(SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab) {
        return new sit(this, sFComponentEmotePanel$Tab);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.avwx.anoz;
        SFSize sFSize = avww.aau(hvf2.aorp.axdw.axud.piq());
        SFPoint sFPoint = new SFPoint(SFDarkfallConfig.bpja / 4 - sFSize.W / 2, (SFDarkfallConfig.bpjb - sFSize.H) / 2);
        SFPoint sFPoint2 = this.avwx.aae(sFPoint, sFSize);
        hus hus2 = new hus(this.avwx, null, sFPoint2, sFSize, hvf2, new hvc(new nly("Cosmetics")), new kec(this.avwy), new hvd(false), new hva(false));
        ihb ihb2 = new ihb(this.avwx, null, SFPoint.ZERO, avww);
        hus2.aaz(ihb2);
        if (this.cvyv != null) {
            ihb2.aab(this.cvyv);
        }
        return hus2;
    }

    @Override
    public void bav(boolean bl) {
        if (!this.mfm() && this.avwx.mfz().aofz.xav()) {
            this.avwx.mfz().aaa(new nlg[]{nfb.cxpp}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        super.bav(bl);
    }

    @Override
    protected void bax(boolean bl) {
        super.bax(bl);
        if (bl) {
            this.avwx.mfz().aofz.ylg().aaa(true, this.avwz);
            if (this.avwx.mfz().aofz.obv().equals("")) {
                if (!this.avwx.mfz().aofz.oep()) {
                    this.oro();
                    this.avxb = true;
                } else {
                    this.avwx.mfz().aofz.oea().aaa(true, this.avxc);
                    this.avxa = true;
                    this.orn();
                }
            }
        } else {
            this.avwx.mfz().aofz.ylg().aaa(false, this.avwz);
            if (this.avxa) {
                this.avwx.mfz().aofz.oea().aaa(false, this.avxc);
                this.avxa = false;
            }
            if (this.avxb) {
                this.orp();
                this.avxb = false;
            }
        }
    }

    void orm() {
        this.avwx.mfz().aofz.oea().aaa(false, this.avxc);
        this.avxa = false;
        this.oro();
        this.avxb = true;
    }

    private void orn() {
        grh grh2 = (grh)this.avwx.bcby.chs(4617);
        grh2.aal(net.bpct);
        grh2.bfa(this.avwx.mfz().aofz.aumn);
        grh2.SkillType = SFSkillConstants.vya;
        this.avwx.mfz().aofz.abz(grh2);
    }

    private void oro() {
        eqr eqr2 = (eqr)this.avwx.bcby.chs(2052);
        eqr2.bfa(net.bpbh);
        eqr2.aal(net.bpct);
        eqr2.afuq = SFCameraManager$CameraControllerTypes.DYE_CAM;
        eqr2.ConfigType = 1;
        eqr2.afur = false;
        this.avwx.mfz().aofz.abz(eqr2);
    }

    private void orp() {
        eqr eqr2 = (eqr)this.avwx.bcby.chs(2052);
        eqr2.bfa(net.bpbh);
        eqr2.aal(net.bpct);
        eqr2.ConfigType = 2;
        eqr2.afur = true;
        eqr2.afus = SFCameraManager$CameraControllerTypes.DYE_CAM;
        this.avwx.mfz().aofz.abz(eqr2);
    }
}

