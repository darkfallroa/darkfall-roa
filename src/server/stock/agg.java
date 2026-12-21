// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class agg
extends ieo {
    private static final boolean auP = false;
    private static final boolean auQ = false;
    private final SFVector2 auR = new SFVector2(1.0f, 1.0f);
    private final SFRectangle anb = new SFRectangle();
    private float auS;
    private float auT;
    private float ana;
    private String TextureName;
    private boolean UseScaling;
    private boolean UseRotation;
    private float Rotation;
    private boolean auU = true;
    private boolean anc = true;
    private SFColorRGBA ane = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private SFPoint anf = SFPoint.ZERO;
    private SFSize ang = SFSize.llm;
    private static final boolean auV = true;
    private int LB = 0;

    public agg(how how2, String string) {
        super(how2, string, 1, 2, 512);
    }

    public final void c(SFPoint sFPoint) {
        if (this.anf.equals(sFPoint)) {
            return;
        }
        this.anf = sFPoint;
        this.BP(128);
    }

    public final void setSize(SFSize sFSize) {
        if (this.ang.j(sFSize)) {
            return;
        }
        this.ang = sFSize;
        if (this.UseRotation && this.vl()) {
            this.BP(64);
        }
    }

    public final void setTextureName(String string) {
        assert (string != null);
        if (string.equals(this.TextureName)) {
            return;
        }
        this.TextureName = string;
        this.BP(256);
    }

    public final void setRotation(float f2) {
        if (koz.E(this.Rotation, f2)) {
            return;
        }
        this.Rotation = f2;
        if (this.vo()) {
            this.BP(16);
            if (this.UseRotation && this.vl()) {
                this.BP(64);
            }
        }
        if (this.UseRotation) {
            this.BP(32);
        }
    }

    public final void a(SFVector2 sFVector2) {
        if (sFVector2.equals(this.auR)) {
            return;
        }
        this.auR.copyFrom(sFVector2);
        if (this.vm()) {
            this.BP(4);
        }
        if (this.UseScaling) {
            this.BP(8);
        }
    }

    public final void b(SFColorRGBA sFColorRGBA) {
        if (this.ane.equals(sFColorRGBA)) {
            return;
        }
        this.ane = sFColorRGBA;
        this.BP(4096);
        this.vn();
    }

    public final void b(SFRectangle sFRectangle) {
        assert (sFRectangle.W >= 0 && sFRectangle.H >= 0) : sFRectangle;
        if (this.anb.equals(sFRectangle)) {
            return;
        }
        this.anb.copyFrom(sFRectangle);
        this.BP(2048);
        this.vn();
    }

    public final void aR(boolean bl2) {
        if (this.auU == bl2) {
            return;
        }
        this.auU = bl2;
        this.vn();
    }

    public final void aO(float f2) {
        if (koz.E(f2, this.ana)) {
            return;
        }
        this.ana = f2;
        this.BP(8192);
    }

    public final void dF(int n2) {
        if (n2 == this.LB) {
            return;
        }
        this.LB = n2;
        this.BP(32768);
    }

    @Override
    protected final void uq() {
        assert (this.bCi() != 0);
        assert (this.TextureName.length() > 0);
        int n2 = this.bCi();
        gsw gsw2 = (gsw)this.BO(259);
        if ((n2 & 1) != 0) {
            gsw2.ey(true);
            gsw2.kM(true);
        }
        gsw2.xu(n2);
        if ((n2 & 0x8001) != 0) {
            gsw2.dF(this.LB);
        }
        if ((n2 & 0x81) != 0) {
            gsw2.setPosition(new SFVector2(this.anf.X, this.anf.Y));
        }
        if ((n2 & 0x2001) != 0) {
            gsw2.setZPos(this.ana);
        }
        if ((n2 & 5) != 0) {
            gsw2.setUseScaling(this.UseScaling);
        }
        if ((n2 & 9) != 0) {
            gsw2.setScaling(this.auR);
        }
        if ((n2 & 0x1001) != 0) {
            gsw2.setColor(this.ane);
        }
        if ((n2 & 0x201) != 0) {
            gsw2.setVisible(this.anc);
        }
        if ((n2 & 0x101) != 0) {
            gsw2.setTextureName(this.TextureName);
        }
        if ((n2 & 0x401) != 0) {
            gsw2.kL(true);
        }
        if ((n2 & 0x801) != 0) {
            gsw2.n(this.anb);
        }
        if ((n2 & 0x11) != 0) {
            gsw2.setUseRotation(this.UseRotation);
        }
        if (this.UseRotation) {
            if ((n2 & 0x21) != 0) {
                gsw2.setRotation(this.Rotation);
            }
            if ((n2 & 0x41) != 0) {
                gsw2.setRotationCenter(new SFVector3(this.auS, this.auT, 0.0f));
            }
        }
        this.c(gsw2);
    }

    @Override
    protected final void a(ny ny2, cld cld2) {
        if (cld2 instanceof gsw) {
            gsw gsw2 = (gsw)cld2;
            if ((gsw2.bji() & 1) != 0) {
                if (ny2.getResult() == 0) {
                    this.bCj();
                } else {
                    if (gsw2.TextureName.equals(this.aHz.itI)) {
                        return;
                    }
                    this.TextureName = this.aHz.itI;
                    this.bCk();
                }
                return;
            }
            if ((gsw2.bji() & 0x100) != 0) {
                if (ny2.getResult() != 0) {
                    if (gsw2.TextureName.equals(this.aHz.itI)) {
                        return;
                    }
                    this.TextureName = this.aHz.itI;
                    this.BP(256);
                }
                return;
            }
        }
        super.a(ny2, cld2);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    protected boolean isVisible() {
        return this.anc;
    }

    private boolean vl() {
        assert (this.UseRotation);
        float f2 = (float)this.ang.W / 2.0f;
        float f3 = (float)this.ang.H / 2.0f;
        if (koz.E(this.auS, f2) && koz.E(this.auT, f3)) {
            return false;
        }
        this.auS = f2;
        this.auT = f3;
        return true;
    }

    private boolean vm() {
        boolean bl2;
        boolean bl3 = bl2 = !koz.E(this.auR.x, 1.0f) || !koz.E(this.auR.y, 1.0f);
        if (bl2 == this.UseScaling) {
            return false;
        }
        this.UseScaling = bl2;
        return true;
    }

    private void vn() {
        boolean bl2 = this.auU && !this.anb.isEmpty() && this.ane.a > 0.001f;
        this.aS(bl2);
    }

    private void aS(boolean bl2) {
        if (bl2 == this.anc) {
            return;
        }
        this.anc = bl2;
        this.BP(512);
    }

    private boolean vo() {
        boolean bl2;
        boolean bl3 = bl2 = !koz.E(this.Rotation, 0.0f);
        if (bl2 == this.UseRotation) {
            return false;
        }
        this.UseRotation = bl2;
        return true;
    }
}

