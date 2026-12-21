// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFGUID;

class ffj {
    public static final int lIT = 0;
    public static final int lIU = 1;
    public static final int lIV = 2;
    public int gP;
    public SFGUID HV = null;
    public SFGUID cOJ = null;
    public SFGUID mu = null;
    public SFGUID kT = null;
    public String gaP = null;
    public SFPlayerAccessLevelType acL = null;
    public int gaQ;
    public int kS = 0;
    public Set gaR = kvs.cgA();
    public Map gaS = kvs.cgz();
    final /* synthetic */ ccs gaT;

    ffj(ccs ccs2) {
        this.gaT = ccs2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SystemOSGUID = ");
        stringBuilder.append(this.HV);
        stringBuilder.append(" ChatClientGUID = ");
        stringBuilder.append(this.cOJ);
        stringBuilder.append(" CharacterObjectGUID = ");
        stringBuilder.append(this.mu);
        stringBuilder.append(" PSOGUID = ");
        stringBuilder.append(this.kT);
        stringBuilder.append(" " + this.gaS.size() + " ignores");
        stringBuilder.append(" Nick = ");
        stringBuilder.append(this.gaP);
        return stringBuilder.toString();
    }
}

