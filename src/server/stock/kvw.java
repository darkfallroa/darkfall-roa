// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class kvw
extends liu {
    private gvy aeu;

    public kvw() {
        super(SFPersistenceWorkerType.SAVE_ALL_CLANS);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aeu = (gvy)this.c(new gvy());
    }

    @Override
    public void cleanUp() {
        this.b(this.aeu);
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        this.pI(bl2 ? "Child Error" : null);
    }

    @Override
    protected void x() {
    }

    @Override
    protected void y() {
        kof kof2 = this.MessageDelegator.aKm().bkz().br(bvd.cZd);
        if (kof2 == null) {
            this.pI("Could not get ClanManager instance");
            return;
        }
        if (!(kof2 instanceof ifa)) {
            this.pI("Object " + bvd.cZd + " is not a SFClanManager: " + kof2);
            return;
        }
        ifa ifa2 = (ifa)kof2;
        Collection collection = ifa2.bCv();
        this.aeu.xJ(5);
        this.aeu.l(collection);
        this.d(this.aeu);
    }
}

