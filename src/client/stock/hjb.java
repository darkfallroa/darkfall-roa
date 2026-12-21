// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hjb
extends key {
    private SFComponentText alge;
    private SFComponentText algf;
    private hhy algg;
    private hhr alai;
    boolean algl = true;
    private kvo algm;
    private SFComponentText algn;

    public hjb(hib hib2, SFPoint sFPoint) {
        super(hib2, "", sFPoint, new SFSize(hii.aldz.btxx.W, hib.aaa(hib2, hii.aldz)), hjb.lxt());
        Object object = new SFSize(200, 50);
        Object object2 = new SFPoint(140, 44);
        this.alge = new SFComponentText(hib2, "", (SFPoint)object2, (SFSize)object, hib2.alay, "no racename");
        this.aal(this.alge);
        object = new SFSize(280, 50);
        object2 = new SFPoint(140, 12);
        Object object3 = new SFComponentText(hib2, "", (SFPoint)object2, (SFSize)object, hib2.alax, nfa.bqdk.fjh());
        this.aal((SFComponent)object3);
        this.algm = new kvo((kbr)hib2, null, new SFPoint(278, 84), new SFSize(98, 98), hii.aldy[1]);
        this.aal(this.algm);
        object = "no description";
        object2 = new SFSize(176, 258);
        object3 = new SFPoint(246, 214);
        this.algf = new SFComponentText(hib2, "", (SFPoint)object3, (SFSize)object2, hib2.alba, (String)object);
        this.aal(this.algf);
        object = "no faction description";
        object2 = new SFSize(176, 58);
        object3 = new SFPoint(246, 493);
        this.algn = new SFComponentText(hib2, "", (SFPoint)object3, (SFSize)object2, hib2.alba, (String)object);
        this.aal(this.algn);
        object = new SFPoint(200, 549);
        if (hib2.lxe().H <= 600) {
            object = new SFPoint(0, hib2.lxe().H - 100);
        }
        object2 = new hjc(this, 515);
        object3 = new hjc(this, 514);
        SFRectangle sFRectangle = new SFRectangle((SFPoint)object, 256, 64);
        this.algg = new hhy(hib2, sFRectangle, (ndk)object2, (ndk)object3, "", false);
        this.aal(this.algg);
        this.alai = hib2.aay(2, true);
        this.alai.ban(false);
        this.lxw().albq.aal(this.alai);
        this.alai.bam(this.algl);
    }

    private static kez lxt() {
        return new kez(hii.aldz, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    public void aaa(adq adq2) {
        this.algm.aag(hii.aldy[SFDarkfallConstants.aaq(adq2.afm())]);
        this.algg.ayg(adq2.ags());
        this.alge.bdx(adq2.agp());
        this.algf.bdx(adq2.getDescription());
        this.algn.bdx(adq2.agq());
    }

    public void bam(boolean bl) {
        this.algl = true;
        this.algg.bam(bl);
        this.alai.bam(bl);
    }

    protected final hib lxw() {
        return (hib)this.axfv;
    }
}

