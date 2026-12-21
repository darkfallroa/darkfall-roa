// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.duel.SFComponentDuelOverlayTeam;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jcm
extends kay {
    private final nkh atin = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private final nkh atio = nkh.btxu;
    private final SFColorRGBA atip = new SFColorRGBA(new Color(0, 144, 0));
    private final SFColorRGBA atiq = new SFColorRGBA(new Color(144, 0, 0));
    private final SFColorRGBA atir = new SFColorRGBA(new Color(144, 144, 0));
    private final SFColorRGBA atis = new SFColorRGBA(new Color(64, 64, 64));
    final SFSize atit = new SFSize(250, 60);
    final kvo atiu;
    final SFComponentText cvfg;
    final SFComponentText cvfh;
    private nkq cvfi;
    int cvfj;
    SFDuelStatus cvfk;
    private final ndk cvfl = new jcn(this);
    private final ndq cvfm = new jco(this);
    SFComponentDuelOverlayTeam ativ;
    SFComponentDuelOverlayTeam atiw;
    final kvo atix;
    SFDuelMemberStatus atiy = SFDuelMemberStatus.NONE;
    private ndq atiz = new jcp(this);
    private ndq atha = new jcq(this);
    private final ndq atja = new sfn(this);

    void cqo(String string) {
        this.cvfh.bdx(new nmc(string).fjh());
        if (this.cvfi != null) {
            if (this.cvfi.sla()) {
                this.cvfi.slc();
            }
            this.cvfi.aiw(5.0);
        }
    }

    public jcm(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
        SFPoint sFPoint2 = new SFPoint(this.atit.W, 0);
        SFSize sFSize2 = new SFSize(64, 64);
        this.atix = new kvo(kbr2, null, sFPoint2, sFSize2, this.atin);
        this.aal(this.atix);
        this.atix.abw(this.atiq);
        kvo kvo2 = new kvo(kbr2, null, sFPoint2, sFSize2, this.atio);
        this.aal(kvo2);
        SFSize sFSize3 = new SFSize(32, 32);
        SFPoint sFPoint3 = this.atix.ovm().newAdded((this.atix.ovt() - sFSize3.W) / 2, (this.atix.ovu() - sFSize3.H) / 2);
        this.atiu = new kvo(kbr2, null, sFPoint3, sFSize3, ((SFGuiDarkfall)this.axfv).annr.amtb);
        this.aal(this.atiu);
        this.cvfg = new SFComponentText(kbr2, null, sFPoint2, sFSize2, ((SFGuiDarkfall)kbr2).awvy, "");
        this.aal(this.cvfg);
        this.cvfh = new SFComponentText(kbr2, null, new SFPoint(0, 64), new SFSize(564, 32), ((SFGuiDarkfall)kbr2).awvy, "");
        this.aal(this.cvfh);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.cvfi = new nkq(this.axfv.axkk, false);
        this.cvfi.slb().aaa(true, this.cvfl);
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.cvfi.slb().aaa(false, this.cvfl);
        if (this.cvfi.sla()) {
            this.cvfi.slc();
        }
        this.cvfi = null;
        this.bal(false);
    }

    void aad(SFDuelMemberStatus sFDuelMemberStatus) {
        SFColorRGBA sFColorRGBA;
        this.atiy = sFDuelMemberStatus;
        switch (this.atiy) {
            case READY: {
                sFColorRGBA = this.atip;
                break;
            }
            case NOT_READY: {
                sFColorRGBA = this.atiq;
                break;
            }
            case FIGHTING: {
                sFColorRGBA = this.atir;
                break;
            }
            case KNOCKED_OUT: {
                sFColorRGBA = this.atis;
                this.cvfh.bdx(new nmc("DUEL_HUD_ELIMINATED").fjh());
                if (this.cvfi == null || !this.cvfi.sla()) break;
                this.cvfi.slc();
                break;
            }
            default: {
                sFColorRGBA = this.atiq;
            }
        }
        this.atix.abw(sFColorRGBA);
    }

    private void bal(boolean bl) {
        jnc jnc2 = ((SFGuiDarkfall)this.axfv).mfz().aohf;
        jnc2.oiu().aaa(bl, this.atiz);
        jnc2.oir().aaa(bl, this.atha);
        jnc2.ois().aaa(bl, this.atja);
        jnc2.oic().aaa(bl, this.cvfm);
    }
}

