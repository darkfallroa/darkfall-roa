// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class csx
extends cgf {
    private final boolean rem;
    private css efz = null;
    private Map ren = ner.rzk();

    public csx(boolean bl) {
        this.rem = bl;
        this.ObjectType = 128;
    }

    public void aad(css css2) {
        this.efz = css2;
        if (this.efz != null && !this.rem && !this.ren.isEmpty()) {
            for (csw csw2 : this.ren.values()) {
                this.aws(csw2.rej);
            }
        }
    }

    public Map hbn() {
        return this.ren;
    }

    public void aab(csw csw2) {
        if (csw2 == null) {
            nhv.aav(5, "SFSkillRelationManager", "addSkillRelation() Relation is null.");
            return;
        }
        csw csw3 = (csw)this.ren.get(csw2.rej);
        if (csw3 != null) {
            nhv.aav(5, "SFSkillRelationManager", "addSkillRelation() SkillRelation already exists. Old: " + String.valueOf(csw3));
            nhv.aav(5, "SFSkillRelationManager", "addSkillRelation() New: " + String.valueOf(csw2));
            assert (false);
            return;
        }
        this.ren.put(csw2.rej, csw2);
        if (this.rem) {
            if (this.Initialized) {
                this.aac(csw2.hbm());
            }
        } else {
            if (this.efz == null) {
                return;
            }
            this.aws(csw2.rej);
        }
    }

    public void abw(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            nhv.aav(5, "SFSkillRelationManager", "createSkillRelation() SkillGUID is null.");
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFSkillRelationManager", "createSkillRelation() SkillType is invalid.");
            return;
        }
        this.aab(new csw(sFGUID, n));
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                this.aab((gze)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gze gze2) {
        asq[] asqArray = gze2.ajzz;
        if (asqArray == null) {
            nhv.aav(5, "SFSkillRelationManager", "handleSystemSubscriptionEventMessage() PropertyUpdates array is null.");
            return;
        }
        int n = this.GUID.getNodeID();
        int n2 = asqArray.length;
        for (int i = 0; i < n2; ++i) {
            atv atv2 = (atv)asqArray[i];
            SFGUID sFGUID = net.acu(atv2.gpm.rej, n);
            this.aab(new csw(sFGUID, atv2.gpm.rek));
        }
    }

    private void aws(SFGUID sFGUID) {
        assert (this.efz != null);
        assert (sFGUID != null);
        gnj gnj2 = (gnj)this.MessageDelegator.aap(769, this.GUID, this.MessageDelegator.getGUID());
        gnj2.RelationGUID = this.MessageDelegator.kbu();
        gnj2.RelationType = 1028;
        gnj2.gym = this.efz.getGUID();
        gnj2.gyn = sFGUID;
        this.MessageDelegator.abd(gnj2);
    }

    private void aac(csw csw2) {
        assert (this.efz != null);
        assert (csw2 != null);
        hen hen2 = (hen)this.MessageDelegator.aap(12055, this.GUID, net.boyy);
        hen2.gyp = csw2;
        this.MessageDelegator.abd(hen2);
    }
}

