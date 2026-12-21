// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFSkillMeditationInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGameTime;

public class max
extends esw {
    private static final String lGt = "StateSaved";
    private static final String lGu = "SkillChanged";
    private static final String lGv = "SkillRemoved";
    private static final String lGw = "PointsBought";
    private static final String lGx = "PlayerOnline";
    private static final String lGy = "PlayerOffline";
    private static final String lGz = "SkillLevelAdjusted";
    private static final String lGA = "SkillFreezed";
    private static final int fIQ = 0;
    private static final int fIR = 1;
    private static final int fIS = 2;
    private static final int fIT = 0;
    private static final int fIU = 1;
    private static final int fIV = 2;
    private static final int CONTINUE = 3;
    private static final int fIX = 4;
    private final jis gT;
    private static final bhk avl = new bhk(true);
    private static final iyn fIY = new iyn();
    private static final Map fIZ = hsj.bwM();
    private Map fJc = kvs.cgz();
    private final Random cmN = new Random();
    private float fJf = 0.0f;
    private boolean dYf = false;
    private Map fJg = kvs.cgz();
    private boolean fJh = false;
    private boolean fJd = true;
    private kor fJe = null;
    private double fJj = 0.0;
    private boolean fJk = false;
    private boolean gHh = false;
    private float lFx = 0.0f;

    public max(jis jis2) {
        this.gT = jis2;
    }

    public void aKQ() {
        String string = "Call getMeditationPlayerInfo(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + ")";
        this.e(string, 0, "Darkfall_Read");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.gT.kQ());
            this.fJd = false;
            assert (false);
            return;
        }
        if (hsy2.getErrorCode() != 0) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.gT.kQ());
            this.fJd = false;
            assert (false);
            return;
        }
        if (ekn2.getContext() == 1 || ekn2.getContext() == 2) {
            return;
        }
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length != 1 || hiuArray[0] == null) {
            this.fJd = false;
            assert (false);
            return;
        }
        czn[] cznArray = hiuArray[0].bqM();
        if (cznArray == null) {
            this.fJd = false;
            assert (false);
            return;
        }
        block9: for (int i2 = 0; i2 < cznArray.length; ++i2) {
            try {
                switch (i2) {
                    case 0: {
                        if (cznArray[i2].amF()) {
                            this.fJf = 0.0f;
                            continue block9;
                        }
                        this.fJf = Float.valueOf(cznArray[i2].toString()).floatValue();
                        continue block9;
                    }
                    case 1: {
                        if (cznArray[i2].amF()) continue block9;
                        String string = cznArray[i2].toString();
                        if (string.length() <= 0) break;
                        StringTokenizer stringTokenizer = new StringTokenizer(string, "|");
                        while (stringTokenizer.hasMoreTokens()) {
                            int n2;
                            String string2;
                            SFSkillMeditationInfo sFSkillMeditationInfo;
                            String string3 = stringTokenizer.nextToken();
                            String[] stringArray = string3.split(":");
                            if (stringArray.length != 3 || stringArray[0] == null || stringArray[1] == null || stringArray[2] == null || (sFSkillMeditationInfo = (SFSkillMeditationInfo)fIZ.get(string2 = stringArray[0])) == null || (n2 = hsj.bvK().getType(string2)) == -1) continue;
                            Float f2 = Float.valueOf(stringArray[1]);
                            Boolean bl2 = stringArray[2].equals("1");
                            this.fJg.put(string2, new gms(f2, bl2));
                        }
                        continue block9;
                    }
                    case 2: {
                        if (cznArray[i2].amF()) {
                            this.fJh = false;
                            continue block9;
                        }
                        this.fJh = cznArray[i2].toString().equals("1");
                        continue block9;
                    }
                    case 3: {
                        if (cznArray[i2].amF()) {
                            this.dYf = false;
                            continue block9;
                        }
                        this.dYf = cznArray[i2].toString().equals("1");
                        continue block9;
                    }
                    case 4: {
                        if (cznArray[i2].amF()) {
                            this.fJk = false;
                            assert (false);
                            continue block9;
                        }
                        this.fJk = cznArray[i2].toString().equals("1");
                    }
                }
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage() NumberFormatException For Field : " + cznArray[i2]);
            }
        }
        if (!this.fJk) {
            this.fJd = false;
            return;
        }
        if (this.gT.IM()) {
            // empty if block
        }
        cht cht2 = (cht)this.MessageDelegator.a(7220, this.getGUID(), bvd.cEh);
        cht2.M = this.gT.getGUID().getObjectSpaceGUID();
        cht2.Lx = 1;
        this.MessageDelegator.w(cht2);
    }

    private void a(bju bju2) {
        if (this.gT.bQJ()) {
            return;
        }
        if (!bju2.fm) {
            dkh.c(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Request failed. Meditation system will stay disabled for player :" + this.gT.kQ());
            this.fJd = false;
            return;
        }
        ajb ajb2 = bju2.kz;
        if (ajb2 != null && ajb2.aCq != null && ajb2.aCr != null && ajb2.aCq.length != 0 && ajb2.aCr.length != 0) {
            Object object = ajb2.aCq;
            float[] object2 = ajb2.aCr;
            for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
                kor f3;
                Object object3 = object[i2];
                String string = hsj.bvK().getName((int)object3);
                if (!fIZ.containsKey(string) || (f3 = avl.hG((int)object3)) == null) continue;
                kor kor2 = f3.cdv();
                kor2.cq(object2[i2]);
                this.fJc.put(f3.gQ(), kor2);
            }
        }
        this.gHh = true;
        for (Map.Entry entry : this.fJg.entrySet()) {
            float f2;
            String string = (String)entry.getKey();
            gms gms2 = (gms)entry.getValue();
            boolean bl2 = (Boolean)gms2.fGJ;
            if (!bl2) continue;
            if (this.fJe == null) {
                int n2 = hsj.bvK().getType(string);
                this.fJe = this.jm(n2);
            }
            if (this.fJe == null) {
                dkh.c(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Player does not have skill : " + string);
                return;
            }
            float f3 = this.fJe.NM();
            if (f3 <= (f2 = izc.r(((Float)gms2.fGI).floatValue(), 1.0f, 100.0f))) {
                this.fJe.cq(f2);
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Skill Level: " + this.fJe.NM() + " for skill :" + string + " is higher than the stored one in the db");
                gms2.fGI = Float.valueOf(f3);
            }
            if (this.fJe.NM() >= 100.0f) {
                this.fJe = null;
                this.lFx = 0.0f;
            }
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
    }

    public void hW(boolean bl2) {
        if (bl2) {
            this.gHh = true;
            this.fJc.clear();
            this.i(true, false);
            this.a(lGx, null, 0.0f, 0.0f, this.pW(true));
            this.aKU();
            return;
        }
        this.a(lGy, null, 0.0f, 0.0f, null);
        this.fJj = this.MessageDelegator.yx().TotalTime;
    }

    public void cvF() {
        assert (this.gT.bQR() != null);
        assert (this.gT.bQR().atU() != null);
        if (this.gT.bQR() != null && this.gT.bQR().KB()) {
            this.gHh = false;
            return;
        }
        if (this.gT.bQR() != null && this.gT.bQR().atU() != null) {
            Map map2 = this.gT.bQR().atU().bWP();
            for (kor kor2 : map2.values()) {
                if (!fIZ.containsKey(kor2.getSkillName())) continue;
                this.fJc.put(kor2.gQ(), kor2.cdv());
                if (this.fJe == null || this.fJe.gQ() != kor2.gQ()) continue;
                this.fJe.cq(kor2.NM());
            }
        }
    }

    private int aKR() {
        if (this.gT.bQR() != null && this.gT.bQR().KB()) {
            return 17;
        }
        if (!this.gHh) {
            return 1;
        }
        if (!this.fJk) {
            return 14;
        }
        if (this.gT.IM()) {
            // empty if block
        }
        if (!this.fJd) {
            return 0;
        }
        return 13;
    }

    public void aKS() {
        if (this.aKR() != 13) {
            return;
        }
        if (this.gT.bQJ()) {
            this.fJg.clear();
            this.hX(true);
            return;
        }
        this.i(false, true);
        this.hX(false);
    }

    private void i(boolean bl2, boolean bl3) {
        if (this.aKR() != 13) {
            return;
        }
        if (!this.fJh) {
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        if (this.fJe == null) {
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)fIZ.get(this.fJe.getSkillName());
        if (sFSkillMeditationInfo == null) {
            dkh.c(5, this.getClass().getSimpleName(), "calculateXPGained() Skill : " + this.fJe.getSkillName() + " is not a meditation skill.");
            assert (false);
            this.fJe = null;
            this.lFx = 0.0f;
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        if (!(this.gT.bQL() || this.gT.bQK() || bl2)) {
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        kor kor2 = this.jm(this.fJe.gQ());
        if (kor2 != null && kor2.NM() >= sFSkillMeditationInfo.getMaxLevel()) {
            if (bl3) {
                this.aKT();
            } else {
                this.fJe = null;
                this.lFx = 0.0f;
            }
        }
        if (this.fJe == null) {
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime;
        double d3 = SFGameTime.getNumberOfMinutesDouble(d2) - SFGameTime.getNumberOfMinutesDouble(this.fJj);
        if (d3 > kit.ktC) {
            d3 = kit.ktC;
        }
        this.lFx += sFSkillMeditationInfo.getTicksPerMinute() * (float)d3;
        int n2 = 0;
        if (this.lFx >= 1.0f) {
            n2 = (int)Math.floor(this.lFx);
            this.lFx -= (float)((int)Math.floor(this.lFx));
        }
        float f2 = sFSkillMeditationInfo.getSkillMeditationPoints();
        float f3 = (double)sFSkillMeditationInfo.getAdvancementRate() == 0.0 ? this.fJe.getAdvancementRate() : sFSkillMeditationInfo.getAdvancementRate();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.fJe.NM() < sFSkillMeditationInfo.getMaxLevel()) {
                if (this.fJf < f2) {
                    this.fJj = this.MessageDelegator.yx().TotalTime;
                    return;
                }
                this.fJf -= f2;
                float f4 = this.fJe.NM();
                float f5 = fIY.p(f4, f3, 1.0f);
                float f6 = izc.r(f4 + f5, 1.0f, 100.0f);
                this.fJe.cq(f6);
            }
            if (!(this.fJe.NM() >= sFSkillMeditationInfo.getMaxLevel())) continue;
            gms gms2 = new gms(Float.valueOf(this.fJe.NM()), Boolean.FALSE);
            this.fJg.put(this.fJe.getSkillName(), gms2);
            if (bl3) {
                this.aKT();
                break;
            }
            this.fJe = null;
            this.lFx = 0.0f;
            break;
        }
        this.fJj = this.MessageDelegator.yx().TotalTime;
    }

    private void aKT() {
        if (this.aKR() != 13) {
            this.fJe = null;
            this.lFx = 0.0f;
            return;
        }
        if (this.dYf) {
            String string;
            int n2;
            ArrayList arrayList = kvs.cgy();
            for (Map.Entry object2 : fIZ.entrySet()) {
                gms gms2;
                SFSkillMeditationInfo n22 = (SFSkillMeditationInfo)object2.getValue();
                int n3 = hsj.bvK().getType(n22.getSkillResourceName());
                kor kor2 = this.jm(n3);
                if (kor2 == null || kor2.NM() >= n22.getMaxLevel() || n22.getSkillMeditationPoints() > this.fJf || (gms2 = (gms)this.fJg.get(n22.getSkillResourceName())) != null && ((Float)gms2.fGI).floatValue() >= n22.getMaxLevel() || this.fJe != null && this.fJe.getSkillName().equals(n22.getSkillResourceName())) continue;
                arrayList.add(n22.getSkillResourceName());
            }
            if (arrayList.isEmpty()) {
                this.fJe = null;
                this.lFx = 0.0f;
                return;
            }
            int n4 = this.cmN.nextInt(arrayList.size());
            if (n4 >= arrayList.size()) {
                --n4;
            }
            if ((n2 = this.iD(string = (String)arrayList.get(n4))) != 13) {
                dkh.c(5, this.getClass().getSimpleName(), "setNextSkillForTraining() Changing skill failed. System will be disabled.");
                this.fJe = null;
                this.lFx = 0.0f;
            }
            return;
        }
        this.fJe = null;
        this.lFx = 0.0f;
    }

    private int iD(String string) {
        float f2;
        gms gms2;
        int n2 = this.aKR();
        if (this.aKR() != 13) {
            return n2;
        }
        fcv fcv2 = hsj.bvK().hv(string);
        if (fcv2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining()  Skill : " + string + " is not a valid skill");
            return 2;
        }
        SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)fIZ.get(fcv2.getName());
        if (sFSkillMeditationInfo == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining()  Skill : " + string + " is not available for offline training.");
            return 3;
        }
        kor kor2 = this.jm(fcv2.getType());
        if (kor2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining() : Player does not have Skill : " + fcv2.getName());
            return 4;
        }
        if ((this.gT.bQL() || this.gT.bQK()) && (gms2 = (gms)this.fJg.get(kor2.getSkillName())) != null && (f2 = ((Float)gms2.fGI).floatValue()) >= sFSkillMeditationInfo.getMaxLevel()) {
            return 5;
        }
        if (kor2.NM() >= sFSkillMeditationInfo.getMaxLevel()) {
            dkh.c(5, this.getClass().getSimpleName(), "SKILL : setMeditationSkillForTraining() Skill : " + string + " is maxed out.");
            return 5;
        }
        this.a(lGu, kor2.getSkillName(), kor2.NM(), 0.0f, null);
        this.fJe = kor2;
        this.lFx = 0.0f;
        if ((this.gT.bQL() || this.gT.bQK()) && (gms2 = (gms)this.fJg.get(this.fJe.getSkillName())) != null) {
            if (this.fJe.NM() < ((Float)gms2.fGI).floatValue()) {
                f2 = izc.r(((Float)gms2.fGI).floatValue(), 1.0f, 100.0f);
                this.a(lGz, this.fJe.getSkillName(), f2, 0.0f, null);
                this.fJe.cq(f2);
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining() Skill Level: " + this.fJe.NM() + " for skill :" + this.fJe.getSkillName() + " is higher than the stored one in the db");
            }
        }
        if (this.gT.bQL() || this.gT.bQK()) {
            this.fJg.put(this.fJe.getSkillName(), new gms(Float.valueOf(this.fJe.NM()), Boolean.TRUE));
        }
        this.fJj = this.MessageDelegator.yx().TotalTime;
        return 13;
    }

    public final String pW(boolean bl2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.fJe != null) {
            stringBuffer.append(this.fJe.getSkillName() + ":" + this.fJe.NM() + ":" + String.valueOf(1));
        }
        if (bl2 && !this.fJg.isEmpty()) {
            for (Map.Entry entry : this.fJg.entrySet()) {
                String string = (String)entry.getKey();
                if (this.fJe != null && this.fJe.getSkillName().equalsIgnoreCase(string)) continue;
                gms gms2 = (gms)entry.getValue();
                float f2 = ((Float)gms2.fGI).floatValue();
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("|" + string + ":" + f2 + ":" + String.valueOf(0));
                    continue;
                }
                stringBuffer.append(string + ":" + f2 + ":" + String.valueOf(0));
            }
        }
        return stringBuffer.toString();
    }

    private void hX(boolean bl2) {
        if (this.aKR() != 13) {
            return;
        }
        String string = this.pW(!bl2);
        int n2 = bl2 ? 2 : 1;
        String string2 = "Insert Into meditation_player(GameID,WorldID,CharacterID,CurrentMeditationPoints,SkillProgressList,OfflineSkillingEnabled,ContinueSkilling) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + this.fJf + "," + "'" + string + "'" + "," + (this.fJh ? 1 : 0) + "," + (this.dYf ? 1 : 0) + ")" + " On Duplicate Key Update CurrentMeditationPoints=" + this.fJf + ",SkillProgressList=" + "'" + string + "'" + ",OfflineSkillingEnabled=" + (this.fJh ? 1 : 0) + ",ContinueSkilling=" + (this.dYf ? 1 : 0);
        this.e(string2, n2, "Darkfall");
        this.a(lGt, null, 0.0f, 0.0f, string);
    }

    private void e(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }

    private void aKU() {
        Object object;
        Object object2;
        if (this.aKR() != 13) {
            return;
        }
        if (this.fJe != null && (object2 = this.gT.bQR().atU().jm(this.fJe.gQ())) != null) {
            float f2 = ((kor)object2).NM();
            if (f2 < this.fJe.NM()) {
                object = new lns(arc.eY(this.fJe.gQ()));
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, new hbe[]{object});
                ((kor)object2).cq(this.fJe.NM());
            } else if (f2 > this.fJe.NM()) {
                this.fJe.cq(f2);
                assert (false) : "Current skill level : " + f2 + " for skill : " + this.fJe.getSkillName() + " is higher than the one system calculated : " + this.fJe.NM();
            }
        }
        for (Map.Entry entry : this.fJg.entrySet()) {
            kor kor2;
            object = (String)entry.getKey();
            gms gms2 = (gms)entry.getValue();
            float f3 = izc.r(((Float)gms2.fGI).floatValue(), 1.0f, 100.0f);
            int n2 = hsj.bvK().getType((String)object);
            if (n2 == -1 || this.fJe != null && this.fJe.gQ() == n2 || (kor2 = this.gT.bQR().atU().jm(n2)) == null) continue;
            float f4 = kor2.NM();
            if (f4 < f3) {
                lns lns2 = new lns(arc.eY(kor2.gQ()));
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, lns2);
                kor2.cq(f3);
                continue;
            }
            if (!(f4 > f3)) continue;
            gms2.fGI = Float.valueOf(f3);
            assert (false) : "Current skill level : " + f4 + " for skill : " + kor2.getSkillName() + " is higher than the one system calculated : " + f3;
        }
    }

    private void a(crt crt2) {
        Object object;
        int n2 = this.aKR();
        if (n2 != 13) {
            igc igc2 = (igc)this.MessageDelegator.a(27396, this.getGUID(), crt2.cC());
            this.MessageDelegator.a(crt2, igc2);
            igc2.cW = n2;
            this.MessageDelegator.w(igc2);
            return;
        }
        int n3 = crt2.ia;
        switch (n3) {
            case 1: {
                if (this.fJe == null) {
                    n2 = 15;
                    break;
                }
                if (this.gT.bQL() || this.gT.bQK()) {
                    this.i(false, false);
                    if (this.fJe != null) {
                        object = this.jm(this.fJe.gQ());
                        assert (object != null);
                        if (object != null && this.fJe.NM() >= ((kor)object).NM()) {
                            gms gms2 = new gms(Float.valueOf(this.fJe.NM()), Boolean.FALSE);
                            this.fJg.put(this.fJe.getSkillName(), gms2);
                        }
                    }
                }
                this.a(lGv, null, 0.0f, 0.0f, null);
                this.fJe = null;
                this.lFx = 0.0f;
                n2 = 13;
                break;
            }
            case 2: {
                boolean bl2 = this.fJh != crt2.dYe && this.fJh;
                this.fJh = crt2.dYe;
                this.dYf = crt2.dYf;
                int n4 = crt2.tF;
                String string = hsj.bvK().getName(crt2.tF);
                if (string != null) {
                    if (this.fJe == null) {
                        n2 = this.iD(string);
                        break;
                    }
                    if (this.fJe.gQ() != n4) {
                        if (this.gT.bQL() || this.gT.bQK()) {
                            this.i(false, false);
                            if (this.fJe != null) {
                                kor kor2 = this.jm(this.fJe.gQ());
                                assert (kor2 != null);
                                if (kor2 != null && this.fJe.NM() >= kor2.NM()) {
                                    gms gms3 = new gms(Float.valueOf(this.fJe.NM()), Boolean.FALSE);
                                    this.fJg.put(this.fJe.getSkillName(), gms3);
                                }
                            }
                        }
                        n2 = this.iD(string);
                        break;
                    }
                    n2 = 16;
                } else if (bl2 && this.fJe != null) {
                    if (this.gT.bQL() || this.gT.bQK()) {
                        this.i(false, true);
                        if (this.fJe != null) {
                            kor kor3 = this.jm(this.fJe.gQ());
                            assert (kor3 != null);
                            if (kor3 != null && this.fJe.NM() >= kor3.NM()) {
                                gms gms4 = new gms(Float.valueOf(this.fJe.NM()), Boolean.FALSE);
                                this.fJg.put(this.fJe.getSkillName(), gms4);
                            }
                        }
                    }
                    this.a(lGA, null, 0.0f, 0.0f, null);
                }
                if (n2 != -1) break;
                n2 = 13;
                break;
            }
            case 3: {
                int n5;
                if (!this.gT.bQJ() || this.gT.bQR() == null || this.gT.bQR().Kx() == null || this.gT.bQR().Kx().bsI() == null || this.gT.bQR().Kx().bsI().eR() == null || this.gT.bQR().Kx().bsI().eR().rK() == null || this.gT.bQR().Kx().bsI().eR().rK().ccY() == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Player state not valid:" + this.gT.bQJ());
                    n2 = 11;
                    break;
                }
                if (crt2.dYh <= 0 || this.fJf + (float)crt2.dYh > 100000.0f) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() MeditationPoints=" + (this.fJf + (float)crt2.dYh) + " exceed the maximum points :" + 100000);
                    n2 = 9;
                    break;
                }
                object = this.gT.bQR().Kx().bsI().eR().rK().ccY();
                int n6 = ((fec)object).sN(lft.las);
                if (n6 < (n5 = 1 * crt2.dYh)) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Not enough gold in bank :" + n6 + " while the cost is :" + n5);
                    n2 = 10;
                    break;
                }
                boolean bl3 = ((fec)object).aU(lft.las, n5);
                if (!bl3) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [Removal Failed] Not enough gold in bank :" + n6 + " while the cost is :" + n5);
                    n2 = 10;
                    break;
                }
                this.a(lGw, null, 0.0f, this.fJf + (float)crt2.dYh, null);
                this.fJf += (float)crt2.dYh;
                break;
            }
        }
        object = (igc)this.MessageDelegator.a(27396, this.getGUID(), crt2.cC());
        this.MessageDelegator.a(crt2, (SFMessageBase)object);
        ((igc)object).cW = n2;
        this.MessageDelegator.w((SFMessageBase)object);
    }

    private void a(gqm gqm2) {
        Object object;
        Object object2;
        Object object3;
        Object object5;
        if (this.aKR() != 13) {
            aqt aqt2 = (aqt)this.MessageDelegator.a(27394, this.getGUID(), gqm2.cC());
            aqt2.aPJ = null;
            aqt2.aPK = null;
            aqt2.aPL = null;
            aqt2.aPO = 0L;
            aqt2.aPN = null;
            aqt2.Enabled = false;
            aqt2.aPQ = this.fJh;
            aqt2.aPR = this.dYf;
            aqt2.aPS = this.gT.IM();
            aqt2.jBL = null;
            this.MessageDelegator.a(gqm2, aqt2);
            this.MessageDelegator.w(aqt2);
            return;
        }
        this.i(false, true);
        boolean bl2 = false;
        Map map2 = kvs.cgz();
        if (this.fJe != null) {
            object5 = this.jm(this.fJe.gQ());
            assert (object5 != null);
            if (object5 != null) {
                if (this.gT.bQJ()) {
                    this.fJe.cq(((kor)object5).NM());
                }
                map2.put(this.fJe.gQ(), new hir(Float.valueOf(this.fJe.NM()), Boolean.TRUE, Boolean.TRUE));
            }
        }
        for (Map.Entry object42 : fIZ.entrySet()) {
            boolean l3;
            object3 = (String)object42.getKey();
            int lArray = hsj.bvK().getType((String)object3);
            assert (lArray != -1) : "SkillName :" + (String)object3;
            if (lArray == -1 || (object2 = (Object)this.jm(lArray)) == null) continue;
            gms l2 = (gms)this.fJg.get(object3);
            float f2 = this.gT.bQJ() || l2 == null ? ((kor)object2).NM() : ((Float)l2.fGI).floatValue();
            boolean bl3 = l3 = l2 != null && (this.gT.bQL() || this.gT.bQK());
            if (map2.containsKey(lArray)) continue;
            map2.put(lArray, new hir(Float.valueOf(f2), Boolean.FALSE, l3));
        }
        object5 = new int[map2.size()];
        float[] fArray = new float[map2.size()];
        object3 = new boolean[map2.size()];
        long[] lArray = new long[map2.size()];
        object2 = new boolean[map2.size()];
        long l2 = 0L;
        long l3 = 0L;
        long l4 = 0L;
        long l5 = 0L;
        long l6 = -1L;
        int n2 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            int n3 = (Integer)entry.getKey();
            String string = hsj.bvK().getName(n3);
            float f3 = ((Float)((hir)entry.getValue()).fGI).floatValue();
            boolean bl4 = (Boolean)((hir)entry.getValue()).fGJ;
            boolean bl5 = (Boolean)((hir)entry.getValue()).fGK;
            SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)fIZ.get(string);
            kor kor2 = this.jm(n3);
            if (kor2 != null) {
                float f4 = (double)sFSkillMeditationInfo.getAdvancementRate() == 0.0 ? kor2.getAdvancementRate() : sFSkillMeditationInfo.getAdvancementRate();
                float f5 = fIY.a(0.5f, 1.0f, f4, f3, sFSkillMeditationInfo.getMaxLevel());
                float f6 = f5 * sFSkillMeditationInfo.getSkillMeditationPoints();
                if (bl4) {
                    float f7;
                    if (kor2.NM() < 25.0f) {
                        f7 = fIY.a(0.5f, 1.0f, f4, f3, 25.0f);
                        l2 = (long)Math.ceil(f7 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    }
                    if (kor2.NM() < 50.0f) {
                        f7 = fIY.a(0.5f, 1.0f, f4, f3, 50.0f);
                        l3 = (long)Math.ceil(f7 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    }
                    if (kor2.NM() < 75.0f) {
                        f7 = fIY.a(0.5f, 1.0f, f4, f3, 75.0f);
                        l4 = (long)Math.ceil(f7 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    }
                    l5 = (long)Math.ceil(f5 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    bl2 = this.fJf >= sFSkillMeditationInfo.getSkillMeditationPoints() && (this.gT.bQL() || this.gT.bQK());
                }
                object5[n2] = n3;
                fArray[n2] = f3;
                object3[n2] = bl4;
                lArray[n2] = (long)f6;
                object2[n2] = bl5;
                ++n2;
                continue;
            }
            dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationInfoRequestMessage() Player does not have Skill : " + string);
            assert (false);
        }
        if (this.gT.bQJ() && this.gT.bQR() != null && this.gT.bQR().Kx() != null && this.gT.bQR().Kx().bsI() != null && this.gT.bQR().Kx().bsI().eR() != null && this.gT.bQR().Kx().bsI().eR().rK() != null && this.gT.bQR().Kx().bsI().eR().rK().ccY() != null) {
            object = this.gT.bQR().Kx().bsI().eR().rK().ccY();
            l6 = ((fec)object).sN(lft.las);
        }
        object = (aqt)this.MessageDelegator.a(27394, this.getGUID(), gqm2.cC());
        ((aqt)object).aPJ = (int[])object5;
        ((aqt)object).aPK = fArray;
        ((aqt)object).aPL = (boolean[])object3;
        ((aqt)object).aPN = lArray;
        ((aqt)object).aPO = (long)Math.ceil(this.fJf);
        ((aqt)object).Enabled = bl2;
        ((aqt)object).aPQ = this.fJh;
        ((aqt)object).aPR = this.dYf;
        ((aqt)object).aPS = this.gT.IM();
        ((aqt)object).jBL = new long[]{l2, l3, l4, l5};
        ((aqt)object).aPP = l6;
        this.MessageDelegator.a(gqm2, (SFMessageBase)object);
        this.MessageDelegator.w((SFMessageBase)object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7221: {
                this.a((bju)sFMessageBase);
                break;
            }
            case 27395: {
                this.a((crt)sFMessageBase);
                break;
            }
            case 27393: {
                this.a((gqm)sFMessageBase);
                break;
            }
            default: {
                assert (false) : "MessageType : " + sFMessageBase.getClass().getSimpleName();
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private kor jm(int n2) {
        if (this.gT.bQJ() && this.gT.bQR() != null && this.gT.bQR().atU() != null) {
            Map map2 = this.gT.bQR().atU().bWP();
            kor kor2 = (kor)map2.get(n2);
            if (kor2 != null) {
                return kor2.cdv();
            }
            return null;
        }
        kor kor3 = (kor)this.fJc.get(n2);
        return kor3;
    }

    public final float cvJ() {
        return this.fJf;
    }

    public final boolean cvK() {
        return this.dYf;
    }

    public final boolean cvL() {
        return this.fJh;
    }

    private void a(String string, String string2, float f2, float f3, String string3) {
        String string4;
        String string5;
        if (this.aKR() != 13) {
            return;
        }
        if (string.equals(lGx)) {
            string = "'" + string + "'";
            String string6 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + "'" + string3 + "'" + "," + this.fJf + ")";
            this.e(string6, 1, "Darkfall");
            return;
        }
        if (string.equals(lGy)) {
            string = "'" + string + "'";
            String string7 = "''";
            if (this.fJe != null) {
                string7 = "'" + this.fJe.getSkillName() + ":" + this.fJe.NM() + "'";
            }
            String string8 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string7 + "," + this.fJf + ")";
            this.e(string8, 1, "Darkfall");
            return;
        }
        if (string.equals(lGt)) {
            if (!this.gT.bQJ() && this.fJh && this.fJf > 10.0f) {
                string = "'" + string + "'";
                String string9 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + "'" + string3 + "'" + "," + this.fJf + ")";
                this.e(string9, 1, "Darkfall");
            }
            return;
        }
        if (string.equals(lGu)) {
            string = "'" + string + "'";
            String string10 = "''";
            if (this.fJe != null) {
                string10 = "'" + this.fJe.getSkillName() + ":" + this.fJe.NM() + "'";
            }
            String string11 = "";
            if (string2 != null) {
                string11 = "'" + string2 + ":" + f2 + "'";
            }
            String string12 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string10 + "," + string11 + "," + this.fJf + ")";
            this.e(string12, 1, "Darkfall");
            return;
        }
        if (string.equals(lGz)) {
            string = "'" + string + "'";
            String string13 = "''";
            if (this.fJe != null) {
                string13 = "'" + this.fJe.getSkillName() + ":" + this.fJe.NM() + "'";
            }
            String string14 = "";
            if (string2 != null) {
                string14 = "'" + string2 + ":" + f2 + "'";
            }
            String string15 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string13 + "," + string14 + "," + this.fJf + ")";
            this.e(string15, 1, "Darkfall");
            return;
        }
        if (string.equals(lGA)) {
            string = "'" + string + "'";
            string5 = "''";
            if (this.fJe != null) {
                string5 = "'" + this.fJe.getSkillName() + ":" + this.fJe.NM() + "'";
            }
            string4 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string5 + "," + this.fJf + ")";
            this.e(string4, 1, "Darkfall");
        }
        if (string.equals(lGv)) {
            string = "'" + string + "'";
            string5 = "''";
            if (this.fJe != null) {
                string5 = "'" + this.fJe.getSkillName() + ":" + this.fJe.NM() + "'";
            }
            string4 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string5 + "," + this.fJf + ")";
            this.e(string4, 1, "Darkfall");
            return;
        }
        if (string.equals(lGw)) {
            string = "'" + string + "'";
            string5 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentPoints,NewPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + this.fJf + "," + f3 + ")";
            this.e(string5, 1, "Darkfall");
            return;
        }
    }
}

