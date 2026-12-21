// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;

public class jej {
    public static SFObjectSpaceManager gcl = null;

    public static final String kG(SFGUID sFGUID) {
        if (gcl == null) {
            dkh.c(5, "SFObjectKey", "getObjectKey() " + sFGUID + " Objectspacemanager is not set");
            return sFGUID.toString();
        }
        guv guv2 = gcl.bu(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0));
        if (guv2 == null) {
            dkh.c(4, "SFObjectKey", "getObjectKey() " + sFGUID + " could not find objectspace");
            return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).toString();
        }
        kof kof2 = guv2.br(sFGUID);
        if (kof2 == null) {
            dkh.c(4, "SFObjectKey", "getObjectKey() " + sFGUID + " could not find object");
            return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).toString();
        }
        if (kof2 instanceof kor) {
            kor kor2 = (kor)kof2;
            return kor2.getClass().getName() + "_" + jej.pq(kor2.getName());
        }
        dkh.c(4, "SFObjectKey", "getObjectKey() " + sFGUID + " not supporting " + kof2.getClass().getName());
        return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).toString();
    }

    private static final String pq(String string) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(string.getBytes());
            String string2 = "";
            byte[] byArray = messageDigest.digest();
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                String string3;
                short s2 = byArray[i2];
                if (s2 < 0) {
                    s2 = (short)(s2 + 256);
                }
                if ((string3 = Integer.toHexString(s2)).length() < 2) {
                    string3 = "0" + string3;
                }
                string2 = string2 + string3;
            }
            return string2;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return null;
        }
    }
}

