// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFGUID;

public class apf
extends amn {
    private Set fse;
    private LinkedList fud;
    private LinkedList fue = ner.rzo();
    private boolean fkj;
    private final int fuf;
    private int cjqu = 0;
    private int cmcp = 0;
    private int cmcq = 0;

    public apf(int n) {
        super(SFPersistenceWorkerType.SAVE_ALL_CHARACTERS);
        this.fuf = n;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.fue.isEmpty()) {
            for (int i = 0; i < 10; ++i) {
                this.fue.add((any)this.aaj(new any()));
            }
        }
    }

    @Override
    public void cleanUp() {
        for (any any2 : this.fue) {
            this.aai(any2);
        }
        super.cleanUp();
    }

    private final void bsc() {
        while (!this.fue.isEmpty() && !this.fud.isEmpty()) {
            SFGUID sFGUID = (SFGUID)this.fud.pollFirst();
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (sFObject == null || !(sFObject instanceof aiq)) {
                nhv.aav(5, "SFPersistenceWorkerSaveAllPSO", "saveMore(): Object with GUID " + String.valueOf(sFGUID) + " isn't a valid PSO");
                continue;
            }
            any any2 = (any)this.fue.pollFirst();
            any2.aaa((aiq)sFObject, false, true);
            this.aaa(any2);
        }
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.fkj = true;
        }
        this.fue.add((any)amt2);
        this.bsc();
        if (!this.bld()) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }

    @Override
    protected void bmk() {
        this.fse = null;
        this.fud = null;
        this.fkj = false;
    }

    @Override
    protected void bmj() {
        Object object;
        Object object2;
        Object object3;
        int n;
        this.cjqu = 0;
        this.cmcp = 0;
        this.cmcq = 0;
        int n2 = 50000 + this.fuf * 10000;
        int n3 = n2 + 10000;
        this.fse = ner.rzu();
        this.fud = ner.rzo();
        for (n = n2; n < n3; ++n) {
            object3 = new SFGUID(this.getGUID().getNodeID(), n, SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.persistenceID());
            object2 = this.MessageDelegator.kbw().kbs().aad((SFGUID)object3);
            if (object2 == null || !(object2 instanceof aiq)) continue;
            object = (aiq)object2;
            if (((aiq)object).vud()) {
                ++this.cjqu;
                continue;
            }
            if (!rej.aac(nju.cjmg, nju.cjvd, false, ((aiq)object).awu())) {
                ++this.cmcq;
                continue;
            }
            this.fse.add(object3);
        }
        n = 0;
        if (nju.cjmg && nju.cjvd && (object3 = this.MessageDelegator.kbw().kbs().aad(net.tzr)) instanceof amp) {
            object2 = ((amp)object3).vue().iterator();
            while (object2.hasNext()) {
                object = (Integer)object2.next();
                SFGUID sFGUID = new SFGUID(this.getGUID().getNodeID(), (Integer)object, SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.persistenceID());
                if (this.fse.contains(sFGUID)) continue;
                SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
                if (!(sFObject instanceof aiq)) {
                    object2.remove();
                    continue;
                }
                aiq aiq2 = (aiq)sFObject;
                if (!rej.abc(aiq2.vud(), aiq2.aww())) {
                    ++this.cmcp;
                    continue;
                }
                this.fse.add(sFGUID);
                ++n;
            }
        }
        if (n > 0) {
            nhv.aav(3, "SFPersistenceWorkerSaveAllCharacters", "startWork() also saving " + n + " character(s) visiting this instance from another cluster.");
        }
        if (this.cmcp > 0) {
            nhv.aav(3, "SFPersistenceWorkerSaveAllCharacters", "startWork() skipped " + this.cmcp + " visiting character(s) that are not logged in here - their home cluster owns them and this copy is the snapshot taken when they arrived.");
        }
        if (this.cmcq > 0) {
            nhv.aav(3, "SFPersistenceWorkerSaveAllCharacters", "startWork() skipped " + this.cmcq + " character(s) of this node's id range that are not played on this instance - live owns them, and this copy is the one loaded when the instance booted.");
        }
        if (this.cjqu > 0) {
            nhv.aav(3, "SFPersistenceWorkerSaveAllCharacters", "startWork() skipped " + this.cjqu + " character(s) currently handed to another cluster - saving them here would overwrite what that cluster has persisted.");
        }
        this.fud.addAll(this.fse);
        this.bsc();
        if (!this.bld()) {
            this.adx(this.fkj ? "Child Error" : null);
        }
    }
}

