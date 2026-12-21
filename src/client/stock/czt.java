// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig;
import spenefett.util.SFGUID;

public class czt
extends SFLevelObject {
    private String rah;
    private String szn;
    private SFGUID fmt;
    private SFPlayerVillageType szo = SFPlayerVillageType.UNKNOWN_VILLAGE;
    private List szp = ner.rzj();
    private List szq = ner.rzj();
    private SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig szr;
    private int szs = 0;

    public boolean hxi() {
        int n = 0;
        for (czr czr2 : this.szp) {
            if (!czr2.hww()) continue;
            ++n;
        }
        return n == 3;
    }

    public boolean hxj() {
        for (czr czr2 : this.szp) {
            if (!czr2.hwx()) continue;
            return true;
        }
        return false;
    }

    public int hxk() {
        int n = 0;
        for (czr czr2 : this.szp) {
            if (czr2.hwx()) continue;
            ++n;
        }
        return n;
    }

    public czr hxl() {
        for (czr czr2 : this.szp) {
            if (!czr2.hwx()) continue;
            return czr2;
        }
        return null;
    }

    public List hxm() {
        ArrayList arrayList = ner.dwb(this.szp.size());
        for (czr czr2 : this.szp) {
            if (czr2.hwx() || czr2.hww()) continue;
            arrayList.add(czr2);
        }
        return arrayList;
    }

    public List hxn() {
        ArrayList arrayList = ner.rzj();
        for (czr czr2 : this.szp) {
            if (!czr2.hww()) continue;
            arrayList.add(czr2);
        }
        return arrayList;
    }

    public final String hxo() {
        return this.rah;
    }

    public final void apl(String string) {
        this.rah = string;
    }

    public final String hxp() {
        return this.szn;
    }

    public final void apm(String string) {
        this.szn = string;
    }

    public final SFGUID hxq() {
        return this.fmt;
    }

    public final void azg(SFGUID sFGUID) {
        this.fmt = sFGUID;
    }

    public final SFPlayerVillageType hxr() {
        return this.szo;
    }

    public final void aaa(SFPlayerVillageType sFPlayerVillageType) {
        this.szo = sFPlayerVillageType;
    }

    public final List hxs() {
        return this.szp;
    }

    public final void acp(List list) {
        this.szp = list;
    }

    public void aad(czr czr2) {
        this.szp.add(czr2);
    }

    public List hxt() {
        return this.szq;
    }

    public void acq(List list) {
        this.szq = list;
    }

    public SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig hxu() {
        return this.szr;
    }

    public void aaa(SFDamageBasedPlayerVillageVulnerableTimeWindowsConfig sFDamageBasedPlayerVillageVulnerableTimeWindowsConfig) {
        this.szr = sFDamageBasedPlayerVillageVulnerableTimeWindowsConfig;
    }

    public int hxv() {
        return this.szs;
    }

    public void bmm(int n) {
        this.szs = n;
    }
}

