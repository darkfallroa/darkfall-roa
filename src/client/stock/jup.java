// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jup
extends hpd {
    private iia avxq;
    private SFComponentText avxr;
    private SFControlButton avxs;
    private hus avxt;
    private koz avxu;
    private HotbarEntry avxv;
    lmi avxw;
    hla avxx;
    private final ndk avxy = new juq(this);

    public jup(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "HOTBAR_ENTRY_OPTION", 284, null);
    }

    public jup(SFGuiDarkfall sFGuiDarkfall, int n) {
        super(sFGuiDarkfall, null, "HOTBAR_ENTRY_OPTION", n, null);
    }

    @Override
    protected hus mfr() {
        hvf hvf2 = this.amlx.anpi;
        hpi hpi2 = new hpi(this);
        SFSize sFSize = this.amlx.annr.anhz;
        SFPoint sFPoint = this.amlx.aae(this.amlx.annr.anhy, sFSize);
        this.avxt = new hus(this.amlx, null, sFPoint, sFSize, hvf2, new ked(this.amlx.annr.ania, this.amlx.annr.anib), new hvc(nfb.bqnn), new kec(hpi2), new hvd(true), new hva(this.cxe(256)));
        this.avxu = new koz((kbr)this.amlx, null, SFPoint.ZERO, this.avxt.pcy(), this.amlx.axaw, false, false, false, false, (ndk)hpi2, null);
        this.avxt.aaz(this.avxu);
        int n = 245;
        this.avxs = new lfr((kbr)this.amlx, null, new SFPoint(32, n), new SFSize(75, 32), SFControlButton$Mode.Click, this.amlx.awyx, "Set Bind");
        this.avxu.aal(this.avxs);
        this.avxr = new SFComponentText(this.amlx, null, new SFPoint(115, n), new SFSize(this.amlx.annr.anhz.W - 120, 32), this.amlx.awvu, String.valueOf(""));
        this.avxu.aal(this.avxr);
        this.avxs.pti().aaa(true, this.avxy);
        kai kai2 = new kai(this.avxu, ((SFGuiManagerDarkfall)this.amlx.bcbv).aogg.avcp, true);
        this.avxu.aaa(kai2);
        hmh hmh2 = new hmh(this.amlx, null, SFPoint.ZERO, 400, (SFDocumentHotbarEntryOptions)kai2.ouh());
        jur jur2 = new jur(this);
        this.avxx = new hla(this.amlx, null, this.avxt.pcx(), this.avxt.pcy(), SFGuiDarkfall.anuk, lll.bdbj, jur2);
        this.avxu.aaa(hmh2);
        return this.avxt;
    }

    public void aad(HotbarEntry hotbarEntry) {
        if (hotbarEntry == null) {
            return;
        }
        hmh hmh2 = (hmh)((koz)this.mfl().pcu()).pky();
        if (this.avxq != null && this.avxq.ouu()) {
            this.avxq.ous();
            hmh2.bal(false);
        }
        hmh2.aab(hotbarEntry);
        this.avxq = this.aae(hotbarEntry);
        hmh2.aal(this.avxq);
        hus hus2 = this.mfl();
        if (hus2 != null) {
            hus2.aah(new nmc("Hotbar " + (hotbarEntry.auhs + 1) + " Slot " + (hotbarEntry.auhr + 1) + " Options"));
            hus2.mox();
        }
        this.avxv = hotbarEntry;
        this.orr();
    }

    public hla orq() {
        return this.avxx;
    }

    public void aab(hrv hrv2, int n) {
        hmh hmh2 = (hmh)((koz)this.mfl().pcu()).pky();
        hmh2.aaa(hrv2, n);
    }

    iia aae(HotbarEntry hotbarEntry) {
        int n = hotbarEntry.nzr() == HotbarEntry$EntryMode.HANDER_SHIELD ? 0 : 1;
        return new iia(this.amlx, null, new SFPoint(this.amlx.axau.aznh.X, 285), hotbarEntry, this, n, false);
    }

    public void aaf(HotbarEntry hotbarEntry) {
        if (this.avxq != null && this.avxq.ouu()) {
            this.avxq.ous();
        }
        this.avxq = this.aae(hotbarEntry);
        hmh hmh2 = (hmh)((koz)this.mfl().pcu()).pky();
        hmh2.aaa(hotbarEntry);
        hmh2.aal(this.avxq);
    }

    public void imx() {
        if (this.mfm() && this.avxv != null) {
            HotbarEntry hotbarEntry = (HotbarEntry)((SFGuiManagerDarkfall)this.amlx.bcbv).aogg.afw(this.avxv.auhr, this.avxv.auhs);
            if (hotbarEntry != null && hotbarEntry.nym() != null) {
                this.aad(hotbarEntry);
            } else {
                this.mfp();
            }
        }
    }

    public void orr() {
        if (this.avxv != null) {
            lml lml2 = lll.bdch[this.avxv.auhs][this.avxv.auhr];
            this.avxw = lml2;
            lmn lmn2 = SFGuiDarkfall.anuk.aaj(lml2);
            if (lmn2 != null) {
                nlg nlg2 = lmn2.qgx();
                this.avxr.bdx("Current Bind: " + nlg2.fjh());
            }
        }
    }
}

