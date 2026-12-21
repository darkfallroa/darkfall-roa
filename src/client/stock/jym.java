// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFDocumentWeaponBarEntryOptions;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jym
extends hpd {
    private SFComponentText avxr;
    private SFControlButton avxs;
    private hus avxt;
    private koz avxu;
    private jrc awfj;
    lmi avxw;
    hla avxx;
    private final ndk awfk = new jyn(this);

    public jym(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "WEAPON_BAR_ENTRY_OPTION", 284, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anid;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anic, sFSize);
        this.avxt = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.anie, this.amlx.annr.anif), new hvc(nfb.bqno), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        this.avxu = new koz((kbr)this.amlx, null, SFPoint.ZERO, this.avxt.pcy(), this.amlx.axaw, false, false, false, false, (ndk)hpi2, null);
        this.avxt.aaz(this.avxu);
        int n = 248;
        this.avxs = new lfr((kbr)this.amlx, null, new SFPoint(32, n), new SFSize(75, 32), SFControlButton$Mode.Click, this.amlx.awyx, nfb.brtx.fjh());
        this.avxu.aal(this.avxs);
        this.avxr = new SFComponentText(this.amlx, null, new SFPoint(115, n), new SFSize(250, 32), this.amlx.awwb, String.valueOf(""));
        this.avxu.aal(this.avxr);
        this.avxs.pti().aaa(true, this.awfk);
        kai kai2 = new kai(this.avxu, ((SFGuiManagerDarkfall)this.amlx.bcbv).aogh.avpc, true);
        this.avxu.aaa(kai2);
        hnl hnl2 = new hnl(this.amlx, null, SFPoint.ZERO, (SFDocumentWeaponBarEntryOptions)kai2.ouh());
        jyo jyo2 = new jyo(this);
        this.avxx = new hla(this.amlx, null, this.avxt.pcx(), this.avxt.pcy(), SFGuiDarkfall.anuk, lll.bdbj, jyo2);
        this.avxu.aaa(hnl2);
        return this.avxt;
    }

    public void aaf(jrc jrc2) {
        if (jrc2 == null) {
            return;
        }
        hnl hnl2 = (hnl)((koz)this.mfl().pcu()).pky();
        hnl2.aaa(jrc2);
        hus hus2 = this.mfl();
        if (hus2 != null) {
            hus2.aah(nfb.brun.aad(new nls(jrc2.avpw + 1)));
            hus2.mox();
        }
        this.awfj = jrc2;
        this.orr();
    }

    public void imx() {
        if (this.mfm() && this.awfj != null) {
            this.mfp();
            jrc jrc2 = (jrc)((SFGuiManagerDarkfall)this.amlx.bcbv).aogh.afw(this.awfj.avpv, this.awfj.avpw);
            if (jrc2 != null && jrc2.nym() != null) {
                this.mfo();
                this.aaf(jrc2);
            }
        }
    }

    public void orr() {
        if (this.awfj != null) {
            lml lml2 = lll.bdcj[this.awfj.avpw][this.awfj.avpv];
            this.avxw = lml2;
            lmn lmn2 = SFGuiDarkfall.anuk.aaj(lml2);
            if (lmn2 != null) {
                nlg nlg2 = lmn2.qgx();
                this.avxr.bdx(nfb.brtz.aad(nlg2).fjh());
            } else {
                this.avxr.bdx(nfb.brty.fjh());
            }
        }
    }
}

