// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.modifier.effectmodifier;

import java.util.List;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierSourceObject;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo$ModifierType;

public class SFEffectModifierInfo {
    private int hkk;
    private SFEffectModifierInfo$ModifierType hkl;
    private SFEffectModifierInfo$ModifierSourceObject hkm;
    private List hkn;
    private List hko;
    private List hkp;
    private bai hkq;

    public boolean apl(int n) {
        if (this.cju()) {
            return true;
        }
        for (bar bar2 : this.hkn) {
            if (!bar2.apl(n)) continue;
            return true;
        }
        return false;
    }

    private boolean cju() {
        return this.hkn.isEmpty();
    }

    public boolean apm(int n) {
        return this.aad(n, this.hko);
    }

    public boolean apn(int n) {
        return this.aad(n, this.hkp);
    }

    private boolean aad(int n, List list) {
        for (bam bam2 : list) {
            if (bam2.apr(n)) continue;
            return false;
        }
        return true;
    }

    public float acn(float f) {
        float f2 = this.hkq.aco(f);
        if (this.hkl == SFEffectModifierInfo$ModifierType.MAGNITUDE_MODIFIER_MULTIPLIER) {
            return 1.0f + f2;
        }
        return f2;
    }

    public int cjv() {
        return this.hkk;
    }

    public void apo(int n) {
        this.hkk = n;
    }

    public SFEffectModifierInfo$ModifierType cjw() {
        return this.hkl;
    }

    public void aaa(SFEffectModifierInfo$ModifierType sFEffectModifierInfo$ModifierType) {
        this.hkl = sFEffectModifierInfo$ModifierType;
    }

    public SFEffectModifierInfo$ModifierSourceObject cjx() {
        return this.hkm;
    }

    public void aaa(SFEffectModifierInfo$ModifierSourceObject sFEffectModifierInfo$ModifierSourceObject) {
        this.hkm = sFEffectModifierInfo$ModifierSourceObject;
    }

    public List cjy() {
        return this.hkn;
    }

    public void aay(List list) {
        this.hkn = list;
    }

    public List cjz() {
        return this.hko;
    }

    public void aaz(List list) {
        this.hko = list;
    }

    public List cka() {
        return this.hkp;
    }

    public void aba(List list) {
        this.hkp = list;
    }

    public bai ckb() {
        return this.hkq;
    }

    public void aaa(bai bai2) {
        this.hkq = bai2;
    }
}

