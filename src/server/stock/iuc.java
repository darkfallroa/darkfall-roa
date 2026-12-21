// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;

public class iuc
extends lzg {
    protected int bsG = -1;
    protected int bsH = -1;
    protected SFVector2 bsI = new SFVector2();
    protected SFVector2 bsJ = new SFVector2();
    protected SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    protected String bsK = "";
    protected SFGUID FontGUID;
    protected boolean Visible = true;
    protected float Z = 0.0f;

    @Override
    public void initialize() {
        if (!this.Initialized) {
            if (this.MessageDelegator != null) {
                this.DR(1);
                this.Initialized = true;
            } else {
                dkh.c(4, this.getClass().getName(), "Could not .initialize(). MessageDelegator was null!");
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            aba aba2 = (aba)this.MessageDelegator.ef(260);
            aba2.i(this.GUID);
            aba2.c(this.GUID);
            aba2.cQ(1);
            dkh.c(0, this.getClass().getSimpleName(), "cleanUp() Removing me");
            this.MessageDelegator.a(aba2);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not .cleanUp(). MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 257) {
            this.a((bal)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    private void a(bal bal2) {
        int n2 = bal2.Hu();
        if ((bal2.Hu() & 8) != 0) {
            this.setColor(bal2.getColor());
        }
        if ((bal2.Hu() & 0x40) != 0) {
            this.cw(bal2.Hy());
        }
        if ((bal2.Hu() & 4) != 0) {
            this.setPosition(bal2.HB());
        }
        if ((bal2.Hu() & 2) != 0) {
            this.lC(bal2.getText());
        }
        if ((bal2.Hu() & 0x20) != 0) {
            this.setVisible(bal2.isVisible());
        }
        if ((bal2.Hu() & 0x80) != 0) {
            this.setDisplayMethod(bal2.Hz());
        }
        if ((bal2.Hu() & 0x100) != 0) {
            this.setRectStop(bal2.HA());
        }
        this.DR(n2);
    }

    private void DR(int n2) {
        if (this.MessageDelegator != null) {
            eep eep2 = (eep)this.MessageDelegator.ef(257);
            eep2.gG(n2);
            eep2.setColor(this.Color);
            eep2.cw(this.FontGUID);
            eep2.c(this.GUID);
            eep2.setText(this.bsK);
            eep2.setPosition(this.bsI);
            eep2.setDisplayMethod(this.bsH);
            eep2.i(this.GUID);
            eep2.setRectStop(this.bsJ);
            eep2.setVisible(this.Visible);
            eep2.setZPos(this.Z);
            this.MessageDelegator.a(eep2);
        } else {
            dkh.c(4, this.getClass().getName(), "Could not .sendModify2DTextRequest(" + n2 + "). MessageDelegator was null!");
        }
    }

    public int bKi() {
        return this.bsG;
    }

    public void DS(int n2) {
        this.bsG = n2;
    }

    public int Hz() {
        return this.bsH;
    }

    public void setDisplayMethod(int n2) {
        this.bsH = n2;
    }

    public SFVector2 HB() {
        return this.bsI;
    }

    public void setPosition(SFVector2 sFVector2) {
        this.bsI = sFVector2;
    }

    public SFVector2 HA() {
        return this.bsJ;
    }

    public void setRectStop(SFVector2 sFVector2) {
        this.bsJ = sFVector2;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public String bpG() {
        return this.bsK;
    }

    public void lC(String string) {
        this.bsK = string;
    }

    public SFGUID Hy() {
        return this.FontGUID;
    }

    public void cw(SFGUID sFGUID) {
        this.FontGUID = sFGUID;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }

    public float getZ() {
        return this.Z;
    }

    public void setZ(float f2) {
        this.Z = f2;
    }
}

