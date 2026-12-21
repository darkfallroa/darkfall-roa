// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

import java.util.Map;
import java.util.Set;

public class SFManagerForConquest {
    public nde auxg = null;
    public Set lra = ner.rzl();
    private Map auxh = ner.rzk();
    public Map auxi = ner.rzk();
    public Set auxj = ner.rzl();
    private njj auxk = null;
    private jmt auxl = null;

    public boolean ekq() {
        return !this.lra.isEmpty();
    }

    public Set ogg() {
        return this.lra;
    }

    public SFManagerForConquest(njj njj2, nde nde2) {
        this.auxg = nde2;
        this.auxg.rym().aaa(true, new jmu(this));
        this.auxk = njj2;
        this.auxl = new jmt(this);
        this.auxk.btpz.aab(true, fge.class, this.auxl);
    }

    public void dispose() {
        for (jms jms2 : this.lra) {
            if (jms2.auxm == null || !jms2.auxm.mfm()) continue;
            jms2.auxm.mfp();
        }
        if (this.auxk != null && this.auxl != null) {
            this.auxk.btpz.aab(false, fge.class, this.auxl);
        }
    }

    public void aek(double d) {
        for (jms jms2 : this.ogg()) {
            Set set2;
            if (!jms2.ahf(d) || (set2 = (Set)this.auxh.get(jms2)) == null) continue;
            for (ndk ndk2 : set2) {
                ndk2.observeEvent();
            }
        }
    }

    public void aaa(boolean bl, ndk ndk2) {
        if (ndk2 == null) {
            return;
        }
        if (bl) {
            if (!this.auxj.contains(ndk2)) {
                this.auxj.add(ndk2);
            }
        } else if (this.auxj.contains(ndk2)) {
            this.auxj.remove(ndk2);
        }
    }

    public void aaa(boolean bl, ndk ndk2, jms jms2) {
        if (ndk2 == null) {
            return;
        }
        if (jms2 == null) {
            return;
        }
        if (bl) {
            if (this.auxi.containsKey(jms2)) {
                if (!((Set)this.auxi.get(jms2)).contains(ndk2)) {
                    ((Set)this.auxi.get(jms2)).add(ndk2);
                }
            } else {
                Set set2 = ner.rzl();
                set2.add(ndk2);
                this.auxi.put(jms2, set2);
            }
        } else if (this.auxi.containsKey(jms2) && ((Set)this.auxi.get(jms2)).contains(ndk2)) {
            ((Set)this.auxi.get(jms2)).remove(ndk2);
        }
    }

    public void aab(boolean bl, ndk ndk2, jms jms2) {
        if (ndk2 == null) {
            return;
        }
        if (jms2 == null) {
            return;
        }
        if (bl) {
            if (this.auxh.containsKey(jms2)) {
                if (!((Set)this.auxh.get(jms2)).contains(ndk2)) {
                    ((Set)this.auxh.get(jms2)).add(ndk2);
                }
            } else {
                Set set2 = ner.rzl();
                set2.add(ndk2);
                this.auxh.put(jms2, set2);
            }
        } else if (this.auxh.containsKey(jms2) && ((Set)this.auxh.get(jms2)).contains(ndk2)) {
            ((Set)this.auxh.get(jms2)).remove(ndk2);
        }
    }
}

