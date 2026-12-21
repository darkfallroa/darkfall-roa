// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class dha
extends duz {
    protected int vtw = -1;
    protected int vtx = -1;
    protected SFVector2 vty = new SFVector2();
    protected SFVector2 vtz = new SFVector2();
    protected SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    protected String vua = "";
    protected SFGUID FontGUID;
    protected boolean Visible = true;
    protected float Z = 0.0f;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (this.MessageDelegator != null) {
                this.bvy(1);
                this.Initialized = true;
            } else {
                nhv.aav(4, this.getClass().getName(), "Could not .initialize(). MessageDelegator was null!");
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            mlp mlp2 = (mlp)this.MessageDelegator.aae(260);
            mlp2.blu(this.GUID);
            mlp2.ahm(this.GUID);
            mlp2.drz(1);
            nhv.aav(0, this.getClass().getSimpleName(), "cleanUp() Removing me");
            this.MessageDelegator.aaa(mlp2);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not .cleanUp(). MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 257) {
            this.aaa((gqa)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    private void aaa(gqa gqa2) {
        int n = gqa2.lly();
        if ((gqa2.lly() & 8) != 0) {
            this.setColor(gqa2.getColor());
        }
        if ((gqa2.lly() & 0x40) != 0) {
            this.bas(gqa2.ilq());
        }
        if ((gqa2.lly() & 4) != 0) {
            this.setPosition(gqa2.iln());
        }
        if ((gqa2.lly() & 2) != 0) {
            this.aqo(gqa2.getText());
        }
        if ((gqa2.lly() & 0x20) != 0) {
            this.setVisible(gqa2.isVisible());
        }
        if ((gqa2.lly() & 0x80) != 0) {
            this.setDisplayMethod(gqa2.ilm());
        }
        if ((gqa2.lly() & 0x100) != 0) {
            this.setRectStop(gqa2.ilo());
        }
        this.bvy(n);
    }

    private void bvy(int n) {
        if (this.MessageDelegator != null) {
            mlw mlw2 = (mlw)this.MessageDelegator.aae(257);
            mlw2.csy(n);
            mlw2.setColor(this.Color);
            mlw2.bas(this.FontGUID);
            mlw2.ahm(this.GUID);
            mlw2.setText(this.vua);
            mlw2.setPosition(this.vty);
            mlw2.setDisplayMethod(this.vtx);
            mlw2.blu(this.GUID);
            mlw2.setRectStop(this.vtz);
            mlw2.setVisible(this.Visible);
            mlw2.setZPos(this.Z);
            this.MessageDelegator.aaa(mlw2);
        } else {
            nhv.aav(4, this.getClass().getName(), "Could not .sendModify2DTextRequest(" + n + "). MessageDelegator was null!");
        }
    }

    public int ill() {
        return this.vtw;
    }

    public void bvz(int n) {
        this.vtw = n;
    }

    public int ilm() {
        return this.vtx;
    }

    public void setDisplayMethod(int n) {
        this.vtx = n;
    }

    public SFVector2 iln() {
        return this.vty;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.vty = sFVector2;
    }

    public SFVector2 ilo() {
        return this.vtz;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.vtz = sFVector2;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public String ilp() {
        return this.vua;
    }

    public void aqo(String string) {
        this.vua = string;
    }

    public SFGUID ilq() {
        return this.FontGUID;
    }

    public void bas(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }

    public float getZ() {
        return this.Z;
    }

    public void setZ(float f) {
        this.Z = f;
    }
}

