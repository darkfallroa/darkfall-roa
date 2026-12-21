// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class cyr {
    public static final String ehF = "AI";
    public int NodeID;
    public int gP;
    public int M;
    public int dMR;
    public String gS;
    public String gR;
    public String OO;
    public boolean ehG;
    public final int ehH;

    private cyr() {
        this.ehH = -1;
    }

    public cyr(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.ehH = sFPlayerAccessLevelType.ordinal();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFClientAccountInfo: ClientNodeID=");
        stringBuilder.append(this.NodeID);
        stringBuilder.append(" AccountID=");
        stringBuilder.append(this.gP);
        stringBuilder.append(" CharacterID=");
        stringBuilder.append(this.M);
        stringBuilder.append(" AccountName='");
        stringBuilder.append(this.gS);
        stringBuilder.append(" CreatingChar=");
        stringBuilder.append(this.ehG);
        stringBuilder.append(" AccessLevel=");
        stringBuilder.append((Object)this.rD());
        return stringBuilder.toString();
    }

    public SFPlayerAccessLevelType rD() {
        if (this.ehH < 0 || this.ehH > SFPlayerAccessLevelType.ADMIN.ordinal()) {
            assert (false);
            return SFPlayerAccessLevelType.PLAYER;
        }
        return SFPlayerAccessLevelType.Values[this.ehH];
    }
}

