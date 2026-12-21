// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kof
extends kay {
    private jmy aofs;
    private LinkedList azjs = ner.rzo();
    private kok azjt;
    private SFComponentText azju;
    SFGuiDarkfall amkp;
    private lfp azjv;
    private final ndk azjw = new kog(this);
    private final ndk azjx = new koh(this);
    private final ndk azjy = new koi(this);
    private final ndk azjz = new koj(this);

    public kof(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hus hus2) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.aofs = this.amkp.mfz().aofs;
        this.azjs = this.aofs.ohu();
        hpj cfr_ignored_0 = this.amkp.annr;
        kvo kvo2 = new kvo((kbr)((Object)this.amkp), null, SFPoint.ZERO, sFSize, hpj.awjn);
        this.aal(kvo2);
        kvo kvo3 = new kvo((kbr)((Object)this.amkp), null, new SFPoint(0, 0), new SFSize(330, 345), sFGuiDarkfall.annr.crgy);
        this.aal(kvo3);
        kvo kvo4 = new kvo((kbr)((Object)this.amkp), null, new SFPoint(0, 22), new SFSize(330, 4), sFGuiDarkfall.annr.crgz);
        this.aal(kvo4);
        SFComponentText sFComponentText = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(105, 7), new SFSize(200, 26), sFGuiDarkfall.awwn, "Crafting Queue");
        this.aal(sFComponentText);
        kvo kvo5 = new kvo((kbr)((Object)this.amkp), null, new SFPoint(0, this.ovu() - 37), new SFSize(330, 4), sFGuiDarkfall.annr.crgz);
        this.aal(kvo5);
        this.azju = new SFComponentText((kbr)((Object)this.amkp), null, new SFPoint(-60, this.ovu() - 27), new SFSize(this.ovt(), 20), this.amkp.awwd, "Items in queue: " + this.azjs.size() + "/10");
        this.aal(this.azju);
        this.azjv = new lfp((kbr)((Object)sFGuiDarkfall), null, new SFPoint(this.ovt() - 110, this.ovu() - 30), new SFSize(100, 25), SFControlButton.Mode.Click, sFGuiDarkfall.awyx, "Clear Queue");
        this.aal((SFComponent)this.azjv);
    }

    public void aag(kok kok2) {
        kok2.ous();
        this.azjs.remove(kok2);
        this.pkg();
    }

    public boolean myf() {
        return !this.azjs.isEmpty();
    }

    public void cnd() {
        super.cnd();
        this.bal(true);
        this.pkf();
    }

    public void cne() {
        this.bal(false);
        super.cne();
    }

    void mus() {
        if (this.azjt != null) {
            this.ahk(this.amkp.axkj.ryj());
        }
    }

    void ahk(double d) {
        if (this.azjt != null) {
            hjv hjv2 = this.amkp.mfz().aofr.oaf();
            if (hjv2.alji) {
                this.azjt.aan(hjv2.aljk, hjv2.aljm, d);
            }
        }
    }

    void pkf() {
        this.azjs = this.aofs.ohu();
        for (kok kok2 : this.azjs) {
            if (kok2.pki()) {
                this.azjt = kok2;
            }
            this.aal((SFComponent)kok2);
            this.azju.bdx("Items in queue: " + this.azjs.size() + "/10");
        }
        this.pkg();
    }

    private void pkg() {
        int n = 13;
        int n2 = 17;
        for (kok kok2 : this.azjs) {
            kok2.abk(new SFPoint(n, n2));
            n2 += 28;
        }
        this.azju.bdx("Items in queue: " + this.azjs.size() + "/10");
    }

    void pkh() {
        this.azjs = this.aofs.ohu();
        do {
            kok kok2;
            if (this.azjs.size() <= 0 || (kok2 = (kok)this.azjs.getFirst()) == null) continue;
            if (kok2.pki()) {
                this.azjt = kok2;
            }
            this.aag(kok2);
        } while (this.azjs.size() > 0);
        this.aofs.ohw();
    }

    private void bal(boolean bl) {
        this.azjv.pti().aaa(bl, (ndm)this.azjw);
        this.amkp.axkj.rym().aaa(bl, (ndm)this.azjx);
        this.amkp.mfz().aofs.oht().aaa(bl, (ndm)this.azjz);
        this.amkp.mfz().aofr.oae().aaa(bl, (ndm)this.azjy);
    }
}

