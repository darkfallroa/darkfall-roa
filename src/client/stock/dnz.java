// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetInfoTypes;

public class dnz
extends dnx {
    public doc xtq = null;
    public dnx xtr = null;

    public dnz() {
        super(SFSkillConstants$TargetInfoTypes.TARGETINFO_DYNAMIC);
    }

    @Override
    protected void aac(dnx dnx2) {
        super.aac(dnx2);
        dnz dnz2 = (dnz)dnx2;
        dnz2.xtq = (doc)this.xtq.jbk();
        dnz2.xtr = this.xtr.jbk();
    }
}

