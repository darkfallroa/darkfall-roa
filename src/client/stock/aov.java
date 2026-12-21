// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aov
extends amn {
    private LinkedList fsy = ner.rzo();
    private LinkedList fsz = ner.rzo();
    private LinkedList fta = ner.rzo();
    private LinkedList ftb = ner.rzo();
    private boolean fkj = false;

    public aov() {
        super(SFPersistenceWorkerType.LOAD_ALL_CLANS);
    }

    public void aah(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllClans", "setClanGUIDs: Can't set clan GUIDs while working");
            assert (false);
            return;
        }
        this.fsy.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        while (this.fta.size() < 120) {
            ano ano2 = (ano)this.aaj(new ano());
            this.fta.add(ano2);
        }
    }

    @Override
    public void cleanUp() {
        for (amt amt2 : this.fta) {
            this.aai(amt2);
        }
        this.fta.clear();
        for (amt amt2 : this.ftb) {
            this.aai(amt2);
        }
        this.ftb.clear();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        if (amt2 instanceof ano) {
            ano ano2 = (ano)amt2;
            if (!bl && ano2.bof() != null && net.epa(ano2.bof().esz.getNodeID())) {
                this.fsz.add(new nhz(ano2.boe(), ano2.bof()));
            }
            this.fta.add(ano2);
        } else if (amt2 instanceof apr) {
            apr apr2 = (apr)amt2;
            this.ftb.add((apr)amt2);
        }
        this.boq();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.boq();
    }

    private void boq() {
        if (!this.fkj) {
            amt amt2;
            int n = 0;
            while (!this.fsy.isEmpty() && !this.fta.isEmpty()) {
                amt2 = (ano)this.fta.pollFirst();
                ((ano)amt2).ahj((SFGUID)this.fsy.pollFirst());
                this.aaa(amt2);
                if (++n < 2 || !this.bld()) continue;
                break;
            }
            while (!this.fsz.isEmpty() && !this.ftb.isEmpty()) {
                amt2 = (apr)this.ftb.pollFirst();
                nhz nhz2 = (nhz)this.fsz.pollFirst();
                ((apr)amt2).ahl(new SFGUID(((mbq)nhz2.bszw).esz.getNodeID(), net.bpfz.getObjectSpaceGUID(), net.bpfz.getObjectGUID()));
                ((apr)amt2).aac((mbb)nhz2.bszw, (SFGUID)nhz2.bszv);
                this.aaa(amt2);
            }
        }
        if (!this.bld()) {
            this.adx(this.fkj ? "Child error" : null);
        }
    }
}

