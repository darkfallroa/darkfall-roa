// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class abi
extends liu {
    private SFGUID jR;
    private lwd acY;
    private man acZ;

    public abi() {
        super(SFPersistenceWorkerType.LOAD_CLAN_CONQUEST);
    }

    public void aK(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadClanConquest", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.jR = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.acZ = (man)this.c(new man());
    }

    @Override
    public void cleanUp() {
        this.b(this.acZ);
        this.acZ = null;
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7180: {
                this.a((clz)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child Error");
            return;
        }
        this.acY = (lwd)this.acZ.cuP();
        asf asf2 = (asf)this.MessageDelegator.a(7179, this.getGUID(), this.acY.L);
        asf2.jse = true;
        asf2.jR = this.acZ.AV();
        asf2.aH = this.acY;
        this.MessageDelegator.d(asf2);
    }

    @Override
    protected void x() {
        this.acY = null;
    }

    private void a(clz clz2) {
        if (clz2.fm) {
            this.pI(null);
        } else {
            dkh.c(5, "SFPersistenceWorkerLoadClanConquest", "handlePersistenceApplyDataObjectResponse: Object " + this.acY + " could not be created");
            this.pI(null);
        }
    }

    private void a(lpv lpv2) {
        if (lpv2.lqO == 7179) {
            dkh.c(5, "SFPersistenceWorkerLoadClanConquest", "handleSystemMessageSendErrorMessage: Object " + this.acY + " could not be created. SFPERSISTENCE_MANAGER_APPLY_DATA_REQUEST_MESSAGE could not be receieved.");
            this.pI(null);
            return;
        }
        super.receiveMessage(lpv2);
    }

    @Override
    protected void y() {
        if (this.jR == null) {
            this.pI("Persistence GUID is null");
            return;
        }
        this.acZ.a(lwd.class, this.jR);
        this.acZ.pS(false);
        this.d(this.acZ);
    }
}

