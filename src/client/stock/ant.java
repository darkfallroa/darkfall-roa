// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;

public class ant
extends amn {
    private int dfe = -1;
    private boolean fkj;
    private aqe fml;
    private aqb fmm;
    private apw fmn;
    private aqj fmo;
    private aqi fmp;
    private aqc fmq;

    public ant() {
        super(SFPersistenceWorkerType.LOAD_ONE_PSO);
    }

    public aiq bon() {
        if (!this.bmd()) {
            nhv.aav(5, "SFPersistenceWorkerLoadPSO", "createPSO: Not completed load of character " + this.dfe);
            assert (false);
            return null;
        }
        if (this.bme()) {
            nhv.aav(5, "SFPersistenceWorkerLoadPSO", "createPSO: Errors during load, can't create PSO for character " + this.dfe);
            assert (false);
            return null;
        }
        if (this.fmn.bme()) {
            nhv.aav(5, "SFPersistenceWorkerLoadPSO", "createPSO: no PSO for character " + this.dfe + " -- account info lookup failed (" + this.fmn.bmf() + "). Returning null; callers that require a PSO must treat this as a failure. Usual cause: login_characters.AccountID has no matching login_accounts row.");
            return null;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.MessageDelegator.kbw().kbs();
        SFGUID sFGUID = this.aiy(this.dfe);
        sFObjectSpaceManager.aaa(sFGUID.getOSGUID());
        aiq aiq2 = new aiq();
        aiq2.setGUID(sFGUID);
        aiq2.aaa(this.fmn.azv(), this.fmn.aei());
        ((mcw)this.fmm.bsm()[0]).aam(aiq2);
        ((mcv)this.fmm.bsm()[1]).aam(aiq2);
        aiq2.agk(0);
        mbe mbe2 = (mbe)this.fml.bsz();
        aiq2.aaa(mbe2);
        sFObjectSpaceManager.aaa(aiq2);
        gei gei2 = (gei)this.MessageDelegator.aap(26881, this.getGUID(), net.bozf);
        gei2.aoo = aiq2.azv();
        gei2.aai = aiq2.awb();
        gei2.dbz = aiq2.getGUID();
        gei2.aol = aiq2.aei();
        this.MessageDelegator.abc(gei2);
        gei2 = (gei)this.MessageDelegator.aap(26881, this.getGUID(), net.aagg);
        gei2.aoo = aiq2.azv();
        gei2.aai = aiq2.awb();
        gei2.dbz = aiq2.getGUID();
        gei2.aol = aiq2.aei();
        this.MessageDelegator.abc(gei2);
        aiq2.aaa(this.fmq);
        return aiq2;
    }

    public SFGUID boo() {
        return this.aiy(this.dfe);
    }

    private final SFGUID aiy(int n) {
        return new SFGUID(this.getGUID().getNodeID(), n, 50);
    }

    @Override
    public String toString() {
        return super.toString() + " CharacterID " + this.dfe;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fmo = (aqj)this.aaj(new aqj());
        this.fmm = (aqb)this.aaj(new aqb());
        this.fml = (aqe)this.aaj(new aqe());
        this.fmp = (aqi)this.aaj(new aqi());
        this.fmn = (apw)this.aaj(new apw());
        this.fmq = (aqc)this.aaj(new aqc());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fml);
        this.aai(this.fmm);
        this.aai(this.fmn);
        this.aai(this.fmo);
        this.aai(this.fmp);
        this.aai(this.fmq);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        Object object;
        mbb mbb2;
        if (bl) {
            if (amt2 == this.fmn) {
                nhv.aav(5, "SFPersistenceWorkerLoadOnePSO", "childWorkerCompleted: Inconsistent character " + this.dfe + " - ignoring it");
                this.adx(null);
                return;
            }
            this.fkj = true;
        }
        if (this.fkj && amt2 == this.fml) {
            nhv.aav(5, "SFPersistenceWorkerLoadOnePSO", "childWorkerCompleted() Character Data NOT FOUND!");
            mbb2 = new mbe();
            object = new mbi();
            ((mbi)object).xqc = new int[0];
            ((mbi)object).bjbo = new float[0];
            ((mbe)mbb2).ajdd = object;
            this.fml.aaa(mbb2);
            this.fkj = false;
        }
        if (!this.fkj) {
            if (amt2 == this.fmn) {
                this.fmm.aaa(new Class[]{mcw.class, mcv.class}, new SFGUID[]{SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(this.dfe), SFPersistenceStorableCategory.TITLES.getPersistenceGUID(this.dfe)});
                this.aaa(this.fmm);
                this.fmp.aiv(this.dfe);
                this.aaa(this.fmp);
            }
            if (amt2 == this.fmm) {
                mbb2 = (mcw)this.fmm.bsm()[0];
                this.fmo.aaa((mcw)mbb2, this.dfe);
                this.aaa(this.fmo);
                this.fmq.aae(((mcw)mbb2).avw() + " " + ((mcw)mbb2).avy(), this.dfe);
                this.aaa(this.fmq);
                object = SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe);
                this.fml.aaa(mbe.class, (SFGUID)object);
                this.aaa(this.fml);
                return;
            }
            if (amt2 == this.fml) {
                // empty if block
            }
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.fmn.aiv(this.dfe);
        this.aaa(this.fmn);
    }

    public int bnx() {
        return this.dfe;
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadPSO", "setCharacterID: Can't set character id while working");
            assert (false);
            return;
        }
        this.dfe = n;
    }
}

