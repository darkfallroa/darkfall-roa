// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;

public class exb
extends knn {
    private SFPaperdollConstants$AttachedMeshPriorityLevels fGC = SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_FEATURE_UNDER_HELMET;
    private String AttachPointName = null;
    private String FileName = null;
    private boolean fGD = false;

    public final SFPaperdollConstants$AttachedMeshPriorityLevels aKc() {
        return this.fGC;
    }

    public final void a(SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels) {
        assert (sFPaperdollConstants$AttachedMeshPriorityLevels != null);
        this.fGC = sFPaperdollConstants$AttachedMeshPriorityLevels;
    }

    public final String getAttachPointName() {
        return this.AttachPointName;
    }

    public final void setAttachPointName(String string) {
        this.AttachPointName = string;
    }

    public final String getFileName() {
        return this.FileName;
    }

    public final void setFileName(String string) {
        assert (string != null);
        assert (!string.trim().equalsIgnoreCase("NULL"));
        this.FileName = string;
    }

    public final boolean aKd() {
        return this.fGD;
    }

    public final void hK(boolean bl2) {
        this.fGD = bl2;
    }

    public final exb aKe() {
        exb exb2 = new exb();
        exb2.dK(this.wc());
        exb2.a(this.fGC);
        exb2.setAttachPointName(this.AttachPointName);
        exb2.setFileName(this.FileName);
        exb2.hK(this.fGD);
        sd[] sdArray = new sd[this.bQl().length];
        int n2 = sdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            sdArray[i2] = this.bQl()[i2].nd();
        }
        exb2.a(sdArray);
        return exb2;
    }

    @Override
    public final boolean equals(Object object) {
        assert (this.fGC != null);
        assert (this.AttachPointName != null);
        assert (this.FileName != null);
        if (object instanceof exb) {
            exb exb2 = (exb)object;
            if (!super.equals(exb2)) {
                return false;
            }
            if (this.fGC != exb2.aKc()) {
                return false;
            }
            if (!this.AttachPointName.equalsIgnoreCase(exb2.getAttachPointName())) {
                return false;
            }
            return this.FileName.equalsIgnoreCase(exb2.getFileName());
        }
        assert (false);
        return false;
    }

    @Override
    public final void reset() {
        super.reset();
        this.fGC = SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_FEATURE_UNDER_HELMET;
        this.AttachPointName = null;
        this.FileName = null;
        this.fGD = false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" PriorityLevel=");
        stringBuilder.append((Object)this.fGC);
        stringBuilder.append(" AttachPointName='");
        stringBuilder.append(this.AttachPointName);
        stringBuilder.append("' FileName='");
        stringBuilder.append(this.FileName);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

