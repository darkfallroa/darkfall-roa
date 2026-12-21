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
    private static djs Out = djs.esX;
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

    public SFGUID(long l2) {
        this.GUID = l2;
    }

    public SFGUID(int n2, int n3, int n4) {
        if ((n2 & 0xFFFF) != n2 && n2 != -1) {
            System.out.println("ERROR: SFGUID(int, int, int): Specified NodeID (" + n2 + ") is more than " + 16 + " bits!!");
            assert (false);
        } else if ((n3 & 0xFFFFFFF) != n3) {
            System.out.println("ERROR: SFGUID(int, int, int): Specified OSGUID (" + n3 + ") is more than " + 28 + " bits!");
            assert (false);
        } else if ((n4 & 0xFFFFF) != n4 && n4 != -1) {
            System.out.println("ERROR: SFGUID(int, int, int): Specified ObjectGUID (" + n4 + ") is more than " + 20 + " bits!");
            assert (false);
        }
        this.GUID = ((long)n2 << 28 | (long)n3) << 20 | (long)n4;
        if (n4 != 0) {
            // empty if block
        }
    }

    public static boolean isNodeIDFormatCorrect(int n2) {
        return (n2 & 0xFFFF) == n2 || n2 == -1;
    }

    public static boolean isObjectSpaceIDFormatCorrect(int n2) {
        return (n2 & 0xFFFFFFF) == n2;
    }

    public static boolean isObjectIDFormatCorrect(int n2) {
        return (n2 & 0xFFFFF) == n2 || n2 == -1;
    }

    public static boolean isGUIDComponentsCorrect(int n2, int n3, int n4) {
        return SFGUID.isNodeIDFormatCorrect(n2) && SFGUID.isObjectSpaceIDFormatCorrect(n3) && SFGUID.isObjectIDFormatCorrect(n4);
    }

    public int getNodeID() {
        int n2 = (int)(this.GUID >>> 48);
        return n2;
    }

    public int getObjectSpaceGUID() {
        long l2 = this.GUID >>> 20;
        return (int)(l2 & 0xFFFFFFFL);
    }

    public int getObjectGUID() {
        return (int)(this.GUID & 0xFFFFFL);
    }

    public long getGUID() {
        return this.GUID;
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

    public static SFGUID fromLong(long l2) {
        int n2 = (int)(l2 >>> 48 & 0xFFFFL);
        int n3 = (int)(l2 >>> 20 & 0xFFFFFFFL);
        int n4 = (int)(l2 & 0xFFFFFL);
        return new SFGUID(n2, n3, n4);
    }

    public static SFGUID fromString(String string) {
        int n2;
        int n3;
        int n4;
        if (string.charAt(0) != '[') {
            return null;
        }
        int n5 = string.indexOf(44);
        if (n5 == -1) {
            return null;
        }
        int n6 = string.indexOf(44, n5 + 1);
        if (n6 == -1) {
            return null;
        }
        int n7 = string.length() - 1;
        if (string.charAt(n7) != ']') {
            return null;
        }
        String string2 = string.substring(1, n5);
        try {
            n4 = Integer.parseInt(string2.trim());
            string2 = string.substring(n5 + 1, n6);
            n3 = Integer.parseInt(string2.trim());
            string2 = string.substring(n6 + 1, n7);
            n2 = Integer.parseInt(string2.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (!SFGUID.isGUIDComponentsCorrect(n4, n3, n2)) {
            return null;
        }
        return new SFGUID(n4, n3, n2);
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
        return eoq.f(sFGUID, sFGUID2);
    }

    public Object clone() {
        try {
            return super.clone();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            dkh.log("SFGUID", cloneNotSupportedException);
            return null;
        }
    }

    public static void nameGuid(SFGUID sFGUID, String string) {
        Out.error("Do NOT invoke nameGuid() when !SFSpeneConfig.DEBUG");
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

