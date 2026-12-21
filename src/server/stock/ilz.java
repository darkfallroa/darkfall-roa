// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;

public class ilz
extends esw {
    private final asd jM;
    private List iVS = kvs.cgD();
    private List iVT = null;
    private int iVU = 0;
    private boolean fm;

    ilz(asd asd2) {
        this.jM = asd2;
    }

    public boolean bFX() {
        return !this.iVS.isEmpty();
    }

    private void mh(boolean bl2) {
        assert (this.iVU == 0);
        this.iVU = 0;
        this.fm = true;
        dox dox2 = new w();
        this.jM.a((w)dox2);
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.aG = this.jM.ed().getObjectSpaceGUID();
        ab2.Sequence = this.jM.ed().getObjectGUID();
        ab2.a(SFPersistenceStorableCategory.CLAN);
        ab2.aH = dox2;
        this.MessageDelegator.d(ab2);
        ++this.iVU;
        dox2 = new fqc();
        this.jM.aZH.a((fqc)dox2);
        ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.aG = this.jM.aZH.ed().getObjectSpaceGUID();
        ab2.Sequence = this.jM.aZH.ed().getObjectGUID();
        ab2.a(SFPersistenceStorableCategory.CLAN_COMPONENT);
        ab2.aH = dox2;
        this.MessageDelegator.d(ab2);
        ++this.iVU;
        dox2 = new mb();
        this.jM.aZI.a((mb)dox2);
        ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.aG = this.jM.aZI.ed().getObjectSpaceGUID();
        ab2.Sequence = this.jM.aZI.ed().getObjectGUID();
        ab2.a(SFPersistenceStorableCategory.CLAN_COMPONENT);
        ab2.aH = dox2;
        this.MessageDelegator.d(ab2);
        ++this.iVU;
        dox2 = new itj();
        this.jM.aZJ.a((itj)dox2);
        ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.aG = this.jM.aZJ.ed().getObjectSpaceGUID();
        ab2.Sequence = this.jM.aZJ.ed().getObjectGUID();
        ab2.a(SFPersistenceStorableCategory.CLAN_COMPONENT);
        ab2.aH = dox2;
        this.MessageDelegator.d(ab2);
        ++this.iVU;
        dox2 = new lwd();
        this.jM.anX.a((lwd)dox2);
        ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.aG = this.jM.ed().getObjectSpaceGUID();
        ab2.Sequence = 0;
        ab2.a(SFPersistenceStorableCategory.CLAN_CONQUEST);
        ab2.aH = dox2;
        this.MessageDelegator.d(ab2);
        ++this.iVU;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7193: {
                this.b((gpq)sFMessageBase);
                break;
            }
            case 7192: {
                this.b((inv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void b(gpq gpq2) {
        if (!this.iVS.isEmpty()) {
            if (this.iVT == null) {
                this.iVT = kvs.cgD();
            }
            this.iVT.add(gpq2);
            return;
        }
        this.iVS.add(gpq2);
        this.mh(gpq2.hxu);
    }

    public void b(inv inv2) {
        --this.iVU;
        if (this.iVU < 0) {
            dkh.c(5, "SFClanSaver", "handlePersistenceManagerStoreObjectResponse: PendingStoreRequests==" + this.iVU);
            this.iVU = 0;
        }
        if (!inv2.fm) {
            this.fm = false;
        }
        if (this.iVU > 0) {
            return;
        }
        for (Object object : this.iVS) {
            frc frc2 = (kzv)this.MessageDelegator.a(7194, ((SFMessageBase)object).alC(), ((SFMessageBase)object).cC());
            frc2.bu = ((gpq)object).bu;
            frc2.fm = this.fm;
            this.MessageDelegator.d(frc2);
        }
        this.iVS.clear();
        if (this.iVT == null || this.iVT.isEmpty()) {
            return;
        }
        boolean bl2 = false;
        for (frc frc2 : this.iVT) {
            if (((gpq)frc2).hxu) {
                bl2 = true;
            }
            this.iVS.add(frc2);
        }
        this.mh(bl2);
    }

    @Override
    public void cleanUp() {
        if (!this.iVS.isEmpty()) {
            dkh.c(4, "SFClanSaver", "cleanUp: Clan " + this.jM.getGUID() + " removed while saving, failing all pending requests");
            for (gpq gpq2 : this.iVS) {
                kzv kzv2 = (kzv)this.MessageDelegator.a(7194, gpq2.alC(), gpq2.cC());
                kzv2.bu = gpq2.bu;
                kzv2.fm = false;
                this.MessageDelegator.d(kzv2);
            }
            this.iVS.clear();
        }
        super.cleanUp();
    }
}

