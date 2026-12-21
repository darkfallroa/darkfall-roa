// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jlt
implements Comparable {
    public SFGUID autk;
    public String amo;
    public int autw;
    public String autx;
    public String[] agrm;
    public Set anz = new HashSet();
    public String agoc;
    public int abal;
    public EnumSet cfrt = EnumSet.noneOf(SFClanTag.class);
    public int clgi = -1;
    String agrx = "ASC";
    String auty = "ClanName";

    public jlt(SFManagerForCharacter sFManagerForCharacter) {
    }

    public int compareTo(Object object) {
        if (!(object instanceof jlt)) {
            return 1;
        }
        boolean bl = this.agrx.equalsIgnoreCase("asc");
        jlt jlt2 = (jlt)object;
        if (this.auty.equals("MembersNumber")) {
            int n = 0;
            n = bl ? (this.autw > jlt2.autw ? 1 : (this.autw < jlt2.autw ? -1 : 0)) : (jlt2.autw > this.autw ? 1 : (jlt2.autw < this.autw ? -1 : 0));
            return n;
        }
        return bl ? this.amo.compareToIgnoreCase(jlt2.amo) : jlt2.amo.compareToIgnoreCase(this.amo);
    }
}

