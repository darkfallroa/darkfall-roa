// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class ceb
extends etv {
    private Set dAg = null;

    public ceb() {
        super(SFPersistenceWorkerType.GAMELOGIC_SERVER_POST_INIT);
    }

    public void f(Collection collection) {
        this.dAg = kvs.cgK();
        this.dAg.addAll(collection);
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        if (this.dAg == null) {
            this.pI("PSOGUIDs is null");
            return;
        }
        for (SFGUID sFGUID : this.dAg) {
            jkq jkq2 = (jkq)this.MessageDelegator.a(7685, this.GUID, sFGUID);
            jkq2.jHP = false;
            jkq2.aYU = true;
            this.MessageDelegator.w(jkq2);
        }
        this.pI(null);
    }
}

