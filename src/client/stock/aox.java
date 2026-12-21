// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aox
extends amn {
    private LinkedList fsr = ner.rzo();
    private LinkedList fss = ner.rzo();
    private boolean fkj;

    public void aaj(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllLocalStorage", "setLocalStorageGUIDs: Can't set local storage GUIDs while working");
            assert (false);
            return;
        }
        this.fsr.addAll(collection);
    }

    public aox() {
        super(SFPersistenceWorkerType.LOAD_ALL_LOCAL_STORAGE);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i = 0; i < 10; ++i) {
            this.fss.add((anr)this.aaj(new anr()));
        }
    }

    @Override
    public void cleanUp() {
        for (anr anr2 : this.fss) {
            this.aai(anr2);
        }
        this.fss.clear();
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
            if (amt2 instanceof anr) {
                anr anr2 = (anr)amt2;
                this.fss.add(anr2);
            }
        } else {
            anr anr3 = (anr)amt2;
            this.fss.add(anr3);
        }
        this.brs();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.brs();
    }

    private final void brs() {
        if (!this.fkj) {
            while (!this.fss.isEmpty() && !this.fsr.isEmpty()) {
                anr anr2 = (anr)this.fss.pollFirst();
                anr2.ahk((SFGUID)this.fsr.pollFirst());
                this.aaa(anr2);
            }
        }
        if (this.fkj) {
            if (this.fss.size() == 10) {
                this.adx("Child Error");
            }
            return;
        }
        if (!this.fsr.isEmpty()) {
            return;
        }
        if (this.fss.size() < 10) {
            return;
        }
        this.adx(this.fkj ? "Child Error" : null);
    }
}

