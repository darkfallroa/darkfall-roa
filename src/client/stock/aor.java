// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aor
extends amn {
    private LinkedList fsm = ner.rzo();
    private LinkedList fsn = ner.rzo();
    private LinkedList fso = ner.rzo();
    private LinkedList fsp = ner.rzo();
    private boolean fkj = false;

    public aor() {
        super(SFPersistenceWorkerType.LOAD_ALL_ALLIANCES);
    }

    public void aad(Collection collection) {
        if (this.bmc()) {
            return;
        }
        this.fsm.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        while (this.fso.size() < 10) {
            anl anl2 = (anl)this.aaj(new anl());
            this.fso.add(anl2);
        }
    }

    @Override
    public void cleanUp() {
        for (amt amt2 : this.fso) {
            this.aai(amt2);
        }
        this.fso.clear();
        for (amt amt2 : this.fsp) {
            this.aai(amt2);
        }
        this.fsp.clear();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (amt2 instanceof anl) {
            anl anl2 = (anl)amt2;
            if (!bl) {
                this.fsn.add(new nhz(anl2.boa(), anl2.bob()));
            }
            this.fso.add(anl2);
        } else if (amt2 instanceof apr) {
            apr apr2 = (apr)amt2;
            this.fsp.add(apr2);
        }
        this.boq();
    }

    @Override
    protected void bmj() {
        this.boq();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    private void boq() {
        if (!this.fkj) {
            amt amt2;
            int n = 0;
            while (!this.fsm.isEmpty() && !this.fso.isEmpty()) {
                amt2 = (anl)this.fso.pollFirst();
                ((anl)amt2).ahi((SFGUID)this.fsm.pollFirst());
                this.aaa(amt2);
                if (++n < 2 || !this.bld()) continue;
                break;
            }
            while (!this.fsn.isEmpty() && !this.fsp.isEmpty()) {
                amt2 = (apr)this.fsp.pollFirst();
                nhz nhz2 = (nhz)this.fsn.pollFirst();
                ((apr)amt2).ahl(new SFGUID(((mbd)nhz2.bszw).eeu().getNodeID(), net.bpga.getObjectSpaceGUID(), net.bpga.getObjectGUID()));
                ((apr)amt2).aac((mbb)nhz2.bszw, (SFGUID)nhz2.bszv);
                this.aaa(amt2);
            }
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child error" : null);
        }
    }
}

