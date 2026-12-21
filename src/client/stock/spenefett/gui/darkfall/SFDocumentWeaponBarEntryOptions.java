// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import spenefett.gui.darkfall.SFDocumentWeaponBarEntryOptions$PositionChoice;
import spenefett.util.SFPersistence;

public class SFDocumentWeaponBarEntryOptions
extends npa {
    public boolean jkl = false;
    public static final String amjd = "MEMBER_AUTO_PARRY";
    public static final String amje = "MEMBER_MOUNT_LEAN_LEFT";
    public static final String amjf = "MEMBER_MOUNT_LEAN_RIGHT";
    public static final String amjg = "MEMBER_MOUNT_LEAN_AUTO_ATTACK";
    public static final String amjh = "MEMBER_TRIGGER_HOTBAR_ENTRY";
    public static final String amji = "MEMBER_HOTBAR_COLUMN_SELECTOR";
    public static final String amjj = "MEMBER_HOTBAR_ROW_SELECTOR";
    public static final String amjk = "MEMBER_TRIGGER_HOTBAR_ITEM_ON_WEAPON_CHANGE";
    public static final String amjl = "MEMBER_SWITCH_HOTBAR_COLUMN";
    public static final boolean amjm = false;
    public static final boolean amjn = false;
    public static final boolean amjo = false;
    public static final boolean amjp = false;
    public static final boolean amjq = false;
    public static final boolean amjr = false;
    public static final SFDocumentWeaponBarEntryOptions$PositionChoice amjs = SFDocumentWeaponBarEntryOptions$PositionChoice.None;
    public static final SFDocumentWeaponBarEntryOptions$PositionChoice amjt = SFDocumentWeaponBarEntryOptions$PositionChoice.None;
    public static final SFDocumentWeaponBarEntryOptions$PositionChoice amju = SFDocumentWeaponBarEntryOptions$PositionChoice.None;

    public SFDocumentWeaponBarEntryOptions() {
        super(hor.amjw);
    }

    @Override
    public boolean aaa(nrq nrq2) {
        this.jkl = ((SFDocumentWeaponBarEntryOptions)nrq2).jkl;
        return super.aaa(nrq2);
    }

    public npu mca() {
        return (npu)this.btz(amjd);
    }

    public npu mcb() {
        return (npu)this.btz(amje);
    }

    public npu mcc() {
        return (npu)this.btz(amjf);
    }

    public npu mcd() {
        return (npu)this.btz(amjg);
    }

    public npu meu() {
        return (npu)this.btz(amjh);
    }

    public npu mev() {
        return (npu)this.btz(amjk);
    }

    public nqk mew() {
        return (nqk)this.btz(amji);
    }

    public nqk mex() {
        return (nqk)this.btz(amjj);
    }

    public nqk mey() {
        return (nqk)this.btz(amjl);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl = super.persistentPersist(sFPersistence);
        this.jkl = false;
        return bl;
    }
}

