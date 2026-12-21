// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class cou
extends gmv {
    public cou() {
        super(0);
        this.hdM = SFStateObjectConstants$StateObjectTypes.SKILL_RELATION_MANAGER;
    }

    public boolean a(bvk bvk2, int n2) {
        assert (bvk2 != null);
        fdj fdj2 = this.eJ(bvk2.cZO);
        if (fdj2 != null) {
            dkh.c(5, "SFSkillRelationManagerStateObject", "createSkillRelationProperty() Relation already exists for " + bvk2);
            assert (false);
            return false;
        }
        fdj2 = new fdj();
        fdj2.th(this.bgn());
        fdj2.c(bvk2);
        fdj2.bd(1, this.baS());
        this.a(fdj2);
        this.a(fdj2.aWz(), (Integer)n2);
        return true;
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2.caC() != 12055) {
            dkh.c(5, "SFSkillRelationManagerStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        iiz iiz2 = (iiz)cps2;
        if (iiz2.fXu == null) {
            dkh.c(5, "SFSkillRelationManagerStateObject", "handleUpdateMessage() Relation is null.");
            return;
        }
        boolean bl2 = this.a(iiz2.fXu, n2);
        if (!bl2) {
            dkh.c(5, "SFSkillRelationManagerStateObject", "handleUpdateMessage() Relation was not added: " + iiz2.fXu);
            return;
        }
        this.baU();
    }

    private fdj eJ(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (fui fui2 : this.hub.values()) {
            if (!(fui2 instanceof fdj)) continue;
            fdj fdj2 = (fdj)fui2;
            if (!fdj2.aNj().cZO.equals(sFGUID)) continue;
            return fdj2;
        }
        return null;
    }
}

