// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentVitalstats$NamePosition;
import spenefett.gui.darkfall.components.SFComponentVitalstats$OptionType;
import spenefett.gui.darkfall.components.SFComponentVitalstats$TextType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class SFComponentVitalstats
extends kuh {
    private static final int atbw = 4;
    private static final int atbx = 4;
    private static final int atby = 5;
    private static final int atbz = 5;
    private static final int atca = 5;
    private static final float atcb = 0.75f;
    private final ndk atcc = new jax(this);
    private final ndk atcd = new jay(this);
    public boolean Initialized;
    protected final SFComponentText atce;
    protected final SFComponentText atcf;
    protected final SFComponentText atcg;
    protected final SFComponentText atch;
    protected final SFComponentText atci;
    protected final iuk atcj;
    protected final iuk atck;
    protected final iuk atcl;
    protected final iue atcm;
    private static final int cuxm = 5;
    private final kwy cuxn;
    private final kwy cuxo;

    public SFComponentVitalstats(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anql);
        this.cuxn = new kxa(this.nrp().awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cuxo = new kxa(this.nrp().awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.atce = this.aaa(this.axfv, null, this.aac(sFGuiDarkfall.annr.amyb, sFGuiDarkfall.annr.amyc), sFGuiDarkfall.annr.amyc, this.nrp().awuf, "");
        this.atcj = new iuk(sFGuiDarkfall, null, this.aac(sFGuiDarkfall.annr.amyd, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().anod, 0.0f, 10.0f, 5.0f, nfb.bqso);
        this.aal(this.atcj);
        this.atcf = this.aaa(this.axfv, null, this.aac(sFGuiDarkfall.annr.amyd, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().awuf, "");
        this.aal(this.atcf);
        this.atck = new iuk(sFGuiDarkfall, null, this.aac(sFGuiDarkfall.annr.amye, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().anoe, 0.0f, 10.0f, 5.0f, nfb.bqsp);
        this.aal(this.atck);
        this.atcg = this.aaa(this.axfv, null, this.aac(sFGuiDarkfall.annr.amye, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().awuf, "");
        this.aal(this.atcg);
        this.atcl = new iuk(sFGuiDarkfall, null, this.aac(sFGuiDarkfall.annr.amyf, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().anof, 0.0f, 10.0f, 5.0f, nfb.bqsq);
        this.aal(this.atcl);
        this.atch = this.aaa(this.axfv, null, this.aac(sFGuiDarkfall.annr.amyf, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().awuf, "");
        this.aal(this.atch);
        this.atcm = new iue(sFGuiDarkfall, null, this.aac(sFGuiDarkfall.annr.amyg, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().anoi, nfb.bqsr);
        this.atcm.abh(-1000.0f, 1000.0f);
        this.aal(this.atcm);
        this.atci = this.aaa(this.axfv, null, this.aac(sFGuiDarkfall.annr.amyg, sFGuiDarkfall.annr.amyk), sFGuiDarkfall.annr.amyk, this.nrp().awuf, "");
        this.aal(this.atci);
        this.aal(this.atce);
    }

    private SFComponentText aaa(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kwy kwy2, String string2) {
        return new seb(this, kbr2, string, sFPoint, sFSize, kwy2, string2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.nrt();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        return this.axfv.axla;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        this.nrx().mpg();
    }

    protected final SFGuiDarkfall nrp() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nrq() {
        return this.nrp().mfz();
    }

    public final void nrr() {
        assert (this.Initialized);
        SFManagerForCharacter sFManagerForCharacter = this.nrq().aofz;
        this.aab(sFManagerForCharacter);
        this.aaa(sFManagerForCharacter);
    }

    protected void aaa(SFManagerForCharacter sFManagerForCharacter) {
    }

    protected void aab(SFManagerForCharacter sFManagerForCharacter) {
    }

    public final void nrs() {
        Object object;
        SFSize sFSize = this.ovl();
        int n = sFSize.W - 10;
        int n2 = sFSize.H - 5;
        n2 -= this.yjm() ? this.nrp().annr.amyc.H : 0;
        int n3 = 0;
        iuk iuk2 = this.nrw();
        for (Object object2 : this.oxp()) {
            if (!(object2 instanceof iuk) || ((SFComponent)object2).ovr()) continue;
            ++n3;
            n2 -= object2 == iuk2 ? 0 : 4;
        }
        if (n3 == 0) {
            if (!this.atce.ovr()) {
                this.atce.aaj(0, 0, sFSize.W, this.nrp().annr.amyc.H);
                object = (hus)this.ovj();
                ((SFComponent)object).aak(((hus)object).axtj);
                return;
            }
        } else {
            n2 /= n3;
        }
        if ((float)n2 < (float)this.nrp().annr.amyc.H * 0.75f) {
            this.atcf.bew(true);
            this.atcg.bew(true);
            this.atch.bew(true);
            this.atci.bew(true);
        } else {
            object = this.nry();
            this.atcf.bew(((hop)object).meq().sss() == SFComponentVitalstats$TextType.Blank || !((hop)object).mem().sse());
            this.atcg.bew(((hop)object).mer().sss() == SFComponentVitalstats$TextType.Blank || !((hop)object).men().sse());
            this.atch.bew(((hop)object).mes().sss() == SFComponentVitalstats$TextType.Blank || !((hop)object).meo().sse());
            this.atci.bew(((hop)object).met().sss() == SFComponentVitalstats$TextType.Blank || !((hop)object).mep().sse());
        }
        this.atcj.agu(n, n2);
        this.atck.agu(n, n2);
        this.atcl.agu(n, n2);
        this.atcm.agu(n, n2);
        this.atce.aaj(0, 0, sFSize.W, this.nrp().annr.amyc.H);
        int n4 = this.yjm() ? this.nrp().annr.amyc.H : 5;
        for (SFComponent sFComponent : this.oxp()) {
            if (!(sFComponent instanceof iuk) || sFComponent.ovr()) continue;
            sFComponent.ahl(5, n4);
            if (sFComponent instanceof iue) continue;
            n4 += sFComponent.ovu() + (this.aaf(sFComponent) ? 4 : 4);
        }
        this.nrv();
    }

    protected String aaa(SFComponentVitalstats$OptionType sFComponentVitalstats$OptionType, SFComponentVitalstats$TextType sFComponentVitalstats$TextType, SFManagerForCharacter sFManagerForCharacter) {
        float f = 1.0f;
        float f2 = 1.0f;
        switch (sFComponentVitalstats$OptionType.ordinal()) {
            case 0: {
                return sFManagerForCharacter.obq();
            }
            case 1: {
                f = sFManagerForCharacter.obw();
                f2 = sFManagerForCharacter.obx();
                break;
            }
            case 2: {
                f = sFManagerForCharacter.oby();
                f2 = sFManagerForCharacter.oca();
                break;
            }
            case 3: {
                f = sFManagerForCharacter.ocb();
                f2 = sFManagerForCharacter.occ();
                break;
            }
            case 4: {
                f = sFManagerForCharacter.oce();
                f2 = 1000.0f;
                if (sFComponentVitalstats$TextType != SFComponentVitalstats$TextType.Full && sFComponentVitalstats$TextType != SFComponentVitalstats$TextType.StateOnly) break;
                return this.aaa(f, f2, SFDarkfallConstants$PvpFlag.getFlag(sFManagerForCharacter.obz()), sFManagerForCharacter.ocg(), sFComponentVitalstats$TextType == SFComponentVitalstats$TextType.Full);
            }
            case 6: {
                f = sFManagerForCharacter.obr();
                f2 = sFManagerForCharacter.obs();
                break;
            }
            case 7: {
                break;
            }
            case 5: {
                return sFManagerForCharacter.obv();
            }
        }
        return this.aaa(f, f2, sFComponentVitalstats$TextType);
    }

    protected String aaa(float f, float f2, SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag, boolean bl, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(sFDarkfallConstants$PvpFlag.isLawless() ? nfb.cxwa.fjh() : nfb.cxvz.fjh());
        if (bl2) {
            stringBuilder.append(' ');
            stringBuilder.append((int)f);
            stringBuilder.append(" / ");
            stringBuilder.append((int)f2);
        }
        if (bl && !sFDarkfallConstants$PvpFlag.isLawless()) {
            stringBuilder.append(' ');
            stringBuilder.append(nfb.cxwb.fjh());
        }
        return stringBuilder.toString();
    }

    protected String aaa(float f, float f2, SFComponentVitalstats$TextType sFComponentVitalstats$TextType) {
        float f3 = f2 == 0.0f ? 0.0f : f / f2 * 100.0f;
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
        StringBuilder stringBuilder = new StringBuilder();
        switch (sFComponentVitalstats$TextType.ordinal()) {
            case 0: {
                return "";
            }
            case 1: 
            case 6: {
                stringBuilder.append((int)f);
                break;
            }
            case 2: {
                stringBuilder.append(decimalFormat.format(f3));
                stringBuilder.append("%");
                break;
            }
            case 3: {
                stringBuilder.append((int)f);
                stringBuilder.append(" (");
                stringBuilder.append((int)f3);
                stringBuilder.append("%)");
                break;
            }
            case 4: 
            case 5: {
                stringBuilder.append((int)f);
                stringBuilder.append(" / ");
                stringBuilder.append((int)f2);
                break;
            }
        }
        return stringBuilder.toString();
    }

    public void nrt() {
    }

    private void nru() {
        int n;
        int n2;
        Object object;
        ArrayList<SFComponentText> arrayList = new ArrayList<SFComponentText>(this.oxp());
        arrayList.remove(this.atce);
        arrayList.add(0, this.atce);
        int n3 = arrayList.size();
        int n4 = Integer.MAX_VALUE;
        int n5 = Integer.MAX_VALUE;
        int n6 = Integer.MIN_VALUE;
        int n7 = Integer.MIN_VALUE;
        int n8 = this.nrp().annr.amyc.H;
        int n9 = 0;
        int n10 = 5;
        boolean bl = false;
        SFComponent sFComponent = this.ads(arrayList);
        int n11 = sFComponent != null ? sFComponent.ovt() : 0;
        this.atce.aai(new SFRectangle(0, 0, n11, this.nrp().annr.amyc.H));
        for (int i = 0; i < n3; ++i) {
            int n12;
            object = (SFComponent)arrayList.get(i);
            if (object instanceof SFComponentText && object != this.atce || object == this.atce && (!this.nry().mel().sse() || this.yjl()) || ((SFComponent)object).ovr() || object == this.psi()) continue;
            n2 = ((SFComponent)object).ovt();
            n = ((SFComponent)object).ovu();
            if (this.aaf((SFComponent)object) && n < n8) {
                n = n8;
            }
            if (!bl && !this.yjm() && object instanceof iuk) {
                n9 += 5;
                bl = true;
            }
            if (n2 < n11) {
                ((SFComponent)object).ahl(n10 += (n11 - n2) / 2, n9);
                n10 = 5;
            } else {
                ((SFComponent)object).ahl(n10, n9);
            }
            n9 += n;
            if (object instanceof iuk) {
                n12 = 4;
                if (i < n3 - 1) {
                    SFComponent sFComponent2;
                    int n13 = i;
                    do {
                        sFComponent2 = (SFComponent)arrayList.get(n13 + 1);
                    } while (++n13 < n3 - 1 && !(sFComponent2 instanceof iuk));
                    if (sFComponent2 instanceof iuk && !this.aaf(sFComponent2) && sFComponent2.ovu() < n8 / 2) {
                        n12 = 4;
                    }
                }
                n9 += n12;
            }
            n12 = ((SFComponent)object).ovn();
            int n14 = ((SFComponent)object).ovo();
            n4 = Math.min(n12, n4);
            n5 = Math.min(n14, n5);
            n6 = Math.max(n12 + n2, n6);
            n7 = Math.max(n14 + n, n7);
        }
        SFPoint sFPoint = new SFPoint(n4, 0);
        object = new SFPoint(0, n5);
        n2 = sFPoint.distanceLength(new SFPoint(n6, 0));
        n = ((SFPoint)object).distanceLength(new SFPoint(0, n7));
        this.ahm(n2 + 10, n + 5 + (bl ? 5 : 0));
        this.atce.aaj(0, 0, n2, this.nrp().annr.amyc.H);
        this.nrv();
        this.nrx().mox();
    }

    protected void nrv() {
        boolean bl = this.yjl();
        this.atcf.aab(bl ? this.cuxo : this.nrp().awuf);
        SFRectangle sFRectangle = this.aaa(this.atcj);
        if (sFRectangle != null) {
            this.atcf.aai(bl ? SFComponentVitalstats.aaz(sFRectangle) : sFRectangle);
        } else {
            this.atcf.bew(true);
        }
        this.atce.aab(bl ? this.cuxn : this.nrp().awuf);
        if (bl) {
            SFRectangle sFRectangle2 = this.atcj.ovv();
            int n = this.nrp().annr.amyc.H;
            if (sFRectangle2.H < n) {
                sFRectangle2.H = n;
            }
            this.atce.aai(SFComponentVitalstats.aaz(sFRectangle2));
        }
        if ((sFRectangle = this.aaa(this.atck)) != null) {
            this.atcg.aai(sFRectangle);
        } else {
            this.atcg.bew(true);
        }
        sFRectangle = this.aaa(this.atcl);
        if (sFRectangle != null) {
            this.atch.aai(sFRectangle);
        } else {
            this.atch.bew(true);
        }
        sFRectangle = this.aaa(this.atcm);
        if (sFRectangle != null) {
            this.atci.aai(sFRectangle);
        } else {
            this.atci.bew(true);
        }
    }

    protected final boolean yjl() {
        return !this.atce.ovr() && !this.atcj.ovr() && this.nry().xtk().sss() == SFComponentVitalstats$NamePosition.InsideHealthBar;
    }

    protected final boolean yjm() {
        return !this.atce.ovr() && !this.yjl();
    }

    private static SFRectangle aaz(SFRectangle sFRectangle) {
        return new SFRectangle(sFRectangle.X + 5, sFRectangle.Y, Math.max(1, sFRectangle.W - 10), sFRectangle.H);
    }

    private SFRectangle aaa(iuk iuk2) {
        int n = this.nrp().annr.amyc.H;
        if (this.aaf(iuk2)) {
            SFRectangle sFRectangle = iuk2.ovv();
            if (sFRectangle.H < n) {
                sFRectangle.H = n;
            }
            return sFRectangle;
        }
        return null;
    }

    private iuk nrw() {
        iuk iuk2 = null;
        for (SFComponent sFComponent : this.oxp()) {
            if (!(sFComponent instanceof iuk) || sFComponent.ovr()) continue;
            iuk2 = (iuk)sFComponent;
        }
        return iuk2;
    }

    private boolean aaf(SFComponent sFComponent) {
        if (sFComponent == this.atcj) {
            return this.nry().meq().sss() != SFComponentVitalstats$TextType.Blank;
        }
        if (sFComponent == this.atck) {
            return this.nry().mer().sss() != SFComponentVitalstats$TextType.Blank;
        }
        if (sFComponent == this.atcl) {
            return this.nry().mes().sss() != SFComponentVitalstats$TextType.Blank;
        }
        if (sFComponent == this.atcm) {
            return this.nry().met().sss() != SFComponentVitalstats$TextType.Blank;
        }
        return false;
    }

    private SFComponent ads(List list) {
        SFComponent sFComponent = null;
        int n = Integer.MIN_VALUE;
        for (SFComponent sFComponent2 : list) {
            int n2;
            if (sFComponent2 instanceof SFComponentText && sFComponent2 != this.atce || sFComponent2 == this.atce && (!this.nry().mel().sse() || this.yjl()) || sFComponent2.ovr() || sFComponent2 == this.psi() || (n2 = sFComponent2.ovt()) <= n) continue;
            n = n2;
            sFComponent = sFComponent2;
        }
        return sFComponent;
    }

    private hus nrx() {
        return (hus)this.ovj();
    }

    protected SFPoint aac(SFPoint sFPoint, SFSize sFSize) {
        return new SFPoint(sFPoint.X - sFSize.W / 2, sFPoint.Y - sFSize.H / 2);
    }

    protected hop nry() {
        return this.nrp().anvb.mcy();
    }

    protected hop nrz() {
        return this.nrp().anvb.mcz();
    }

    private void bal(boolean bl) {
        this.nrq().aofz.oar().aaa(bl, this.atcc);
        this.nrp().anvb.mcy().sqw().aaa(bl, this.atcd);
        this.nrp().anvb.mcz().sqw().aaa(bl, this.atcd);
        this.nry().sqw().aaa(bl, this.atcd);
    }
}

