// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class djn {
    final djd xfe;
    SFGameTime CurrentTime = new SFGameTime();
    private djp xff = null;
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public djn(djd djd2, SFGameTime sFGameTime) {
        this.xfe = djd2;
        this.CurrentTime = sFGameTime;
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        if (this.xff == null) {
            return;
        }
        this.xff.bgf();
        if (this.xff.iug()) {
            this.aaa(this.xff);
            this.xff = null;
        }
    }

    public boolean iuf() {
        return this.xff != null;
    }

    public void aaa(dnt dnt2, int n, float f) {
        if (dnt2 == null) {
            return;
        }
        if (n <= 0) {
            return;
        }
        if ((double)f <= 0.0) {
            return;
        }
        if (this.xff != null) {
            // empty if block
        }
        this.xff = new djp(this, n, dnt2, f);
    }

    public void cak(int n) {
        if (n <= 0) {
            return;
        }
        if (this.xff == null) {
            return;
        }
        if (this.xff.SkillType != n) {
            return;
        }
        this.aaa(this.xff);
        this.xff = null;
    }

    private void aaa(djp djp2) {
        assert (djp2 != null);
        dns[] dnsArray = djp2.xfi.xth;
        int n = dnsArray.length;
        for (int i = 0; i < n; ++i) {
            dnu dnu2;
            if (!(dnsArray[i] instanceof dnu) || (dnu2 = (dnu)dnsArray[i]).ciw() == null) continue;
            this.bbj(dnu2.ciw());
            dnu2.aix(null);
        }
    }

    void aaa(int n, dnu dnu2) {
        SFActiveSkill sFActiveSkill;
        assert (n > 0);
        assert (dnu2 != null);
        assert (dnu2.jbj() != null);
        if (dnu2.ciw() != null) {
            nhv.aav(4, "SFSynchronizedObjectManager", "createSpecialEffect() '" + dnu2.jbj().cja() + "' still holds effect GUID " + String.valueOf(dnu2.ciw()) + " from a previous run - stopping it before starting a new one (it would otherwise leak for the rest of the session).");
            this.bbj(dnu2.ciw());
            dnu2.aix(null);
        }
        dnp dnp2 = (sFActiveSkill = this.xfe.bzi(n)) == null ? dnu2.jbj() : sFActiveSkill.aaa(dnu2.jbj(), null);
        SFGUID sFGUID = this.xfe.ita().aaa(n, dnp2);
        if (sFGUID == null) {
            return;
        }
        dnu2.aix(sFGUID);
    }

    private void bbj(SFGUID sFGUID) {
        assert (sFGUID != null);
        this.xfe.ita().bbi(sFGUID);
    }

    void aab(dmd dmd2, float f) {
        assert (dmd2 != null);
        assert (dmd2.iyr() != null);
        if (this.xfe.isy() == null) {
            return;
        }
        if (dmd2.iyr() == SFSkillConstants$TargetObjectTypes.TARGETOBJECT_FIRSTPERSON_HANDS) {
            this.xfe.aaa(dmd2, f);
            return;
        }
        SFGUID sFGUID = this.xfe.aab(dmd2.iyr());
        if (sFGUID == null) {
            return;
        }
        enh enh2 = (enh)this.xfe.isy().getMessageDelegator().aap(7425, this.xfe.isy().getGUID(), sFGUID);
        enh2.pou = dmd2.gmb();
        enh2.glh = f;
        this.xfe.isy().getMessageDelegator().abd(enh2);
    }
}

