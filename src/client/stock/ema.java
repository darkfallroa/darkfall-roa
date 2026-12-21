// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class ema
extends emh {
    public int afoc = 0;
    public String afod = "";
    public SFGUID afoe = null;
    public SFGUID afof = null;
    public SFGUID afog = null;
    public int afoh = 0;
    public int afoi = 0;
    public SFGUID afny = null;
    public SFGUID anr = null;
    public SFGUID ann = null;
    public int ant = 0;
    public int afoj = 0;
    public int afnz = SFGamelogicInfo$TileRating.LAWLESS.ordinal();

    ema() {
        super(23297);
    }

    public boolean kpb() {
        if (this.afog == null) {
            return false;
        }
        return this.afog.equals(this.ann);
    }
}

