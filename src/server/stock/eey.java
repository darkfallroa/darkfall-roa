// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eey
extends esw {
    private SFVector3 HL = null;
    private jei brW = null;
    private boolean fhD = false;
    private int[] fhE = new int[0];
    private boolean fhF = false;
    private boolean fhG = false;
    private boolean fhH = false;
    private boolean fhI = false;
    private boolean fhJ = false;
    private SFVector3 fhK = null;
    private boolean eCD = false;
    private int fhL = 10;
    private float Radius = 10.0f;
    private float fhM = 0.7853982f;
    private float fhN = 100.0f;
    private int fhO = 0;
    private int fhP = 5;
    private float fhQ = 500.0f;
    private int fhR = 10;
    private float fhS = 0.31415927f;
    private SFGUID fhT = null;
    private SFGUID aAX = null;
    private SFVector3 fhU = null;
    private jei fhV = null;
    private boolean fhW = false;
    private boolean fhX = false;
    private boolean fhY = false;
    private boolean fhZ = true;
    private boolean fia = false;

    public void gJ(boolean bl2) {
        this.fhY = bl2;
    }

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
        gng2.setPosition(this.HL);
        gng2.setRotation(this.brW);
        gng2.I(this.fhE);
        gng2.ky(this.eCD);
        gng2.aG(this.fhK);
        gng2.gD(this.fhQ);
        gng2.setRadius(this.Radius);
        gng2.wG(this.fhL);
        gng2.gL(this.fhD);
        gng2.wH(this.fhR);
        gng2.gC(this.fhS);
        gng2.kz(false);
        gng2.kA(false);
        this.MessageDelegator.a(gng2);
    }

    public void x(jei jei2) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        jei jei3 = new jei(jei2);
        this.fhK = jei.a(jei3, sFVector3);
        this.fhK.normalize();
    }

    public void a(kqg kqg2) {
        if (kqg2.getResult() != 0) {
            ++this.fhO;
            if (this.fhO >= this.fhP) {
                if (!this.fhZ) {
                    this.fia = false;
                    this.fhX = false;
                    this.fhG = true;
                    return;
                }
                this.fhU = this.HL;
                this.fhV = new jei();
                bog bog2 = (bog)this.MessageDelegator.ef(1025);
                bog2.mP(false);
                bog2.ey(false);
                bog2.c(this.aAX);
                bog2.i(this.getGUID());
                SFVector3 sFVector3 = new SFVector3(this.fhU);
                sFVector3.y -= 1.0f;
                bog2.cIC = sFVector3.x;
                bog2.cID = sFVector3.y;
                bog2.cIE = sFVector3.z;
                SFVector3 sFVector32 = this.brW.bPb();
                sFVector32.z = 0.0f;
                sFVector32.x = 0.0f;
                jei jei2 = new jei(sFVector32);
                assert (jei2.bOY());
                bog2.cym = jei2.x;
                bog2.cyn = jei2.y;
                bog2.cyo = jei2.z;
                bog2.cIF = jei2.jxk;
                bog2.cIB = 1;
                this.MessageDelegator.a(bog2);
                this.fhX = false;
                this.fhG = true;
                this.fia = true;
                return;
            }
            this.Radius *= (float)(this.fhO + 1);
            if (this.fhO > 2) {
                this.eCD = true;
            }
            this.aBl();
            return;
        }
        this.fhX = false;
        this.fhG = true;
        this.fia = true;
        this.fhU = kqg2.cej();
        this.fhV = kqg2.cek();
    }

    public int[] aBm() {
        return this.fhE;
    }

    public void t(int[] nArray) {
        this.fhE = nArray;
    }

    public SFGUID aBn() {
        return this.aAX;
    }

    public void fY(SFGUID sFGUID) {
        this.aAX = sFGUID;
    }

    public boolean aBo() {
        return this.fhJ;
    }

    public void gK(boolean bl2) {
        this.fhJ = bl2;
    }

    public jei Hm() {
        return this.brW;
    }

    public void l(jei jei2) {
        this.brW = jei2;
    }

    public boolean aBp() {
        return this.fhD;
    }

    public void gL(boolean bl2) {
        this.fhD = bl2;
    }

    public SFVector3 aBq() {
        return this.fhK;
    }

    public void aG(SFVector3 sFVector3) {
        this.fhK = sFVector3;
    }

    public boolean aBr() {
        return this.fhF;
    }

    public void gM(boolean bl2) {
        this.fhF = bl2;
    }

    public SFVector3 asR() {
        return this.HL;
    }

    public void aH(SFVector3 sFVector3) {
        this.HL = sFVector3;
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

    public SFGUID aBu() {
        return this.fhT;
    }

    public void fZ(SFGUID sFGUID) {
        this.fhT = sFGUID;
    }

    public boolean aBv() {
        return this.fhG;
    }

    public boolean aBw() {
        return this.fhX;
    }

    public SFVector3 aBx() {
        return this.fhU;
    }

    public jei aBy() {
        return this.fhV;
    }

    public boolean aBz() {
        return this.fhW;
    }

    public void gP(boolean bl2) {
        this.fhW = bl2;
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

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public boolean aBA() {
        return this.fhZ;
    }

    public void gQ(boolean bl2) {
        this.fhZ = bl2;
    }

    public boolean aBB() {
        return this.fia;
    }

    public void gR(boolean bl2) {
        this.fia = bl2;
    }
}

