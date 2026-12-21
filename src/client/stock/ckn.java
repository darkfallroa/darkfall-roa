// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ckn
extends cgf {
    private int psf = 0;
    private int psg = 5;
    private boolean psh = false;
    private boolean psi = false;
    private boolean psj = false;
    private SFGUID psk = null;
    private SFGUID dhp = null;
    private SFVector3 psl = null;
    private nir psm = null;
    private boolean psn = false;
    private boolean pso = true;
    private boolean psp = false;
    private boolean psq = false;
    private boolean psr = false;
    private int[] pss = new int[0];
    private boolean pst = false;
    private boolean psu = false;
    private int psv = 20;
    private SFVector3 aak = null;
    private nir nex = null;
    private boolean psw = false;
    private boolean psx = false;
    private int psy = 20;
    private float psz = 0.31415927f;
    private float Radius = 10.0f;
    private SFVector3 pta = null;
    private float ptb = 500.0f;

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
        mjj2.acw(this.pss);
        mjj2.anc(this.pso);
        mjj2.ang(this.pst);
        mjj2.bml(this.psu);
        mjj2.dqq(this.psv);
        mjj2.setPosition(this.aak);
        mjj2.setRotation(this.nex);
        mjj2.bmm(this.psw);
        mjj2.bmn(this.psx);
        mjj2.dqr(this.psy);
        mjj2.awt(this.psz);
        mjj2.setRadius(this.Radius);
        mjj2.aeb(this.pta);
        mjj2.awu(this.ptb);
        this.MessageDelegator.aaa(mjj2);
    }

    public void aap(nir nir2) {
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        nir nir3 = new nir(nir2);
        this.pta = nir.aaa(nir3, sFVector3);
        this.pta.normalize();
        nhv.aav(0, "SFMeshObjectSpawner", "setCharacterDirection() THIS IS ROTATION: " + String.valueOf(nir2.shq()));
        nhv.aav(0, "SFMeshObjectSpawner", "setCharacterDirection() THIS IS DIRECTION: " + String.valueOf(this.pta));
    }

    private void aaa(msa msa2) {
        this.psp = false;
        this.psq = true;
        boolean bl = this.psr = msa2.kph() == 0;
        if (this.psr) {
            this.psl = msa2.rop();
            this.psm = msa2.roq();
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

    public boolean gfj() {
        return this.psq;
    }

    public boolean gfk() {
        return this.psp;
    }

    public boolean gfl() {
        return this.psr;
    }

    public void ana(boolean bl) {
        this.psr = bl;
    }

    public SFVector3 gfm() {
        return this.psl;
    }

    public nir gfn() {
        return this.psm;
    }

    public SFGUID etw() {
        return this.dhp;
    }

    public void avi(SFGUID sFGUID) {
        this.dhp = sFGUID;
    }

    public SFGUID gfo() {
        return this.psk;
    }

    public void avj(SFGUID sFGUID) {
        this.psk = sFGUID;
    }

    public boolean gfp() {
        return this.psn;
    }

    public void anb(boolean bl) {
        this.psn = bl;
    }

    public boolean gfq() {
        return this.pso;
    }

    public void anc(boolean bl) {
        this.pso = bl;
    }

    public boolean gfr() {
        return this.psh;
    }

    public void and(boolean bl) {
        this.psh = bl;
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

    public int[] gfu() {
        return this.pss;
    }

    public void abc(int[] nArray) {
        this.pss = nArray;
    }

    public boolean gfv() {
        return this.pst;
    }

    public void ang(boolean bl) {
        this.pst = bl;
    }

    public SFVector3 cvt() {
        return this.aak;
    }

    public void aea(SFVector3 sFVector3) {
        this.aak = sFVector3;
    }

    public nir fan() {
        return this.nex;
    }

    public void aad(nir nir2) {
        this.nex = nir2;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public SFVector3 gfw() {
        return this.pta;
    }

    public void aeb(SFVector3 sFVector3) {
        this.pta = sFVector3;
    }
}

