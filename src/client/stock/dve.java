// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;

public class dve
extends duw {
    public static final int znt = 1;
    public static final int znu = 2;
    public static final int znv = 4;
    public static final int znw = 8;
    public static final int znx = 16;
    public static final int zny = 32;
    private int znz;
    private float Radius;
    private float zoa;
    private float zob;
    private float zoc;
    private float zod;
    private int zoe;
    private int zof;
    private int zog;
    private int zoh;

    public dve() {
        this.ObjectType = 54;
        this.zob = 80.0f;
        this.zoc = 10.0f;
        this.zod = 50.0f;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.znc = false;
            super.initialize();
            if (this.znz != 0) {
                this.cey(this.znz);
                this.Initialized = true;
            } else {
                nhv.aav(5, "spenefett.gamelogic.framework.object.worldobject.SFWorldShapeObject", "initialize() : Invalid ObjectShapeType!");
            }
            this.rno = true;
        }
    }

    @Override
    public void cleanUp() {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.blu(this.GUID);
        mjc2.cqn(mjc.aiux);
        mjc2.ahm(this.ple);
        this.MessageDelegator.aaa(mjc2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1027: {
                this.MessageDelegator.aoi(this.GUID);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 1024) {
            this.bdt(sFResponseBase.gau());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    private void cey(int n) {
        mji mji2 = (mji)this.MessageDelegator.aae(1033);
        mji2.bjk(true);
        mji2.blu(this.GUID);
        mji2.ahm(this.ple);
        mji2.apk(this.zob);
        mji2.apl(this.zoc);
        mji2.apm(this.zod);
        mji2.setRadius(this.Radius);
        mji2.apj(this.zoa);
        mji2.cez(this.zoe);
        mji2.cfa(this.zof);
        mji2.cfb(this.zog);
        mji2.cfc(this.zoh);
        mji2.cvr(n);
        mji2.setPosition(this.Position);
        mji2.setRotation(this.cob());
        this.MessageDelegator.aaa(mji2);
    }

    @Override
    protected void jrs() {
    }

    @Override
    protected void jrn() {
    }

    @Override
    protected void jro() {
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public float jtc() {
        return this.zoa;
    }

    public void apj(float f) {
        this.zoa = f;
    }

    public float jtd() {
        return this.zob;
    }

    public void apk(float f) {
        this.zob = f;
    }

    public float jte() {
        return this.zoc;
    }

    public void apl(float f) {
        this.zoc = f;
    }

    public float jtf() {
        return this.zod;
    }

    public void apm(float f) {
        this.zod = f;
    }

    public int jtg() {
        return this.zoe;
    }

    public void cez(int n) {
        this.zoe = n;
    }

    public int jth() {
        return this.zof;
    }

    public void cfa(int n) {
        this.zof = n;
    }

    public int jti() {
        return this.zog;
    }

    public void cfb(int n) {
        this.zog = n;
    }

    public int jtj() {
        return this.zoh;
    }

    public void cfc(int n) {
        this.zoh = n;
    }

    public int jtk() {
        return this.znz;
    }

    public void cfd(int n) {
        this.znz = n;
    }
}

