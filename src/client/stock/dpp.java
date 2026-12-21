// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dpp
extends cgf
implements cgj {
    private int RelationType = 64;
    private SFGUID ynz = null;
    private SFGUID yoa = null;
    private SFVector3 DeltaPos = new SFVector3();
    private nir DeltaRot = new nir();
    private int yob = 1;
    private boolean yoc = false;
    private SFVector3 aicu = null;
    private boolean yod = false;
    private boolean yoe = false;
    private int yof = 1;

    public int getRelationType() {
        return this.RelationType;
    }

    public void setRelationType(int n) {
        this.RelationType = n;
    }

    public SFGUID hlj() {
        return this.getGUID();
    }

    public SFGUID jfq() {
        return this.ynz;
    }

    public void bcf(SFGUID sFGUID) {
        this.ynz = sFGUID;
    }

    public SFGUID jfr() {
        return this.yoa;
    }

    public void bcg(SFGUID sFGUID) {
        this.yoa = sFGUID;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void ahc(SFVector3 sFVector3) {
        this.aicu = sFVector3;
    }

    private SFVector3 xjc() {
        SFVector3 sFVector3;
        SFVector3 sFVector32 = sFVector3 = this.DeltaPos != null ? this.DeltaPos : new SFVector3();
        if (this.aicu == null) {
            return sFVector3;
        }
        return new SFVector3(sFVector3.x + this.aicu.x, sFVector3.y + this.aicu.y, sFVector3.z + this.aicu.z);
    }

    public void abu(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        this.DeltaPos = sFVector3;
        this.yoc = true;
    }

    public nir getDeltaRot() {
        return this.DeltaRot;
    }

    public void aac(nir nir2) {
        assert (nir2 != null);
        this.DeltaRot = nir2;
        this.yod = true;
    }

    public int jfs() {
        return this.yob;
    }

    public void cco(int n) {
        this.yob = n;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.jfu();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        this.jfv();
        this.CleanedUp = true;
    }

    public dpp jft() {
        dpp dpp2 = new dpp();
        return dpp2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.yoe) {
            return;
        }
        if (this.yoc || this.yod) {
            if (this.yob == 1) {
                mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
                mlh2.njs = false;
                mlh2.acom = false;
                mlh2.ajnu = false;
                mlh2.qqb = this.ynz;
                mlh2.qqc = this.yoa;
                mlh2.RelationGUID = this.hlj();
                mlh2.afs = this.getGUID();
                int n = 0;
                if (this.yoc) {
                    n = 128;
                }
                if (this.yod) {
                    n |= 0x100;
                }
                mlh2.DeltaPos = this.xjc();
                mlh2.DeltaRot = this.getDeltaRot();
                mlh2.blzl = n;
                this.MessageDelegator.aaa(mlh2);
            } else if (this.yob == 2) {
                mlf mlf2 = (mlf)this.MessageDelegator.aae(777);
                mlf2.ayg(false);
                mlf2.bls(false);
                mlf2.bjk(false);
                mlf2.avf(false);
                mlf2.bim(this.ynz);
                mlf2.bin(this.yoa);
                mlf2.axs(this.hlj());
                mlf2.blu(this.getGUID());
                int n = 0;
                if (this.yoc) {
                    n = 256;
                }
                if (this.yod) {
                    n |= 0x200;
                }
                mlf2.drr(n);
                mlf2.abu(this.xjc());
                mlf2.aac(this.getDeltaRot());
                this.MessageDelegator.aaa(mlf2);
            } else if (this.yob == 3) {
                mld mld2 = (mld)this.MessageDelegator.aae(776);
                mld2.ayg(false);
                mld2.bnb(false);
                mld2.bls(false);
                mld2.bjk(false);
                mld2.avf(false);
                mld2.bim(this.ynz);
                mld2.bin(this.yoa);
                mld2.axs(this.hlj());
                mld2.blu(this.getGUID());
                int n = 0;
                if (this.yoc) {
                    n = 256;
                }
                if (this.yod) {
                    n |= 0x200;
                }
                mld2.drp(n);
                mld2.abu(this.xjc());
                mld2.aac(this.getDeltaRot());
                this.MessageDelegator.aaa(mld2);
            }
        }
        this.yod = false;
        this.yoc = false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 768) {
            if (sFResponseBase.kph() != 0) {
                this.yoe = false;
                if (this.yof > 0) {
                    --this.yof;
                    this.jfu();
                }
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    void jfu() {
        assert (!this.yoe);
        if (this.yob == 1) {
            mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
            mlg2.ayg(false);
            mlg2.avf(true);
            mlg2.bjk(false);
            mlg2.bls(false);
            mlg2.DeltaPos = this.xjc();
            mlg2.DeltaRot = this.DeltaRot;
            mlg2.qqb = this.ynz;
            mlg2.qqc = this.yoa;
            mlg2.RelationGUID = this.hlj();
            mlg2.afs = this.getGUID();
            mlg2.blzl = 64;
            this.MessageDelegator.aaa(mlg2);
        } else if (this.yob == 2) {
            mlf mlf2 = (mlf)this.MessageDelegator.aae(777);
            mlf2.ayg(false);
            mlf2.bls(false);
            mlf2.bjk(false);
            mlf2.avf(true);
            mlf2.abu(this.xjc());
            mlf2.aac(this.getDeltaRot());
            mlf2.bim(this.ynz);
            mlf2.bin(this.yoa);
            mlf2.axs(this.hlj());
            mlf2.blu(this.getGUID());
            mlf2.drr(1 | this.RelationType);
            this.MessageDelegator.aaa(mlf2);
        } else if (this.yob == 3) {
            mld mld2 = (mld)this.MessageDelegator.aae(776);
            mld2.ayg(false);
            mld2.bls(false);
            mld2.bjk(false);
            mld2.avf(true);
            mld2.bnb(false);
            mld2.bim(this.ynz);
            mld2.bin(this.yoa);
            mld2.axs(this.hlj());
            mld2.blu(this.getGUID());
            mld2.drp(1 | this.RelationType);
            mld2.abu(this.xjc());
            mld2.aac(this.getDeltaRot());
            this.MessageDelegator.aaa(mld2);
        } else {
            return;
        }
        this.yoe = true;
        this.yoc = false;
        this.yod = false;
    }

    void jfv() {
        if (!this.yoe) {
            return;
        }
        if (this.yob == 1) {
            mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
            mlh2.ayg(false);
            mlh2.bls(false);
            mlh2.bjk(false);
            mlh2.avf(true);
            mlh2.qqb = this.ynz;
            mlh2.qqc = this.yoa;
            mlh2.RelationGUID = this.hlj();
            mlh2.afs = this.getGUID();
            mlh2.blzl = 1;
            this.MessageDelegator.aaa(mlh2);
        } else if (this.yob == 2) {
            mlf mlf2 = (mlf)this.MessageDelegator.aae(777);
            mlf2.ayg(false);
            mlf2.bls(false);
            mlf2.bjk(false);
            mlf2.avf(true);
            mlf2.qqb = this.ynz;
            mlf2.qqc = this.yoa;
            mlf2.RelationGUID = this.hlj();
            mlf2.afs = this.getGUID();
            mlf2.drr(2);
            this.MessageDelegator.aaa(mlf2);
        } else if (this.yob == 3) {
            mld mld2 = (mld)this.MessageDelegator.aae(776);
            mld2.ayg(false);
            mld2.bls(false);
            mld2.bjk(false);
            mld2.avf(true);
            mld2.bnb(false);
            mld2.bim(this.ynz);
            mld2.bin(this.yoa);
            mld2.axs(this.hlj());
            mld2.blu(this.getGUID());
            mld2.drp(2);
            this.MessageDelegator.aaa(mld2);
        } else {
            return;
        }
        this.yoe = false;
    }
}

