// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.util.SFGUID;

public class SFStore {
    private static final hhq aopo = hhq.akxy;
    private final HashMap aopp;

    public SFStore() {
        nfe.ahn(aopo);
        this.aopp = new HashMap();
    }

    public final void aaa(boolean bl, hrv hrv2) {
        assert (hrv2 != null);
        assert (this.aopp.get(hrv2.aobr) == (bl ? null : hrv2));
        if (bl) {
            hrv hrv3 = (hrv)this.aopp.get(hrv2.aobr);
            if (hrv3 != null) {
                if (hrv3 == hrv2) {
                    return;
                }
                this.aopp.remove(hrv3);
            }
            this.aopp.put(hrv2.aobr, hrv2);
        } else {
            this.aopp.remove(hrv2.aobr);
        }
    }

    public hrv bjz(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return (hrv)this.aopp.get(sFGUID);
    }

    public hsc bka(SFGUID sFGUID) {
        hrv hrv2 = this.bjz(sFGUID);
        if (hrv2 == null) {
            return null;
        }
        if (!(hrv2 instanceof hsc)) {
            return null;
        }
        return (hsc)hrv2;
    }

    public hsf bkb(SFGUID sFGUID) {
        hrv hrv2 = this.bjz(sFGUID);
        if (hrv2 == null) {
            return null;
        }
        if (!(hrv2 instanceof hsf)) {
            return null;
        }
        return (hsf)hrv2;
    }

    public final hsc aaa(SFGUID sFGUID, SFStore$Expected sFStore$Expected) {
        hrv hrv2 = this.bjz(sFGUID);
        if (hrv2 == null) {
            if (sFStore$Expected == SFStore$Expected.Success) {
                // empty if block
            }
            return new hsg(this, sFGUID);
        }
        if (!(hrv2 instanceof hsc)) {
            if (sFStore$Expected == SFStore$Expected.Success) {
                // empty if block
            }
            return new hsg(this, sFGUID);
        }
        if (sFStore$Expected == SFStore$Expected.Failure) {
            // empty if block
        }
        return (hsc)hrv2;
    }

    public final hsf bkc(SFGUID sFGUID) {
        hrv hrv2 = this.bjz(sFGUID);
        if (hrv2 == null) {
            return new hsf(this, sFGUID, hsa.aoee);
        }
        if (!(hrv2 instanceof hsf)) {
            return new hsf(this, sFGUID, hsa.aoee);
        }
        return (hsf)hrv2;
    }

    public Collection mmo() {
        return Collections.unmodifiableCollection(this.aopp.values());
    }
}

