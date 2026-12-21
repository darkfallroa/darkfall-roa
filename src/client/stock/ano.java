// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ano
extends amn {
    private SFGUID fjl;
    private mbq fld;
    private boolean fkj;
    private aqe fle;
    private aqk flf;
    private aql flg;
    private aqd fkr;
    private aqd flh;
    private aqd fli;
    private aqq flj;
    private apt flk;
    private apt fll;
    private apt flm;
    private apr fln;
    private boolean flo = false;
    private boolean flp = false;
    private boolean flq = false;

    public ano() {
        super(SFPersistenceWorkerType.LOAD_ONE_CLAN);
    }

    public SFGUID boe() {
        return this.fjl;
    }

    public mbq bof() {
        return this.fld;
    }

    public void ahj(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadOneClan", "setClanPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.fjl = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.flf = (aqk)this.aaj(new aqk());
        this.fkr = (aqd)this.aaj(new aqd());
        this.flh = (aqd)this.aaj(new aqd());
        this.fli = (aqd)this.aaj(new aqd());
        this.flg = (aql)this.aaj(new aql());
        this.flj = (aqq)this.aaj(new aqq());
        this.flk = (apt)this.aaj(new apt());
        this.fll = (apt)this.aaj(new apt());
        this.flm = (apt)this.aaj(new apt());
        this.fle = (aqe)this.aaj(new aqe());
        this.fln = (apr)this.aaj(new apr());
    }

    @Override
    public void cleanUp() {
        this.aai(this.flf);
        this.aai(this.fle);
        this.aai(this.fkr);
        this.aai(this.flh);
        this.aai(this.fli);
        this.aai(this.flg);
        this.aai(this.flj);
        this.aai(this.flk);
        this.aai(this.fll);
        this.aai(this.flm);
        this.aai(this.fln);
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (!this.fkj) {
            if (amt2 == this.fle) {
                this.fld = (mbq)this.fle.bsz();
                this.fkr.aan(SFPersistenceStorableCategory.REMOTE_CLANVAULT.getPersistenceGUIDRangeBegin(this.fjl.getObjectSpaceGUID()), SFPersistenceStorableCategory.REMOTE_CLANVAULT.getPersistenceGUIDRangeEnd(this.fjl.getObjectSpaceGUID()));
                this.aaa(this.fkr);
            } else if (amt2 == this.fkr) {
                if (this.fkr.bsy()) {
                    this.fkr.aad(this.fld.bjbu);
                }
                this.flh.aan(SFPersistenceStorableCategory.REMOTE_CLANVAULT2.getPersistenceGUIDRangeBegin(this.fjl.getObjectSpaceGUID()), SFPersistenceStorableCategory.REMOTE_CLANVAULT2.getPersistenceGUIDRangeEnd(this.fjl.getObjectSpaceGUID()));
                this.aaa(this.flh);
            } else if (amt2 == this.flh) {
                if (this.flh.bsy()) {
                    this.flh.aad(this.fld.bjbv);
                }
                this.fli.aan(SFPersistenceStorableCategory.REMOTE_CLANVAULT3.getPersistenceGUIDRangeBegin(this.fjl.getObjectSpaceGUID()), SFPersistenceStorableCategory.REMOTE_CLANVAULT3.getPersistenceGUIDRangeEnd(this.fjl.getObjectSpaceGUID()));
                this.aaa(this.fli);
            } else if (amt2 == this.fli) {
                if (this.fli.bsy()) {
                    this.fli.aad(this.fld.bjbw);
                    this.flj.aac(this.fld, this.fjl);
                    this.aaa(this.flj);
                } else if (this.fkr.bsy() || this.flh.bsy()) {
                    this.flj.aac(this.fld, this.fjl);
                    this.aaa(this.flj);
                } else {
                    this.vni();
                }
            } else if (amt2 == this.flj) {
                ArrayList arrayList;
                if (this.fkr.bsy()) {
                    arrayList = ner.rzj();
                    arrayList.ensureCapacity(arrayList.size() + this.fkr.bsx().length);
                    Collections.addAll(arrayList, this.fkr.bsx());
                    this.flk.aan(arrayList);
                    this.flo = true;
                }
                if (this.flh.bsy()) {
                    arrayList = ner.rzj();
                    arrayList.ensureCapacity(arrayList.size() + this.flh.bsx().length);
                    Collections.addAll(arrayList, this.flh.bsx());
                    this.fll.aan(arrayList);
                    this.flp = true;
                }
                if (this.fli.bsy()) {
                    arrayList = ner.rzj();
                    arrayList.ensureCapacity(arrayList.size() + this.fli.bsx().length);
                    Collections.addAll(arrayList, this.fli.bsx());
                    this.flm.aan(arrayList);
                    this.flq = true;
                }
                if (this.flo) {
                    this.aaa(this.flk);
                }
                if (this.flp) {
                    this.aaa(this.fll);
                }
                if (this.flq) {
                    this.aaa(this.flm);
                }
            } else if (amt2 == this.flk || amt2 == this.fll || amt2 == this.flm) {
                if (amt2 == this.flk && (this.flp || this.flq)) {
                    this.flo = false;
                } else if (amt2 == this.fll && (this.flo || this.flq)) {
                    this.flp = false;
                } else if (amt2 == this.flm && (this.flo || this.flp)) {
                    this.flq = false;
                } else {
                    this.vni();
                }
            } else if (amt2 == this.fln) {
                this.flf.aab(this.fld, this.fld.esz);
                this.aaa(this.flf);
            } else if (amt2 == this.flf) {
                this.flg.aab(this.fld, this.fld.esz);
                this.aaa(this.flg);
            } else if (amt2 != this.flg) {
                nhv.aav(5, "SFPersistenceWorkerLoadOneClan", "childWorkerCompleted: Clan " + String.valueOf(this.fjl) + ": Unhandled child " + String.valueOf(amt2));
                assert (false);
            }
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }

    @Override
    protected void bmk() {
        this.fkj = false;
        this.fld = null;
    }

    @Override
    protected void bmj() {
        if (this.fjl == null) {
            this.adx("PersistenceGUID is null");
            return;
        }
        this.fle.aaa(mbq.class, this.fjl);
        this.aaa(this.fle);
    }

    private void vni() {
        int n = this.fld.esz.getNodeID();
        if (!net.epa(n)) {
            nhv.aav(3, "SFPersistenceWorkerLoadOneClan", "clan " + String.valueOf(this.fjl) + " lives on gamelogic node " + n + " which this instance does not run - not creating it here.");
            this.fld = null;
            this.adx(null);
            return;
        }
        this.fln.ahl(net.acu(net.bpfz, n));
        this.fln.aac(this.fld, this.fjl);
        this.aaa(this.fln);
    }
}

