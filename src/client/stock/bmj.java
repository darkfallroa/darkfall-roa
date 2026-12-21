// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bmj {
    private SFGUID esj;
    private int kwl = -1;

    public bmj() {
    }

    public bmj(int n) {
        this.kwl = n;
    }

    public bmj(int n, SFGUID sFGUID) {
        this(n);
        this.esj = sFGUID;
    }

    public List dyp() {
        dql dql2 = (dql)SFGamelogicInfo.sel().get(this.kwl);
        if (dql2 == null) {
            nhv.acz("SFCityElementAddOn", String.format("Failed to get city element addon info for resource type %d!!!", this.kwl));
            return ner.rzj();
        }
        return dql2.cor();
    }

    public SFGUID dyq() {
        return this.esj;
    }

    public void ajz(SFGUID sFGUID) {
        this.esj = sFGUID;
    }

    public int dyr() {
        return this.kwl;
    }

    public void atx(int n) {
        this.kwl = n;
    }
}

