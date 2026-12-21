// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jjw
implements Cloneable {
    public boolean afzj;
    public boolean afzi;
    public String afzl;
    public int itd;
    public int itv;
    public double StartTime;
    public double ity;
    public long afzn;
    public String afzk;
    static final /* synthetic */ boolean aujv;

    public jjw(jju jju2) {
    }

    public final jjw oac() {
        try {
            return (jjw)super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            if (!aujv) {
                throw new AssertionError((Object)cloneNotSupportedException);
            }
            return null;
        }
    }

    public /* synthetic */ Object clone() {
        return this.oac();
    }

    static {
        aujv = !jju.class.desiredAssertionStatus();
    }
}

