// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.abilities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.abilities.SFAbilityEntry$Kind;

public final class SFAbilityEntry {
    private static final String[] ckqb = new String[]{"s_Stamina", "s_Harvesting Skills"};
    public final hsa cezr;
    public final SFAbilityEntry$Kind cezs;
    public final String cezt;
    public final String cezu;
    public final nkh cezv;
    public final Set cezw;
    public final Set cezx;
    public final Set cezy;
    public final Set cezz;
    public final Set cfaa;
    public final Set cfab;
    public final Set cfac;
    public final boolean cfad;
    public final boolean cfae;
    public double cfaf;
    public final Double cfag;
    public final String cfah;
    public final boolean cfai;
    public final boolean cfaj;
    public final boolean cfak;
    public SFAbilityEntry cfal;
    private final List cfam = new ArrayList();
    public final int cfan;

    public boolean wbh() {
        if (this.cezr == null) {
            return false;
        }
        if (this.cezs == SFAbilityEntry$Kind.CATEGORY) {
            return false;
        }
        for (int i = 0; i < ckqb.length; ++i) {
            if (this.cezr.Type != SFSkillConstants.aqr(ckqb[i])) continue;
            return false;
        }
        return true;
    }

    public SFAbilityEntry(hsa hsa2, SFAbilityEntry$Kind sFAbilityEntry$Kind, String string, String string2, nkh nkh2, Set set2, Set set3, Set set4, Set set5, Set set6, Set set7, Set set8, boolean bl, boolean bl2, double d, Double d2, String string3, boolean bl3, boolean bl4, boolean bl5, SFAbilityEntry sFAbilityEntry) {
        this.cezr = hsa2;
        this.cezs = sFAbilityEntry$Kind;
        this.cezt = string;
        this.cezu = string2;
        this.cezv = nkh2;
        this.cezw = set2;
        this.cezx = set3;
        this.cezy = set4;
        this.cezz = set5;
        this.cfaa = set6;
        this.cfab = set7;
        this.cfac = set8;
        this.cfad = bl;
        this.cfae = bl2;
        this.cfaf = d;
        this.cfag = d2;
        this.cfah = string3;
        this.cfai = bl3;
        this.cfaj = bl4;
        this.cfak = bl5;
        this.cfal = sFAbilityEntry;
        this.cfan = 0;
    }

    public SFAbilityEntry(String string, nkh nkh2, SFAbilityEntry sFAbilityEntry, int n) {
        this.cezr = null;
        this.cezs = SFAbilityEntry$Kind.SUBCATEGORY;
        this.cezt = string;
        this.cezu = "";
        this.cezv = nkh2;
        this.cezw = new HashSet();
        this.cezx = new HashSet();
        this.cezy = new HashSet();
        this.cezz = new HashSet();
        this.cfaa = new HashSet();
        this.cfab = new HashSet();
        this.cfac = new HashSet();
        this.cfad = false;
        this.cfae = false;
        this.cfaf = 0.0;
        this.cfag = null;
        this.cfah = null;
        this.cfai = true;
        this.cfaj = false;
        this.cfak = false;
        this.cfal = sFAbilityEntry;
        this.cfan = n;
    }

    public void aaa(SFAbilityEntry sFAbilityEntry) {
        this.cfam.add(sFAbilityEntry);
    }

    public void aab(SFAbilityEntry sFAbilityEntry) {
        this.cfam.remove(sFAbilityEntry);
    }

    public List getChildren() {
        return this.cfam;
    }

    public int uxv() {
        return this.cezr != null ? this.cezr.Type : this.cfan;
    }

    public List uxw() {
        ArrayList arrayList = new ArrayList();
        boolean bl = this.cezs == SFAbilityEntry$Kind.SCHOOL || this.cezs == SFAbilityEntry$Kind.WEAPON_CATEGORY || this.cezs == SFAbilityEntry$Kind.SUBCATEGORY || this.cezs == SFAbilityEntry$Kind.CRAFTING_SKILL;
        this.aaf(arrayList, bl);
        return arrayList;
    }

    private void aaf(List list, boolean bl) {
        if (this.cezs == SFAbilityEntry$Kind.ABILITY) {
            list.add(this);
        }
        for (int i = 0; i < this.cfam.size(); ++i) {
            boolean bl2;
            SFAbilityEntry sFAbilityEntry = (SFAbilityEntry)this.cfam.get(i);
            if (sFAbilityEntry.cezs == SFAbilityEntry$Kind.SUBCATEGORY) continue;
            boolean bl3 = bl2 = sFAbilityEntry.cezs == SFAbilityEntry$Kind.SCHOOL || sFAbilityEntry.cezs == SFAbilityEntry$Kind.WEAPON_CATEGORY || sFAbilityEntry.cezs == SFAbilityEntry$Kind.CRAFTING_SKILL;
            if (bl && bl2) continue;
            sFAbilityEntry.aaf(list, bl);
        }
    }
}

