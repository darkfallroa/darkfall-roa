// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gcq
extends liu {
    private SFGUID jR;
    private dox hdJ;
    private man acZ;

    public gcq() {
        super(SFPersistenceWorkerType.LOAD_CLAN_COMPONENT);
    }

    public void aK(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadClanComponents", "setPersistenceGUID: Can't set GUID while working");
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
        this.hdJ = this.acZ.cuP();
        if (this.hdJ instanceof fqc) {
            fqc fqc2 = (fqc)this.hdJ;
            asf asf2 = (asf)this.MessageDelegator.a(7179, this.getGUID(), fqc2.L);
            asf2.jR = this.acZ.AV();
            asf2.aH = this.hdJ;
            this.MessageDelegator.d(asf2);
        } else if (this.hdJ instanceof mb) {
            mb mb2 = (mb)this.hdJ;
            asf asf3 = (asf)this.MessageDelegator.a(7179, this.getGUID(), mb2.L);
            asf3.jR = this.acZ.AV();
            asf3.aH = this.hdJ;
            this.MessageDelegator.d(asf3);
        } else if (this.hdJ instanceof itj) {
            itj itj2 = (itj)this.hdJ;
            asf asf4 = (asf)this.MessageDelegator.a(7179, this.getGUID(), itj2.L);
            asf4.jR = this.acZ.AV();
            asf4.aH = this.hdJ;
            this.MessageDelegator.d(asf4);
        } else {
            this.pI("Unexpected storage object " + this.hdJ);
        }
    }

    private void a(clz clz2) {
        if (clz2.fm) {
            this.pI(null);
        } else {
            dkh.c(5, "SFPersistenceWorkerLoadClanComponent", "handlePersistenceManagerApplyDataResponse: Object " + this.hdJ + " could not be created");
            this.pI("Object " + this.jR + " not created");
        }
    }

    @Override
    protected void x() {
        this.hdJ = null;
    }

    @Override
    protected void y() {
        if (this.jR == null) {
            this.pI("Persistence GUID is null");
            return;
        }
        this.acZ.a(dox.class, this.jR);
        this.acZ.pS(false);
        this.d(this.acZ);
    }
}

