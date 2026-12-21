// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFPersistence;
import spenefett.util.SFVector3;

public class biz
implements ndu {
    private static final String jso = "<UNUSED>";
    private static final String jsp = "TS";
    private static final String jsq = "T";
    private static final String jsr = "NT";
    private static final String jss = "NS";
    private static final String jst = "NC";
    private static final String jsu = "NP";
    private static final String jsv = "OC";
    private static final String jsw = "FN";
    private static final String jsx = "TN";
    private static final String jsy = "TT";
    private static final String jsz = "CN";
    private static final String jta = "CL";
    private static final String cmqc = "SB";
    private static final String jtb = "PX";
    private static final String jtc = "PY";
    private static final String jtd = "PZ";
    public long jte;
    public String gnq;
    public String jtf = null;
    public SFChatConstants$ChatNotificationType jtg;
    public int jth;
    public String[] jti;
    public String jtj;
    public String jtk;
    public String jtl;
    public SFChatConstants$ChatMessageTarget jtm;
    public String fjk = null;
    public int jtn = 0;
    public SFVector3 Position = null;
    public int cmqd = 0;
    public static dxb jto = null;

    public static biz aaa(SFPersistence sFPersistence) {
        long l = 0L;
        String string = null;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        int n = 0;
        String[] stringArray = null;
        String string2 = null;
        String string3 = null;
        String string4 = null;
        SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget = null;
        String string5 = null;
        int n2 = 0;
        SFVector3 sFVector3 = null;
        l = sFPersistence.persist(jsp, 0L);
        string = sFPersistence.persist(jsq, "");
        int n3 = sFPersistence.persist(jsr, -1);
        if (n3 != -1 && SFChatConstants$ChatNotificationType.isValidOrdinal(n3)) {
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(n3);
            n = sFPersistence.persist(jss, 0);
            n3 = sFPersistence.persist(jst, -1);
            if (n3 != -1) {
                stringArray = new String[n3];
                for (int i = 0; i < n3; ++i) {
                    stringArray[i] = sFPersistence.persist(jsu + i, "");
                }
            }
        }
        if ((string2 = sFPersistence.persist(jsv, jso)).equals(jso)) {
            string2 = null;
        }
        if ((string3 = sFPersistence.persist(jsw, jso)).equals(jso)) {
            string3 = null;
        }
        if ((string4 = sFPersistence.persist(jsx, jso)).equals(jso)) {
            string4 = null;
        }
        if ((n3 = sFPersistence.persist(jsy, -1)) != -1) {
            sFChatConstants$ChatMessageTarget = SFChatConstants$ChatMessageTarget.getValue(n3);
        }
        string5 = sFPersistence.persist(jsz, jso);
        if (string5.equals(jso)) {
            string5 = null;
        } else {
            n2 = sFPersistence.persist(jta, 0);
        }
        float f = sFPersistence.persist(jtb, -1.0f);
        float f2 = sFPersistence.persist(jtc, -1.0f);
        float f3 = sFPersistence.persist(jtd, -1.0f);
        if (!(nhd.aay(f, -1.0f, 0.01f) && nhd.aay(f2, -1.0f, 0.01f) && nhd.aay(f3, -1.0f, 0.01f))) {
            sFVector3 = new SFVector3(f, f2, f3);
        }
        if (sFChatConstants$ChatNotificationType == null) {
            biz biz2 = new biz(l, string, string3, string4, sFChatConstants$ChatMessageTarget, string5, n2, sFVector3);
            biz2.cmqd = sFPersistence.persist(cmqc, 0);
            return biz2;
        }
        return new biz(l, string, sFChatConstants$ChatNotificationType, n, stringArray, string2);
    }

    public void aab(SFPersistence sFPersistence) {
        sFPersistence.persist(jsp, this.jte);
        sFPersistence.persist(jsq, this.gnq);
        if (this.jtg != null) {
            sFPersistence.persist(jsr, this.jtg.ordinal());
            sFPersistence.persist(jss, this.jth);
            if (this.jti != null) {
                sFPersistence.persist(jst, this.jti.length);
                for (int i = 0; i < this.jti.length; ++i) {
                    sFPersistence.persist(jsu + i, this.jti[i]);
                }
            }
        } else {
            sFPersistence.persist(jsr, -1);
        }
        if (this.jtj != null) {
            sFPersistence.persist(jsv, this.jtj);
        }
        if (this.jtk != null) {
            sFPersistence.persist(jsw, this.jtk);
        }
        if (this.jtl != null) {
            sFPersistence.persist(jsx, this.jtl);
        }
        if (this.jtm != null) {
            sFPersistence.persist(jsy, this.jtm.ordinal());
        } else {
            sFPersistence.persist(jsy, -1);
        }
        if (this.fjk != null) {
            sFPersistence.persist(jsz, this.fjk);
            sFPersistence.persist(jta, this.jtn);
        }
        if (this.cmqd != 0) {
            sFPersistence.persist(cmqc, this.cmqd);
        }
        if (this.Position != null) {
            sFPersistence.persist(jtb, this.Position.x);
            sFPersistence.persist(jtc, this.Position.y);
            sFPersistence.persist(jtd, this.Position.z);
        } else {
            sFPersistence.persist(jtb, -1.0f);
            sFPersistence.persist(jtc, -1.0f);
            sFPersistence.persist(jtd, -1.0f);
        }
    }

    public biz() {
    }

    public biz(long l, String string, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n, String[] stringArray, String string2) {
        this.jte = l;
        this.gnq = string;
        this.jtg = sFChatConstants$ChatNotificationType;
        this.jth = n;
        this.jti = stringArray;
        this.jtl = null;
        this.jtk = null;
        this.jtm = null;
        this.jtj = string2;
    }

    public biz(long l, String string, String string2, String string3, SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, String string4, int n, SFVector3 sFVector3) {
        this.jte = l;
        this.gnq = string;
        this.jtg = null;
        this.jth = -1;
        this.jti = null;
        this.jtk = string2 == null ? "" : string2;
        this.jtl = string3 == null ? "" : string3;
        this.jtm = sFChatConstants$ChatMessageTarget;
        this.fjk = string4;
        this.jtn = rgw.ewd(n);
        this.cmqd = rgw.ewe(n);
        this.Position = sFVector3;
        this.jtj = null;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.jte = sFPersistence.persist("TimeStamp", this.jte);
        int n = sFPersistence.persist("NotificationType", this.jtg == null ? -1 : this.jtg.ordinal());
        this.jtg = n < 0 ? null : SFChatConstants$ChatNotificationType.getValue(n);
        if (this.jtg != null) {
            this.jth = sFPersistence.persist("NotificationSubType", this.jth);
            if (sFPersistence.isReading()) {
                int n2 = sFPersistence.persist("ParameterCount", 0);
                this.jti = new String[n2];
                for (int i = 0; i < n2; ++i) {
                    this.jti[i] = sFPersistence.persist("Parameter" + i, "");
                }
            } else {
                int n3 = this.jti == null ? 0 : this.jti.length;
                sFPersistence.persist("ParameterCount", n3);
                for (int i = 0; i < n3; ++i) {
                    sFPersistence.persist("Parameter" + i, this.jti[i]);
                }
            }
        } else {
            n = sFPersistence.persist("TargetType", this.jtm == null ? -1 : this.jtm.ordinal());
            this.jtm = n < 0 ? null : SFChatConstants$ChatMessageTarget.getValue(n);
            this.jtk = sFPersistence.persist("From", this.jtk == null ? "" : this.jtk);
            this.jtl = sFPersistence.persist("To", this.jtl == null ? "" : this.jtl);
        }
        return sFPersistence.isReading();
    }

    public String dsz() {
        if (this.jtf == null) {
            return this.gnq;
        }
        return this.jtf;
    }

    public boolean pje() {
        return this.jtg != null;
    }

    public boolean pjg() {
        return this.jtg == null;
    }

    public boolean pjh() {
        return this.pjg() && (this.jtm == SFChatConstants$ChatMessageTarget.CHATTARGET_USER || this.jtm == SFChatConstants$ChatMessageTarget.CHATTARGET_USER_EVIL);
    }
}

