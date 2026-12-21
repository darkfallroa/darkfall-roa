// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="AttribRequirement")
public class SFRequirementForAttribute
extends kjq {
    @XStreamAlias(value="AttributeType")
    public int AttributeType = 0;
    @XStreamAlias(value="AttributeTypeName")
    public String AttributeTypeName;
    @XStreamAlias(value="AttributeValue")
    public float AttributeValue = 0.0f;

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRequirementForAttribute: Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' AttributeValue=");
        stringBuilder.append(this.AttributeValue);
        return stringBuilder.toString();
    }
}

