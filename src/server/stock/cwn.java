// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class cwn
extends gra {
    private boolean Initialized;
    private boolean efd = true;
    private Object[] efe;
    private SFSize cwU = new SFSize(240, 60);
    private SFSize cwV = new SFSize(0, 52);
    private SFSize os = new SFSize(24, 15);
    private final int eff;

    public cwn(fna fna2, String string, SFPoint sFPoint, Object[] objectArray, lzk lzk2) {
        super(fna2, string, sFPoint, new SFSize(lzk2.ang.W, fna2.iqK.getSize().H - 40), cwn.d(lzk2));
        this.efe = objectArray;
        assert (this.efe[0] instanceof Integer) : "First Value is not an integer!";
        this.eff = (Integer)this.efe[0];
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        SFPoint sFPoint = new SFPoint(8, 8);
        this.gt();
    }

    private void gt() {
        int n2 = this.cwU.W;
        int n3 = this.cwU.H;
        int n4 = this.cwV.H;
        int n5 = 140;
        int n6 = 32;
        Object object = new SFSize(280, 50);
        Object object2 = new SFPoint(140, 12);
        Object object3 = new dck(this.fvt, "", (SFPoint)object2, (SFSize)object, ((fna)this.fvt).giF, "Choose character appearance");
        this.c((eqi)object3);
        object = igs.iRV[this.eff];
        object2 = cvh.eba[this.eff];
        this.a(n2, n3, n5 + 30, n6, "Hair Color", new bpa(this, 1054), (String)object, (lzk)object2);
        object = igs.iRU[this.eff];
        object2 = cvh.eaZ[this.eff];
        this.a(n2, n3 += n4, n5, n6, "Skin Tone", new bpa(this, 1053), (String)object, (lzk)object2);
        n3 += n4;
        for (int i2 = 0; i2 < this.efe.length; ++i2) {
            if (!(this.efe[i2] instanceof ach)) continue;
            object2 = (ach)this.efe[i2];
            object3 = new SFPoint(n2, n3 - 5);
            Object object4 = new att(this.fvt, "", (SFPoint)object3, new SFSize(256, 64), cvh.ebg);
            this.c((eqi)object4);
            object3 = new SFSize(180, 50);
            object4 = new SFPoint(n2, n3);
            dck dck2 = new dck(this.fvt, "", (SFPoint)object4, (SFSize)object3, ((fna)this.fvt).giD, ((ach)object2).getDisplayName());
            this.c(dck2);
            object3 = new ktb(this, ((ach)object2).sc(), false, ((ach)object2).sf());
            object4 = new ktb(this, ((ach)object2).sd(), true, ((ach)object2).sf());
            int n7 = ((ach)object2).getSelectionCount();
            int n8 = ((ach)object2).se();
            SFRectangle sFRectangle = new SFRectangle(n2 + this.os.W, n3 + this.os.H, n5, n6);
            hbu hbu2 = new hbu(this.OT(), sFRectangle, (hcz)object3, (hcz)object4, this.f(n8, n7), false);
            ((ktb)object3).a(hbu2);
            ((ktb)object4).a(hbu2);
            hbu2.yD(n8);
            hbu2.yE(n7);
            this.c(hbu2);
            n3 += n4;
        }
        if (this.efe.length == 1) {
            SFSize sFSize = new SFSize(200, 50);
            object2 = new SFPoint(230, n3);
            object3 = new dck(this.fvt, "", (SFPoint)object2, sFSize, ((fna)this.fvt).giC, imk.iWx.h());
            this.c((eqi)object3);
        }
        jyi jyi2 = ((fna)this.fvt).w(4, true);
        this.OV().giY.c(jyi2);
        jyi2.fn(this.efd);
        ((fna)this.fvt).aRa();
    }

    private String f(int n2, int n3) {
        String string = "" + (n2 + 1) + " " + imk.iXe.h() + " " + (n3 + 1);
        return string;
    }

    private void a(int n2, int n3, int n4, int n5, String string, bpa bpa2, String string2, lzk lzk2) {
        Object object = new SFPoint(n2, n3 - 5);
        Object object2 = new att(this.fvt, "", (SFPoint)object, new SFSize(256, 64), cvh.ebg);
        this.c((eqi)object2);
        object = new SFSize(180, 50);
        object2 = new SFPoint(n2, n3);
        eqi eqi2 = new dck(this.fvt, "", (SFPoint)object2, (SFSize)object, ((fna)this.fvt).giD, string);
        this.c(eqi2);
        object = new SFRectangle(n2 + this.os.W, n3 + this.os.H + 5, n4, n5);
        object2 = new kxs(new gyk(((fna)this.fvt).cvK, SFDimension.HORIZONTAL, this.OV().kCZ.aqV, lzk2, this.OV().kCZ.aqX, SFColorRGBA.COLORSHIFT_NEUTRAL, this.OV().kCZ.aqZ, this.OV().kCZ.ara), kns.pl(string2));
        eqi2 = new hrr(this.fvt, "", ((SFRectangle)object).getLocation(), new SFSize(144, 16), (kxs)object2, new SFColorRGBA(0.5f, 0.5f, 0.5f, 1.0f), bpa2);
        bpa2.a((hrr)eqi2);
        this.c(eqi2);
    }

    protected final fna OV() {
        return (fna)this.fvt;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    private fna OT() {
        return (fna)this.fvt;
    }

    private static lty d(lzk lzk2) {
        return new lty(lzk2, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    public boolean akX() {
        return this.efd;
    }

    public void eX(boolean bl2) {
        this.efd = bl2;
    }

    static /* synthetic */ String a(cwn cwn2, int n2, int n3) {
        return cwn2.f(n2, n3);
    }

    static /* synthetic */ fna a(cwn cwn2) {
        return cwn2.OT();
    }
}

