// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public final class rrj {
    public static final int cqhn = 1;
    public static final int cqho = 2;
    public static final int cqhp = 3;
    public static final float cqhq = 500.0f;
    public static final String cqhr = "{glyph}";
    public static final String cqhs = "{side}";
    private final SFChatConstants$ChatNotificationType cqht;
    private final int cqhu;
    private final rrq cqhv;
    private final rrq cqhw;
    private final String[] ahci;

    public rrj(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n, rrq rrq2, rrq rrq3, String ... stringArray) {
        if (sFChatConstants$ChatNotificationType == null) {
            throw new IllegalArgumentException("notice type is null");
        }
        this.cqht = sFChatConstants$ChatNotificationType;
        this.cqhu = n;
        this.cqhv = rrq2;
        this.cqhw = rrq3;
        String[] stringArray2 = stringArray == null ? new String[]{} : (String[])stringArray.clone();
        for (int i = 0; i < stringArray2.length; ++i) {
            if (stringArray2[i] != null) continue;
            stringArray2[i] = "";
        }
        this.ahci = stringArray2;
    }

    public SFChatConstants$ChatNotificationType xpt() {
        return this.cqht;
    }

    public int xpu() {
        return this.cqhu;
    }

    public rrq xlp() {
        return this.cqhv;
    }

    public rrq xpv() {
        return this.cqhw;
    }

    public String[] xpw() {
        return (String[])this.ahci.clone();
    }

    public int xpx() {
        return this.ahci.length;
    }

    public static String fkc(int n) {
        switch (n) {
            case 1: {
                return "AREA";
            }
            case 2: {
                return "SIDE";
            }
            case 3: {
                return "PLAYER";
            }
        }
        return "UNKNOWN(" + n + ")";
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cqht.name()).append(" -> ").append(rrj.fkc(this.cqhu));
        if (this.cqhv != null) {
            stringBuilder.append(' ').append(this.cqhv.xqg());
        }
        stringBuilder.append(" [");
        for (int i = 0; i < this.ahci.length; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(this.ahci[i]);
        }
        stringBuilder.append(']');
        if (this.cqhw != null) {
            stringBuilder.append(" side=").append(this.cqhw.xqg());
        }
        return stringBuilder.toString();
    }
}

