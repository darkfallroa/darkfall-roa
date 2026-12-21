// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import spenefett.gui.darkfall.SFHudBarLayout$Slot;
import spenefett.util.SFPersistence;

public class SFHudBarLayout {
    public static final int cgzy = 40;
    public static final int cgzz = 1200;
    public static final int chaa = 6;
    public static final int chab = 64;
    public static final float ciyi = 0.3f;
    public static final float ciyj = 1.0f;
    private final qpv[] chac = new qpv[SFHudBarLayout$Slot.values().length];
    private boolean chad;
    public int croz = 0;
    public int crpa = 0;
    public int crpb = 0;
    public int crpc = 0;
    public static final int crpd = 54;
    public static final int crpe = 54;
    public static final int crpf = 1600;
    public static final int crpg = 1000;
    public int crph = 100;
    public boolean crpi = false;
    public int crpj = 0;
    public int crpk = 0;
    public int crpl = 0;
    public int crpm = 0;
    public static final int crpn = 2;
    public int crpo = 100;
    public boolean crpp = true;
    public int crpq = 12;
    public static final int crpr = 40;
    public boolean crps = true;
    public static final int crpt = 70;
    public static final int crpu = 150;
    public int crpv = 0;
    public int crpw = 0;
    public int crpx = 0;
    public int crpy = 0;
    public int crpz = -1;
    public int crqa = -1;

    public SFHudBarLayout() {
        for (SFHudBarLayout$Slot sFHudBarLayout$Slot : SFHudBarLayout$Slot.values()) {
            this.chac[sFHudBarLayout$Slot.ordinal()] = new qpv(sFHudBarLayout$Slot);
        }
    }

    public qpv aae(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        return this.chac[sFHudBarLayout$Slot.ordinal()];
    }

    public boolean vfm() {
        return this.chad;
    }

    public void btn(boolean bl) {
        this.chad = bl;
    }

    public void vfs() {
        for (SFHudBarLayout$Slot sFHudBarLayout$Slot : SFHudBarLayout$Slot.values()) {
            this.chac[sFHudBarLayout$Slot.ordinal()] = new qpv(sFHudBarLayout$Slot);
        }
        this.croz = 0;
        this.crpa = 0;
        this.crpb = 0;
        this.crpc = 0;
        this.crph = 100;
        this.crpj = 0;
        this.crpk = 0;
        this.crpl = 0;
        this.crpm = 0;
        this.crpo = 100;
        this.crpv = 0;
        this.crpw = 0;
        this.crpx = 0;
        this.crpy = 0;
        this.crpz = -1;
        this.crqa = -1;
    }

    public void aaf(SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        qpv qpv2 = this.aae(sFHudBarLayout$Slot);
        qpv2.chag = Math.max(40, Math.min(1200, qpv2.chag));
        qpv2.chah = Math.max(6, Math.min(64, qpv2.chah));
        qpv2.erh = Math.max(0.3f, Math.min(1.0f, qpv2.erh));
    }

    public boolean aaa(SFHudBarLayout$Slot sFHudBarLayout$Slot, int n, int n2) {
        if (n <= 0 || n2 <= 0) {
            return false;
        }
        qpv qpv2 = this.aae(sFHudBarLayout$Slot);
        int n3 = Math.max(0, n / 2 - qpv2.ovt() / 2);
        int n4 = Math.max(0, n2 / 2 - qpv2.ovu() / 2);
        int n5 = Math.max(-n3, Math.min(n3, qpv2.chae));
        int n6 = Math.max(-n4, Math.min(n4, qpv2.chaf));
        boolean bl = n5 != qpv2.chae || n6 != qpv2.chaf;
        qpv2.chae = n5;
        qpv2.chaf = n6;
        return bl;
    }

    public boolean aau(SFPersistence sFPersistence) {
        SFPersistence sFPersistence2;
        for (SFHudBarLayout$Slot object2 : SFHudBarLayout$Slot.values()) {
            sFPersistence2 = sFPersistence.newScope(object2.name());
            qpv qpv2 = this.aae(object2);
            qpv2.chae = sFPersistence2.persist("OffsetX", qpv2.chae);
            qpv2.chaf = sFPersistence2.persist("OffsetY", qpv2.chaf);
            qpv2.chag = sFPersistence2.persist("Length", qpv2.chag);
            qpv2.chah = sFPersistence2.persist("Thickness", qpv2.chah);
            qpv2.chai = sFPersistence2.persist("Vertical", qpv2.chai);
            qpv2.erh = sFPersistence2.persist("Opacity", qpv2.erh);
            this.aaf(object2);
        }
        SFPersistence sFPersistence3 = sFPersistence.newScope("Buffs");
        this.croz = sFPersistence3.persist("OffsetX", this.croz);
        this.crpa = sFPersistence3.persist("OffsetY", this.crpa);
        this.crpb = sFPersistence3.persist("Width", this.crpb);
        this.crpc = sFPersistence3.persist("Height", this.crpc);
        this.crph = Math.round((float)Math.max(70, Math.min(150, sFPersistence3.persist("Scale", this.crph))) / 5.0f) * 5;
        SFPersistence sFPersistence4 = sFPersistence.newScope("Debuffs");
        this.crpi = sFPersistence4.persist("Split", this.crpi);
        this.crpj = sFPersistence4.persist("OffsetX", this.crpj);
        this.crpk = sFPersistence4.persist("OffsetY", this.crpk);
        this.crpl = sFPersistence4.persist("Width", this.crpl);
        this.crpm = sFPersistence4.persist("Height", this.crpm);
        this.crpo = Math.round((float)Math.max(70, Math.min(150, sFPersistence4.persist("Scale", this.crpo))) / 5.0f) * 5;
        SFPersistence sFPersistence5 = sFPersistence.newScope("Compass");
        this.crpv = sFPersistence5.persist("OffsetX", this.crpv);
        this.crpw = sFPersistence5.persist("OffsetY", this.crpw);
        this.crpx = sFPersistence5.persist("Width", this.crpx);
        this.crpy = sFPersistence5.persist("Height", this.crpy);
        SFPersistence sFPersistence6 = sFPersistence.newScope("PmStrip");
        this.crpz = sFPersistence6.persist("X", this.crpz);
        this.crqa = sFPersistence6.persist("Y", this.crqa);
        sFPersistence2 = sFPersistence.newScope("Snap");
        this.crpp = sFPersistence2.persist("On", this.crpp);
        this.crpq = Math.max(0, Math.min(40, sFPersistence2.persist("Distance", this.crpq)));
        this.crps = sFPersistence2.persist("Grid", this.crps);
        return true;
    }
}

