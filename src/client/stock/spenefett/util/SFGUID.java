// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Map;

public class SFGUID
implements Cloneable,
Comparable {
    public static final SFGUID RESERVED_GUID = new SFGUID(-1L);
    public static final SFGUID DUMMY_GUID = new SFGUID(1, 1, 1);
    public static final int BITCOUNT_NODE_ID = 16;
    public static final int BITCOUNT_OBJECTSPACE_ID = 28;
    public static final int BITCOUNT_OBJECT_ID = 20;
    public static final int BITCOUNT_REQUEST_OBJECT_ID = 15;
    public static final int BITFILTER_NODE_ID = 65535;
    public static final int BITFILTER_OBJECTSPACE_ID = 0xFFFFFFF;
    public static final int BITFILTER_OBJECT_ID = 1048575;
    public static final int BITFILTER_REQUEST_OBJECT_ID = Short.MAX_VALUE;
    public static final int BITFILTER_REQUEST_GET_TYPE_ID = 1015808;
    private final long GUID;
    private static final int MAX_OVERFLOW_REPORTS = 12;
    private static int OverflowReports = 0;
    private static nhy Out = nhy.btjl;
    private static Map NameMap;

    private SFGUID() {
        this.GUID = 0L;
    }

    public static final int getMaxNodeID() {
        return 65535;
    }

    public static final int getMaxObjectSpaceID() {
        return 0xFFFFFFF;
    }

    public static final int getMaxObjectID() {
        return 1048575;
    }

    public SFGUID(long l) {
        this.GUID = l;
    }

    public SFGUID(int n, int n2, int n3) {
        if ((n3 & 0xFFFFF) != n3 && n3 != -1 || (n2 & 0xFFFFFFF) != n2 || (n & 0xFFFF) != n && n != -1) {
            SFGUID.reportOverflow(n, n2, n3);
        }
        this.GUID = ((long)n << 28 | (long)n2) << 20 | (long)n3;
        if (n3 != 0) {
            // empty if block
        }
    }

    public static boolean isNodeIDFormatCorrect(int n) {
        return (n & 0xFFFF) == n || n == -1;
    }

    public static boolean isObjectSpaceIDFormatCorrect(int n) {
        return (n & 0xFFFFFFF) == n;
    }

    public static boolean isObjectIDFormatCorrect(int n) {
        return (n & 0xFFFFF) == n || n == -1;
    }

    public static boolean isGUIDComponentsCorrect(int n, int n2, int n3) {
        return SFGUID.isNodeIDFormatCorrect(n) && SFGUID.isObjectSpaceIDFormatCorrect(n2) && SFGUID.isObjectIDFormatCorrect(n3);
    }

    public int getNodeID() {
        int n = (int)(this.GUID >>> 48);
        return n;
    }

    public int getObjectSpaceGUID() {
        long l = this.GUID >>> 20;
        return (int)(l & 0xFFFFFFFL);
    }

    public int getObjectGUID() {
        return (int)(this.GUID & 0xFFFFFL);
    }

    public long getGUID() {
        return this.GUID;
    }

    private static void reportOverflow(int n, int n2, int n3) {
        if (OverflowReports >= 12) {
            return;
        }
        ++OverflowReports;
        long l = ((long)n << 28 | (long)n2) << 20 | (long)n3;
        int n4 = (int)(l >>> 20 & 0xFFFFFFFL);
        int n5 = (int)(l & 0xFFFFFL);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ERROR: SFGUID field overflow - asked for [node ").append(n).append(", space ").append(n2).append(", object ").append(n3).append("] but it packs to [space ").append(n4).append(", object ").append(n5).append("].");
        if ((n3 & 0xFFFFF) != n3 && n3 != -1) {
            stringBuilder.append(" Object ids must fit in ").append(20).append(" bits (max ").append(1048575).append("); this object space needs renumbering with").append(" Tools > Files > Reorganize GUIDs for ObjectSpaces.");
        }
        if (OverflowReports == 12) {
            stringBuilder.append(" [further overflow reports suppressed]");
        }
        System.err.println(stringBuilder.toString());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        stringBuilder.append(this.getNodeID());
        stringBuilder.append(",");
        stringBuilder.append(this.getObjectSpaceGUID());
        stringBuilder.append(",");
        stringBuilder.append(this.getObjectGUID());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public static SFGUID fromLong(long l) {
        int n = (int)(l >>> 48 & 0xFFFFL);
        int n2 = (int)(l >>> 20 & 0xFFFFFFFL);
        int n3 = (int)(l & 0xFFFFFL);
        return new SFGUID(n, n2, n3);
    }

    public static SFGUID fromString(String string) {
        int n;
        int n2;
        int n3;
        if (string.charAt(0) != '[') {
            return null;
        }
        int n4 = string.indexOf(44);
        if (n4 == -1) {
            return null;
        }
        int n5 = string.indexOf(44, n4 + 1);
        if (n5 == -1) {
            return null;
        }
        int n6 = string.length() - 1;
        if (string.charAt(n6) != ']') {
            return null;
        }
        String string2 = string.substring(1, n4);
        try {
            n3 = Integer.parseInt(string2.trim());
            string2 = string.substring(n4 + 1, n5);
            n2 = Integer.parseInt(string2.trim());
            string2 = string.substring(n5 + 1, n6);
            n = Integer.parseInt(string2.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (!SFGUID.isGUIDComponentsCorrect(n3, n2, n)) {
            return null;
        }
        return new SFGUID(n3, n2, n);
    }

    public String toOutString() {
        return this.getNodeID() + "." + this.getObjectSpaceGUID() + "." + this.getObjectGUID();
    }

    public final boolean equalsObjectSpace(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.getNodeID() == sFGUID.getNodeID() && this.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID();
    }

    public final boolean equalsWithoutNodeID(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID() && this.getObjectGUID() == sFGUID.getObjectGUID();
    }

    public int compareTo(SFGUID sFGUID) {
        if (this.GUID < sFGUID.GUID) {
            return -1;
        }
        if (this.GUID == sFGUID.GUID) {
            return 0;
        }
        return 1;
    }

    public final SFGUID getOSGUID() {
        if (this.getObjectGUID() == 0) {
            return this;
        }
        return new SFGUID(this.getNodeID(), this.getObjectSpaceGUID(), 0);
    }

    public static final boolean equal(SFGUID sFGUID, SFGUID sFGUID2) {
        return nle.aaj(sFGUID, sFGUID2);
    }

    public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            nhv.aad("SFGUID", cloneNotSupportedException);
            return null;
        }
    }

    public static void nameGuid(SFGUID sFGUID, String string) {
        Out.bro("Do NOT invoke nameGuid() when !SFSpeneConfig.DEBUG");
    }

    public int hashCode() {
        return (int)(this.GUID ^ this.GUID >> 20);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof SFGUID)) {
            return false;
        }
        SFGUID sFGUID = (SFGUID)object;
        return this.GUID == sFGUID.GUID;
    }
}

