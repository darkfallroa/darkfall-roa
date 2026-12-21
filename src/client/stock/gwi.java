// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gwi
extends gxv {
    public static final int ajzk = 0;
    public static final int ajzl = 1;
    public SFGUID pjv;
    public SFVector3 Position;
    public float dnw;
    public String[] dnt;
    public int[] dnu;
    public int dnv;
    public int ajwp;
    public int ResourceType;
    public String DisplayName = "";
    public dea[] pkk;

    gwi() {
        super(11117);
    }

    public gwi lom() {
        gwi gwi2 = new gwi();
        if (this.Position != null) {
            gwi2.Position = new SFVector3(this.Position);
        }
        gwi2.pjv = this.pjv;
        gwi2.Position = this.Position;
        gwi2.dnw = this.dnw;
        gwi2.dnt = this.dnt;
        gwi2.dnu = this.dnu;
        gwi2.dnv = this.dnv;
        gwi2.ajwp = this.ajwp;
        gwi2.ResourceType = this.ResourceType;
        gwi2.DisplayName = this.DisplayName;
        gwi2.pkk = this.pkk;
        gwi2.aal(this.aej());
        gwi2.bfa(this.ess());
        return gwi2;
    }
}

