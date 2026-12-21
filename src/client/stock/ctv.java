// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.util.SFGUID;

public class ctv
extends ctx {
    private int rhq = 10;
    private int rhp = 0;
    private int riu = 0;
    public int[] riv = null;
    public String[] riw = null;
    public int[] rix = null;
    public int[] riy = null;
    public boolean[] riz = null;
    private Set rja = ner.rzl();

    public ctv(String string, SFGUID sFGUID, SFGUID sFGUID2, int n, int n2) {
        super(string, sFGUID, sFGUID2);
        this.rhq = n;
        this.rhp = n2;
        if (this.rhq <= 0) {
            this.rja.add("List size parameter, " + this.rhq + ", is invalid!");
            this.rja.add("List size has been reset to default, 10!");
            this.rhq = 10;
        } else if (this.rhq > 500) {
            this.rja.add("List size parameter, " + this.rhq + ", is invalid!");
            this.rja.add("List size has been reset to absolute maximum, 500!");
            this.rja.add("Use start index parameter to view clan members beyond #500!");
            this.rhq = 500;
        }
        if (this.rhp < 0) {
            this.rja.add("Start index parameter, " + (this.rhp + 1) + ", is invalid!");
            this.rja.add("Start index has been reset to default, 1!");
            this.rhp = 0;
        }
    }

    public int hcx() {
        return this.rhq;
    }

    public int hcw() {
        return this.rhp;
    }

    public void aaf(fah fah2) {
        this.Name = fah2.awc();
        this.riu = fah2.kus();
        if (this.rhq > this.riu) {
            this.rhq = this.riu;
        }
        if (this.rhp >= this.riu) {
            this.rja.add("Start index parameter, " + (this.rhp + 1) + ", is invalid!");
            this.rja.add("Clan size is only " + this.riu + "!");
            this.rja.add("Start index has been reset to default, 1!");
            this.rhp = 0;
        }
    }

    public void aaa(fbe fbe2) {
        this.riv = fbe2.agpm;
        this.riw = fbe2.agpo;
        this.rix = fbe2.agpr;
        this.riy = fbe2.agps;
        this.riz = fbe2.agpt;
        this.rji = true;
    }

    @Override
    public String[] hdg() {
        Object object = "";
        for (int i = 0; i < 50; ++i) {
            object = (String)object + "=";
        }
        String[] stringArray = new String[this.hda() ? this.rja.size() + this.riw.length + 4 : 4];
        if (this.rji) {
            int n = 0;
            for (String string : this.rja) {
                stringArray[n++] = string;
            }
            stringArray[n++] = object;
            stringArray[n++] = "Clan Members List for '" + this.Name + "':";
            stringArray[n++] = "Displaying " + this.rhq + " of " + this.riu + " member" + (this.riu > 1 ? "s" : "");
            for (int i = 0; i < this.riw.length; ++i) {
                stringArray[n++] = this.rhp + i + 1 + ". " + SFClanAccessLevelType.getValueByOrdinal(this.riv[i]).getAccessLevelName() + " '" + this.riw[i] + "' - " + (this.riz[i] ? "On-line" : "Off-line");
            }
            stringArray[n++] = object;
        } else {
            stringArray[0] = object;
            stringArray[1] = "Clan Members List for '" + this.Name + "':";
            stringArray[2] = "*Members List Unknown*";
            stringArray[3] = object;
        }
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Members List for '" + this.Name + " - " + super.toString();
    }
}

