// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kli
extends esw
implements lct {
    private int RelationType = 64;
    private SFGUID kzz = null;
    private SFGUID kzA = null;
    private SFVector3 DeltaPos = new SFVector3();
    private jei DeltaRot = new jei();
    private int kzB = 1;
    private boolean kzC = false;
    private boolean kzD = false;
    private boolean kzE = false;
    private int kzF = 1;

    public int getRelationType() {
        return this.RelationType;
    }

    public void setRelationType(int n2) {
        this.RelationType = n2;
    }

    public SFGUID jh() {
        return this.getGUID();
    }

    public SFGUID ccs() {
        return this.kzz;
    }

    public void lU(SFGUID sFGUID) {
        this.kzz = sFGUID;
    }

    public SFGUID cct() {
        return this.kzA;
    }

    public void lV(SFGUID sFGUID) {
        this.kzA = sFGUID;
    }

    public SFVector3 getDeltaPos() {
        return this.DeltaPos;
    }

    public void setDeltaPos(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        this.DeltaPos = sFVector3;
        this.kzC = true;
    }

    public jei getDeltaRot() {
        return this.DeltaRot;
    }

    public void setDeltaRot(jei jei2) {
        assert (jei2 != null);
        this.DeltaRot = jei2;
        this.kzD = true;
    }

    public int ccu() {
        return this.kzB;
    }

    public void Hu(int n2) {
        this.kzB = n2;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.ccw();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        this.ccx();
        this.CleanedUp = true;
    }

    public kli ccv() {
        kli kli2 = new kli();
        return kli2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.kzE) {
            return;
        }
        if (this.kzC || this.kzD) {
            if (this.kzB == 1) {
                clc clc2 = (clc)this.MessageDelegator.ef(778);
                clc2.V = false;
                clc2.jse = false;
                clc2.awP = false;
                clc2.amv = this.kzz;
                clc2.amw = this.kzA;
                clc2.RelationGUID = this.jh();
                clc2.ada = this.getGUID();
                int n2 = 0;
                if (this.kzC) {
                    n2 = 128;
                }
                if (this.kzD) {
                    n2 |= 0x100;
                }
                clc2.DeltaPos = this.getDeltaPos();
                clc2.DeltaRot = this.getDeltaRot();
                clc2.dIO = n2;
                this.MessageDelegator.a(clc2);
            } else if (this.kzB == 2) {
                fqy fqy2 = (fqy)this.MessageDelegator.ef(777);
                fqy2.b(false);
                fqy2.mN(false);
                fqy2.ey(false);
                fqy2.mP(false);
                fqy2.bh(this.kzz);
                fqy2.bi(this.kzA);
                fqy2.G(this.jh());
                fqy2.i(this.getGUID());
                int n3 = 0;
                if (this.kzC) {
                    n3 = 256;
                }
                if (this.kzD) {
                    n3 |= 0x200;
                }
                fqy2.uh(n3);
                fqy2.setDeltaPos(this.getDeltaPos());
                fqy2.setDeltaRot(this.getDeltaRot());
                this.MessageDelegator.a(fqy2);
            } else if (this.kzB == 3) {
                ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
                ixf2.b(false);
                ixf2.my(false);
                ixf2.mN(false);
                ixf2.ey(false);
                ixf2.mP(false);
                ixf2.bh(this.kzz);
                ixf2.bi(this.kzA);
                ixf2.G(this.jh());
                ixf2.i(this.getGUID());
                int n4 = 0;
                if (this.kzC) {
                    n4 = 256;
                }
                if (this.kzD) {
                    n4 |= 0x200;
                }
                ixf2.Eo(n4);
                ixf2.setDeltaPos(this.getDeltaPos());
                ixf2.setDeltaRot(this.getDeltaRot());
                this.MessageDelegator.a(ixf2);
            }
        }
        this.kzD = false;
        this.kzC = false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 768) {
            if (sFResponseBase.getResult() != 0) {
                this.kzE = false;
                if (this.kzF > 0) {
                    --this.kzF;
                    this.ccw();
                }
            }
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    void ccw() {
        assert (!this.kzE);
        if (this.kzB == 1) {
            lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
            lcu2.b(false);
            lcu2.mP(true);
            lcu2.ey(false);
            lcu2.mN(false);
            lcu2.DeltaPos = this.DeltaPos;
            lcu2.DeltaRot = this.DeltaRot;
            lcu2.amv = this.kzz;
            lcu2.amw = this.kzA;
            lcu2.RelationGUID = this.jh();
            lcu2.ada = this.getGUID();
            lcu2.dIO = 64;
            this.MessageDelegator.a(lcu2);
        } else if (this.kzB == 2) {
            fqy fqy2 = (fqy)this.MessageDelegator.ef(777);
            fqy2.b(false);
            fqy2.mN(false);
            fqy2.ey(false);
            fqy2.mP(true);
            fqy2.setDeltaPos(this.getDeltaPos());
            fqy2.setDeltaRot(this.getDeltaRot());
            fqy2.bh(this.kzz);
            fqy2.bi(this.kzA);
            fqy2.G(this.jh());
            fqy2.i(this.getGUID());
            fqy2.uh(1 | this.RelationType);
            this.MessageDelegator.a(fqy2);
        } else if (this.kzB == 3) {
            ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
            ixf2.b(false);
            ixf2.mN(false);
            ixf2.ey(false);
            ixf2.mP(true);
            ixf2.my(false);
            ixf2.bh(this.kzz);
            ixf2.bi(this.kzA);
            ixf2.G(this.jh());
            ixf2.i(this.getGUID());
            ixf2.Eo(1 | this.RelationType);
            ixf2.setDeltaPos(this.getDeltaPos());
            ixf2.setDeltaRot(this.getDeltaRot());
            this.MessageDelegator.a(ixf2);
        } else {
            return;
        }
        this.kzE = true;
        this.kzC = false;
        this.kzD = false;
    }

    void ccx() {
        if (!this.kzE) {
            return;
        }
        if (this.kzB == 1) {
            clc clc2 = (clc)this.MessageDelegator.ef(778);
            clc2.b(false);
            clc2.mN(false);
            clc2.ey(false);
            clc2.mP(true);
            clc2.amv = this.kzz;
            clc2.amw = this.kzA;
            clc2.RelationGUID = this.jh();
            clc2.ada = this.getGUID();
            clc2.dIO = 1;
            this.MessageDelegator.a(clc2);
        } else if (this.kzB == 2) {
            fqy fqy2 = (fqy)this.MessageDelegator.ef(777);
            fqy2.b(false);
            fqy2.mN(false);
            fqy2.ey(false);
            fqy2.mP(true);
            fqy2.amv = this.kzz;
            fqy2.amw = this.kzA;
            fqy2.RelationGUID = this.jh();
            fqy2.ada = this.getGUID();
            fqy2.uh(2);
            this.MessageDelegator.a(fqy2);
        } else if (this.kzB == 3) {
            ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
            ixf2.b(false);
            ixf2.mN(false);
            ixf2.ey(false);
            ixf2.mP(true);
            ixf2.my(false);
            ixf2.bh(this.kzz);
            ixf2.bi(this.kzA);
            ixf2.G(this.jh());
            ixf2.i(this.getGUID());
            ixf2.Eo(2);
            this.MessageDelegator.a(ixf2);
        } else {
            return;
        }
        this.kzE = false;
    }
}

