// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aou
extends amn {
    private LinkedList fsr = ner.rzo();
    private LinkedList fsw = ner.rzo();
    private boolean fkj;

    public aou() {
        super(SFPersistenceWorkerType.LOAD_ALL_CLAN_CONQUESTS);
    }

    public void aag(Collection collection) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadAllClanConquests", "setClanConquestGUIDs: can't set clan Conquest GUIDs while working");
            assert (false);
            return;
        }
        this.fsr.addAll(collection);
    }

    @Override
    public void initialize() {
        super.initialize();
        for (int i = 0; i < 40; ++i) {
            this.fsw.add((ank)this.aaj(new ank()));
        }
    }

    @Override
    public void cleanUp() {
        for (ank ank2 : this.fsw) {
            this.aai(ank2);
        }
        this.fsw.clear();
        super.cleanUp();
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        } else {
            this.fsw.add((ank)amt2);
        }
        this.bro();
    }

    @Override
    protected void bmk() {
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        this.bro();
    }

    private final void bro() {
        if (!this.fkj) {
            while (!this.fsw.isEmpty() && !this.fsr.isEmpty()) {
                ank ank2 = (ank)this.fsw.pollFirst();
                ank2.ahh((SFGUID)this.fsr.pollFirst());
                this.aaa(ank2);
            }
        }
        if (this.fsw.size() == 40 && (this.fkj || this.fsr.isEmpty())) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }
}

