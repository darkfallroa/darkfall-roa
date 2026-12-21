// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.util.SFGUID;

public class fdg
extends fbh
implements ekp {
    public int nhn = -1;
    public int agpw = Filters$TimeFilters.Day.ordinal();
    public int agsy = Filters$VaultSourceFilters.Players.ordinal();
    public int agsz = Filters$VaultTypeFilters.Contributed.ordinal();
    public boolean agta = false;
    public String agrw = "";
    public String agrx = "";
    public String agry = "";
    public int agtb = 0;
    public int agtc = 20;
    public SFGUID abab;

    fdg() {
        super(13956);
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }
}

