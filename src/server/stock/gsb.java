// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gsb
extends dt {
    private static final int aoD = 1;
    private static final int esm = 2;
    private static final int hCB = 3;
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected SFVector3 Rotation = new SFVector3(0.0f, 0.0f, 0.0f);
    protected int ddP = 0;

    public gsb() {
        this.ObjectType = 35;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.ge |= 2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
        this.ge |= 4;
    }

    public int Yv() {
        return this.ddP;
    }

    public void jZ(int n2) {
        this.ddP = n2;
        this.ge |= 8;
    }

    @Override
    public void initialize() {
        assert (false) : "not supported";
        if (!this.Initialized) {
            if (this.MessageDelegator != null) {
                super.initialize();
                this.Initialized = true;
                this.xi(1);
            } else {
                dkh.c(4, "SFWorldGlobalRenderObject", "initialize() Could not initialize since MessageDelegator was null!");
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            this.xi(2);
        }
    }

    protected void nT() {
        fmz fmz2 = (fmz)this.MessageDelegator.a(8962, this.GUID, this.GUID);
        fmz2.setPosition(this.Position);
        fmz2.setRotation(this.Rotation);
        fmz2.jZ(this.ddP);
        this.MessageDelegator.y(fmz2);
    }

    protected void xi(int n2) {
        assert (this.GUID != null) : "GUID is null.";
        ktg ktg2 = (ktg)this.MessageDelegator.ef(1796);
        ktg2.nf(this.GUID);
        ktg2.i(this.GUID);
        ktg2.jY(n2);
        if (n2 == 1) {
            ktg2.ey(true);
            ktg2.b(false);
        }
        if ((this.ge & 2) != 0) {
            ktg2.jY(ktg2.Yu() | 8);
            ktg2.setPosition(this.Position);
        }
        if ((this.ge & 4) != 0) {
            ktg2.jY(ktg2.Yu() | 4);
            ktg2.setRotation(this.Rotation);
        }
        if ((this.ge & 8) != 0) {
            ktg2.jY(ktg2.Yu() | 0x10);
            ktg2.jZ(this.ddP);
        }
        if (n2 == 1) {
            ktg2.setXMLName(this.ObjectDescriptionFilename);
            dkh.c(0, "SFWorldGlobalRenderObject", "sendGlobalRenderObjectRequest() XML name=" + this.ObjectDescriptionFilename);
            dkh.c(0, "SFWorldGlobalRenderObject", "sendGlobalRenderObjectRequest() GUID=" + this.GUID + ", RequestGUID=" + ktg2.getGUID());
        }
        dkh.c(0, "SFWorldGlobalRenderObject", "sendGlobalRenderObjectRequest() Sending GlobalRenderObjectRequest modifying object " + this.GUID);
        this.MessageDelegator.a(ktg2);
        this.ge = 0;
    }

    @Override
    public Object C(int n2) {
        return null;
    }

    @Override
    public void a(int n2, Object object) {
    }
}

