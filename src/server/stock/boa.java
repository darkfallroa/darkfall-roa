// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.worldbuilder.SFObjectConvertType$ConvertTypes;
import spenefett.worldbuilder.SFObjectConvertType$PhysicsTypes;

public class boa {
    private SFObjectConvertType$ConvertTypes cIg;
    private SFObjectConvertType$PhysicsTypes cIh;
    private String cIi;
    private String cIj;

    public SFObjectConvertType$PhysicsTypes TU() {
        return this.cIh;
    }

    public String getDescription() {
        return this.cIj;
    }

    public boa(SFObjectConvertType$ConvertTypes sFObjectConvertType$ConvertTypes, SFObjectConvertType$PhysicsTypes sFObjectConvertType$PhysicsTypes, String string, String string2) {
        this.cIg = sFObjectConvertType$ConvertTypes;
        this.cIh = sFObjectConvertType$PhysicsTypes;
        this.cIi = string;
        this.cIj = string2;
    }

    public String toString() {
        return this.cIj;
    }

    public SFObjectConvertType$ConvertTypes TV() {
        return this.cIg;
    }

    public String TW() {
        return this.cIi;
    }
}

