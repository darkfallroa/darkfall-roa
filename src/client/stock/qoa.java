// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qoa
extends kay {
    private kvo axhh;
    private kvo cfyj;
    private SFComponentText cgap;
    private SFComponentText cghh;
    private SFComponentText cghi;
    private SFComponentText cgau;
    private SFComponentText cghj;
    public SFGUID cgav;
    private boolean hovered;
    private boolean cfyk;
    final /* synthetic */ SFComponentClanRoster cghk;

    public qoa(SFComponentClanRoster sFComponentClanRoster, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cghk = sFComponentClanRoster;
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
        this.cgap = this.aaa(0.0f, 0.3f, sFComponentClanRoster.cgeu);
        this.cghh = this.aaa(0.3f, 0.18f, sFComponentClanRoster.cget);
        this.cghi = this.aaa(0.48f, 0.22f, sFComponentClanRoster.cget);
        this.cgau = this.aaa(0.7f, 0.13f, sFComponentClanRoster.cget);
        this.cghj = this.aaa(0.83f, 0.17f, sFComponentClanRoster.cget);
    }

    private SFComponentText aaa(float f, float f2, kwy kwy2) {
        SFComponentText sFComponentText = new SFComponentText(this.cghk.cgdq, "text", new SFPoint((int)((float)this.ovt() * f), 0), new SFSize((int)((float)this.ovt() * f2), this.ovu()), kwy2, "");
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
        this.cghh.bdx(SFClanAccessLevelType.getValueByOrdinal(jjm2.nyi()).getAccessLevelNameUtterance().fjh());
        this.cghi.bdx(this.cghk.aaa(jjm2.ayk(), false));
        this.cgau.ous();
        this.cgau = this.aaa(0.7f, 0.13f, jjm2.bla() ? this.cghk.cgfa : this.cghk.cgfb);
        this.cgau.bdx(jjm2.bla() ? nfb.bsaj.fjh() : nfb.bsak.fjh());
        this.cghj.bdx(jjm2.bla() ? "-" : (jjm2.nyj() <= 0L ? "" : this.cghk.acy(jjm2.nyj())));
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
        this.aaa(this.cgap, 0.0f, 0.3f);
        this.aaa(this.cghh, 0.3f, 0.18f);
        this.aaa(this.cghi, 0.48f, 0.22f);
        this.aaa(this.cgau, 0.7f, 0.13f);
        this.aaa(this.cghj, 0.83f, 0.17f);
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
        this.cghk.bqd(this.cgav);
    }
}

