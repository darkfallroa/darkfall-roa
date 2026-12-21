// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="RecipeTransmutation")
public class SFRecipeTransmutation
extends kop {
    public int TargetResourceType = 0;
    public String TargetResourceName = null;

    public String getResourceName() {
        return hsj.bvJ().getName(this.TargetResourceType);
    }

    @Override
    public void validate() {
        super.validate();
        if (this.TargetResourceType <= 0) {
            throw new iyg("TargetResourceType is invalid.");
        }
    }
}

