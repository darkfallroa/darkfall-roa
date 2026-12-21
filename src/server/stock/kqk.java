// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kqk
extends gra {
    private dck erY;
    private dck erZ;
    private jty esa;
    private jyi esb;
    private boolean kHa = true;
    private att kHb;
    private dck kHc;

    public kqk(fna fna2, SFPoint sFPoint) {
        super(fna2, "", sFPoint, new SFSize(cvh.ebc.ang.W, fna2.iqK.getSize().H - 40), kqk.OU());
        Object object = new SFSize(200, 50);
        Object object2 = new SFPoint(140, 44);
        this.erY = new dck(fna2, "", (SFPoint)object2, (SFSize)object, fna2.giG, "no racename");
        this.c(this.erY);
        object = new SFSize(280, 50);
        object2 = new SFPoint(140, 12);
        Object object3 = new dck(fna2, "", (SFPoint)object2, (SFSize)object, fna2.giF, "Choose your character's race");
        this.c((eqi)object3);
        this.kHb = new att((hnf)fna2, (String)null, new SFPoint(278, 84), new SFSize(98, 98), cvh.ebb[1]);
        this.c(this.kHb);
        object = "no description";
        object2 = new SFSize(176, 350);
        object3 = new SFPoint(246, 210);
        this.erZ = new dck(fna2, "", (SFPoint)object3, (SFSize)object2, fna2.giI, (String)object);
        this.c(this.erZ);
        object = "no faction description";
        object2 = new SFSize(176, 150);
        object3 = new SFPoint(246, 490);
        this.kHc = new dck(fna2, "", (SFPoint)object3, (SFSize)object2, fna2.giI, (String)object);
        this.c(this.kHc);
        object = new SFPoint(200, 549);
        if (fna2.aRb().H <= 600) {
            object = new SFPoint(0, fna2.aRb().H - 100);
        }
        object2 = new feo(this, 515);
        object3 = new feo(this, 514);
        SFRectangle sFRectangle = new SFRectangle((SFPoint)object, 256, 64);
        this.esa = new jty(fna2, sFRectangle, (hcz)object2, (hcz)object3, "", false);
        this.c(this.esa);
        this.esb = fna2.w(2, true);
        this.esb.nr(false);
        this.OV().giY.c(this.esb);
        this.esb.fn(this.kHa);
    }

    private static lty OU() {
        return new lty(cvh.ebc, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    protected void A() {
        super.A();
    }

    public void a(gcz gcz2) {
        this.kHb.b(cvh.ebb[igs.nz(gcz2.bbu())]);
        this.esa.id(gcz2.bbu());
        this.erY.D(gcz2.bbX());
        this.erZ.D(gcz2.getDescription());
        this.kHc.D(gcz2.bbY());
    }

    public void fn(boolean bl2) {
        this.kHa = true;
        this.esa.fn(bl2);
        this.esb.fn(bl2);
    }

    protected final fna OV() {
        return (fna)this.fvt;
    }

    static /* synthetic */ boolean a(kqk kqk2) {
        return kqk2.kHa;
    }

    static /* synthetic */ boolean a(kqk kqk2, boolean bl2) {
        kqk2.kHa = bl2;
        return kqk2.kHa;
    }
}

