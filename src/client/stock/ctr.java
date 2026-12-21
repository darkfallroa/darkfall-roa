// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.util.SFGUID;

public class ctr {
    public static final int rhj = 0;
    public static final int rhk = 1;
    public static final int rhl = 2;
    public static final int rhm = 3;
    public static final int rhn = 4;
    private int rho = 0;
    private int rhp = 0;
    private int rhq = 0;
    private SFGUID rhr = null;
    private String Name = null;
    private SFGUID GUID = null;
    private SFGUID rax = null;
    private SFGUID ldo = null;
    private Set rhs = null;
    private Set rht = null;
    private Set rhu = null;

    public ctr(String string, SFGUID sFGUID, int n, int n2) {
        this.Name = string;
        this.rhr = sFGUID;
        this.rhp = n2;
        this.rhq = n;
        this.rhu = ner.rzl();
        if (this.rhq <= 0) {
            this.rhu.add("Parameter Error: Invalid list size parameter, " + this.rhq + "! Value reset to default, 10!");
            this.rhq = 10;
        } else if (this.rhq > 500) {
            this.rhu.add("Parameter Error: Invalid list size parameter, " + this.rhq + "! Value reset to absolute maximum, 500!");
            this.rhq = 500;
        }
        if (this.rhp < 0) {
            this.rhu.add("Parameter Error: Invalid start index parameter, " + (this.rhp + 1) + "! Value reset to default, 1!");
            this.rhp = 0;
        }
    }

    public int hcv() {
        return this.rho;
    }

    public int hcw() {
        return this.rhp;
    }

    public int hcx() {
        return this.rhq;
    }

    public SFGUID hcy() {
        return this.rhr;
    }

    public String dxa() {
        return this.Name;
    }

    public SFGUID bod() {
        return this.GUID;
    }

    public SFGUID hcz() {
        return this.rax;
    }

    public SFGUID ees() {
        return this.ldo;
    }

    public boolean hda() {
        return this.rho > 0;
    }

    public void aab(ewq ewq2) {
        int n = -1;
        for (int i = 0; i < ewq2.aghr.length; ++i) {
            if (ewq2.aghr[i].compareToIgnoreCase(this.Name) != 0) continue;
            n = i;
        }
        if (n >= 0) {
            this.Name = ewq2.aghr[n];
            this.GUID = ewq2.aght[n];
            SFGUID sFGUID = this.rax = ewq2.aghv[n].isEmpty() ? null : ewq2.aghw[n];
            if (this.rax == null) {
                this.rho = 2;
            }
        } else {
            this.rho = 1;
        }
    }

    public void aaf(fah fah2) {
        this.ldo = fah2.ees();
    }

    public void aaa(evn evn2) {
        if (this.rhs == null) {
            this.rhs = ner.rzl();
        }
        for (SFGUID sFGUID : evn2.agev) {
            this.rhs.add(sFGUID);
        }
        if (this.rhs.isEmpty()) {
            this.rho = 3;
        }
    }

    public void aae(erz erz2) {
        this.rhs.remove(erz2.aej());
        if (this.rht == null) {
            this.rht = ner.rzl();
        }
        this.rht.add(SFDarkfallConstants.aac(erz2.avw(), erz2.avy()));
        if (this.rhs.isEmpty()) {
            this.rho = 4;
        }
    }

    public String[] hdb() {
        Object object = "";
        for (int i = 0; i < 50; ++i) {
            object = (String)object + "=";
        }
        String[] stringArray = null;
        switch (this.rho) {
            case 0: {
                stringArray = new String[]{object, "Clan city bindstone bound list for '" + this.Name + "':", "*Bound Players List Unknown*", object};
                break;
            }
            case 1: {
                stringArray = new String[]{"Error: City, '" + this.Name + "', not found!"};
                break;
            }
            case 2: {
                stringArray = new String[]{"Error: City, '" + this.Name + "', is a neutral city!"};
                break;
            }
            case 3: {
                stringArray = new String[]{object, "Clan city bindstone bound list for '" + this.Name + "':", "No players are currently bound to the city bindstone!", object};
                break;
            }
            case 4: {
                stringArray = new String[this.rhu.size() + this.rht.size() + 3];
                int n = 0;
                stringArray[n++] = object;
                stringArray[n++] = "Clan city bindstone bound list for '" + this.Name + "':";
                for (String string : this.rhu) {
                    stringArray[n++] = string;
                }
                for (String string : this.rht) {
                    stringArray[n++] = "Bound Player: '" + string + "'";
                }
                stringArray[n++] = object;
                break;
            }
        }
        return stringArray;
    }

    public String toString() {
        return "Clan City Bindstone Values for '" + this.Name + "' - Complete: " + this.hda();
    }
}

