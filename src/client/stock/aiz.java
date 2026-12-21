// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

public class aiz {
    public static final int ebe = 0;
    public static final int ebf = 1;
    private int Type = -1;
    private String ResourceName = null;
    private int ResourceType = -1;
    private float ebg = 0.0f;
    private float ebh = 0.0f;

    public aiz(int n, int n2, float f) {
        this.Type = n;
        this.ResourceType = n2;
        this.ebg = f;
        this.ebh = f;
        this.ResourceName = this.bcu();
    }

    private String bcu() {
        switch (this.Type) {
            case 0: {
                return SFGamelogicInfo.sbz().dww(this.ResourceType);
            }
            case 1: {
                return SFAttributeTypes.adx(this.ResourceType);
            }
        }
        assert (false);
        return "Unknow Type:" + this.ResourceType;
    }

    public int adf(String string) {
        switch (this.Type) {
            case 0: {
                return SFGamelogicInfo.sbz().arm(string);
            }
            case 1: {
                return SFAttributeTypes.ace(string);
            }
        }
        return -1;
    }

    public boolean bcv() {
        return this.Type == 1;
    }

    public final float bcw() {
        return this.ebg;
    }

    public final void abe(float f) {
        this.ebg = f;
    }

    public final int bcx() {
        return this.ResourceType;
    }

    public final int bcy() {
        return this.Type;
    }

    public final void ahe(int n) {
        this.Type = n;
    }

    public final String bcz() {
        return this.ResourceName;
    }

    public aiz bda() {
        return new aiz(this.Type, this.ResourceType, this.ebg);
    }

    public final float bdb() {
        return this.ebh;
    }
}

