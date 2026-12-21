// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dvy
extends dvk {
    private static final int zup = 1;
    private static final int zuq = 2;
    private static final int zur = 3;
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected SFVector3 Rotation = new SFVector3(0.0f, 0.0f, 0.0f);
    protected int zus = 0;

    public dvy() {
        this.ObjectType = 35;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.znf |= 2;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
        this.znf |= 4;
    }

    public int jvr() {
        return this.zus;
    }

    public void cff(int n) {
        this.zus = n;
        this.znf |= 8;
    }

    @Override
    public void initialize() {
        assert (false) : "not supported";
        if (!this.Initialized) {
            if (this.MessageDelegator != null) {
                super.initialize();
                this.Initialized = true;
                this.cfg(1);
            } else {
                nhv.aav(4, "SFWorldGlobalRenderObject", "initialize() Could not initialize since MessageDelegator was null!");
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            this.cfg(2);
        }
    }

    protected void jvg() {
        gzv gzv2 = (gzv)this.MessageDelegator.aap(8962, this.GUID, this.GUID);
        gzv2.setPosition(this.Position);
        gzv2.setRotation(this.Rotation);
        gzv2.cff(this.zus);
        this.MessageDelegator.abg(gzv2);
    }

    protected void cfg(int n) {
        assert (this.GUID != null) : "GUID is null.";
        mii mii2 = (mii)this.MessageDelegator.aae(1796);
        mii2.bmg(this.GUID);
        mii2.blu(this.GUID);
        mii2.coc(n);
        if (n == 1) {
            mii2.bjk(true);
            mii2.ayg(false);
        }
        if ((this.znf & 2) != 0) {
            mii2.coc(mii2.lbi() | 8);
            mii2.setPosition(this.Position);
        }
        if ((this.znf & 4) != 0) {
            mii2.coc(mii2.lbi() | 4);
            mii2.setRotation(this.Rotation);
        }
        if ((this.znf & 8) != 0) {
            mii2.coc(mii2.lbi() | 0x10);
            mii2.cff(this.zus);
        }
        if (n == 1) {
            mii2.setXMLName(this.ObjectDescriptionFilename);
            nhv.aav(0, "SFWorldGlobalRenderObject", "sendGlobalRenderObjectRequest() XML name=" + this.ObjectDescriptionFilename);
            nhv.aav(0, "SFWorldGlobalRenderObject", "sendGlobalRenderObjectRequest() GUID=" + String.valueOf(this.GUID) + ", RequestGUID=" + String.valueOf(mii2.getGUID()));
        }
        nhv.aav(0, "SFWorldGlobalRenderObject", "sendGlobalRenderObjectRequest() Sending GlobalRenderObjectRequest modifying object " + String.valueOf(this.GUID));
        this.MessageDelegator.aaa(mii2);
        this.znf = 0;
    }

    @Override
    public Object aqk(int n) {
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
    }
}

