// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anm
extends amn {
    private int dfe = 0;
    private boolean fkj;
    private mbe fit;
    private mcj fiu;
    private ArrayList fkn;
    private aqe fko;
    private aqe fkp;
    private aqe fkq;
    private aqd fkr;
    private aqd fks;
    private aqd fkt;
    private aqq fku;
    private apt fkv;
    private aqc fkw;

    public anm() {
        super(SFPersistenceWorkerType.LOAD_ONE_CHARACTER);
    }

    public void aiv(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneCharacter", "setCharacterId: Can't set character ID while working");
            assert (false);
            return;
        }
        this.dfe = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fko = (aqe)this.aaj(new aqe());
        this.fkp = (aqe)this.aaj(new aqe());
        this.fkr = (aqd)this.aaj(new aqd());
        this.fks = (aqd)this.aaj(new aqd());
        this.fkt = (aqd)this.aaj(new aqd());
        this.fku = (aqq)this.aaj(new aqq());
        this.fkv = (apt)this.aaj(new apt());
        this.fkq = (aqe)this.aaj(new aqe());
        this.fkw = (aqc)this.aaj(new aqc());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fko);
        this.aai(this.fkp);
        this.aai(this.fkr);
        this.aai(this.fks);
        this.aai(this.fku);
        this.aai(this.fkv);
        this.aai(this.fkq);
        this.aai(this.fkw);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (!this.fkj) {
            if (amt2 == this.fko) {
                this.fit = (mbe)this.fko.bsz();
                this.fkp.aaa(mcj.class, SFPersistenceStorableCategory.SKILL_EXTENSIONS.getPersistenceGUID(this.dfe));
                this.fkp.aem(true);
                this.aaa(this.fkp);
            } else if (amt2 == this.fkp) {
                this.fiu = (mcj)this.fkp.bsz();
                if (this.fiu == null) {
                    this.fiu = new mcj();
                    this.fiu.bjde = new mci[0];
                }
                this.fks.aan(SFPersistenceStorableCategory.REMOTE_CHARACTER_BANK.getPersistenceGUIDRangeBegin(this.dfe), SFPersistenceStorableCategory.REMOTE_CHARACTER_BANK.getPersistenceGUIDRangeEnd(this.dfe));
                this.aaa(this.fks);
                this.fkt.aan(SFPersistenceStorableCategory.REMOTE_CHARACTER_BANK2.getPersistenceGUIDRangeBegin(this.dfe), SFPersistenceStorableCategory.REMOTE_CHARACTER_BANK2.getPersistenceGUIDRangeEnd(this.dfe));
                this.aaa(this.fkt);
                this.fkr.aan(SFPersistenceStorableCategory.REMOTE_CHARACTER_BACKPACK.getPersistenceGUIDRangeBegin(this.dfe), SFPersistenceStorableCategory.REMOTE_CHARACTER_BACKPACK.getPersistenceGUIDRangeEnd(this.dfe));
                this.aaa(this.fkr);
                this.fkq.aaa(mbb.class, SFPersistenceStorableCategory.REIMBURSED.getPersistenceGUID(this.dfe));
                this.fkq.aem(true);
                this.aaa(this.fkq);
                this.fkw.aae(String.valueOf(this.dfe), this.dfe);
                this.aaa(this.fkw);
            } else if (amt2 == this.fks || amt2 == this.fkt || amt2 == this.fkr || amt2 == this.fkq) {
                if (this.fks.bmd() && this.fkt.bmd() && this.fkr.bmd() && this.fkq.bmd()) {
                    if (this.fks.bsy()) {
                        this.fks.aad(this.fit.bjbf);
                        if (this.fkn == null) {
                            this.fkn = ner.rzj();
                        }
                        this.fkn.ensureCapacity(this.fkn.size() + this.fks.bsx().length);
                        this.fkn.addAll(Arrays.asList(this.fks.bsx()));
                    }
                    if (this.fkt.bsy()) {
                        this.fkt.aad(this.fit.bjbg);
                        if (this.fkn == null) {
                            this.fkn = ner.rzj();
                        }
                        this.fkn.ensureCapacity(this.fkn.size() + this.fkt.bsx().length);
                        this.fkn.addAll(Arrays.asList(this.fkt.bsx()));
                    }
                    if (this.fkr.bsy()) {
                        this.fkr.aad(this.fit.bjbe);
                        if (this.fkn == null) {
                            this.fkn = ner.rzj();
                        }
                        this.fkn.ensureCapacity(this.fkn.size() + this.fkr.bsx().length);
                        Collections.addAll(this.fkn, this.fkr.bsx());
                    }
                    if (this.fkq.bsz() != null) {
                        mch mch2 = null;
                        if (this.fkq.bsz() instanceof mch) {
                            mch2 = (mch)this.fkq.bsz();
                        } else if (this.fkq.bsz() instanceof mcc) {
                            mch2 = new mch();
                            mch2.fun = new mcc[]{(mcc)this.fkq.bsz()};
                        } else {
                            nhv.aav(5, "SFPersistenceWorkerLoadOneCharacter", "childWorkerCompleted(): ReimbursedItems for " + this.dfe + " class " + this.fkq.bsz().getClass().getSimpleName() + " is unexpected");
                            this.fkj = true;
                        }
                        if (mch2 != null) {
                            mcc[] mccArray = null;
                            if (this.fit.bjbe.bjda == null) {
                                mccArray = mch2.fun;
                            } else {
                                mccArray = Arrays.copyOf(this.fit.bjbe.bjda, this.fit.bjbe.bjda.length + mch2.fun.length);
                                int n = this.fit.bjbe.bjda.length;
                                for (int i = 0; i < mch2.fun.length; ++i) {
                                    mcc mcc2;
                                    mccArray[n + i] = mcc2 = mch2.fun[i];
                                }
                            }
                            this.fit.bjbe.bjda = mccArray;
                            if (this.fkn == null) {
                                this.fkn = ner.rzj();
                            }
                            this.fkn.add(this.fkq.bol());
                        }
                    }
                    if (this.fkn != null) {
                        this.fku.aac(this.fit, new SFGUID(54, this.dfe, 0));
                        this.aaa(this.fku);
                    }
                }
            } else if (amt2 == this.fku) {
                if (this.fkn == null) {
                    nhv.aav(5, "SFPersistenceWorkerLoadOneCharacter", "childWorkerCompleted: Character saved, but no remote items for character " + this.dfe);
                    assert (false);
                } else {
                    this.fkv.aan(this.fkn);
                    this.aaa(this.fkv);
                }
            } else if (amt2 == this.fkv || amt2 == this.fkw) {
                // empty if block
            }
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }

    @Override
    protected void bmk() {
        this.fit = null;
        this.fiu = null;
        this.fkj = false;
        this.fkn = null;
    }

    @Override
    protected void bmj() {
        if (this.dfe <= 0) {
            this.adx("Invalid character ID " + this.dfe);
            return;
        }
        this.fko.aaa(mbe.class, SFPersistenceStorableCategory.CHARACTER.getPersistenceGUID(this.dfe));
        this.aaa(this.fko);
    }

    public mbe bmp() {
        return this.fit;
    }

    public mcj bmq() {
        return this.fiu;
    }

    public aqc boc() {
        return this.fkw;
    }

    public int bnx() {
        return this.dfe;
    }
}

