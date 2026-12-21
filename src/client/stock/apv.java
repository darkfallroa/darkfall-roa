// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class apv
extends amu {
    private Set fvb = null;

    public apv() {
        super(SFPersistenceWorkerType.GAMELOGIC_SERVER_POST_INIT);
    }

    public void aao(Collection collection) {
        this.fvb = ner.rzu();
        this.fvb.addAll(collection);
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.fvb == null) {
            this.adx("PSOGUIDs is null");
            return;
        }
        for (SFGUID sFGUID : this.fvb) {
            gpw gpw2 = (gpw)this.MessageDelegator.aap(7685, this.GUID, sFGUID);
            gpw2.ajof = false;
            gpw2.afsd = true;
            this.MessageDelegator.abd(gpw2);
        }
        this.adx(null);
    }
}

