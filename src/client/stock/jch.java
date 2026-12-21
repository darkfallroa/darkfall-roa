// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jch
extends kay {
    private static final nkh athr = new nkh(32, 32, "gui/duel/not_ready.dds");
    private static final nkh aths = new nkh(32, 32, "gui/duel/ready.dds");
    private static final nkh atht = new nkh(32, 32, "gui/skills/misc_gank.dds");
    private final nlg athu;
    private int gof;
    private SFDuelMemberStatus dxl;
    private final SFComponentText athv;
    private final kvo athw;
    private final kvo athx;

    public jch(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, brc brc2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.gof = brc2.cav();
        this.athu = new nly(brc2.euy());
        this.dxl = brc2.euz();
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(brc2.getResourceType());
        nkh nkh2 = new nkh(32, 32, njb2.sav());
        this.athx = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(1, (this.ovu() - 32) / 2), new SFSize(32, 32), nkh2);
        this.aal(this.athx);
        int n = this.athx.ovn() + this.athx.ovt() + 4;
        SFSize sFSize2 = new SFSize(32, 32);
        this.athv = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 0), this.ovl().dyd(n + sFSize2.W), sFGuiDarkfall.awwb, this.athu.fjh());
        this.aal(this.athv);
        this.athw = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - sFSize2.W, (this.ovu() - sFSize2.H) / 2), sFSize2, nkh.btxu);
        this.aal(this.athw);
        this.aab(this.dxl);
        this.nss();
    }

    private void nss() {
        this.athw.bew(!bqx.axf(this.gof));
    }

    public void aab(SFDuelMemberStatus sFDuelMemberStatus) {
        this.dxl = sFDuelMemberStatus;
        this.athw.aag(this.aac(sFDuelMemberStatus));
    }

    private nkh aac(SFDuelMemberStatus sFDuelMemberStatus) {
        switch (sFDuelMemberStatus) {
            case READY: {
                return aths;
            }
            case NOT_READY: {
                return athr;
            }
            case FIGHTING: {
                return ((SFGuiDarkfall)this.axfv).annr.amtb;
            }
            case KNOCKED_OUT: {
                return atht;
            }
        }
        return nkh.btxu;
    }

    public SFDuelMemberStatus euz() {
        return this.dxl;
    }

    public int cav() {
        return this.gof;
    }

    public void als(int n) {
        this.gof = n;
    }

    public nlg nmt() {
        return this.athu;
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = this.athx.ovn() + this.athx.ovt() + 4;
        SFSize sFSize = new SFSize(this.ovu(), this.ovu());
        this.athv.ddw(this.ovt() - (n + sFSize.W));
        this.athw.ddu(this.ovt() - sFSize.W);
    }

    public void dbg(int n) {
        this.gof = n;
        this.nss();
    }
}

