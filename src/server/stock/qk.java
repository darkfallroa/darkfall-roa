// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$InoperativeReason;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.util.SFVector3;

public class qk {
    private xk Ls;
    private xk Lt;
    private SFAILinkedSpawnpointsGroup$InoperativeReason Lu = SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT;
    private SFAILinkedSpawnpointsGroup$LinkType Lv = SFAILinkedSpawnpointsGroup$LinkType.NOSTRIP;
    Set Lw = kvs.cgA();

    public SFVector3 mf() {
        if (this.Lt == null) {
            return null;
        }
        return this.Lt.getPosition();
    }

    public SFVector3 mg() {
        if (this.Lt == null) {
            return null;
        }
        return this.Lt.pk();
    }

    public SFAILinkedSpawnpointsGroup$InoperativeReason mh() {
        return this.Lu;
    }

    public qk(Collection collection, SFAILinkedSpawnpointsGroup$LinkType sFAILinkedSpawnpointsGroup$LinkType) {
        this.Lw.addAll(collection);
        if (sFAILinkedSpawnpointsGroup$LinkType != null) {
            this.Lv = sFAILinkedSpawnpointsGroup$LinkType;
        }
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        qk qk2 = (qk)object;
        if (this.Lv == null ? qk2.Lv != null : !this.Lv.equals((Object)qk2.Lv)) {
            return false;
        }
        if (this.Lw == null) {
            if (qk2.Lw != null) {
                return false;
            }
        } else {
            if (this.Lw.size() != qk2.Lw.size()) {
                return false;
            }
            for (String string : qk2.Lw) {
                if (this.Lw.contains(string)) continue;
                return false;
            }
        }
        return true;
    }

    public Collection mi() {
        return this.Lw;
    }

    public SFAILinkedSpawnpointsGroup$LinkType mj() {
        return this.Lv;
    }

    public boolean mk() {
        return this.Ls != null && this.Ls.pj();
    }

    public boolean a(xk xk2) {
        return xk2.equals(this.Lt);
    }

    public String ml() {
        if (this.Lt == null) {
            return null;
        }
        return this.Lt.getName();
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.Lw == null ? 0 : ((Object)this.Lw).hashCode());
        n3 = 31 * n3 + (this.Lv == null ? 0 : this.Lv.hashCode());
        return n3;
    }

    public boolean aK(String string) {
        return this.Lw.contains(string);
    }

    public void b(xk xk2) {
        assert (xk2 != null);
        if (this.mk()) {
            return;
        }
        this.Ls = xk2;
        this.Ls.a(this, true);
    }

    public void a(xk xk2, SFAILinkedSpawnpointsGroup$InoperativeReason sFAILinkedSpawnpointsGroup$InoperativeReason) {
        assert (xk2 != null);
        xk2.a(this, false);
        if (xk2.equals(this.Ls)) {
            this.Ls = null;
            this.Lt = xk2;
            this.Lu = sFAILinkedSpawnpointsGroup$InoperativeReason;
        }
    }

    public String toString() {
        return kvs.q(this.Lw);
    }
}

