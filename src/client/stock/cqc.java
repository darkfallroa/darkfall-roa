// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class cqc
extends cpk {
    private SFPaperdollConstants$SubsetMeshPriorityLevels qrv = SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY;
    private String FileName = null;
    private List qrx = null;

    public final SFPaperdollConstants$SubsetMeshPriorityLevels guf() {
        return this.qrv;
    }

    public final void aab(SFPaperdollConstants$SubsetMeshPriorityLevels sFPaperdollConstants$SubsetMeshPriorityLevels) {
        assert (sFPaperdollConstants$SubsetMeshPriorityLevels != null);
        this.qrv = sFPaperdollConstants$SubsetMeshPriorityLevels;
    }

    public final String gug() {
        return this.FileName;
    }

    public final void aof(String string) {
        assert (string != null);
        this.FileName = string;
    }

    public final List guh() {
        return this.qrx;
    }

    public final boolean aaa(cqb cqb2) {
        assert (cqb2 != null);
        if (cqb2.grl() != this.gru()) {
            return false;
        }
        if (cqb2.gub().getValue() != this.qrv.getValue()) {
            return false;
        }
        return cqb2.guc().equalsIgnoreCase(this.FileName);
    }

    public final boolean aaa(cqc cqc2) {
        assert (cqc2 != null);
        if (cqc2.gru() != this.gru()) {
            return false;
        }
        if (cqc2.guf().getValue() != this.qrv.getValue()) {
            return false;
        }
        return cqc2.gug().equalsIgnoreCase(this.FileName);
    }

    public final boolean gui() {
        if (this.qrx == null) {
            return false;
        }
        int n = this.qrx.size();
        for (int i = 0; i < n; ++i) {
            coy coy2 = (coy)this.qrx.get(i);
            if (coy2.gqs()) continue;
            return true;
        }
        return false;
    }

    public final cqc guj() {
        int n;
        cqc cqc2 = new cqc();
        cqc2.bgy(this.gru());
        cqc2.aab(this.qrv);
        cqc2.aof(this.FileName);
        cpj[] cpjArray = new cpj[this.grv().length];
        int n2 = cpjArray.length;
        for (n = 0; n < n2; ++n) {
            cpjArray[n] = this.grv()[n].grj();
        }
        cqc2.aab(cpjArray);
        if (this.qrx != null) {
            n2 = this.qrx.size();
            for (n = 0; n < n2; ++n) {
                coy coy2 = (coy)this.qrx.get(n);
                cqc2.aab(coy2.gqt());
            }
        }
        return cqc2;
    }

    @Override
    public final boolean equals(Object object) {
        assert (this.qrv != null);
        assert (this.FileName != null);
        if (object instanceof cqc) {
            cqc cqc2 = (cqc)object;
            if (!super.equals(cqc2)) {
                return false;
            }
            if (this.qrv != cqc2.guf()) {
                return false;
            }
            return this.FileName.equalsIgnoreCase(cqc2.gug());
        }
        assert (false);
        return false;
    }

    @Override
    public final void reset() {
        super.reset();
        this.qrv = SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_BODY;
        this.FileName = null;
        this.qrx = null;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" PriorityLevel=");
        stringBuilder.append((Object)this.qrv);
        stringBuilder.append(" FileName='");
        stringBuilder.append(this.FileName);
        stringBuilder.append("' AttachedMeshNodesCount=");
        if (this.qrx == null) {
            stringBuilder.append("0");
        } else {
            stringBuilder.append(this.qrx.size());
        }
        return stringBuilder.toString();
    }

    public final void aab(coy coy2) {
        if (coy2 == null) {
            return;
        }
        if (this.qrx == null) {
            this.qrx = ner.dwb(1);
        }
        this.qrx.add(coy2);
    }

    public final SFPaperdollConstants$AttachedMeshPriorityLevels guk() {
        if (this.qrx == null) {
            return null;
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = null;
        int n = this.qrx.size();
        for (int i = 0; i < n; ++i) {
            coy coy2 = (coy)this.qrx.get(i);
            if (sFPaperdollConstants$AttachedMeshPriorityLevels == null) {
                sFPaperdollConstants$AttachedMeshPriorityLevels = coy2.gqp();
                continue;
            }
            if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() >= coy2.gqp().getValue()) continue;
            sFPaperdollConstants$AttachedMeshPriorityLevels = coy2.gqp();
        }
        return sFPaperdollConstants$AttachedMeshPriorityLevels;
    }

    public final void gul() {
        if (this.qrx != null) {
            this.qrx.clear();
        }
    }

    public final void aac(coy coy2) {
        if (coy2 == null) {
            return;
        }
        if (this.qrx == null) {
            return;
        }
        if (this.qrx.remove(coy2) && this.qrx.isEmpty()) {
            this.qrx = null;
        }
    }
}

