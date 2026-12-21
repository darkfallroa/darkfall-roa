// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ceg
extends esw {
    private static final String dAo = "creature/horse_tail_01.xml";
    private static final String dAp = "Herre_min_hatt.xml";
    private static final String dAq = "se_horse_gallopp";
    private static int dAr = -1;
    private static final int dAs = 1;
    private int dAt = 0;
    private int dAu = -1;
    private int dAv = -1;
    private SFGUID dAw = null;
    private boolean dAx = false;
    private boolean dAy = false;
    private SFGUID dAz = null;
    private SFGUID dAA = null;
    private ber dAB = null;

    public void doTick(SFGameTime sFGameTime) {
        this.acl();
    }

    private void acl() {
        if (this.dAB == null) {
            return;
        }
        igg igg2 = (igg)this.dAB.bu();
        igo igo2 = igg2.bEk();
        if (igo2 == null || igo2.iQE == null) {
            return;
        }
        int n2 = byg.ks(igo2.iQE.fm());
        int n3 = 666;
        if (igo2.iQF != null) {
            n3 = byg.ks(igo2.iQF.fm());
        }
        int n4 = 0;
        switch (n2) {
            case 917504: {
                n4 = 1;
                break;
            }
            default: {
                n4 = 0;
            }
        }
        if (n4 != this.dAt) {
            int n5 = this.lc(n4);
            if (this.dAx) {
                this.dAy = true;
                this.dAv = n5;
            } else {
                if (this.dAw != null) {
                    this.acm();
                }
                if (n4 != 0) {
                    this.lb(n5);
                }
            }
            this.dAt = n4;
        }
    }

    private void lb(int n2) {
        if (n2 > 0) {
            this.dAu = n2;
            gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
            gmp2.mP(false);
            gmp2.ku(true);
            gmp2.setTargetObjectGUID(this.dAB.bu().Jr());
            gmp2.setTargetPosition(this.dAB.bu().getPosition());
            gmp2.setSpecialEffectType(n2);
            gmp2.setPower(0.0f);
            gmp2.kt(true);
            gmp2.setStartTime(0.0);
            gmp2.wC(0);
            gmp2.j(1);
            this.MessageDelegator.w(gmp2);
            this.dAx = true;
        }
    }

    private void acm() {
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.getGUID(), bvd.cZb);
        cvu2.mP(false);
        cvu2.eer = 1;
        cvu2.kl = this.dAw;
        this.MessageDelegator.w(cvu2);
        this.dAw = null;
    }

    private int lc(int n2) {
        return -1;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (dAr < 0) {
            dAr = lut.Q(dAq);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13059: {
                assert (this.dAw == null);
                this.dAx = false;
                ecw ecw2 = (ecw)sFMessageBase;
                this.dAw = ecw2.kl;
                if (!this.dAy) break;
                if (this.dAv != this.dAu) {
                    this.acm();
                }
                this.dAy = false;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public ber acn() {
        return this.dAB;
    }

    public void b(ber ber2) {
        this.dAB = ber2;
        assert (this.dAB.bu() instanceof igg);
        igg igg2 = (igg)this.dAB.bu();
        if (igg2.br() != lft.lem) {
            return;
        }
        this.aco();
    }

    public void aco() {
        this.dAz = this.MessageDelegator.DT();
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        assert (adf2 != null);
        adf2.dh(1);
        adf2.di(64);
        adf2.aH(true);
        adf2.bt(dAo);
        adf2.c(this.dAz);
        adf2.setObjectType(0);
        adf2.i(this.getGUID());
        adf2.bD("");
        adf2.bC("");
        this.MessageDelegator.a(adf2);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 1: {
                exm exm2 = (exm)sFResourceResponseBase;
                if (!exm2.aj().equals(this.dAz)) break;
                if (exm2.getResult() != 0) {
                    return;
                }
                Map map2 = ezk.iG(this.dAB.bu().getFileName());
                assert (map2 != null);
                dqc dqc2 = (dqc)map2.get("AttachPoint_Mount_Horse_Tail");
                if (dqc2 == null) {
                    return;
                }
                this.dAA = this.MessageDelegator.DT();
                hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
                hgf2.ze(1);
                hgf2.bU(dqc2.getRotation());
                hgf2.bT(dqc2.kD());
                hgf2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
                hgf2.b(false);
                hgf2.G(this.dAA);
                hgf2.ac(false);
                hgf2.bh(this.dAB.bu().Jr());
                hgf2.bi(this.dAz);
                hgf2.bd(dqc2.oo());
                hgf2.i(this.getGUID());
                hgf2.mP(true);
                hgf2.ey(true);
                this.MessageDelegator.a(hgf2);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void cleanUp() {
        jad jad2;
        super.cleanUp();
        if (this.dAz != null) {
            jad2 = (dyu)this.MessageDelegator.ef(1026);
            assert (jad2 != null);
            ((cxd)jad2).c(this.dAz);
            jad2.i(this.getGUID());
            ((dyu)jad2).eE(dyu.aMk);
            this.MessageDelegator.a(jad2);
            this.MessageDelegator.gA(this.dAz);
            this.dAz = null;
        }
        if (this.dAA != null) {
            jad2 = (hgf)this.MessageDelegator.ef(775);
            ((hgf)jad2).ze(2);
            ((age)jad2).G(this.dAA);
            jad2.i(this.getGUID());
            jad2.mP(true);
            this.MessageDelegator.a(jad2);
            this.MessageDelegator.gA(this.dAA);
            this.dAA = null;
        }
    }
}

