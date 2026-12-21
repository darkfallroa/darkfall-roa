// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class aee
extends ww {
    private int amP = 10;
    private int amQ = 0;
    private int amR = 0;
    public int[] amS = null;
    public String[] amT = null;
    public int[] amU = null;
    public int[] amV = null;
    public boolean[] amW = null;
    private Set amX = kvs.cgA();

    public aee(String string, SFGUID sFGUID, SFGUID sFGUID2, int n2, int n3) {
        super(string, sFGUID, sFGUID2);
        this.amP = n2;
        this.amQ = n3;
        if (this.amP <= 0) {
            this.amX.add("List size parameter, " + this.amP + ", is invalid!");
            this.amX.add("List size has been reset to default, 10!");
            this.amP = 10;
        } else if (this.amP > 500) {
            this.amX.add("List size parameter, " + this.amP + ", is invalid!");
            this.amX.add("List size has been reset to absolute maximum, 500!");
            this.amX.add("Use start index parameter to view clan members beyond #500!");
            this.amP = 500;
        }
        if (this.amQ < 0) {
            this.amX.add("Start index parameter, " + (this.amQ + 1) + ", is invalid!");
            this.amX.add("Start index has been reset to default, 1!");
            this.amQ = 0;
        }
    }

    public int up() {
        return this.amP;
    }

    public int getStartIndex() {
        return this.amQ;
    }

    public void c(iiy iiy2) {
        this.Name = iiy2.oP();
        this.amR = iiy2.bEY();
        if (this.amP > this.amR) {
            this.amP = this.amR;
        }
        if (this.amQ >= this.amR) {
            this.amX.add("Start index parameter, " + (this.amQ + 1) + ", is invalid!");
            this.amX.add("Clan size is only " + this.amR + "!");
            this.amX.add("Start index has been reset to default, 1!");
            this.amQ = 0;
        }
    }

    public void a(gwe gwe2) {
        this.amS = gwe2.hKI;
        this.amT = gwe2.hKJ;
        this.amU = gwe2.hKL;
        this.amV = gwe2.hKM;
        this.amW = gwe2.hKN;
        this.VA = true;
    }

    @Override
    public String[] oQ() {
        String string = "";
        for (int i2 = 0; i2 < 50; ++i2) {
            string = string + "=";
        }
        String[] stringArray = new String[this.isComplete() ? this.amX.size() + this.amT.length + 4 : 4];
        if (this.VA) {
            int n2 = 0;
            for (String string2 : this.amX) {
                stringArray[n2++] = string2;
            }
            stringArray[n2++] = string;
            stringArray[n2++] = "Clan Members List for '" + this.Name + "':";
            stringArray[n2++] = "Displaying " + this.amP + " of " + this.amR + " member" + (this.amR > 1 ? "s" : "");
            for (int i3 = 0; i3 < this.amT.length; ++i3) {
                stringArray[n2++] = this.amQ + i3 + 1 + ". " + SFClanAccessLevelType.getValueByOrdinal(this.amS[i3]).getAccessLevelName() + " '" + this.amT[i3] + "' - " + (this.amW[i3] ? "On-line" : "Off-line");
            }
            stringArray[n2++] = string;
        } else {
            stringArray[0] = string;
            stringArray[1] = "Clan Members List for '" + this.Name + "':";
            stringArray[2] = "*Members List Unknown*";
            stringArray[3] = string;
        }
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Members List for '" + this.Name + " - " + super.toString();
    }
}

