// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction;

public final class SFOwnedVendorError
extends Enum {
    public static final /* enum */ SFOwnedVendorError OK = new SFOwnedVendorError("OK", 0);
    public static final /* enum */ SFOwnedVendorError InvalidCategory = new SFOwnedVendorError("InvalidCategory", 1);
    public static final /* enum */ SFOwnedVendorError InvalidResource = new SFOwnedVendorError("InvalidResource", 2);
    public static final /* enum */ SFOwnedVendorError InternalError = new SFOwnedVendorError("InternalError", 3);
    public static final /* enum */ SFOwnedVendorError NotEnoughInformation = new SFOwnedVendorError("NotEnoughInformation", 4);
    public static final /* enum */ SFOwnedVendorError ItemMoveFailed = new SFOwnedVendorError("ItemMoveFailed", 5);
    public static final /* enum */ SFOwnedVendorError VendorUpdateFailed = new SFOwnedVendorError("VendorUpdateFailed", 6);
    public static final /* enum */ SFOwnedVendorError SlotTaken = new SFOwnedVendorError("SlotTaken", 7);
    public static final /* enum */ SFOwnedVendorError LockFailed = new SFOwnedVendorError("LockFailed", 8);
    public static final /* enum */ SFOwnedVendorError ItemNotFound = new SFOwnedVendorError("ItemNotFound", 9);
    public static final /* enum */ SFOwnedVendorError TooManyItems = new SFOwnedVendorError("TooManyItems", 10);
    public static final /* enum */ SFOwnedVendorError InvalidItemType = new SFOwnedVendorError("InvalidItemType", 11);
    public static final /* enum */ SFOwnedVendorError ItemRemovalFailed = new SFOwnedVendorError("ItemRemovalFailed", 12);
    public static final /* enum */ SFOwnedVendorError ItemCreationFailed = new SFOwnedVendorError("ItemCreationFailed", 13);
    public static final /* enum */ SFOwnedVendorError NotEnoughGold = new SFOwnedVendorError("NotEnoughGold", 14);
    public static final /* enum */ SFOwnedVendorError NoAccess = new SFOwnedVendorError("NoAccess", 15);
    private static final /* synthetic */ SFOwnedVendorError[] nvp;

    public static SFOwnedVendorError[] values() {
        return (SFOwnedVendorError[])nvp.clone();
    }

    public static SFOwnedVendorError valueOf(String string) {
        return Enum.valueOf(SFOwnedVendorError.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFOwnedVendorError() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFOwnedVendorError[] fgk() {
        return new SFOwnedVendorError[]{OK, InvalidCategory, InvalidResource, InternalError, NotEnoughInformation, ItemMoveFailed, VendorUpdateFailed, SlotTaken, LockFailed, ItemNotFound, TooManyItems, InvalidItemType, ItemRemovalFailed, ItemCreationFailed, NotEnoughGold, NoAccess};
    }

    static {
        nvp = SFOwnedVendorError.fgk();
    }
}

