// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fka
extends esw {
    private int fhO = 0;
    private int fhP = 5;
    private boolean fhF = false;
    private boolean fhH = false;
    private boolean fhI = false;
    private SFGUID fhT = null;
    private SFGUID aAX = null;
    private SFVector3 fhU = null;
    private jei fhV = null;
    private boolean fhW = false;
    private boolean fhZ = true;
    private boolean fhX = false;
    private boolean fhG = false;
    private boolean fia = false;
    private int[] fhE = new int[0];
    private boolean fhD = false;
    private boolean eCD = false;
    private int fhL = 20;
    private SFVector3 HL = null;
    private jei brW = null;
    private boolean gfQ = false;
    private boolean gfR = false;
    private int fhR = 20;
    private float fhS = 0.31415927f;
    private float Radius = 10.0f;
    private SFVector3 fhK = null;
    private float fhQ = 500.0f;

    public void aBl() {
        assert (this.MessageDelegator != null);
        this.fhG = false;
        this.fhX = true;
        gng gng2 = (gng)this.MessageDelegator.ef(1037);
        gng2.i(this.getGUID());
        gng2.c(this.aAX);
        int n2 = 1;
        n2 = this.fhH ? (n2 |= 0x20) : (this.fhI ? (n2 |= 0x40) : (n2 |= 0x10));
        n2 = this.fhF ? (n2 |= 0x400) : (n2 |= 0x200);
        gng2.setType(n2);
        gng2.I(this.fhE);
        gng2.gQ(this.fhZ);
        gng2.gL(this.fhD);
        gng2.ky(this.eCD);
        gng2.wG(this.fhL);
        gng2.setPosition(this.HL);
        gng2.setRotation(this.brW);
        gng2.kz(this.gfQ);
        gng2.kA(this.gfR);
        gng2.wH(this.fhR);
        gng2.gC(this.fhS);
        gng2.setRadius(this.Radius);
        gng2.aG(this.fhK);
        gng2.gD(this.fhQ);
        this.MessageDelegator.a(gng2);
    }

    public void x(jei jei2) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        jei jei3 = new jei(jei2);
        this.fhK = jei.a(jei3, sFVector3);
        this.fhK.normalize();
        dkh.c(0, "SFMeshObjectSpawner", "setCharacterDirection() THIS IS ROTATION: " + jei2.bPb());
        dkh.c(0, "SFMeshObjectSpawner", "setCharacterDirection() THIS IS DIRECTION: " + this.fhK);
    }

    private void a(kqg kqg2) {
        this.fhX = false;
        this.fhG = true;
        boolean bl2 = this.fia = kqg2.getResult() == 0;
        if (this.fia) {
            this.fhU = kqg2.cej();
            this.fhV = kqg2.cek();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1028: {
                this.a((kqg)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    public boolean aBv() {
        return this.fhG;
    }

    public boolean aBw() {
        return this.fhX;
    }

    public boolean aBB() {
        return this.fia;
    }

    public void gR(boolean bl2) {
        this.fia = bl2;
    }

    public SFVector3 aBx() {
        return this.fhU;
    }

    public jei aBy() {
        return this.fhV;
    }

    public SFGUID aBn() {
        return this.aAX;
    }

    public void fY(SFGUID sFGUID) {
        this.aAX = sFGUID;
    }

    public SFGUID aBu() {
        return this.fhT;
    }

    public void fZ(SFGUID sFGUID) {
        this.fhT = sFGUID;
    }

    public boolean aBz() {
        return this.fhW;
    }

    public void gP(boolean bl2) {
        this.fhW = bl2;
    }

    public boolean aBA() {
        return this.fhZ;
    }

    public void gQ(boolean bl2) {
        this.fhZ = bl2;
    }

    public boolean aBr() {
        return this.fhF;
    }

    public void gM(boolean bl2) {
        this.fhF = bl2;
    }

    public boolean aBs() {
        return this.fhH;
    }

    public void gN(boolean bl2) {
        this.fhH = bl2;
    }

    public boolean aBt() {
        return this.fhI;
    }

    public void gO(boolean bl2) {
        this.fhI = bl2;
    }

    public int[] aBm() {
        return this.fhE;
    }

    public void t(int[] nArray) {
        this.fhE = nArray;
    }

    public boolean aBp() {
        return this.fhD;
    }

    public void gL(boolean bl2) {
        this.fhD = bl2;
    }

    public SFVector3 asR() {
        return this.HL;
    }

    public void aH(SFVector3 sFVector3) {
        this.HL = sFVector3;
    }

    public jei Hm() {
        return this.brW;
    }

    public void l(jei jei2) {
        this.brW = jei2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public SFVector3 aBq() {
        return this.fhK;
    }

    public void aG(SFVector3 sFVector3) {
        this.fhK = sFVector3;
    }
}

