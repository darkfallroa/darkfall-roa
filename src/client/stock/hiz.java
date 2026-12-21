// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.IPersistable;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hiz
extends key {
    private SFComponentText alge;
    private SFComponentText algf;
    private hhy algg;
    private hhr alai;
    private boolean algh = true;
    private kvo algi;

    public hiz(hib hib2, SFPoint sFPoint) {
        super(hib2, "", sFPoint, new SFSize(hii.alea.btxx.W, hib.aaa(hib2, hii.alea)), hiz.lxt());
        IPersistable iPersistable = new SFSize(280, 50);
        Object object = new SFPoint(140, 12);
        this.alge = new SFComponentText(hib2, "", (SFPoint)object, (SFSize)iPersistable, hib2.alax, nfa.bqdd.fjh());
        this.aal(this.alge);
        this.algi = this.algh ? new kvo((kbr)hib2, null, new SFPoint(275, 100), new SFSize(256, 256), hii.alec) : new kvo((kbr)hib2, null, new SFPoint(275, 100), new SFSize(256, 256), hii.aleb);
        this.aal(this.algi);
        iPersistable = new SFPoint(210, 310);
        object = new hja(this, 771);
        hja hja2 = new hja(this, 770);
        SFRectangle sFRectangle = new SFRectangle((SFPoint)iPersistable, 256, 64);
        this.algg = new hhy(hib2, sFRectangle, (ndk)object, hja2, "", false);
        this.aal(this.algg);
        this.alai = hib2.aay(3, true);
        this.lxv().albq.aal(this.alai);
        this.alai.bam(false);
        hib2.lxd();
    }

    private static kez lxt() {
        return new kez(hii.alea, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        super.cne();
    }

    public void bam(boolean bl) {
        this.algg.bam(bl);
        this.alai.bam(bl);
    }

    public void ayk(String string) {
        this.algg.ayg(SFDarkfallConstants.aau(string).fjh());
    }

    public void bap(boolean bl) {
        this.algh = bl;
        if (this.algh) {
            this.algi.aag(hii.alec);
        } else {
            this.algi.aag(hii.aleb);
        }
    }

    protected final hib lxv() {
        return (hib)this.axfv;
    }
}

