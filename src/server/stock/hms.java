// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hms
extends lxm
implements hbm {
    public int bu = -1;
    public String[] fGF = null;
    public String[] ipu = null;
    public SFGUID[] fGE = null;
    public float[] ipv = null;
    public float[] ipw = null;
    public int[] ipx = null;
    public int[] ipy = null;
    public boolean[] ipz = null;
    public SFVector3[] fGG = null;
    public int ipA = 0;

    hms() {
        super(18703);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

