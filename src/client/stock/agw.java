// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class agw {
    public static final String dfd = "AI";
    public int NodeID;
    public int aol;
    public int dfe;
    public int dff;
    public int dfg;
    public String aoo;
    public String aon;
    public String dfh;
    public String cezp = "";
    public boolean dfi;
    public final int dfj;

    private agw() {
        this.dfj = -1;
    }

    public agw(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.dfj = sFPlayerAccessLevelType.ordinal();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFClientAccountInfo: ClientNodeID=");
        stringBuilder.append(this.NodeID);
        stringBuilder.append(" AccountID=");
        stringBuilder.append(this.aol);
        stringBuilder.append(" CharacterID=");
        stringBuilder.append(this.dfe);
        stringBuilder.append(" AccountName='");
        stringBuilder.append(this.aoo);
        stringBuilder.append(" CreatingChar=");
        stringBuilder.append(this.dfi);
        stringBuilder.append(" AccessLevel=");
        stringBuilder.append((Object)this.asc());
        return stringBuilder.toString();
    }

    public SFPlayerAccessLevelType asc() {
        if (this.dfj < 0 || this.dfj > SFPlayerAccessLevelType.ADMIN.ordinal()) {
            assert (false);
            return SFPlayerAccessLevelType.PLAYER;
        }
        return SFPlayerAccessLevelType.Values[this.dfj];
    }
}

