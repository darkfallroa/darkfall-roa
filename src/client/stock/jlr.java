// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jlr
implements ndf {
    final /* synthetic */ SFManagerForCharacter autj;

    public jlr(SFManagerForCharacter sFManagerForCharacter) {
        this.autj = sFManagerForCharacter;
    }

    public void aaa(esm esm2) {
        jnv.dcm(esm2.afyi);
        if (this.autj.auqm != null && esm2.afyh) {
            this.autj.aumz.say();
            if (this.autj.auqq.mkz().anwh != null) {
                if (esm2.afyi == SFSkillConstants.waa) {
                    ActionObservers$EVENT.SWORDS.triggerEvent();
                } else if (esm2.afyi == SFSkillConstants.wid || esm2.afyi == SFSkillConstants.wie || esm2.afyi == SFSkillConstants.wic) {
                    ActionObservers$EVENT.TRANSFERS.triggerEvent();
                }
            }
        } else {
            this.autj.auol = true;
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((esm)object);
    }
}

