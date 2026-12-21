// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import spenefett.util.SFGameTime;

public class rz {
    private Set Nz = kvs.cgK();
    private List NA = kvs.cgy();
    private List NB = kvs.cgy();
    public static final boolean bX = false;

    public List f(SFGameTime sFGameTime) {
        if (!this.NA.isEmpty()) {
            this.NA.clear();
        }
        if (this.Nz.isEmpty()) {
            return this.NA;
        }
        Iterator iterator = this.Nz.iterator();
        eyb eyb2 = null;
        while (iterator.hasNext() && sFGameTime.TotalTime >= (double)(eyb2 = (eyb)iterator.next()).getStartTime()) {
            this.NA.add(eyb2);
            iterator.remove();
        }
        return this.NA;
    }

    public void b(eyb eyb2) {
        this.Nz.add(eyb2);
    }

    public void mW() {
        this.Nz.clear();
        this.NA.clear();
    }

    public List mX() {
        return this.NB;
    }

    public void a(hrn hrn2) {
        this.NB.add(hrn2);
    }
}

