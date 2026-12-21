// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kqu
extends kay {
    private SFGuiDarkfall anzq;
    private Boolean azrq;
    private SFComponentText axwa;
    private SFComponentText azrr;
    private SFComponentText azrs;
    private nje ajoj;
    private lez azrt;
    private kvo azru;
    private kvo apax;
    private kvo apay;
    private final ndk azrv = new kqv(this);

    public kqu(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize, nje nje2, Boolean bl) {
        super(sFGuiDarkfall, "Slot Component", sFPoint, sFSize);
        this.anzq = sFGuiDarkfall;
        this.azrq = bl;
        this.ajoj = nje2;
        this.cpz();
        this.ora();
        this.bal(true);
        this.azrt.bgn(bl);
    }

    private void cpz() {
        String string = "gui/border/white_border.dds";
        int n = this.ovt();
        int n2 = this.ovu();
        this.axwa = this.aaa(80, 5, n, 24, SFComponentText$ALIGNMENT_X.LEFT);
        this.azrr = this.aab(n - 75, 5, 300, 24, SFComponentText$ALIGNMENT_X.RIGHT);
        this.azrt = this.aap(n - 50, 30, 100, 30);
        this.azrs = this.aao(80, 23, n - 140, 24);
        this.azru = this.aab(SFPoint.ZERO, this.ajoj.fja());
        this.apax = this.aaa(0, 0, n, 1, this.bdo(string));
        this.apay = this.aaa(0, n2 - 1, n, 1, this.bdo(string));
        this.azrt.bgn(this.azrq);
        this.aab(this.apax);
        this.aab(this.apay);
        this.aak(new SFSize(n, this.azru.ovt()));
    }

    private void ora() {
        this.aal(this.azrr);
        this.aal(this.axwa);
        this.aal(this.azru);
        this.aal(this.azrt);
        this.aal(this.apax);
        this.aal(this.azrs);
        this.aal(this.apay);
    }

    private SFComponentText aaa(int n, int n2, int n3, int n4, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        return this.aaa(n, n2, n3, n4, this.aaa(this.ajoj.sjo(), sFComponentText$ALIGNMENT_X), this.ajoj.getNameUtterance().fjh());
    }

    private SFComponentText aab(int n, int n2, int n3, int n4, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        return this.aaa(n, n2, n3, n4, this.aaa(this.ajoj.sjo(), sFComponentText$ALIGNMENT_X), this.ajoj.sjo());
    }

    private SFComponentText aaa(int n, int n2, int n3, int n4, kwy kwy2, String string) {
        return new SFComponentText(this.anzq, "", new SFPoint(n, n2), new SFSize(n3, n4), kwy2, string);
    }

    private SFComponentText aao(int n, int n2, int n3, int n4) {
        return new SFComponentText(this.anzq, "", new SFPoint(n, n2), new SFSize(n3, n4), this.anzq.awts, this.ajoj.getDescription());
    }

    public void aab(kvo kvo2) {
        this.aaa(kvo2, 100, 100, 100);
    }

    public void aaa(kvo kvo2, int n, int n2, int n3) {
        kvo2.abw(new SFColorRGBA(new Color(n, n2, n3)));
    }

    public nkh bdo(String string) {
        return new nkh(4, 4, string);
    }

    public kvo aaa(SFPoint sFPoint, int n, int n2, nkh nkh2) {
        return this.aaa(sFPoint, new SFSize(n, n2), nkh2);
    }

    public kvo aaa(int n, int n2, SFSize sFSize, nkh nkh2) {
        return this.aaa(new SFPoint(n, n2), null, nkh2);
    }

    public kvo aab(SFPoint sFPoint, nkh nkh2) {
        return this.aaa(sFPoint, null, nkh2);
    }

    public kvo aaa(SFSize sFSize, nkh nkh2) {
        return this.aaa(SFPoint.ZERO, sFSize, nkh2);
    }

    public kvo aaa(int n, int n2, int n3, int n4, nkh nkh2) {
        return this.aaa(new SFPoint(n, n2), new SFSize(n3, n4), nkh2);
    }

    public kvo aaa(SFPoint sFPoint, SFSize sFSize, nkh nkh2) {
        return new kvo((kbr)this.anzq, "", sFPoint, sFSize, nkh2);
    }

    private lez aap(int n, int n2, int n3, int n4) {
        return new lez((kbr)this.anzq, "", new SFPoint(n, n2), new SFSize(n3, n4), this.anzq.awys, "");
    }

    public void bal(boolean bl) {
        this.azrt.pti().aaa(bl, this.azrv);
    }

    void plm() {
        this.azrt.bgn(!this.azrt.ptk());
        this.pln().abe(this.ajoj.eld(), this.azrt.ptk());
        if (!this.azrt.ptk()) {
            this.plo();
        }
    }

    private SFManagerForCharacter pln() {
        return this.anzq.mfz().aofz;
    }

    private void plo() {
        SFManagerForCharacter sFManagerForCharacter = this.pln();
        gpx gpx2 = new gpx();
        gpx2.setType(gpx.ajoh);
        gpx2.aaa(this.ajoj);
        gpx2.aou(this.ajoj.fnn().ordinal());
        gpx2.bfa(sFManagerForCharacter.aumn);
        gpx2.aal(net.bpct);
        sFManagerForCharacter.abz(gpx2);
    }

    public void aar(int n, String string, String string2) {
        if (n != this.ajoj.eld() && string.equals(this.ajoj.getResourceName()) && string2.equals(this.ajoj.sjo())) {
            this.azrt.bgn(false);
        }
    }

    public String getDisplayName() {
        return SFResourceConstants.brt(SFGamelogicInfo.sby().arm(this.ajoj.getResourceName()));
    }

    private kwy aaa(String string, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        return new kwz(this.anzq.awtk.awio, jze.aaa(SFResourceConstants$ItemTier.valueOf(string)), sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.TOP, true);
    }
}

