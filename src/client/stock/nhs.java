// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;

public class nhs {
    public static SFObjectSpaceManager aic = null;

    public static final String bnj(SFGUID sFGUID) {
        if (aic == null) {
            nhv.aav(5, "SFObjectKey", "getObjectKey() " + String.valueOf(sFGUID) + " Objectspacemanager is not set");
            return sFGUID.toString();
        }
        dxg dxg2 = aic.beo(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 0));
        if (dxg2 == null) {
            nhv.aav(4, "SFObjectKey", "getObjectKey() " + String.valueOf(sFGUID) + " could not find objectspace");
            return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).toString();
        }
        SFObject sFObject = dxg2.aad(sFGUID);
        if (sFObject == null) {
            nhv.aav(4, "SFObjectKey", "getObjectKey() " + String.valueOf(sFGUID) + " could not find object");
            return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).toString();
        }
        if (sFObject instanceof dhf) {
            dhf dhf2 = (dhf)sFObject;
            return dhf2.getClass().getName() + "_" + nhs.brj(dhf2.ioq());
        }
        nhv.aav(4, "SFObjectKey", "getObjectKey() " + String.valueOf(sFGUID) + " not supporting " + sFObject.getClass().getName());
        return new SFGUID(0, sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()).toString();
    }

    private static final String brj(String string) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(string.getBytes());
            Object object = "";
            byte[] byArray = messageDigest.digest();
            for (int i = 0; i < byArray.length; ++i) {
                Object object2;
                short s = byArray[i];
                if (s < 0) {
                    s = (short)(s + 256);
                }
                if (((String)(object2 = Integer.toHexString(s))).length() < 2) {
                    object2 = "0" + (String)object2;
                }
                object = (String)object + (String)object2;
            }
            return object;
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            return null;
        }
    }
}

