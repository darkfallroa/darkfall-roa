// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;
import spenefett.worldbuilder.SFObjectConvertType$PhysicsTypes;

public class SFObjectConvertType {
    private SFObjectConvertType$ConvertTypes bvvl;
    private SFObjectConvertType$PhysicsTypes bvvm;
    private String bvvn;
    private String Description;

    public SFObjectConvertType$PhysicsTypes sya() {
        return this.bvvm;
    }

    public String getDescription() {
        return this.Description;
    }

    public SFObjectConvertType(SFObjectConvertType$ConvertTypes sFObjectConvertType$ConvertTypes, SFObjectConvertType$PhysicsTypes sFObjectConvertType$PhysicsTypes, String string, String string2) {
        this.bvvl = sFObjectConvertType$ConvertTypes;
        this.bvvm = sFObjectConvertType$PhysicsTypes;
        this.bvvn = string;
        this.Description = string2;
    }

    public String toString() {
        return this.Description;
    }

    public SFObjectConvertType$ConvertTypes syb() {
        return this.bvvl;
    }

    public String syc() {
        return this.bvvn;
    }
}

