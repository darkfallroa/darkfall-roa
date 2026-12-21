// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aot
extends amn {
    private LinkedList fsr = ner.rzo();
    private LinkedList fsu = ner.rzo();
    private boolean fkj;

    public aot() {
        super(SFPersistenceWorkerType.LOAD_ALL_CLAN_COMPONENTS);
    }

    public void aaf(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllClanComponents", "setClanComponentGUIDs: Can't set GUIDs while working");
            assert (false);
            return;
        }
        this.fsr.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i = 0; i < 40; ++i) {
            this.fsu.add((anj)this.aaj(new anj()));
        }
    }

    @Override
    public void cleanUp() {
        for (anj anj2 : this.fsu) {
            this.aai(anj2);
        }
        this.fsu.clear();
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        } else {
            this.fsu.add((anj)amt2);
        }
        this.brn();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.brn();
    }

    private final void brn() {
        if (!this.fkj) {
            while (!this.fsu.isEmpty() && !this.fsr.isEmpty()) {
                anj anj2 = (anj)this.fsu.pollFirst();
                anj2.ahh((SFGUID)this.fsr.pollFirst());
                this.aaa(anj2);
            }
        }
        if (this.fsu.size() == 40 && (this.fkj || this.fsr.isEmpty())) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }
}

