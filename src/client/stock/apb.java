// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class apb
extends amn {
    private int fts = -1;
    private boolean fkj = false;
    private LinkedList ftt;
    private LinkedList ftu = ner.rzo();

    public apb() {
        super(SFPersistenceWorkerType.REQUEST_MULTIPLE_SAVES);
    }

    public void ajd(int n) {
        int n2;
        Object object;
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRequestMultipleSaves", "setMaxPending: Can't set MaxPending while working");
            assert (false);
            return;
        }
        this.fts = n;
        if (this.ftu.size() > this.fts) {
            object = this.ftu.iterator();
            for (n2 = this.ftu.size() - this.fts; n2 > 0; --n2) {
                aqg aqg2 = (aqg)object.next();
                object.remove();
                this.aai(aqg2);
            }
        }
        if (this.ftu.size() < this.fts) {
            for (n2 = this.fts - this.ftu.size(); n2 > 0; --n2) {
                object = (aqg)this.aaj(new aqg());
                this.ftu.add(object);
            }
        }
    }

    public void aab(SFGUID[] sFGUIDArray) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRequestMultipleSaves", "setTargets: Can't set targets while working");
            assert (false);
            return;
        }
        this.ftt = ner.rzo();
        if (sFGUIDArray != null) {
            for (SFGUID sFGUID : sFGUIDArray) {
                this.ftt.add(sFGUID);
            }
        }
    }

    public void aam(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerRequestMultipleSaves", "setTargets: Can't set targets while working");
            assert (false);
            return;
        }
        this.ftt = ner.rzo();
        this.ftt.addAll(collection);
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        aqg aqg2 = (aqg)amt2;
        this.ftu.add(aqg2);
        this.boq();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        if (this.fts <= 0) {
            this.adx("MaxPending isn't set");
            return;
        }
        if (this.ftt == null) {
            this.adx("Targets aren't set");
            return;
        }
        if (this.ftt.isEmpty()) {
            this.adx(null);
            return;
        }
        this.boq();
    }

    private void boq() {
        while (!this.ftu.isEmpty() && this.ftt != null && !this.ftt.isEmpty()) {
            aqg aqg2 = (aqg)this.ftu.pollFirst();
            SFGUID sFGUID = (SFGUID)this.ftt.pollFirst();
            if (this.ftt.isEmpty()) {
                this.ftt = null;
            }
            aqg2.ahm(sFGUID);
            this.aaa(aqg2);
        }
        if (this.ftt == null && !this.bld()) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }
}

