// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.equipmentfilters;

import java.util.List;
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public class SFItemListSortAndFilterFactory
implements IPersistable {
    private jcu atka;
    public static final IPersistor atkb = new jcx();

    public SFItemListSortAndFilterFactory(jcu jcu2) {
        this.atka = jcu2;
    }

    public jcu nth() {
        return this.atka;
    }

    public static jcu ath(float f) {
        return new jdl(f);
    }

    public static jcu aaf(float f, boolean bl) {
        return new jdm(f, bl);
    }

    public static jcu adw(List list) {
        return new jdn(list);
    }

    public static jcu dbh(int n) {
        return new jdk(n);
    }

    public static jcu nti() {
        return new jdq();
    }

    public static jcu bdk(boolean bl) {
        return new jds(bl);
    }

    public static jcu adx(List list) {
        return new jdu(list);
    }

    public static jcu ntj() {
        return new jdo();
    }

    public static jcu ntk() {
        return new jdw();
    }

    public static jcu bdl(boolean bl) {
        return new jdx(bl);
    }

    public static jcu ady(List list) {
        return new jdy(list);
    }

    public static jcu ntl() {
        return new jdn(SFAutoEquipConfigFactory.atjr);
    }

    public static jcu aaa(SFItemListSortAndFilterFactory$ItemListOperationType sFItemListSortAndFilterFactory$ItemListOperationType) {
        switch (sFItemListSortAndFilterFactory$ItemListOperationType.ordinal()) {
            case 1: {
                return new jdy();
            }
            case 2: {
                return new jdw();
            }
            case 3: {
                return new jdx();
            }
            case 5: {
                return new jdn();
            }
            case 6: {
                return new jdl();
            }
            case 7: {
                return new jdm();
            }
            case 8: {
                return new jdu();
            }
            case 9: {
                return new jdq();
            }
            case 10: {
                return new jds();
            }
            case 4: 
            case 11: {
                return null;
            }
        }
        return null;
    }
}

