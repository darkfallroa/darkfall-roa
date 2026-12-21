// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="ResourceRequirement")
public class SFRequirementForResource
extends kjq {
    @XStreamAlias(value="ResourceType")
    public int ResourceType = 0;
    @XStreamAlias(value="ResourceTypeName")
    public String ResourceTypeName;

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRequirementForResource: Resource='");
        stringBuilder.append(this.getResourceName());
        return stringBuilder.toString();
    }
}

