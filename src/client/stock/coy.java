// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;

public class coy
extends cpk {
    private SFPaperdollConstants$AttachedMeshPriorityLevels qnc = SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_FEATURE_UNDER_HELMET;
    private String AttachPointName = null;
    private String FileName = null;
    private boolean cnoa = false;
    private boolean qnf = false;

    public final SFPaperdollConstants$AttachedMeshPriorityLevels gqp() {
        return this.qnc;
    }

    public final void aab(SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels) {
        assert (sFPaperdollConstants$AttachedMeshPriorityLevels != null);
        this.qnc = sFPaperdollConstants$AttachedMeshPriorityLevels;
    }

    public final String gqq() {
        return this.AttachPointName;
    }

    public final void anx(String string) {
        this.AttachPointName = string;
    }

    public final String gqr() {
        return this.FileName;
    }

    public final void any(String string) {
        assert (string != null);
        assert (!string.trim().equalsIgnoreCase("NULL"));
        this.FileName = string;
    }

    public final boolean wxq() {
        return this.cnoa;
    }

    public final void bwv(boolean bl) {
        this.cnoa = bl;
    }

    public final boolean gqs() {
        return this.qnf;
    }

    public final void anz(boolean bl) {
        this.qnf = bl;
    }

    public final coy gqt() {
        coy coy2 = new coy();
        coy2.bgy(this.gru());
        coy2.aab(this.qnc);
        coy2.anx(this.AttachPointName);
        coy2.any(this.FileName);
        coy2.bwv(this.cnoa);
        coy2.anz(this.qnf);
        cpj[] cpjArray = new cpj[this.grv().length];
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            cpjArray[i] = this.grv()[i].grj();
        }
        coy2.aab(cpjArray);
        return coy2;
    }

    @Override
    public final boolean equals(Object object) {
        assert (this.qnc != null);
        assert (this.AttachPointName != null);
        assert (this.FileName != null);
        if (object instanceof coy) {
            coy coy2 = (coy)object;
            if (!super.equals(coy2)) {
                return false;
            }
            if (this.qnc != coy2.gqp()) {
                return false;
            }
            if (!this.AttachPointName.equalsIgnoreCase(coy2.gqq())) {
                return false;
            }
            return this.FileName.equalsIgnoreCase(coy2.gqr());
        }
        assert (false);
        return false;
    }

    @Override
    public final void reset() {
        super.reset();
        this.qnc = SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_FEATURE_UNDER_HELMET;
        this.AttachPointName = null;
        this.FileName = null;
        this.cnoa = false;
        this.qnf = false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" PriorityLevel=");
        stringBuilder.append((Object)this.qnc);
        stringBuilder.append(" AttachPointName='");
        stringBuilder.append(this.AttachPointName);
        stringBuilder.append("' FileName='");
        stringBuilder.append(this.FileName);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

