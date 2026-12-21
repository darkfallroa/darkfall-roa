// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dvd
extends cgf {
    private SFVector3 aak = null;
    private nir nex = null;
    private boolean pst = false;
    private int[] pss = new int[0];
    private boolean psh = false;
    private boolean psq = false;
    private boolean psi = false;
    private boolean psj = false;
    private boolean zno = false;
    private SFVector3 pta = null;
    private boolean psu = false;
    private int psv = 10;
    private float Radius = 10.0f;
    private float znp = 0.7853982f;
    private float znq = 100.0f;
    private int psf = 0;
    private int psg = 5;
    private float ptb = 500.0f;
    private int psy = 10;
    private float psz = 0.31415927f;
    private SFGUID psk = null;
    private SFGUID dhp = null;
    private SFVector3 psl = null;
    private nir psm = null;
    private boolean psn = false;
    private boolean psp = false;
    private boolean znr = false;
    private boolean pso = true;
    private boolean psr = false;

    public void atk(boolean bl) {
        this.znr = bl;
    }

    public void gfi() {
        assert (this.MessageDelegator != null);
        this.psq = false;
        this.psp = true;
        mjj mjj2 = (mjj)this.MessageDelegator.aae(1037);
        mjj2.blu(this.getGUID());
        mjj2.ahm(this.dhp);
        int n = 1;
        n = this.psi ? (n |= 0x20) : (this.psj ? (n |= 0x40) : (n |= 0x10));
        n = this.psh ? (n |= 0x400) : (n |= 0x200);
        mjj2.setType(n);
        mjj2.setPosition(this.aak);
        mjj2.setRotation(this.nex);
        mjj2.acw(this.pss);
        mjj2.bml(this.psu);
        mjj2.aeb(this.pta);
        mjj2.awu(this.ptb);
        mjj2.setRadius(this.Radius);
        mjj2.dqq(this.psv);
        mjj2.ang(this.pst);
        mjj2.dqr(this.psy);
        mjj2.awt(this.psz);
        mjj2.bmm(false);
        mjj2.bmn(false);
        this.MessageDelegator.aaa(mjj2);
    }

    public void aap(nir nir2) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        nir nir3 = new nir(nir2);
        this.pta = nir.aaa(nir3, sFVector3);
        this.pta.normalize();
    }

    public void aaa(msa msa2) {
        if (msa2.kph() != 0) {
            ++this.psf;
            if (this.psf >= this.psg) {
                if (!this.pso) {
                    this.psr = false;
                    this.psp = false;
                    this.psq = true;
                    return;
                }
                this.psl = this.aak;
                this.psm = new nir();
                miz miz2 = (miz)this.MessageDelegator.aae(1025);
                miz2.avf(false);
                miz2.bjk(false);
                miz2.ahm(this.dhp);
                miz2.blu(this.getGUID());
                SFVector3 sFVector3 = new SFVector3(this.psl);
                sFVector3.y -= 1.0f;
                miz2.blad = sFVector3.x;
                miz2.blae = sFVector3.y;
                miz2.blaf = sFVector3.z;
                SFVector3 sFVector32 = this.nex.shq();
                sFVector32.z = 0.0f;
                sFVector32.x = 0.0f;
                nir nir2 = new nir(sFVector32);
                assert (nir2.shl());
                miz2.bbm = nir2.x;
                miz2.bbn = nir2.y;
                miz2.bbo = nir2.z;
                miz2.blag = nir2.btms;
                miz2.blac = 1;
                this.MessageDelegator.aaa(miz2);
                this.psp = false;
                this.psq = true;
                this.psr = true;
                return;
            }
            this.Radius *= (float)(this.psf + 1);
            if (this.psf > 2) {
                this.psu = true;
            }
            this.gfi();
            return;
        }
        this.psp = false;
        this.psq = true;
        this.psr = true;
        this.psl = msa2.rop();
        this.psm = msa2.roq();
    }

    public int[] gfu() {
        return this.pss;
    }

    public void abc(int[] nArray) {
        this.pss = nArray;
    }

    public SFGUID etw() {
        return this.dhp;
    }

    public void avi(SFGUID sFGUID) {
        this.dhp = sFGUID;
    }

    public boolean jtb() {
        return this.zno;
    }

    public void atl(boolean bl) {
        this.zno = bl;
    }

    public nir fan() {
        return this.nex;
    }

    public void aad(nir nir2) {
        this.nex = nir2;
    }

    public boolean gfv() {
        return this.pst;
    }

    public void ang(boolean bl) {
        this.pst = bl;
    }

    public SFVector3 gfw() {
        return this.pta;
    }

    public void aeb(SFVector3 sFVector3) {
        this.pta = sFVector3;
    }

    public boolean gfr() {
        return this.psh;
    }

    public void and(boolean bl) {
        this.psh = bl;
    }

    public SFVector3 cvt() {
        return this.aak;
    }

    public void aea(SFVector3 sFVector3) {
        this.aak = sFVector3;
    }

    public boolean gfs() {
        return this.psi;
    }

    public void ane(boolean bl) {
        this.psi = bl;
    }

    public boolean gft() {
        return this.psj;
    }

    public void anf(boolean bl) {
        this.psj = bl;
    }

    public SFGUID gfo() {
        return this.psk;
    }

    public void avj(SFGUID sFGUID) {
        this.psk = sFGUID;
    }

    public boolean gfj() {
        return this.psq;
    }

    public boolean gfk() {
        return this.psp;
    }

    public SFVector3 gfm() {
        return this.psl;
    }

    public nir gfn() {
        return this.psm;
    }

    public boolean gfp() {
        return this.psn;
    }

    public void anb(boolean bl) {
        this.psn = bl;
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
        switch (sFResponseBase.roa()) {
            case 1028: {
                this.aaa((msa)sFResponseBase);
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

    public void setRadius(float f) {
        this.Radius = f;
    }

    public boolean gfq() {
        return this.pso;
    }

    public void anc(boolean bl) {
        this.pso = bl;
    }

    public boolean gfl() {
        return this.psr;
    }

    public void ana(boolean bl) {
        this.psr = bl;
    }
}

