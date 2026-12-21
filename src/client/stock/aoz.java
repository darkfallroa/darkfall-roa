// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aoz
extends amn {
    private int fbd;
    private LinkedList ftl;
    private LinkedList ftm = ner.rzo();
    private Set ftn;
    private boolean fkj;
    private aqa fto;

    public aoz() {
        super(SFPersistenceWorkerType.LOAD_ALL_PSO);
    }

    public void ajc(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerInitialPSOLoad", "setServerIndex: Can't set while working");
            assert (false);
            return;
        }
        this.fbd = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fto = (aqa)this.aaj(new aqa());
        if (this.ftm.isEmpty()) {
            for (int i = 0; i < 20; ++i) {
                this.ftm.add((ant)this.aaj(new ant()));
            }
        }
    }

    @Override
    public void cleanUp() {
        this.aai(this.fto);
        for (ant ant2 : this.ftm) {
            this.aai(ant2);
        }
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (!this.fkj) {
            if (amt2 == this.fto) {
                for (SFGUID sFGUID : this.fto.bsj()) {
                    this.ftl.add(sFGUID.getObjectSpaceGUID());
                }
            } else {
                this.aaa((ant)amt2);
                this.ftm.add((ant)amt2);
            }
            this.bru();
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child error" : null);
        }
    }

    @Override
    protected void bmk() {
        this.fkj = false;
        this.ftl = ner.rzo();
        this.ftn = ner.rzu();
    }

    @Override
    protected void bmj() {
        this.fto.ajc(this.fbd);
        this.aaa(this.fto);
    }

    private final void bru() {
        while (!this.ftl.isEmpty() && !this.ftm.isEmpty()) {
            int n = (Integer)this.ftl.pollFirst();
            ant ant2 = (ant)this.ftm.pollFirst();
            ant2.aiv(n);
            this.aaa((amt)ant2);
        }
    }

    private final void aaa(ant ant2) {
        aiq aiq2 = ant2.bon();
        this.ftn.add(ant2.boo());
    }

    public Set brv() {
        return this.ftn;
    }
}

