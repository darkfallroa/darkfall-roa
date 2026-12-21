// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanForumType
extends Enum {
    public static final /* enum */ SFClanForumType PublicForum = new SFClanForumType("PublicForum", 0);
    public static final /* enum */ SFClanForumType PrivateForum = new SFClanForumType("PrivateForum", 1);
    public static final /* enum */ SFClanForumType ManagementForum = new SFClanForumType("ManagementForum", 2);
    private static final /* synthetic */ SFClanForumType[] ljc;

    public static SFClanForumType[] values() {
        return (SFClanForumType[])ljc.clone();
    }

    public static SFClanForumType valueOf(String string) {
        return Enum.valueOf(SFClanForumType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanForumType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanForumType[] egl() {
        return new SFClanForumType[]{PublicForum, PrivateForum, ManagementForum};
    }

    static {
        ljc = SFClanForumType.egl();
    }
}

