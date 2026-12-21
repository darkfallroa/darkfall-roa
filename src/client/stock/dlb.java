// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dlb
extends djq {
    @Override
    public void aqv(boolean bl) {
        this.aab(SFActiveSkill$SkillStates.PERFORMING);
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING);
        this.imp();
        this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, bl);
    }

    @Override
    public void imp() {
        assert (!this.vwm);
        assert (this.vul.xoo);
        assert (this.vul.nev != null);
        assert (this.vul.nex != null);
        cnw cnw2 = this.rcs.isy().hah().goy();
        if (!cnw2.dpb()) {
            nhv.aav(5, "SFFireGunSkill", "doAction() SkillOwner is not attached.");
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            return;
        }
        cud cud2 = (cud)this.rcs.isy().hap();
        if (!cud2.hdr() && !cud2.hds()) {
            nhv.aav(5, "SFFireGunSkill", "doAction() SkillOwner is not attached to a gun or a guntank.");
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            return;
        }
        SFGUID sFGUID = cud2.hdp();
        if (sFGUID == null) {
            nhv.aav(5, "SFFireGunSkill", "doAction() ExternalObjectGUID is null.");
            this.aaa(SFActiveSkill$SkillStates.POST_ATTACK, false);
            this.imi();
            return;
        }
        this.imq();
        this.aab(sFGUID, this.vul.nev, this.vul.nex);
    }

    private void aab(SFGUID sFGUID, SFVector3 sFVector3, nir nir2) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (nir2 != null);
        fqn fqn2 = (fqn)this.MessageDelegator.aap(8452, this.GUID, sFGUID);
        if (this.rcs.isy() instanceof cux) {
            cux cux2 = (cux)this.rcs.isy();
            nhz nhz2 = cux2.hgn().bjj(this.SkillType);
            fqn2.agej = cux2.bes().getGUID();
            fqn2.ahul = (int[])nhz2.bszv;
            fqn2.ahum = (float[])nhz2.bszw;
            fqn2.drr = aiq.aaa(cux2);
        }
        fqn2.Position = sFVector3;
        fqn2.Rotation = nir2;
        this.MessageDelegator.abd(fqn2);
    }
}

