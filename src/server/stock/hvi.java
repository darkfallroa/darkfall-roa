// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFGUID;

public class hvi {
    public static final int iBB = 0;
    public static final int iBC = 1;
    public static final int iBD = 2;
    public static final int iBE = 3;
    public static final int COMPLETE = 4;
    private int iBF = 0;
    private int amQ = 0;
    private int amP = 0;
    private SFGUID wO = null;
    private String Name = null;
    private SFGUID GUID = null;
    private SFGUID iBG = null;
    private SFGUID af = null;
    private Set iBH = null;
    private Set iBI = null;
    private Set iBJ = null;

    public hvi(String string, SFGUID sFGUID, int n2, int n3) {
        this.Name = string;
        this.wO = sFGUID;
        this.amQ = n3;
        this.amP = n2;
        this.iBJ = kvs.cgA();
        if (this.amP <= 0) {
            this.iBJ.add("Parameter Error: Invalid list size parameter, " + this.amP + "! Value reset to default, 10!");
            this.amP = 10;
        } else if (this.amP > 500) {
            this.iBJ.add("Parameter Error: Invalid list size parameter, " + this.amP + "! Value reset to absolute maximum, 500!");
            this.amP = 500;
        }
        if (this.amQ < 0) {
            this.iBJ.add("Parameter Error: Invalid start index parameter, " + (this.amQ + 1) + "! Value reset to default, 1!");
            this.amQ = 0;
        }
    }

    public int getState() {
        return this.iBF;
    }

    public int getStartIndex() {
        return this.amQ;
    }

    public int up() {
        return this.amP;
    }

    public SFGUID jP() {
        return this.wO;
    }

    public String pe() {
        return this.Name;
    }

    public SFGUID el() {
        return this.GUID;
    }

    public SFGUID byc() {
        return this.iBG;
    }

    public SFGUID CV() {
        return this.af;
    }

    public boolean isComplete() {
        return this.iBF > 0;
    }

    public void b(efm efm2) {
        int n2 = -1;
        for (int i2 = 0; i2 < efm2.csK.length; ++i2) {
            if (efm2.csK[i2].compareToIgnoreCase(this.Name) != 0) continue;
            n2 = i2;
        }
        if (n2 >= 0) {
            this.Name = efm2.csK[n2];
            this.GUID = efm2.fiC[n2];
            SFGUID sFGUID = this.iBG = efm2.anE[n2].isEmpty() ? null : efm2.boo[n2];
            if (this.iBG == null) {
                this.iBF = 2;
            }
        } else {
            this.iBF = 1;
        }
    }

    public void c(iiy iiy2) {
        this.af = iiy2.CV();
    }

    public void b(ixc ixc2) {
        if (this.iBH == null) {
            this.iBH = kvs.cgA();
        }
        for (SFGUID sFGUID : ixc2.kd) {
            this.iBH.add(sFGUID);
        }
        if (this.iBH.isEmpty()) {
            this.iBF = 3;
        }
    }

    public void e(aem aem2) {
        this.iBH.remove(aem2.cC());
        if (this.iBI == null) {
            this.iBI = kvs.cgA();
        }
        this.iBI.add(igs.U(aem2.us(), aem2.ut()));
        if (this.iBH.isEmpty()) {
            this.iBF = 4;
        }
    }

    public String[] jQ() {
        String string = "";
        for (int i2 = 0; i2 < 50; ++i2) {
            string = string + "=";
        }
        String[] stringArray = null;
        switch (this.iBF) {
            case 0: {
                stringArray = new String[]{string, "Clan city bindstone bound list for '" + this.Name + "':", "*Bound Players List Unknown*", string};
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
                stringArray = new String[]{string, "Clan city bindstone bound list for '" + this.Name + "':", "No players are currently bound to the city bindstone!", string};
                break;
            }
            case 4: {
                stringArray = new String[this.iBJ.size() + this.iBI.size() + 3];
                int n2 = 0;
                stringArray[n2++] = string;
                stringArray[n2++] = "Clan city bindstone bound list for '" + this.Name + "':";
                for (String string2 : this.iBJ) {
                    stringArray[n2++] = string2;
                }
                for (String string2 : this.iBI) {
                    stringArray[n2++] = "Bound Player: '" + string2 + "'";
                }
                stringArray[n2++] = string;
                break;
            }
        }
        return stringArray;
    }

    public String toString() {
        return "Clan City Bindstone Values for '" + this.Name + "' - Complete: " + this.isComplete();
    }
}

