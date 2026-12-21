// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gbc
extends dt
implements lct {
    private static final boolean bX = false;
    public static final int hcl = 2;
    public static final int hcm = 3;
    public static final int hcn = 4;
    public static final int hco = 5;
    public static final int hcp = 6;
    public static final int hcq = 7;
    public static final int hcr = 8;
    public static final int hcs = 9;
    public static final int hct = 10;
    public static final int hcu = 11;
    public static final int hcv = 12;
    public static final int hcw = 13;
    public static final int hcx = 14;
    public static final int hcy = 15;
    public static final int hcz = 16;
    private String aQy;
    private SFVector3 aQr;
    private jei bhC;
    private jei bhD;
    private SFVector3 aQu;
    private SFVector3 bhH;
    private jei bhG;
    private SFColorRGBA aQw;
    private SFColorRGBA bhE = SFColorRGBA.BRIGHT_WHITE;
    private float aQx;
    private float aQv;
    private float bhF;
    private boolean Visible;
    private boolean hcA;
    private float hcB = 1.0f;
    private SFVector3 aQz = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 aQA = new SFVector3(0.0f, 0.0f, 0.0f);

    public gbc(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        this.gg = sFEnvironmentObjectTypes;
        this.ObjectType = 58;
    }

    @Override
    public void initialize() {
        ejd.c(this.gg);
        if (this.Initialized) assert (false) : "Already initialized.";
        super.initialize();
        this.bhG = new jei();
        this.bhH = new SFVector3(1.0f, 1.0f, 1.0f);
        this.bD(0.0f);
        this.jX(true);
        this.Initialized = true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ge != 0) {
            this.jX(false);
            this.ge = 0;
        }
    }

    public SFVector3 BV() {
        return this.aQr;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1797: {
                this.a((ara)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ara ara2) {
        int n2 = ara2.BU();
        if (n2 == 2) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        if ((n2 & 0x200) != 0) {
            this.jY(ara2.isActive());
        }
        if ((n2 & 4) != 0) {
            this.F(ara2.BV());
        }
        if ((n2 & 0x80) != 0) {
            this.bA(ara2.Cb());
        }
        if ((n2 & 0x40) != 0) {
            this.g(ara2.Ca());
        }
        if ((n2 & 0x20) != 0) {
            this.H(ara2.BX());
        }
        if ((n2 & 8) != 0) {
            this.bz(ara2.BZ());
        }
        if ((n2 & 0x10) != 0) {
            this.G(ara2.BW());
        }
        if ((n2 & 0x400) != 0) {
            this.I(ara2.BY());
        }
        if ((n2 & 0x100) != 0) {
            this.setVisible(ara2.isVisible());
        }
        if ((n2 & 0x800) != 0) {
            this.J(ara2.Cc());
        }
        if ((n2 & 0x1000) != 0) {
            this.K(ara2.Cd());
        }
    }

    protected void jX(boolean bl2) {
        if (!this.gf) {
            this.ge = 0;
            return;
        }
        int n2 = 0;
        aub aub2 = (aub)this.MessageDelegator.ef(1800);
        aub2.nf(this.GUID);
        aub2.i(this.GUID);
        if (bl2) {
            aub2.b(false);
            aub2.ey(true);
            aub2.eW(1);
            aub2.F(this.aQr);
            aub2.bz(this.aQv);
            aub2.i(this.bhC);
            aub2.j(this.bhD);
            aub2.g(this.aQw);
            aub2.bA(this.aQx);
            aub2.setVisible(this.Visible);
            aub2.setActive(this.hcA);
            aub2.k(this.bhG);
            aub2.I(this.aQu);
            aub2.i(this.bhE);
            aub2.setScale(this.bhH);
            aub2.setXMLName(this.aQy);
            this.MessageDelegator.a(aub2);
            this.ge = 0;
            return;
        }
        if ((this.ge & 4) != 0 || bl2) {
            n2 |= 4;
            aub2.F(this.aQr);
        }
        if ((this.ge & 8) != 0 || bl2) {
            n2 |= 8;
            aub2.bz(this.aQv);
        }
        if ((this.ge & 0x10) != 0 || bl2) {
            n2 |= 0x10;
            aub2.i(this.bhC);
        }
        if ((this.ge & 0x20) != 0 || bl2) {
            n2 |= 0x20;
            aub2.j(this.bhD);
        }
        if ((this.ge & 0x40) != 0 || bl2) {
            n2 |= 0x40;
            aub2.g(this.aQw);
        }
        if ((this.ge & 0x80) != 0 || bl2) {
            n2 |= 0x80;
            aub2.bA(this.aQx);
        }
        if ((this.ge & 0x100) != 0 || bl2) {
            n2 |= 0x100;
            aub2.setVisible(this.Visible);
        }
        if ((this.ge & 0x200) != 0 || bl2) {
            n2 |= 0x200;
            aub2.setActive(this.hcA);
        }
        if ((this.ge & 0x400) != 0 || bl2) {
            n2 |= 0x400;
            aub2.I(this.aQu);
        }
        if ((this.ge & 0x800) != 0 || bl2) {
            aub2.setXMLName(this.aQy);
        }
        if ((this.ge & 0x2000) != 0 || bl2) {
            n2 |= 0x1000;
            aub2.bD(this.bhF);
        }
        if ((this.ge & 0x1000) != 0 || bl2) {
            n2 |= 0x800;
            aub2.i(this.bhE);
        }
        if ((this.ge & 0x4000) != 0 || bl2) {
            n2 |= 0x2000;
            aub2.k(this.bhG);
        }
        if ((this.ge & 0x8000) != 0 || bl2) {
            n2 |= 0x4000;
            aub2.setScale(this.bhH);
        }
        aub2.eW(n2);
        this.MessageDelegator.a(aub2);
        this.ge = 0;
    }

    public final float Ep() {
        return this.bhF;
    }

    public final void bD(float f2) {
        this.ge |= 0x2000;
        this.bhF = f2;
    }

    public final SFColorRGBA Eo() {
        return this.bhE;
    }

    public final void i(SFColorRGBA sFColorRGBA) {
        this.ge |= 0x1000;
        this.bhE = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.hcB);
    }

    public final jei Eq() {
        return this.bhG;
    }

    public final void k(jei jei2) {
        this.ge |= 0x4000;
        this.bhG = jei2;
    }

    public final SFVector3 getScale() {
        return this.bhH;
    }

    public final void setScale(SFVector3 sFVector3) {
        this.ge |= 0x8000;
        this.bhH = sFVector3;
    }

    public final void K(SFVector3 sFVector3) {
        this.ge |= 0x8000;
        this.aQA = sFVector3;
    }

    public final SFVector3 Cc() {
        return this.aQz;
    }

    public final void J(SFVector3 sFVector3) {
        this.aQz = sFVector3;
    }

    @Override
    public Object C(int n2) {
        switch (n2) {
            case 2: {
                return new SFVector3(this.aQr);
            }
            case 3: {
                return new Float(this.aQv);
            }
            case 4: {
                return this.bhC.bPb();
            }
            case 5: {
                return this.bhD.bPb();
            }
            case 6: {
                return new SFColorRGBA(this.aQw);
            }
            case 7: {
                return new Float(this.aQx);
            }
            case 16: {
                return new Float(this.hcB);
            }
        }
        dkh.c(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n2);
        assert (false);
        return null;
    }

    @Override
    public void a(int n2, Object object) {
        switch (n2) {
            case 2: {
                this.F((SFVector3)object);
                break;
            }
            case 3: {
                this.bz(((Float)object).floatValue());
                break;
            }
            case 4: {
                this.G((SFVector3)object);
                break;
            }
            case 5: {
                this.H((SFVector3)object);
                break;
            }
            case 6: {
                this.g((SFColorRGBA)object);
                break;
            }
            case 7: {
                this.bA(((Float)object).floatValue());
                break;
            }
            case 16: {
                this.gq(((Float)object).floatValue());
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n2);
                assert (false);
                break;
            }
        }
    }

    public void F(SFVector3 sFVector3) {
        this.aQr = sFVector3;
        this.ge |= 4;
    }

    public SFVector3 BW() {
        return this.bhC.bPb();
    }

    public void G(SFVector3 sFVector3) {
        this.bhC = new jei(sFVector3);
        this.ge |= 0x10;
    }

    public void i(jei jei2) {
        this.bhC = jei2;
        this.ge |= 0x10;
    }

    public SFVector3 BX() {
        return this.bhD.bPb();
    }

    public void H(SFVector3 sFVector3) {
        this.bhD = new jei(sFVector3);
        this.ge |= 0x20;
    }

    public void j(jei jei2) {
        this.bhD = jei2;
        this.ge |= 0x20;
    }

    public SFVector3 BY() {
        return this.aQu;
    }

    public void I(SFVector3 sFVector3) {
        this.aQu = sFVector3;
        this.ge |= 0x400;
    }

    public float BZ() {
        return this.aQv;
    }

    public void bz(float f2) {
        this.aQv = f2;
        this.ge |= 8;
    }

    public SFColorRGBA Ca() {
        return this.aQw;
    }

    public void g(SFColorRGBA sFColorRGBA) {
        this.aQw = sFColorRGBA;
        this.ge |= 0x40;
    }

    public float Cb() {
        return this.aQx;
    }

    public void bA(float f2) {
        if (this.aQx == f2) {
            return;
        }
        this.aQx = f2;
        this.ge |= 0x80;
    }

    public String getXMLName() {
        return this.aQy;
    }

    public void setXMLName(String string) {
        this.aQy = string;
        this.ge |= 0x800;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        if (this.Visible == bl2) {
            return;
        }
        this.Visible = bl2;
        this.ge |= 0x100;
    }

    public boolean baq() {
        return this.hcA;
    }

    public void jY(boolean bl2) {
        if (this.hcA == bl2) {
            return;
        }
        this.ge |= 0x200;
        this.hcA = bl2;
    }

    public SFVector3 Cd() {
        return this.aQA;
    }

    public float bar() {
        return this.hcB;
    }

    public void gq(float f2) {
        this.hcB = f2;
        this.i(this.bhE);
    }
}

