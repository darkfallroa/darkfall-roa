// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class irb
extends ids {
    private final SFSize jei = new SFSize(6, 10);
    private final SFSize jej = new SFSize(12, 5);
    private boolean Initialized;
    private Object[] efe;
    private final kii bjK = new dsm(this);
    private final hcz jek = new dso(this);

    public irb(fna fna2, SFRectangle sFRectangle, Object[] objectArray) {
        super(fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), irb.bIs());
        this.efe = objectArray;
        this.e(new SFSize(this.getWidth(), 10));
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        SFPoint sFPoint = new SFPoint(8, 8);
        this.d(true);
        this.gt();
    }

    private void gt() {
        Object object;
        int n2 = 12;
        int n3 = 5;
        int n4 = 180;
        int n5 = 20;
        int n6 = 3;
        int n7 = 4;
        int n8 = 0;
        int n9 = 0;
        for (int i2 = 0; i2 < this.efe.length; ++i2) {
            if (this.efe[i2] instanceof ktt) {
                n2 = this.jej.W + (n4 + this.jei.W) * n9;
                n3 = this.jej.H + (n5 + this.jei.H) * n8;
                object = (ktt)this.efe[i2];
                fna fna2 = this.OT();
                fna2.getClass();
                ehp ehp2 = new ehp(fna2, 0);
                fna fna3 = this.OT();
                fna3.getClass();
                ehp ehp3 = new ehp(fna3, 0);
                SFRectangle sFRectangle = new SFRectangle(n2, n3, n4, n5);
                env env2 = new env(this.OT(), sFRectangle, ehp3, false, (ktt)object);
                this.c(env2);
                if (++n8 != n6) continue;
                n8 = 0;
                if (++n9 > n7) assert (false);
                continue;
            }
            assert (false);
        }
        n2 = this.jej.W;
        n3 = this.jej.H + (n5 + this.jei.H) * n6;
        SFRectangle sFRectangle = new SFRectangle(n2, n3, n4, n5);
        object = new dck(this.fvt, "", sFRectangle.getLocation(), sFRectangle.getSize(), this.OT().kDm, imk.iWE.h() + " 16");
        this.c((eqi)object);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private fna OT() {
        return (fna)this.fvt;
    }

    private static bsp bIs() {
        lzk lzk2 = new lzk(256, 256, "gui/background/background.dds");
        return new bsp(lzk2, SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    private void d(boolean bl2) {
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
    }
}

