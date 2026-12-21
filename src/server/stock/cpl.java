// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cpl
extends esw {
    protected String fG = null;
    protected String dSw = null;
    protected SFGUID dSx = null;
    protected SFVector3 aHb = null;
    private int WH = -1;
    protected float aHc = 0.0f;
    protected SFCityType bwr = SFCityType.Unknown;

    public cpl() {
        this.ObjectType = 105;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
    }

    public float zn() {
        return this.aHc;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public SFGUID aiv() {
        return this.dSx;
    }

    public void eK(SFGUID sFGUID) {
        this.dSx = sFGUID;
    }

    public int pd() {
        return this.WH;
    }

    public void ct(int n2) {
        this.WH = n2;
    }

    public String aiw() {
        return this.dSw;
    }

    public void fy(String string) {
        this.dSw = string;
    }

    public SFCityType Iq() {
        if (this.bwr == null) {
            return SFCityType.Unknown;
        }
        return this.bwr;
    }

    public void a(SFCityType sFCityType) {
        this.bwr = sFCityType;
    }
}

