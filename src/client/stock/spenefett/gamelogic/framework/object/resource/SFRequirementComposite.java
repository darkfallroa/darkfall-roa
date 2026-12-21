// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="CompositeRequirement")
public class SFRequirementComposite
extends del {
    @XStreamAlias(value="Requirements")
    public del[] Requirements = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRequirementComposite: RequirementCount=");
        stringBuilder.append(this.Requirements.length);
        return stringBuilder.toString();
    }
}

