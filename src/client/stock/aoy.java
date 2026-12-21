// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aoy
extends amn {
    private LinkedList fti = ner.rzo();
    private LinkedList ftj = ner.rzo();
    private boolean fkj = false;

    public aoy() {
        super(SFPersistenceWorkerType.LOAD_ALL_OBELISKS);
    }

    public void aak(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllObelisks", "setObeliskGUIDs: Can't set obelisk GUIDs while working");
            assert (false);
            return;
        }
        this.fti.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        while (this.ftj.size() < 120) {
            ans ans2 = (ans)this.aaj(new ans());
            this.ftj.add(ans2);
        }
    }

    @Override
    public void cleanUp() {
        for (ans ans2 : this.ftj) {
            this.aai(ans2);
        }
        this.ftj.clear();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
            if (amt2 instanceof ans) {
                ans ans2 = (ans)amt2;
                this.ftj.add(ans2);
            }
        } else {
            ans ans3 = (ans)amt2;
            SFGUID sFGUID = ans3.bok();
            if (sFGUID == null) {
                nhv.aav(5, "SFPersistenceWorkerLoadAllObelisks", "childWorkerCompleted: ObeliskGUID is null in obelisk loaded by " + String.valueOf(ans3));
            }
            this.ftj.add(ans3);
        }
        this.brt();
    }

    private final void brt() {
        if (this.fkj) {
            if (this.ftj.size() == 5) {
                this.adx("Child Error");
            }
            return;
        }
        while (!this.ftj.isEmpty() && !this.fti.isEmpty()) {
            ans ans2 = (ans)this.ftj.pollFirst();
            ans2.ahh((SFGUID)this.fti.pollFirst());
            this.aaa(ans2);
        }
        if (!this.fti.isEmpty()) {
            return;
        }
        if (this.ftj.size() < 5) {
            return;
        }
        this.adx(null);
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.brt();
    }
}

