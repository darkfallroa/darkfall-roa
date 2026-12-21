// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class dhx
extends gra {
    private dck erY;
    private dck erZ;
    private jty esa;
    private jyi esb;
    private boolean esc = true;
    private att esd;

    public dhx(fna fna2, SFPoint sFPoint) {
        super(fna2, "", sFPoint, new SFSize(cvh.ebd.ang.W, fna2.iqK.getSize().H - 40), dhx.OU());
        IPersistable iPersistable = new SFSize(280, 50);
        Object object = new SFPoint(140, 12);
        this.erY = new dck(fna2, "", (SFPoint)object, (SFSize)iPersistable, fna2.giF, "Choose Gender");
        this.c(this.erY);
        this.esd = this.esc ? new att((hnf)fna2, (String)null, new SFPoint(275, 100), new SFSize(256, 256), cvh.ebf) : new att((hnf)fna2, (String)null, new SFPoint(275, 100), new SFSize(256, 256), cvh.ebe);
        this.c(this.esd);
        iPersistable = new SFPoint(210, 310);
        object = new fkn(this, 771);
        fkn fkn2 = new fkn(this, 770);
        SFRectangle sFRectangle = new SFRectangle((SFPoint)iPersistable, 256, 64);
        this.esa = new jty(fna2, sFRectangle, (hcz)object, fkn2, "", false);
        this.c(this.esa);
        this.esb = fna2.w(3, true);
        this.OV().giY.c(this.esb);
        this.esb.fn(false);
        fna2.aRa();
    }

    private static lty OU() {
        return new lty(cvh.ebd, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    protected void A() {
        super.A();
    }

    @Override
    protected void B() {
        super.B();
    }

    public void fn(boolean bl2) {
        this.esa.fn(bl2);
        this.esb.fn(bl2);
    }

    public void gA(String string) {
        this.esa.id(string);
    }

    public void fo(boolean bl2) {
        this.esc = bl2;
        if (this.esc) {
            this.esd.b(cvh.ebf);
        } else {
            this.esd.b(cvh.ebe);
        }
    }

    protected final fna OV() {
        return (fna)this.fvt;
    }
}

