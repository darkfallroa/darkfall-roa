// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class lyr
extends uj
implements bnz {
    public static final int aoD = 1;
    public static final int lBY = 2;
    public static final int lBZ = 3;
    public static final int lCa = 4;
    public static final int lCb = 5;
    public static final int lCc = 6;
    public static final int lCd = 7;
    public static final int lCe = 8;
    public static final int lCf = 9;
    protected SFVector3 Position = new SFVector3();
    private boolean InnerOn;
    private SFColorRGBA InnerColor;
    private float InnerRadius;
    private float InnerIntensity;
    private String lCg = "";
    private boolean OuterOn;
    private int OuterColorNumber;
    private float OuterRadius;

    public lyr() {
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
        this.ge |= 2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
        this.ge |= 4;
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
        this.ge |= 8;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f2) {
        this.InnerRadius = f2;
        this.ge |= 0x10;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f2) {
        this.InnerIntensity = f2;
        this.ge |= 0x20;
    }

    public String csf() {
        return this.lCg;
    }

    public void sn(String string) {
        this.lCg = string;
        this.ge |= 0x40;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
        this.ge |= 0x80;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
        this.ge |= 0x100;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f2) {
        this.OuterRadius = f2;
        this.ge |= 0x200;
    }

    @Override
    public SFVector3 uX() {
        return null;
    }

    @Override
    public void x(SFVector3 sFVector3) {
    }

    @Override
    public jei getRotation() {
        return null;
    }

    @Override
    public void setRotation(jei jei2) {
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.py(true);
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1538: {
                this.a((hjw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hjw hjw2) {
        assert (this.Initialized);
        dkh.c(0, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() Received SphericalLightModifyMessage. Type=" + hjw2.bru());
        int n2 = hjw2.bru();
        if (n2 <= 0) {
            dkh.c(5, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() SphericalLightModifyMessageType is invalid.");
            return;
        }
        if ((n2 & hjw.imN) != 0) {
            this.setOuterRadius(hjw2.getOuterRadius());
        }
        if ((n2 & hjw.buX) != 0) {
            this.setOuterOn(hjw2.isOuterOn());
        }
        if ((n2 & hjw.imQ) != 0) {
            this.setOuterColorNumber(hjw2.getOuterColorNumber());
        }
        if ((n2 & hjw.ModifyPosition) != 0) {
            this.setPosition(hjw2.getPosition());
        }
        if ((n2 & hjw.imP) != 0) {
            SFColorRGBA sFColorRGBA = hjw2.getInnerColor();
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, 1.0f);
            hjw2.setInnerColor(sFColorRGBA);
            this.setInnerColor(sFColorRGBA);
            dkh.c(0, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() New InnerColor=" + this.InnerColor);
        }
        if ((n2 & hjw.imO) != 0) {
            this.setInnerIntensity(hjw2.getInnerIntensity());
        }
        if ((n2 & hjw.imS) != 0) {
            this.setInnerOn(hjw2.isInnerOn());
        }
        if ((n2 & hjw.imR) != 0) {
            this.setOuterOn(hjw2.isOuterOn());
        }
        if ((n2 & hjw.imM) != 0) {
            this.setInnerRadius(hjw2.getInnerRadius());
        }
        if ((n2 & hjw.oT) != 0) {
            this.sn(hjw2.getTextureName());
            dkh.c(0, "SFSphericalLightObject", "handleLightSphericalLightModifyMessage() New Texture='" + this.lCg + "'");
        }
        this.py(false);
    }

    public void updateObject() {
        this.py(false);
    }

    private void py(boolean bl2) {
        if (this.ServerObject && !hip.bqE()) {
            return;
        }
        iny iny2 = (iny)this.MessageDelegator.ef(1539);
        iny2.i(this.GUID);
        iny2.gh(this.GUID);
        if (bl2) {
            iny2.DD(iny.iZQ);
            iny2.setPosition(this.Position);
            iny2.setInnerOn(this.InnerOn);
            iny2.setInnerColor(this.InnerColor);
            iny2.setInnerRadius(this.InnerRadius);
            iny2.setInnerIntensity(this.InnerIntensity);
            iny2.setTextureName(this.lCg);
            iny2.setOuterOn(this.OuterOn);
            iny2.setOn(true);
            iny2.setOuterColorNumber(this.OuterColorNumber);
            iny2.setOuterRadius(this.OuterRadius);
        } else {
            iny2.DD(0);
        }
        if ((this.ge & 2) > 0) {
            iny2.DD(iny2.bHO() | iny.ModifyPosition);
            iny2.setPosition(this.Position);
        }
        if ((this.ge & 4) > 0) {
            iny2.DD(iny2.bHO() | iny.imS);
            iny2.setInnerOn(this.InnerOn);
        }
        if ((this.ge & 8) > 0) {
            iny2.DD(iny2.bHO() | iny.imP);
            iny2.setInnerColor(this.InnerColor);
        }
        if ((this.ge & 0x10) > 0) {
            iny2.DD(iny2.bHO() | iny.imM);
            iny2.setInnerRadius(this.InnerRadius);
        }
        if ((this.ge & 0x20) > 0) {
            iny2.DD(iny2.bHO() | iny.imO);
            iny2.setInnerIntensity(this.InnerIntensity);
        }
        if ((this.ge & 0x40) > 0) {
            iny2.DD(iny2.bHO() | iny.oT);
            iny2.setTextureName(this.lCg);
        }
        if ((this.ge & 0x80) > 0) {
            iny2.DD(iny2.bHO() | iny.imR);
            iny2.setOuterOn(this.OuterOn);
        }
        if ((this.ge & 0x100) > 0) {
            iny2.DD(iny2.bHO() | iny.imQ);
            iny2.setOuterColorNumber(this.OuterColorNumber);
        }
        if ((this.ge & 0x200) > 0) {
            iny2.DD(iny2.bHO() | iny.imN);
            iny2.setOuterRadius(this.OuterRadius);
        }
        if (iny2.getInnerColor() == null) {
            iny2.setInnerColor(this.InnerColor);
        }
        if (iny2.getPosition() == null) {
            iny2.setPosition(this.Position);
        }
        if (iny2.getTextureName() == null) {
            iny2.setTextureName("");
        }
        this.MessageDelegator.a(iny2);
    }
}

