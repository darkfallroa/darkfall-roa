// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cxd
extends cxj
implements cdu {
    private bnl lje = null;

    public cxd() {
        this.setObjectType(116);
    }

    public bnl eig() {
        return this.lje;
    }

    public void aab(bnl bnl2) {
        this.lje = bnl2;
    }

    @Override
    public void initialize() {
        this.hag().fgb().akt(true);
        super.initialize();
    }

    public final boolean axv(SFGUID sFGUID) {
        cxl cxl2 = this.blk(sFGUID.getNodeID());
        if (cxl2 == null) {
            return false;
        }
        return cxl2.ooh;
    }

    public final void aao(bnv bnv2) {
        if (bnv2 == null) {
            return;
        }
        SFGUID sFGUID = this.bll(bnv2.ego().getObjectSpaceGUID());
        if (sFGUID == null) {
            return;
        }
        gkp gkp2 = (gkp)this.MessageDelegator.aap(4879, this.GUID, sFGUID);
        this.MessageDelegator.abd(gkp2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13852: {
                this.aaa((far)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aaf(cej cej2) {
        if (this.lje != null) {
            this.lje.aae(cej2);
        }
    }

    @Override
    public void aag(cej cej2) {
        if (this.lje != null) {
            this.lje.aae(cej2);
        }
    }

    @Override
    public void aab(cej cej2, int n) {
        if (this.lje != null) {
            this.lje.aae(cej2);
        }
    }

    @Override
    public void aaa(cej cej2, int n) {
        if (this.lje != null) {
            this.lje.aae(cej2);
        }
    }

    private void aaa(far far2) {
        cxl cxl2 = this.blk(far2.aej().getNodeID());
        if (cxl2 == null) {
            return;
        }
        EnumSet enumSet = this.lje.auw(cxl2.och.getObjectSpaceGUID());
        if (this.getResourceType() == SFResourceConstants.uxk) {
            cxl2.ooh = enumSet.contains((Object)SFClanRole.VAULT_TWO_TAKE);
            cxl2.ooi = cxl2.ooh && enumSet.contains((Object)SFClanRole.VAULT_TWO_CONTAINER_TAKE);
        } else if (this.getResourceType() == SFResourceConstants.uxl) {
            cxl2.ooh = enumSet.contains((Object)SFClanRole.VAULT_ONE_TAKE);
            cxl2.ooi = cxl2.ooh && enumSet.contains((Object)SFClanRole.VAULT_ONE_CONTAINER_TAKE);
        } else if (this.getResourceType() == SFResourceConstants.uxm) {
            cxl2.ooh = enumSet.contains((Object)SFClanRole.VAULT_THREE_TAKE);
            cxl2.ooi = cxl2.ooh && enumSet.contains((Object)SFClanRole.VAULT_THREE_CONTAINER_TAKE);
        } else {
            cxl2.ooi = false;
            cxl2.ooh = false;
        }
        fas fas2 = (fas)this.MessageDelegator.aap(13853, this.GUID, far2.aej());
        fas2.ooh = cxl2.ooh;
        fas2.ooi = cxl2.ooi;
        this.MessageDelegator.abd(fas2);
    }
}

