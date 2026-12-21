// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mce {
    public static final int JC = 0;
    public static final int ATTRIBUTE = 1;
    private int Type = -1;
    private String ResourceName = null;
    private int ResourceType = -1;
    private float jKG = 0.0f;
    private float lJW = 0.0f;

    public mce(int n2, int n3, float f2) {
        this.Type = n2;
        this.ResourceType = n3;
        this.jKG = f2;
        this.lJW = f2;
        this.ResourceName = this.cws();
    }

    private String cws() {
        switch (this.Type) {
            case 0: {
                return hsj.bvK().getName(this.ResourceType);
            }
            case 1: {
                return nc.bg(this.ResourceType);
            }
        }
        assert (false);
        return "Unknow Type:" + this.ResourceType;
    }

    public int sv(String string) {
        switch (this.Type) {
            case 0: {
                return hsj.bvK().getType(string);
            }
            case 1: {
                return nc.ai(string);
            }
        }
        return -1;
    }

    public boolean isAttribute() {
        return this.Type == 1;
    }

    public final float bFD() {
        return this.jKG;
    }

    public final void ka(float f2) {
        this.jKG = f2;
    }

    public final int br() {
        return this.ResourceType;
    }

    public final int getType() {
        return this.Type;
    }

    public final void setType(int n2) {
        this.Type = n2;
    }

    public final String getResourceName() {
        return this.ResourceName;
    }

    public mce cwt() {
        return new mce(this.Type, this.ResourceType, this.jKG);
    }

    public final float cwu() {
        return this.lJW;
    }
}

