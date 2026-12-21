// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.store.server;

public final class SFStoreManagerServer$QueryType
extends Enum {
    public static final /* enum */ SFStoreManagerServer$QueryType NAME_VALIDATION = new SFStoreManagerServer$QueryType("NAME_VALIDATION", 0);
    public static final /* enum */ SFStoreManagerServer$QueryType RECEIVE_ITEM = new SFStoreManagerServer$QueryType("RECEIVE_ITEM", 1);
    public static final /* enum */ SFStoreManagerServer$QueryType CLAN_NAME_CHECK = new SFStoreManagerServer$QueryType("CLAN_NAME_CHECK", 2);
    public static final /* enum */ SFStoreManagerServer$QueryType CLAN_NAME_UPDATE = new SFStoreManagerServer$QueryType("CLAN_NAME_UPDATE", 3);
    public static final /* enum */ SFStoreManagerServer$QueryType GIFT_LOOKUP = new SFStoreManagerServer$QueryType("GIFT_LOOKUP", 4);
    public static final /* enum */ SFStoreManagerServer$QueryType GIFT_GRANT = new SFStoreManagerServer$QueryType("GIFT_GRANT", 5);
    public static final /* enum */ SFStoreManagerServer$QueryType GIFT_ONLINE_CHECK = new SFStoreManagerServer$QueryType("GIFT_ONLINE_CHECK", 6);
    public static final /* enum */ SFStoreManagerServer$QueryType OTHER = new SFStoreManagerServer$QueryType("OTHER", 7);
    private static final /* synthetic */ SFStoreManagerServer$QueryType[] aavn;

    public static SFStoreManagerServer$QueryType[] values() {
        return (SFStoreManagerServer$QueryType[])aavn.clone();
    }

    public static SFStoreManagerServer$QueryType valueOf(String string) {
        return Enum.valueOf(SFStoreManagerServer$QueryType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStoreManagerServer$QueryType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStoreManagerServer$QueryType[] kib() {
        return new SFStoreManagerServer$QueryType[]{NAME_VALIDATION, RECEIVE_ITEM, CLAN_NAME_CHECK, CLAN_NAME_UPDATE, GIFT_LOOKUP, GIFT_GRANT, GIFT_ONLINE_CHECK, OTHER};
    }

    static {
        aavn = SFStoreManagerServer$QueryType.kib();
    }
}

