// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentClanManagement;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qmv
extends kay {
    private kvo axhh;
    private kvo cfyj;
    private SFComponentText cgap;
    private SFComponentText axwd;
    private SFComponentText cgbu;
    private SFComponentText cfww;
    public SFGUID cgav;
    private boolean hovered;
    private boolean cfyk;
    final /* synthetic */ SFComponentClanManagement cgbv;

    public qmv(SFComponentClanManagement sFComponentClanManagement, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cgbv = sFComponentClanManagement;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.hovered = false;
        this.cfyk = false;
        this.axhh = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.axhh);
        this.axhh.abw(sjj.cwcl);
        this.axhh.bew(true);
        this.cfyj = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
        this.aal(this.cfyj);
        this.cfyj.abw(sjj.cwbu);
        this.cgap = this.aaa(0.0f, 0.35f, sFComponentClanManagement.cgbg);
        this.axwd = this.aaa(0.35f, 0.25f, sFComponentClanManagement.azen);
        this.cgbu = this.aaa(0.6f, 0.2f, sFComponentClanManagement.azen);
        this.cfww = this.aaa(0.8f, 0.2f, sFComponentClanManagement.azen);
    }

    private SFComponentText aaa(float f, float f2, kwy kwy2) {
        SFComponentText sFComponentText = new SFComponentText(this.cgbv.anzq, "text", new SFPoint((int)((float)this.ovt() * f), 0), new SFSize((int)((float)this.ovt() * f2), this.ovu()), kwy2, "");
        this.aal(sFComponentText);
        return sFComponentText;
    }

    public void ejs(int n) {
        this.ddw(n);
        this.moy();
    }

    public void aaa(jjm jjm2) {
        this.cgav = jjm2.kul();
        this.cgap.bdx(jjm2.euy());
        this.axwd.bdx(SFDarkfallConstants.aal(jjm2.getRace()));
        String string = SFDarkfallConstants.aav(jjm2.getGender()) != null ? SFDarkfallConstants.aav(jjm2.getGender()).fjh() : "";
        this.cgbu.bdx(string);
        this.cfww.bdx(String.valueOf(jjm2.aqf()));
        Integer n = this.cgbv.bqh(this.cgav);
        kwy kwy2 = n == null ? this.cgbv.cgbg : (n.intValue() == SFClanMemberOperations.MemberJoin.ordinal() ? this.cgbv.cgbl : this.cgbv.cgbm);
        String string2 = this.cgap.pqo();
        this.cgap.ous();
        this.cgap = this.aaa(0.0f, 0.35f, kwy2);
        this.cgap.bdx(string2);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.moy();
    }

    void moy() {
        this.axhh.aak(this.ovl());
        this.cfyj.ddv(this.ovu() - 1);
        this.cfyj.ddw(this.ovt());
        this.aaa(this.cgap, 0.0f, 0.35f);
        this.aaa(this.axwd, 0.35f, 0.25f);
        this.aaa(this.cgbu, 0.6f, 0.2f);
        this.aaa(this.cfww, 0.8f, 0.2f);
    }

    private void aaa(SFComponentText sFComponentText, float f, float f2) {
        if (sFComponentText == null) {
            return;
        }
        sFComponentText.ddu((int)((float)this.ovt() * f));
        sFComponentText.ddw((int)((float)this.ovt() * f2));
    }

    public void aap(boolean bl) {
        this.cfyk = bl;
        this.vcm();
    }

    private void vcm() {
        if (this.cfyk) {
            this.axhh.abw(sjj.cwck);
            this.axhh.bew(false);
        } else if (this.hovered) {
            this.axhh.abw(sjj.cwcl);
            this.axhh.bew(false);
        } else {
            this.axhh.bew(true);
        }
    }

    @Override
    public void mug() {
        super.mug();
        this.hovered = true;
        this.vcm();
    }

    @Override
    public void muh() {
        super.muh();
        this.hovered = false;
        this.vcm();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.cgbv.bqd(this.cgav);
    }
}

