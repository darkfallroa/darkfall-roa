// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class dwh
extends dwf
implements bbj {
    public static final int zwl = 1;
    public static final int zwm = 2;
    public static final int zwn = 3;
    public static final int zwo = 4;
    public static final int zwp = 5;
    public static final int zwq = 6;
    public static final int zwr = 7;
    public static final int zws = 8;
    public static final int zwt = 9;
    protected SFVector3 Position = new SFVector3();
    private boolean InnerOn;
    private SFColorRGBA InnerColor;
    private float InnerRadius;
    private float InnerIntensity;
    private String zwu = "";
    private boolean OuterOn;
    private int OuterColorNumber;
    private float OuterRadius;

    public dwh() {
        this.ObjectType = 74;
        this.InnerOn = false;
        this.InnerColor = SFColorRGBA.BRIGHT_WHITE;
        this.InnerRadius = 1.0f;
        this.InnerIntensity = 0.5f;
        this.OuterOn = true;
        this.OuterColorNumber = 0;
        this.OuterRadius = 15.0f;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.znf |= 2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl) {
        this.InnerOn = bl;
        this.znf |= 4;
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
        this.znf |= 8;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f) {
        this.InnerRadius = f;
        this.znf |= 0x10;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f) {
        this.InnerIntensity = f;
        this.znf |= 0x20;
    }

    public String jwq() {
        return this.zwu;
    }

    public void ase(String string) {
        this.zwu = string;
        this.znf |= 0x40;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl) {
        this.OuterOn = bl;
        this.znf |= 0x80;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n) {
        this.OuterColorNumber = n;
        this.znf |= 0x100;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f) {
        this.OuterRadius = f;
        this.znf |= 0x200;
    }

    @Override
    public SFVector3 cob() {
        return null;
    }

    @Override
    public void aab(SFVector3 sFVector3) {
    }

    @Override
    public nir getRotation() {
        return null;
    }

    @Override
    public void setRotation(nir nir2) {
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.aub(true);
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1538: {
                this.aaa((fyz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fyz fyz2) {
        assert (this.Initialized);
        nhv.aav(0, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() Received SphericalLightModifyMessage. Type=" + fyz2.lgd());
        int n = fyz2.lgd();
        if (n <= 0) {
            nhv.aav(5, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() SphericalLightModifyMessageType is invalid.");
            return;
        }
        if ((n & fyz.aioz) != 0) {
            this.setOuterRadius(fyz2.getOuterRadius());
        }
        if ((n & fyz.aiow) != 0) {
            this.setOuterOn(fyz2.isOuterOn());
        }
        if ((n & fyz.aipd) != 0) {
            this.setOuterColorNumber(fyz2.getOuterColorNumber());
        }
        if ((n & fyz.ModifyPosition) != 0) {
            this.setPosition(fyz2.getPosition());
        }
        if ((n & fyz.aipb) != 0) {
            SFColorRGBA sFColorRGBA = fyz2.getInnerColor();
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 1.0f);
            fyz2.setInnerColor(sFColorRGBA);
            this.setInnerColor(sFColorRGBA);
            nhv.aav(0, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() New InnerColor=" + String.valueOf(this.InnerColor));
        }
        if ((n & fyz.aipa) != 0) {
            this.setInnerIntensity(fyz2.getInnerIntensity());
        }
        if ((n & fyz.aipf) != 0) {
            this.setInnerOn(fyz2.isInnerOn());
        }
        if ((n & fyz.aipe) != 0) {
            this.setOuterOn(fyz2.isOuterOn());
        }
        if ((n & fyz.aioy) != 0) {
            this.setInnerRadius(fyz2.getInnerRadius());
        }
        if ((n & fyz.aipc) != 0) {
            this.ase(fyz2.getTextureName());
            nhv.aav(0, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() New Texture='" + this.zwu + "'");
        }
        this.aub(false);
    }

    public void updateObject() {
        this.aub(false);
    }

    private void aub(boolean bl) {
        if (this.ServerObject && !SFDarkfallConfig.sam()) {
            return;
        }
        mip mip2 = (mip)this.MessageDelegator.aae(1539);
        mip2.blu(this.GUID);
        mip2.bhx(this.GUID);
        if (bl) {
            mip2.dqe(mip.bkxq);
            mip2.setPosition(this.Position);
            mip2.setInnerOn(this.InnerOn);
            mip2.setInnerColor(this.InnerColor);
            mip2.setInnerRadius(this.InnerRadius);
            mip2.setInnerIntensity(this.InnerIntensity);
            mip2.setTextureName(this.zwu);
            mip2.setOuterOn(this.OuterOn);
            mip2.setOn(true);
            mip2.setOuterColorNumber(this.OuterColorNumber);
            mip2.setOuterRadius(this.OuterRadius);
        } else {
            mip2.dqe(0);
        }
        if ((this.znf & 2) > 0) {
            mip2.dqe(mip2.rel() | mip.ModifyPosition);
            mip2.setPosition(this.Position);
        }
        if ((this.znf & 4) > 0) {
            mip2.dqe(mip2.rel() | mip.aipf);
            mip2.setInnerOn(this.InnerOn);
        }
        if ((this.znf & 8) > 0) {
            mip2.dqe(mip2.rel() | mip.aipb);
            mip2.setInnerColor(this.InnerColor);
        }
        if ((this.znf & 0x10) > 0) {
            mip2.dqe(mip2.rel() | mip.aioy);
            mip2.setInnerRadius(this.InnerRadius);
        }
        if ((this.znf & 0x20) > 0) {
            mip2.dqe(mip2.rel() | mip.aipa);
            mip2.setInnerIntensity(this.InnerIntensity);
        }
        if ((this.znf & 0x40) > 0) {
            mip2.dqe(mip2.rel() | mip.aipc);
            mip2.setTextureName(this.zwu);
        }
        if ((this.znf & 0x80) > 0) {
            mip2.dqe(mip2.rel() | mip.aipe);
            mip2.setOuterOn(this.OuterOn);
        }
        if ((this.znf & 0x100) > 0) {
            mip2.dqe(mip2.rel() | mip.aipd);
            mip2.setOuterColorNumber(this.OuterColorNumber);
        }
        if ((this.znf & 0x200) > 0) {
            mip2.dqe(mip2.rel() | mip.aioz);
            mip2.setOuterRadius(this.OuterRadius);
        }
        if (mip2.getInnerColor() == null) {
            mip2.setInnerColor(this.InnerColor);
        }
        if (mip2.getPosition() == null) {
            mip2.setPosition(this.Position);
        }
        if (mip2.getTextureName() == null) {
            mip2.setTextureName("");
        }
        this.MessageDelegator.aaa(mip2);
    }
}

