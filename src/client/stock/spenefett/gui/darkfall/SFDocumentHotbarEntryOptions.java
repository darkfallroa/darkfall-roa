// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions$PositionChoice;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions$WeaponBarColumnChoice;
import spenefett.gui.darkfall.managers.HotbarEntry$CyclingMethod;
import spenefett.util.SFPersistence;

public class SFDocumentHotbarEntryOptions
extends npa {
    public boolean jkl = false;
    public static final String amdi = "MEMBER_CYCLING_MODE";
    public static final String amdj = "MEMBER_AUTO_CAST";
    public static final String amdk = "MEMBER_TRIGGER_RELEASE";
    public static final String amdl = "MEMBER_CHARGE_PRESS";
    public static final String amdm = "MEMBER_INDEX_SELECTOR";
    public static final String amdn = "MEMBER_COLUMN_SELECTOR";
    public static final String amdo = "MEMBER_AUTO_PARRY";
    public static final String amdp = "MEMBER_MOUNT_LEAN_LEFT";
    public static final String amdq = "MEMBER_MOUNT_LEAN_RIGHT";
    public static final String amdr = "MEMBER_MOUNT_LEAN_AUTO_ATTACK";
    public static final String amds = "MEMBER_WEAPON_BAR_COLUMN_SELECTOR";
    public static final String amdt = "MEMBER_WEAPON_BAR_ROW_SELECTOR";
    public static final String amdu = "MEMBER_TRIGGER_WEAPON_BAR_ENTRY";
    public static final String amdv = "MEMBER_FORCE_TRIGGER_WEAPON_BAR_ENTRY";
    public static final HotbarEntry$CyclingMethod amdw = HotbarEntry$CyclingMethod.Cycle;
    public static final boolean amdx = false;
    public static final boolean amdy = false;
    public static final boolean amdz = false;
    public static final boolean amea = false;
    public static final boolean ameb = false;
    public static final boolean amec = false;
    public static final boolean amed = false;
    public static final int amee = -1;
    public static final boolean amef = false;
    public static final boolean ameg = false;
    public static final SFDocumentHotbarEntryOptions$PositionChoice ameh = SFDocumentHotbarEntryOptions$PositionChoice.None;
    public static final SFDocumentHotbarEntryOptions$WeaponBarColumnChoice amei = SFDocumentHotbarEntryOptions$WeaponBarColumnChoice.One;
    public static final SFDocumentHotbarEntryOptions$PositionChoice amej = SFDocumentHotbarEntryOptions$PositionChoice.One;

    public SFDocumentHotbarEntryOptions() {
        super(hof.ameo);
    }

    @Override
    public boolean aaa(nrq nrq2) {
        this.jkl = ((SFDocumentHotbarEntryOptions)nrq2).jkl;
        return super.aaa(nrq2);
    }

    public nqk mby() {
        return (nqk)this.btz(amdi);
    }

    public npu mbz() {
        return (npu)this.btz(amdj);
    }

    public npu mca() {
        return (npu)this.btz(amdo);
    }

    public npu mcb() {
        return (npu)this.btz(amdp);
    }

    public npu mcc() {
        return (npu)this.btz(amdq);
    }

    public npu mcd() {
        return (npu)this.btz(amdr);
    }

    public npu mce() {
        return (npu)this.btz(amdk);
    }

    public npu mcf() {
        return (npu)this.btz(amdl);
    }

    public nra mcg() {
        return (nra)this.btz(amdm);
    }

    public nqk mch() {
        return (nqk)this.btz(amdn);
    }

    public npu mci() {
        return (npu)this.btz(amdu);
    }

    public npu mcj() {
        return (npu)this.btz(amdv);
    }

    public nqk mck() {
        return (nqk)this.btz(amds);
    }

    public nqk mcl() {
        return (nqk)this.btz(amdt);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = super.persistentPersist(sFPersistence);
        this.jkl = false;
        return bl;
    }
}

