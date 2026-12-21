// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFGUID;

public class amw
extends ww {
    private SFClanPoliticsTypes aJh = SFClanPoliticsTypes.ALLIED;
    private SFGUID aJi = null;
    private Map aJj = kvs.cgz();
    private Map aJk = kvs.cgz();
    private Map aJl = kvs.cgz();
    private Map aJm = kvs.cgz();
    private Map aJn = kvs.cgz();
    private Map aJo = kvs.cgz();

    public amw(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        super(string, sFGUID, sFGUID2);
    }

    public SFGUID zT() {
        return this.aJi;
    }

    public SFClanPoliticsTypes zU() {
        SFClanPoliticsTypes sFClanPoliticsTypes = null;
        if (this.aJh == SFClanPoliticsTypes.ALLIED) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.FRIEND;
        } else if (this.aJh == SFClanPoliticsTypes.FRIEND) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.NEUTRAL;
        } else if (this.aJh == SFClanPoliticsTypes.NEUTRAL) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.WARY;
        } else if (this.aJh == SFClanPoliticsTypes.WARY) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.ENEMY;
        }
        this.aJh = sFClanPoliticsTypes;
        return sFClanPoliticsTypes;
    }

    public SFGUID[] a(ktm ktm2) {
        SFGUID[] sFGUIDArray = null;
        Map map2 = null;
        if (this.aJh == SFClanPoliticsTypes.ALLIED) {
            map2 = this.aJj;
        } else if (this.aJh == SFClanPoliticsTypes.FRIEND) {
            map2 = this.aJk;
        } else if (this.aJh == SFClanPoliticsTypes.NEUTRAL) {
            map2 = this.aJl;
        } else if (this.aJh == SFClanPoliticsTypes.WARY) {
            map2 = this.aJm;
        } else if (this.aJh == SFClanPoliticsTypes.ENEMY) {
            map2 = this.aJn;
            if (ktm2.kKs == null || ktm2.kKs.length == 0 && this.aJo.size() == 0) {
                this.VA = true;
            }
        }
        if (map2 == null || ktm2.kKs == null) {
            sFGUIDArray = new SFGUID[]{};
        } else {
            for (SFGUID sFGUID : ktm2.kKs) {
                map2.put(sFGUID, "");
                this.aJo.put(sFGUID, map2);
            }
            sFGUIDArray = ktm2.kKs;
        }
        return sFGUIDArray;
    }

    public void c(iiy iiy2) {
        if (this.aJi == null) {
            this.Name = iiy2.oP();
            this.aJi = iiy2.CV();
        } else {
            Map map2 = (Map)this.aJo.remove(iiy2.nu());
            if (map2 != null) {
                map2.put(iiy2.nu(), iiy2.oP());
            }
            this.VA = this.aJo.isEmpty() && this.aJh == null;
        }
    }

    @Override
    public String[] oQ() {
        String string = "";
        for (int i2 = 0; i2 < 50; ++i2) {
            string = string + "=";
        }
        String[] stringArray = new String[this.isComplete() ? this.aJj.size() + this.aJk.size() + this.aJl.size() + this.aJm.size() + this.aJn.size() + 8 : 4];
        if (this.VA) {
            int n2 = 0;
            stringArray[n2++] = string;
            stringArray[n2++] = "Clan Relations Information for '" + this.Name + "':";
            stringArray[n2++] = "Total Number of Allies " + this.aJj.size();
            for (Map.Entry entry : this.aJj.entrySet()) {
                stringArray[n2++] = " - ALLY: " + (String)entry.getValue();
            }
            stringArray[n2++] = "Total Number of Friends " + this.aJk.size();
            for (Map.Entry entry : this.aJk.entrySet()) {
                stringArray[n2++] = " - FRIEND: " + (String)entry.getValue();
            }
            stringArray[n2++] = "Total Number of Neutrals " + this.aJl.size();
            for (Map.Entry entry : this.aJl.entrySet()) {
                stringArray[n2++] = " - NEUTRAL: " + (String)entry.getValue();
            }
            stringArray[n2++] = "Total Number of Warys " + this.aJm.size();
            for (Map.Entry entry : this.aJm.entrySet()) {
                stringArray[n2++] = " - WARY: " + (String)entry.getValue();
            }
            stringArray[n2++] = "Total Number of Enemies " + this.aJn.size();
            for (Map.Entry entry : this.aJn.entrySet()) {
                stringArray[n2++] = " - ENEMY: " + (String)entry.getValue();
            }
            stringArray[n2++] = string;
        } else {
            stringArray[0] = string;
            stringArray[1] = "Clan Relations Information for '" + this.Name + "':";
            stringArray[2] = "*Relations Unknown*";
            stringArray[3] = string;
        }
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Relations Values for '" + this.Name + "' - " + super.toString();
    }
}

