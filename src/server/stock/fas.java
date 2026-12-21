// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.worldbuilder.managers.SFLevelConverter$LevelTypes;

class fas
implements Comparable {
    public jtz fTQ;
    public SFLevelConverter$LevelTypes fTR = SFLevelConverter$LevelTypes.LAND;
    final /* synthetic */ bqz fTS;

    fas(bqz bqz2) {
        this.fTS = bqz2;
    }

    public int a(fas fas2) {
        if (this.equals(fas2)) {
            return 0;
        }
        return this.hashCode() - fas2.hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof fas)) {
            return false;
        }
        fas fas2 = (fas)object;
        if (this.fTQ == null ? fas2.fTQ != null : !this.fTQ.equals(fas2.fTQ)) {
            return false;
        }
        return !(this.fTR == null ? fas2.fTR != null : !this.fTR.equals((Object)fas2.fTR));
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.fTQ == null ? 0 : this.fTQ.hashCode());
        n3 = 31 * n3 + (this.fTR == null ? 0 : this.fTR.hashCode());
        return n3;
    }

    public String toString() {
        return "File = " + this.fTQ + ", Type = " + (Object)((Object)this.fTR);
    }
}

