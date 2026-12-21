// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.spawnpoint;

import java.util.Collection;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$InoperativeReason;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.util.SFVector3;

public class SFAILinkedSpawnpointsGroup {
    private bfh iug;
    private bfh iuh;
    private SFAILinkedSpawnpointsGroup$InoperativeReason iui = SFAILinkedSpawnpointsGroup$InoperativeReason.DEFAULT;
    private SFAILinkedSpawnpointsGroup$LinkType iuj = SFAILinkedSpawnpointsGroup$LinkType.NOSTRIP;
    Set iuk = ner.rzl();

    public SFVector3 dhk() {
        if (this.iuh == null) {
            return null;
        }
        return this.iuh.getPosition();
    }

    public SFVector3 dhl() {
        if (this.iuh == null) {
            return null;
        }
        return this.iuh.ctd();
    }

    public SFAILinkedSpawnpointsGroup$InoperativeReason dhm() {
        return this.iui;
    }

    public SFAILinkedSpawnpointsGroup(Collection collection, SFAILinkedSpawnpointsGroup$LinkType sFAILinkedSpawnpointsGroup$LinkType) {
        this.iuk.addAll(collection);
        if (sFAILinkedSpawnpointsGroup$LinkType != null) {
            this.iuj = sFAILinkedSpawnpointsGroup$LinkType;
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
        SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup = (SFAILinkedSpawnpointsGroup)object;
        if (this.iuj == null ? sFAILinkedSpawnpointsGroup.iuj != null : !this.iuj.equals((Object)sFAILinkedSpawnpointsGroup.iuj)) {
            return false;
        }
        if (this.iuk == null) {
            if (sFAILinkedSpawnpointsGroup.iuk != null) {
                return false;
            }
        } else {
            if (this.iuk.size() != sFAILinkedSpawnpointsGroup.iuk.size()) {
                return false;
            }
            for (String string : sFAILinkedSpawnpointsGroup.iuk) {
                if (this.iuk.contains(string)) continue;
                return false;
            }
        }
        return true;
    }

    public Collection dhn() {
        return this.iuk;
    }

    public SFAILinkedSpawnpointsGroup$LinkType dho() {
        return this.iuj;
    }

    public boolean dhp() {
        return this.iug != null && this.iug.dhj();
    }

    public boolean aaa(bfh bfh2) {
        return bfh2.equals(this.iuh);
    }

    public String dhq() {
        if (this.iuh == null) {
            return null;
        }
        return this.iuh.getName();
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.iuk == null ? 0 : this.iuk.hashCode());
        n2 = 31 * n2 + (this.iuj == null ? 0 : this.iuj.hashCode());
        return n2;
    }

    public boolean ahh(String string) {
        return this.iuk.contains(string);
    }

    public void aab(bfh bfh2) {
        assert (bfh2 != null);
        if (this.dhp()) {
            return;
        }
        this.iug = bfh2;
        this.iug.aaa(this, true);
    }

    public void aaa(bfh bfh2, SFAILinkedSpawnpointsGroup$InoperativeReason sFAILinkedSpawnpointsGroup$InoperativeReason) {
        assert (bfh2 != null);
        bfh2.aaa(this, false);
        if (bfh2.equals(this.iug)) {
            this.iug = null;
            this.iuh = bfh2;
            this.iui = sFAILinkedSpawnpointsGroup$InoperativeReason;
        }
    }

    public String toString() {
        return ner.abb(this.iuk);
    }
}

