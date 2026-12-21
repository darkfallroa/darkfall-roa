// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cim
extends esw {
    private final boolean ServerObject;
    private drx aZn = null;
    private Map dFO = kvs.cgz();

    public cim(boolean bl2) {
        this.ServerObject = bl2;
        this.ObjectType = 128;
    }

    public void c(drx drx2) {
        this.aZn = drx2;
        if (this.aZn != null && !this.ServerObject && !this.dFO.isEmpty()) {
            for (bvk bvk2 : this.dFO.values()) {
                this.eA(bvk2.cZO);
            }
        }
    }

    public Map ael() {
        return this.dFO;
    }

    public void a(bvk bvk2) {
        if (bvk2 == null) {
            dkh.c(5, "SFSkillRelationManager", "addSkillRelation() Relation is null.");
            return;
        }
        bvk bvk3 = (bvk)this.dFO.get(bvk2.cZO);
        if (bvk3 != null) {
            dkh.c(5, "SFSkillRelationManager", "addSkillRelation() SkillRelation already exists. Old: " + bvk3);
            dkh.c(5, "SFSkillRelationManager", "addSkillRelation() New: " + bvk2);
            assert (false);
            return;
        }
        this.dFO.put(bvk2.cZO, bvk2);
        if (this.ServerObject) {
            if (this.Initialized) {
                this.b(bvk2.XE());
            }
        } else {
            if (this.aZn == null) {
                return;
            }
            this.eA(bvk2.cZO);
        }
    }

    public void l(SFGUID sFGUID, int n2) {
        if (sFGUID == null) {
            dkh.c(5, "SFSkillRelationManager", "createSkillRelation() SkillGUID is null.");
            return;
        }
        if (n2 <= 0) {
            dkh.c(5, "SFSkillRelationManager", "createSkillRelation() SkillType is invalid.");
            return;
        }
        this.a(new bvk(sFGUID, n2));
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                this.a((brv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(brv brv2) {
        enm[] enmArray = brv2.Li;
        if (enmArray == null) {
            dkh.c(5, "SFSkillRelationManager", "handleSystemSubscriptionEventMessage() PropertyUpdates array is null.");
            return;
        }
        int n2 = this.GUID.getNodeID();
        int n3 = enmArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            cww cww2 = (cww)enmArray[i2];
            SFGUID sFGUID = bvd.i(cww2.efy.cZO, n2);
            this.a(new bvk(sFGUID, cww2.efy.SkillType));
        }
    }

    private void eA(SFGUID sFGUID) {
        assert (this.aZn != null);
        assert (sFGUID != null);
        das das2 = (das)this.MessageDelegator.a(769, this.GUID, this.MessageDelegator.getGUID());
        das2.RelationGUID = this.MessageDelegator.DT();
        das2.RelationType = 1028;
        das2.wc = this.aZn.getGUID();
        das2.wd = sFGUID;
        this.MessageDelegator.w(das2);
    }

    private void b(bvk bvk2) {
        assert (this.aZn != null);
        assert (bvk2 != null);
        iiz iiz2 = (iiz)this.MessageDelegator.a(12055, this.GUID, bvd.cVY);
        iiz2.fXu = bvk2;
        this.MessageDelegator.w(iiz2);
    }
}

