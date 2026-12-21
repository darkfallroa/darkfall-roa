// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;

public class cnp
extends izh {
    public static final int dNZ = 1;
    public static final int dOa = 2;
    public static final int dOb = 4;
    public static final int dOc = 8;
    public static final int dOd = 16;
    public static final int dOe = 32;
    private int dOf;
    private float Radius;
    private float bqz;
    private float bqA;
    private float bqB;
    private float bqC;
    private int bqD;
    private int bqE;
    private int bqF;
    private int bqG;

    public cnp() {
        this.ObjectType = 54;
        this.bqA = 80.0f;
        this.bqB = 10.0f;
        this.bqC = 50.0f;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.lCH = false;
            super.initialize();
            if (this.dOf != 0) {
                this.lU(this.dOf);
                this.Initialized = true;
            } else {
                dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.SFWorldShapeObject", "initialize() : Invalid ObjectShapeType!");
            }
            this.gdW = true;
        }
    }

    @Override
    public void cleanUp() {
        dyu dyu2 = (dyu)this.MessageDelegator.ef(1026);
        dyu2.i(this.GUID);
        dyu2.eE(dyu.aMj);
        dyu2.c(this.ckF);
        this.MessageDelegator.a(dyu2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1027: {
                this.MessageDelegator.bv(this.GUID);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 1024) {
            this.fT(sFResponseBase.Jr());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void lU(int n2) {
        ayr ayr2 = (ayr)this.MessageDelegator.ef(1033);
        ayr2.ey(true);
        ayr2.i(this.GUID);
        ayr2.c(this.ckF);
        ayr2.setWidth(this.bqA);
        ayr2.bT(this.bqB);
        ayr2.bU(this.bqC);
        ayr2.setRadius(this.Radius);
        ayr2.bS(this.bqz);
        ayr2.gA(this.bqD);
        ayr2.gB(this.bqE);
        ayr2.gC(this.bqF);
        ayr2.gD(this.bqG);
        ayr2.gz(n2);
        ayr2.setPosition(this.Position);
        ayr2.setRotation(this.uX());
        this.MessageDelegator.a(ayr2);
    }

    @Override
    protected void ahW() {
    }

    @Override
    protected void ahX() {
    }

    @Override
    protected void ahY() {
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public float GE() {
        return this.bqz;
    }

    public void bS(float f2) {
        this.bqz = f2;
    }

    public float getWidth() {
        return this.bqA;
    }

    public void setWidth(float f2) {
        this.bqA = f2;
    }

    public float getHeight() {
        return this.bqB;
    }

    public void bT(float f2) {
        this.bqB = f2;
    }

    public float GH() {
        return this.bqC;
    }

    public void bU(float f2) {
        this.bqC = f2;
    }

    public int GF() {
        return this.bqD;
    }

    public void gA(int n2) {
        this.bqD = n2;
    }

    public int GG() {
        return this.bqE;
    }

    public void gB(int n2) {
        this.bqE = n2;
    }

    public int GI() {
        return this.bqF;
    }

    public void gC(int n2) {
        this.bqF = n2;
    }

    public int GJ() {
        return this.bqG;
    }

    public void gD(int n2) {
        this.bqG = n2;
    }

    public int ahZ() {
        return this.dOf;
    }

    public void lV(int n2) {
        this.dOf = n2;
    }
}

