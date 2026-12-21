// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIMonsterFOV;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants$SFAIVisionType;
import spenefett.gamelogic.framework.object.ai.util.SFAIMonsterInfo$SpecialTypes;
import spenefett.util.SFGameTime$DayPeriods;

public class SFAIMonsterInfo {
    private boolean[] jcp = new boolean[SFGameTime$DayPeriods.Values.size()];
    private boolean jcq;
    private int dak;
    private boolean jcr;
    private boolean jcs;
    private boolean jct;
    private SFAIConstants$SFAIMonsterFOV jcu = SFAIConstants$SFAIMonsterFOV.FOV180;
    private float jcv = 30.0f;
    private Set jcw;
    private String jcx;
    private boolean jcy;
    private SFAIMonsterInfo$SpecialTypes jcz = SFAIMonsterInfo$SpecialTypes.NONE;
    private SFAIConstants$SFAIVisionType jda = SFAIConstants$SFAIVisionType.DEFAULT;

    public SFGameTime$DayPeriods[] dmj() {
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.jcp.length; ++i) {
            if (this.jcp[i]) continue;
            arrayList.add((SFGameTime$DayPeriods)((Object)SFGameTime$DayPeriods.Values.get(i)));
        }
        return arrayList.toArray(new SFGameTime$DayPeriods[arrayList.size()]);
    }

    public int aqf() {
        return this.dak;
    }

    public SFAIConstants$SFAIMonsterFOV dmk() {
        return this.jcu;
    }

    public float dml() {
        return this.jcv;
    }

    public Set dmm() {
        return this.jcw;
    }

    public String dmn() {
        return this.jcx;
    }

    public SFAIMonsterInfo$SpecialTypes dmo() {
        return this.jcz;
    }

    public SFAIConstants$SFAIVisionType dmp() {
        return this.jda;
    }

    public boolean aaa(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
        return !this.jcp[SFGameTime$DayPeriods.getOrdinal(sFGameTime$DayPeriods)];
    }

    public boolean cua() {
        return this.jcq;
    }

    public boolean dmq() {
        return this.jcs;
    }

    public boolean dmr() {
        return this.jct;
    }

    public boolean dms() {
        return this.jcr;
    }

    public boolean dmt() {
        return this.jcy;
    }

    public boolean isValid() {
        return this.jcw != null;
    }

    public void aaa(SFGameTime$DayPeriods[] sFGameTime$DayPeriodsArray) {
        this.jcp = new boolean[SFGameTime$DayPeriods.Values.size()];
        Arrays.fill(this.jcp, true);
        for (SFGameTime$DayPeriods sFGameTime$DayPeriods : sFGameTime$DayPeriodsArray) {
            if (sFGameTime$DayPeriods == null) continue;
            this.jcp[SFGameTime$DayPeriods.getOrdinal((SFGameTime$DayPeriods)sFGameTime$DayPeriods)] = false;
        }
    }

    public void ahe(boolean bl) {
        this.jcq = bl;
    }

    public void afb(int n) {
        this.dak = n;
    }

    public void ahf(boolean bl) {
        this.jcr = bl;
    }

    public void ahg(boolean bl) {
        this.jct = bl;
    }

    public void ahh(boolean bl) {
        this.jcs = bl;
    }

    public void aaa(SFAIConstants$SFAIMonsterFOV sFAIConstants$SFAIMonsterFOV) {
        this.jcu = sFAIConstants$SFAIMonsterFOV;
    }

    public void afc(float f) {
        this.jcv = f;
    }

    public void aaj(Set set2) {
        this.jcw = set2;
    }

    public void aho(String string) {
        this.jcx = string;
    }

    public void ahi(boolean bl) {
        this.jcy = bl;
    }

    public void aaa(SFAIMonsterInfo$SpecialTypes sFAIMonsterInfo$SpecialTypes) {
        this.jcz = sFAIMonsterInfo$SpecialTypes;
    }

    public void aaa(SFAIConstants$SFAIVisionType sFAIConstants$SFAIVisionType) {
        this.jda = sFAIConstants$SFAIVisionType;
    }
}

