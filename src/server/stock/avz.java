// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFPersistence;
import spenefett.util.SFVector3;

public class avz
implements djv {
    private static final String blH = "<UNUSED>";
    private static final String blI = "TS";
    private static final String blJ = "T";
    private static final String blK = "NT";
    private static final String blL = "NS";
    private static final String blM = "NC";
    private static final String blN = "NP";
    private static final String blO = "OC";
    private static final String blP = "FN";
    private static final String blQ = "TN";
    private static final String blR = "TT";
    private static final String blS = "CN";
    private static final String blT = "CL";
    private static final String blU = "PX";
    private static final String blV = "PY";
    private static final String blW = "PZ";
    public long blX;
    public String bD;
    public String blY = null;
    public SFChatConstants$ChatNotificationType blZ;
    public int aKN;
    public String[] bma;
    public String bmb;
    public String bmc;
    public String bmd;
    public SFChatConstants$ChatMessageTarget bme;
    public String K = null;
    public int ani = 0;
    public SFVector3 Position = null;
    public static lgb bmf = null;

    public static avz d(SFPersistence sFPersistence) {
        long l2 = 0L;
        String string = null;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        int n2 = 0;
        String[] stringArray = null;
        String string2 = null;
        String string3 = null;
        String string4 = null;
        SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget = null;
        String string5 = null;
        int n3 = 0;
        SFVector3 sFVector3 = null;
        l2 = sFPersistence.persist(blI, 0L);
        string = sFPersistence.persist(blJ, "");
        int n4 = sFPersistence.persist(blK, -1);
        if (n4 != -1 && SFChatConstants$ChatNotificationType.isValidOrdinal(n4)) {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(n4);
            n2 = sFPersistence.persist(blL, 0);
            n4 = sFPersistence.persist(blM, -1);
            if (n4 != -1) {
                stringArray = new String[n4];
                for (int i2 = 0; i2 < n4; ++i2) {
                    stringArray[i2] = sFPersistence.persist(blN + i2, "");
                }
            }
        }
        if ((string2 = sFPersistence.persist(blO, blH)).equals(blH)) {
            string2 = null;
        }
        if ((string3 = sFPersistence.persist(blP, blH)).equals(blH)) {
            string3 = null;
        }
        if ((string4 = sFPersistence.persist(blQ, blH)).equals(blH)) {
            string4 = null;
        }
        if ((n4 = sFPersistence.persist(blR, -1)) != -1) {
            sFChatConstants$ChatMessageTarget = SFChatConstants$ChatMessageTarget.getValue(n4);
        }
        string5 = sFPersistence.persist(blS, blH);
        if (string5.equals(blH)) {
            string5 = null;
        } else {
            n3 = sFPersistence.persist(blT, 0);
        }
        float f2 = sFPersistence.persist(blU, -1.0f);
        float f3 = sFPersistence.persist(blV, -1.0f);
        float f4 = sFPersistence.persist(blW, -1.0f);
        if (!(izc.s(f2, -1.0f, 0.01f) && izc.s(f3, -1.0f, 0.01f) && izc.s(f4, -1.0f, 0.01f))) {
            sFVector3 = new SFVector3(f2, f3, f4);
        }
        if (sFChatConstants$ChatNotificationType == null) {
            return new avz(l2, string, string3, string4, sFChatConstants$ChatMessageTarget, string5, n3, sFVector3);
        }
        return new avz(l2, string, sFChatConstants$ChatNotificationType, n2, stringArray, string2);
    }

    public void e(SFPersistence sFPersistence) {
        sFPersistence.persist(blI, this.blX);
        sFPersistence.persist(blJ, this.bD);
        if (this.blZ != null) {
            sFPersistence.persist(blK, this.blZ.ordinal());
            sFPersistence.persist(blL, this.aKN);
            if (this.bma != null) {
                sFPersistence.persist(blM, this.bma.length);
                for (int i2 = 0; i2 < this.bma.length; ++i2) {
                    sFPersistence.persist(blN + i2, this.bma[i2]);
                }
            }
        } else {
            sFPersistence.persist(blK, -1);
        }
        if (this.bmb != null) {
            sFPersistence.persist(blO, this.bmb);
        }
        if (this.bmc != null) {
            sFPersistence.persist(blP, this.bmc);
        }
        if (this.bmd != null) {
            sFPersistence.persist(blQ, this.bmd);
        }
        if (this.bme != null) {
            sFPersistence.persist(blR, this.bme.ordinal());
        } else {
            sFPersistence.persist(blR, -1);
        }
        if (this.K != null) {
            sFPersistence.persist(blS, this.K);
            sFPersistence.persist(blT, this.ani);
        }
        if (this.Position != null) {
            sFPersistence.persist(blU, this.Position.x);
            sFPersistence.persist(blV, this.Position.y);
            sFPersistence.persist(blW, this.Position.z);
        } else {
            sFPersistence.persist(blU, -1.0f);
            sFPersistence.persist(blV, -1.0f);
            sFPersistence.persist(blW, -1.0f);
        }
    }

    public avz() {
    }

    public avz(long l2, String string, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n2, String[] stringArray, String string2) {
        this.blX = l2;
        this.bD = string;
        this.blZ = sFChatConstants$ChatNotificationType;
        this.aKN = n2;
        this.bma = stringArray;
        this.bmd = null;
        this.bmc = null;
        this.bme = null;
        this.bmb = string2;
    }

    public avz(long l2, String string, String string2, String string3, SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, String string4, int n2, SFVector3 sFVector3) {
        this.blX = l2;
        this.bD = string;
        this.blZ = null;
        this.aKN = -1;
        this.bma = null;
        this.bmc = string2 == null ? "" : string2;
        this.bmd = string3 == null ? "" : string3;
        this.bme = sFChatConstants$ChatMessageTarget;
        this.K = string4;
        this.ani = n2;
        this.Position = sFVector3;
        this.bmb = null;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.blX = sFPersistence.persist("TimeStamp", this.blX);
        int n2 = sFPersistence.persist("NotificationType", this.blZ == null ? -1 : this.blZ.ordinal());
        this.blZ = n2 < 0 ? null : SFChatConstants$ChatNotificationType.getValue(n2);
        if (this.blZ != null) {
            this.aKN = sFPersistence.persist("NotificationSubType", this.aKN);
            if (sFPersistence.isReading()) {
                int n3 = sFPersistence.persist("ParameterCount", 0);
                this.bma = new String[n3];
                for (int i2 = 0; i2 < n3; ++i2) {
                    this.bma[i2] = sFPersistence.persist("Parameter" + i2, "");
                }
            } else {
                int n4 = this.bma == null ? 0 : this.bma.length;
                sFPersistence.persist("ParameterCount", n4);
                for (int i3 = 0; i3 < n4; ++i3) {
                    sFPersistence.persist("Parameter" + i3, this.bma[i3]);
                }
            }
        } else {
            n2 = sFPersistence.persist("TargetType", this.bme == null ? -1 : this.bme.ordinal());
            this.bme = n2 < 0 ? null : SFChatConstants$ChatMessageTarget.getValue(n2);
            this.bmc = sFPersistence.persist("From", this.bmc == null ? "" : this.bmc);
            this.bmd = sFPersistence.persist("To", this.bmd == null ? "" : this.bmd);
        }
        return sFPersistence.isReading();
    }

    public String FJ() {
        if (this.blY == null) {
            return this.bD;
        }
        return this.blY;
    }
}

