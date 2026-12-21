// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class ehy
extends knn {
    private SFPaperdollConstants$SubsetMeshPriorityLevels dxb = SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY;
    private String FileName = null;
    private List fmW = null;

    public final SFPaperdollConstants$SubsetMeshPriorityLevels abu() {
        return this.dxb;
    }

    public final void a(SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels) {
        assert (sFPaperdollConstants$SubsetMeshPriorityLevels != null);
        this.dxb = sFPaperdollConstants$SubsetMeshPriorityLevels;
    }

    public final String getFileName() {
        return this.FileName;
    }

    public final void setFileName(String string) {
        assert (string != null);
        this.FileName = string;
    }

    public final List aCW() {
        return this.fmW;
    }

    public final boolean a(cca cca2) {
        assert (cca2 != null);
        if (cca2.wc() != this.wc()) {
            return false;
        }
        if (cca2.abu().getValue() != this.dxb.getValue()) {
            return false;
        }
        return cca2.getFileName().equalsIgnoreCase(this.FileName);
    }

    public final boolean a(ehy ehy2) {
        assert (ehy2 != null);
        if (ehy2.wc() != this.wc()) {
            return false;
        }
        if (ehy2.abu().getValue() != this.dxb.getValue()) {
            return false;
        }
        return ehy2.getFileName().equalsIgnoreCase(this.FileName);
    }

    public final boolean aCX() {
        if (this.fmW == null) {
            return false;
        }
        int n2 = this.fmW.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            exb exb2 = (exb)this.fmW.get(i2);
            if (exb2.aKd()) continue;
            return true;
        }
        return false;
    }

    public final ehy aCY() {
        int n2;
        ehy ehy2 = new ehy();
        ehy2.dK(this.wc());
        ehy2.a(this.dxb);
        ehy2.setFileName(this.FileName);
        sd[] sdArray = new sd[this.bQl().length];
        int n3 = sdArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            sdArray[n2] = this.bQl()[n2].nd();
        }
        ehy2.a(sdArray);
        if (this.fmW != null) {
            n3 = this.fmW.size();
            for (n2 = 0; n2 < n3; ++n2) {
                exb exb2 = (exb)this.fmW.get(n2);
                ehy2.a(exb2.aKe());
            }
        }
        return ehy2;
    }

    @Override
    public final boolean equals(Object object) {
        assert (this.dxb != null);
        assert (this.FileName != null);
        if (object instanceof ehy) {
            ehy ehy2 = (ehy)object;
            if (!super.equals(ehy2)) {
                return false;
            }
            if (this.dxb != ehy2.abu()) {
                return false;
            }
            return this.FileName.equalsIgnoreCase(ehy2.getFileName());
        }
        assert (false);
        return false;
    }

    @Override
    public final void reset() {
        super.reset();
        this.dxb = SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY;
        this.FileName = null;
        this.fmW = null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" PriorityLevel=");
        stringBuilder.append((Object)this.dxb);
        stringBuilder.append(" FileName='");
        stringBuilder.append(this.FileName);
        stringBuilder.append("' AttachedMeshNodesCount=");
        if (this.fmW == null) {
            stringBuilder.append("0");
        } else {
            stringBuilder.append(this.fmW.size());
        }
        return stringBuilder.toString();
    }

    public final void a(exb exb2) {
        if (exb2 == null) {
            return;
        }
        if (this.fmW == null) {
            this.fmW = kvs.Il(1);
        }
        this.fmW.add(exb2);
    }

    public final SFPaperdollConstants$AttachedMeshPriorityLevels aCZ() {
        if (this.fmW == null) {
            return null;
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = null;
        int n2 = this.fmW.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            exb exb2 = (exb)this.fmW.get(i2);
            if (sFPaperdollConstants$AttachedMeshPriorityLevels == null) {
                sFPaperdollConstants$AttachedMeshPriorityLevels = exb2.aKc();
                continue;
            }
            if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() >= exb2.aKc().getValue()) continue;
            sFPaperdollConstants$AttachedMeshPriorityLevels = exb2.aKc();
        }
        return sFPaperdollConstants$AttachedMeshPriorityLevels;
    }

    public final void aDa() {
        if (this.fmW != null) {
            this.fmW.clear();
        }
    }

    public final void b(exb exb2) {
        if (exb2 == null) {
            return;
        }
        if (this.fmW == null) {
            return;
        }
        if (this.fmW.remove(exb2) && this.fmW.isEmpty()) {
            this.fmW = null;
        }
    }
}

