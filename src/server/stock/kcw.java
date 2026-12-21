// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kcw
extends fgx {
    @Override
    protected void Ne() {
        assert (!this.iGL);
        assert (this.loN.hS);
        assert (this.loN.brV != null);
        assert (this.loN.brW != null);
        keb keb2 = this.HM.bWI().iH().LI();
        if (!keb2.Xa()) {
            dkh.c(5, "SFFireGunSkill", "doAction() SkillOwner is not attached.");
            return;
        }
        bkw bkw2 = (bkw)this.HM.bWI().eQ();
        if (!bkw2.QK() && !bkw2.QL()) {
            dkh.c(5, "SFFireGunSkill", "doAction() SkillOwner is not attached to a gun or a guntank.");
            return;
        }
        SFGUID sFGUID = bkw2.QC();
        if (sFGUID == null) {
            dkh.c(5, "SFFireGunSkill", "doAction() ExternalObjectGUID is null.");
            return;
        }
        this.b(sFGUID, this.loN.brV, this.loN.brW);
    }

    private void b(SFGUID sFGUID, SFVector3 sFVector3, jei jei2) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (jei2 != null);
        jqs jqs2 = (jqs)this.MessageDelegator.a(8452, this.GUID, sFGUID);
        jqs2.Position = sFVector3;
        jqs2.Rotation = jei2;
        this.MessageDelegator.w(jqs2);
    }
}

