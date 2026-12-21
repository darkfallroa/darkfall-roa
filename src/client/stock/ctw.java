// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.util.SFGUID;

public class ctw
extends ctx {
    private SFClanPoliticsTypes rjb = SFClanPoliticsTypes.ALLIED;
    private SFGUID fxu = null;
    private Map rjc = ner.rzk();
    private Map rjd = ner.rzk();
    private Map rje = ner.rzk();
    private Map rjf = ner.rzk();
    private Map rjg = ner.rzk();
    private Map rjh = ner.rzk();

    public ctw(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        super(string, sFGUID, sFGUID2);
    }

    public SFGUID hdh() {
        return this.fxu;
    }

    public SFClanPoliticsTypes hdj() {
        SFClanPoliticsTypes sFClanPoliticsTypes = null;
        if (this.rjb == SFClanPoliticsTypes.ALLIED) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.FRIEND;
        } else if (this.rjb == SFClanPoliticsTypes.FRIEND) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.NEUTRAL;
        } else if (this.rjb == SFClanPoliticsTypes.NEUTRAL) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.WARY;
        } else if (this.rjb == SFClanPoliticsTypes.WARY) {
            sFClanPoliticsTypes = SFClanPoliticsTypes.ENEMY;
        }
        this.rjb = sFClanPoliticsTypes;
        return sFClanPoliticsTypes;
    }

    public SFGUID[] aaa(fci fci2) {
        SFGUID[] sFGUIDArray = null;
        Map map2 = null;
        if (this.rjb == SFClanPoliticsTypes.ALLIED) {
            map2 = this.rjc;
        } else if (this.rjb == SFClanPoliticsTypes.FRIEND) {
            map2 = this.rjd;
        } else if (this.rjb == SFClanPoliticsTypes.NEUTRAL) {
            map2 = this.rje;
        } else if (this.rjb == SFClanPoliticsTypes.WARY) {
            map2 = this.rjf;
        } else if (this.rjb == SFClanPoliticsTypes.ENEMY) {
            map2 = this.rjg;
            if (fci2.agra == null || fci2.agra.length == 0 && this.rjh.size() == 0) {
                this.rji = true;
            }
        }
        if (map2 == null || fci2.agra == null) {
            sFGUIDArray = new SFGUID[]{};
        } else {
            for (SFGUID sFGUID : fci2.agra) {
                map2.put(sFGUID, "");
                this.rjh.put(sFGUID, map2);
            }
            sFGUIDArray = fci2.agra;
        }
        return sFGUIDArray;
    }

    public void aaf(fah fah2) {
        if (this.fxu == null) {
            this.Name = fah2.awc();
            this.fxu = fah2.ees();
        } else {
            Map map2 = (Map)this.rjh.remove(fah2.auz());
            if (map2 != null) {
                map2.put(fah2.auz(), fah2.awc());
            }
            this.rji = this.rjh.isEmpty() && this.rjb == null;
        }
    }

    @Override
    public String[] hdg() {
        Object object = "";
        for (int i = 0; i < 50; ++i) {
            object = (String)object + "=";
        }
        String[] stringArray = new String[this.hda() ? this.rjc.size() + this.rjd.size() + this.rje.size() + this.rjf.size() + this.rjg.size() + 8 : 4];
        if (this.rji) {
            int n = 0;
            stringArray[n++] = object;
            stringArray[n++] = "Clan Relations Information for '" + this.Name + "':";
            stringArray[n++] = "Total Number of Allies " + this.rjc.size();
            for (Map.Entry entry : this.rjc.entrySet()) {
                stringArray[n++] = " - ALLY: " + (String)entry.getValue();
            }
            stringArray[n++] = "Total Number of Friends " + this.rjd.size();
            for (Map.Entry entry : this.rjd.entrySet()) {
                stringArray[n++] = " - FRIEND: " + (String)entry.getValue();
            }
            stringArray[n++] = "Total Number of Neutrals " + this.rje.size();
            for (Map.Entry entry : this.rje.entrySet()) {
                stringArray[n++] = " - NEUTRAL: " + (String)entry.getValue();
            }
            stringArray[n++] = "Total Number of Warys " + this.rjf.size();
            for (Map.Entry entry : this.rjf.entrySet()) {
                stringArray[n++] = " - WARY: " + (String)entry.getValue();
            }
            stringArray[n++] = "Total Number of Enemies " + this.rjg.size();
            for (Map.Entry entry : this.rjg.entrySet()) {
                stringArray[n++] = " - ENEMY: " + (String)entry.getValue();
            }
            stringArray[n++] = object;
        } else {
            stringArray[0] = object;
            stringArray[1] = "Clan Relations Information for '" + this.Name + "':";
            stringArray[2] = "*Relations Unknown*";
            stringArray[3] = object;
        }
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Relations Values for '" + this.Name + "' - " + super.toString();
    }
}

