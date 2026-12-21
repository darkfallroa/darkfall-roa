// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.util.SFGUID;

public class awg
extends aws {
    public awg() {
        super(0);
        this.gyt = SFStateObjectConstants$StateObjectTypes.SKILL_RELATION_MANAGER;
    }

    public boolean aaa(csw csw2, int n) {
        assert (csw2 != null);
        awf awf2 = this.ais(csw2.rej);
        if (awf2 != null) {
            nhv.aav(5, "SFSkillRelationManagerStateObject", "createSkillRelationProperty() Relation already exists for " + String.valueOf(csw2));
            assert (false);
            return false;
        }
        awf2 = new awf();
        awf2.aly(this.cdb());
        awf2.aaa(csw2);
        awf2.abn(1, this.cco());
        this.aaa(awf2);
        this.aaa(awf2.cba(), (Integer)n);
        return true;
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2.kor() != 12055) {
            nhv.aav(5, "SFSkillRelationManagerStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        hen hen2 = (hen)hec2;
        if (hen2.gyp == null) {
            nhv.aav(5, "SFSkillRelationManagerStateObject", "handleUpdateMessage() Relation is null.");
            return;
        }
        boolean bl = this.aaa(hen2.gyp, n);
        if (!bl) {
            nhv.aav(5, "SFSkillRelationManagerStateObject", "handleUpdateMessage() Relation was not added: " + String.valueOf(hen2.gyp));
            return;
        }
        this.ccr();
    }

    private awf ais(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (auw auw2 : this.hac.values()) {
            if (!(auw2 instanceof awf)) continue;
            awf awf2 = (awf)auw2;
            if (!awf2.ccd().rej.equals(sFGUID)) continue;
            return awf2;
        }
        return null;
    }
}

