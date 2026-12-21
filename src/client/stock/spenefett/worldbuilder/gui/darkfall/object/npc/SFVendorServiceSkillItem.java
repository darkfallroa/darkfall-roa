// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.object.npc;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="ServiceSkillItem")
public class SFVendorServiceSkillItem {
    public String SkillName;

    public String toString() {
        return this.SkillName;
    }

    public boolean equals(Object object) {
        if (!(object instanceof SFVendorServiceSkillItem)) {
            return false;
        }
        return this.SkillName.equals(((SFVendorServiceSkillItem)object).SkillName);
    }
}

