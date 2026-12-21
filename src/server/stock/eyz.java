// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class eyz
extends esw {
    private static final String lGt = "StateSaved";
    private static final String lGu = "SkillChanged";
    private static final String lGv = "SkillRemoved";
    private static final String lGw = "PointsBought";
    private static final String lGx = "PlayerOnline";
    private static final String lGy = "PlayerOffline";
    private static final String lGz = "SkillLevelAdjusted";
    private static final String lGA = "SkillFreezed";
    private static final String lIo = "PointsEarned";
    private static final int fIR = 0;
    private static final int fIS = 1;
    private final jis gT;
    private float fJf = 0.0f;
    private boolean iRr = false;
    private boolean iRs = false;
    private boolean fJd = true;
    private Map kwY = kvs.cgz();
    private double fJj = 0.0;
    private boolean fJk = true;
    private boolean gHh = false;
    private float lFx = 0.0f;
    private mce lIp = null;
    private Map lIq = kvs.cgz();
    private static final iyn fIY = new iyn();
    private static final Random cmN = new Random();
    private static final Map lIr = hsj.cwo();

    public eyz(jis jis2) {
        this.gT = jis2;
    }

    public void a(float f2, boolean bl2, boolean bl3, boolean bl4, Map map2) {
        this.fJf = f2;
        this.iRr = bl2;
        this.iRs = bl3;
        this.fJd = bl4;
        this.kwY = kvs.cgz();
        if (map2 != null) {
            this.kwY.putAll(map2);
        }
        if (this.gT.IM()) {
            // empty if block
        }
        if (this.kwY == null || !this.kwY.isEmpty()) {
            // empty if block
        }
        if (!this.fJd) {
            dkh.c(5, this.getClass().getSimpleName(), "handleSqlResultMessage() : For some reason meditation is disabled for player :" + this.gT.kQ());
            return;
        }
        cht cht2 = (cht)this.MessageDelegator.a(7220, this.getGUID(), bvd.cEh);
        cht2.M = this.gT.getGUID().getObjectSpaceGUID();
        cht2.Lx = 3;
        this.MessageDelegator.w(cht2);
    }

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
        if (ekn2.getContext() == 0 || ekn2.getContext() == 1) {
            return;
        }
        assert (false) : "Context :" + ekn2.getContext();
    }

    private void a(bju bju2) {
        Object object;
        SFMeditationInfo sFMeditationInfo;
        Object object2;
        Object[] objectArray;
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
            objectArray = ajb2.aCq;
            Object object3 = ajb2.aCr;
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                dsy dsy2 = objectArray[i2];
                object2 = hsj.bvK().getName((int)dsy2);
                if (object2 == null) {
                    dkh.c(5, "SFPlayerMeditationManager", "handlePersistenceManagerOfflineCharacterDataResponseMessage() SkillType: " + (int)dsy2 + " is not valid");
                    continue;
                }
                sFMeditationInfo = (SFMeditationInfo)lIr.get(object2);
                if (sFMeditationInfo == null) continue;
                object = new mce(0, (int)dsy2, (float)object3[i2]);
                this.lIq.put((int)dsy2, object);
            }
        }
        if ((objectArray = bju2.jZ) != null) {
            for (int i3 = 0; i3 < objectArray.length; ++i3) {
                efr efr2;
                dsy dsy3 = objectArray[i3];
                if (!(dsy3 instanceof efr) || (sFMeditationInfo = (SFMeditationInfo)lIr.get(object2 = (efr2 = (efr)dsy3).getName())) == null) continue;
                object = new mce(1, dsy3.getType(), efr2.aBS());
                this.lIq.put(efr2.getType(), object);
            }
        }
        this.gHh = true;
        for (Map.Entry entry : this.kwY.entrySet()) {
            float f2;
            String string = (String)entry.getKey();
            object2 = (gms)entry.getValue();
            boolean bl2 = (Boolean)((gms)object2).fGJ;
            if (!bl2) continue;
            object = (SFMeditationInfo)lIr.get(string);
            if (object == null) {
                assert (false) : "can not happen.";
                continue;
            }
            if (this.lIp != null) {
                assert (false);
                continue;
            }
            this.lIp = this.cA(((SFMeditationInfo)object).getMeditationType(), ((SFMeditationInfo)object).br());
            if (this.lIp == null) {
                dkh.c(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Player does not have skill/attribute : " + string);
                dkh.c(5, "SFPlayerMeditationManager", "handlePersistenceManagerOfflineCharacterDataResponseMessage() PlayerGUID: " + this.gT.getGUID());
                for (mce mce2 : this.lIq.values()) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Skill " + mce2.getResourceName());
                }
                assert (false);
                continue;
            }
            float f3 = this.lIp.bFD();
            if (f3 <= (f2 = izc.r(((Float)((gms)object2).fGI).floatValue(), 1.0f, ((SFMeditationInfo)object).getMaxLevel()))) {
                this.lIp.ka(f2);
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Player : " + this.gT.getGUID() + " Skill Level: " + this.lIp.bFD() + " for skill :" + string + " is higher than the stored one in the db which is :" + f2);
                ((gms)object2).fGI = Float.valueOf(f3);
                if ((double)Math.abs(f3 - f2) > 0.1) assert (false) : "Diff is: " + Math.abs(f3 - f2);
            }
            if (this.lIp.bFD() >= ((SFMeditationInfo)object).getMaxLevel()) {
                this.kwY.put(this.lIp.getResourceName(), new gms(Float.valueOf(this.lIp.bFD()), false));
                this.lIp = null;
                this.lFx = 0.0f;
            }
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
    }

    public void hW(boolean bl2) {
        if (bl2) {
            this.gHh = true;
            this.i(true, false);
            this.a(lGx, null, 0.0f, 0.0f, this.pW(true));
            this.cwi();
            this.lIq.clear();
            return;
        }
        this.a(lGy, null, 0.0f, 0.0f, null);
        this.fJj = this.MessageDelegator.yx().TotalTime;
    }

    public void cvF() {
        Object object;
        Object object2;
        if (this.gT.bQR() == null) {
            this.gHh = false;
            return;
        }
        if (this.gT.bQR().KB()) {
            this.gHh = false;
            return;
        }
        Map map2 = this.gT.bWP();
        if (map2 == null) {
            this.gHh = false;
            return;
        }
        Map map3 = this.gT.getAttributeMap();
        if (map3 == null) {
            this.gHh = false;
            return;
        }
        for (Object object3 : map2.values()) {
            object2 = (SFMeditationInfo)lIr.get(((kor)object3).getSkillName());
            if (object2 == null) continue;
            object = new mce(0, ((kor)object3).gQ(), ((kor)object3).NM());
            this.lIq.put(((kor)object3).gQ(), object);
            if (this.lIp == null || this.lIp.br() != ((kor)object3).gQ()) continue;
            this.lIp.ka(((kor)object3).NM());
        }
        for (Object object3 : map3.values()) {
            if (!(object3 instanceof efr) || (object = (SFMeditationInfo)lIr.get(((dsy)(object2 = (efr)object3)).getName())) == null) continue;
            mce mce2 = new mce(1, ((dsy)object3).getType(), ((efr)object2).aBS());
            this.lIq.put(((dsy)object3).getType(), mce2);
            if (this.lIp == null || this.lIp.br() != ((dsy)object2).getType()) continue;
            this.lIp.ka(((efr)object2).aBS());
        }
    }

    private int aKR() {
        if (this.MessageDelegator == null || this.MessageDelegator.yx() == null) {
            return 1;
        }
        if (this.gT.bQR() != null && this.gT.bQR().KB()) {
            return 17;
        }
        if (!this.gHh) {
            return 1;
        }
        if (!this.fJk) {
            return 14;
        }
        if (!this.fJd) {
            return 0;
        }
        if (this.gT.IM()) {
            // empty if block
        }
        return 13;
    }

    public void aKS() {
        if (this.aKR() != 13) {
            return;
        }
        if (this.gT.bQJ()) {
            this.kwY.clear();
            this.hX(true);
            return;
        }
        this.i(false, true);
        this.hX(false);
    }

    private void i(boolean bl2, boolean bl3) {
        if (this.aKR() != 13) {
            this.lFx = 0.0f;
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        if (!this.iRs) {
            this.lFx = 0.0f;
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        if (!(this.gT.bQL() || this.gT.bQK() || bl2)) {
            this.lFx = 0.0f;
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        if (this.lIp == null) {
            this.lFx = 0.0f;
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)lIr.get(this.lIp.getResourceName());
        if (sFMeditationInfo == null) {
            dkh.c(5, this.getClass().getSimpleName(), "calculateXPGained() Skill : " + this.lIp.getResourceName() + " is not a meditation skill.");
            assert (false);
            this.lIp = null;
            this.lFx = 0.0f;
            this.fJj = this.MessageDelegator.yx().TotalTime;
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime;
        double d3 = SFGameTime.getNumberOfMinutesDouble(d2) - SFGameTime.getNumberOfMinutesDouble(this.fJj);
        if (d3 > kit.ktC) {
            d3 = kit.ktC;
        }
        this.lFx += sFMeditationInfo.getTicksPerMinute() * (float)d3;
        int n2 = 0;
        if (this.lFx >= 1.0f) {
            n2 = (int)Math.floor(this.lFx);
            this.lFx -= (float)((int)Math.floor(this.lFx));
        }
        float f2 = !this.lIp.isAttribute() ? 1.0f : 1.0f;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.lIp.bFD() < sFMeditationInfo.getMaxLevel()) {
                if (this.fJf < sFMeditationInfo.cvQ()) {
                    this.lFx = 0.0f;
                    break;
                }
                this.fJf -= sFMeditationInfo.cvQ();
                float f3 = this.lIp.bFD();
                float f4 = fIY.p(f3, sFMeditationInfo.getAdvancementRate(), f2);
                float f5 = izc.r(f3 + f4, 1.0f, sFMeditationInfo.getMaxLevel());
                this.lIp.ka(f5);
            }
            if (!(this.lIp.bFD() >= sFMeditationInfo.getMaxLevel())) continue;
            gms gms2 = new gms(Float.valueOf(this.lIp.bFD()), Boolean.FALSE);
            this.kwY.put(this.lIp.getResourceName(), gms2);
            this.lIp = bl3 ? this.cwh() : null;
            this.lFx = !bl3 ? 0.0f : this.lFx;
            break;
        }
        this.fJj = this.MessageDelegator.yx().TotalTime;
    }

    private mce cwh() {
        if (this.aKR() != 13) {
            this.lIp = null;
            this.lFx = 0.0f;
            return null;
        }
        if (this.iRr) {
            ArrayList arrayList = kvs.cgy();
            for (Map.Entry entry : lIr.entrySet()) {
                gms gms2;
                int n2;
                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)entry.getValue();
                int n3 = sFMeditationInfo.getMeditationType();
                mce mce2 = this.cA(n3, n2 = sFMeditationInfo.br());
                if (mce2 == null || mce2.bFD() >= sFMeditationInfo.getMaxLevel() || sFMeditationInfo.cvQ() > this.fJf || (gms2 = (gms)this.kwY.get(sFMeditationInfo.getResourceName())) != null && ((Float)gms2.fGI).floatValue() >= sFMeditationInfo.getMaxLevel() || this.lIp != null && this.lIp.getResourceName().equals(sFMeditationInfo.getResourceName())) continue;
                arrayList.add(mce2);
            }
            if (arrayList.isEmpty()) {
                this.lIp = null;
                this.lFx = 0.0f;
                return null;
            }
            int n4 = cmN.nextInt(arrayList.size());
            if (n4 >= arrayList.size()) {
                --n4;
            }
            return (mce)arrayList.get(n4);
        }
        this.lIp = null;
        this.lFx = 0.0f;
        return null;
    }

    private int cz(int n2, int n3) {
        float f2;
        gms gms2;
        int n4 = this.aKR();
        if (this.aKR() != 13) {
            return n4;
        }
        mce mce2 = this.cA(n2, n3);
        if (mce2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setMeditationObjectForTraining()  Player does not have meditation object with type :" + n2 + " and ResourceType :" + n3);
            return 4;
        }
        SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)lIr.get(mce2.getResourceName());
        if (sFMeditationInfo == null) {
            dkh.c(5, this.getClass().getSimpleName(), "setMeditationObjectForTraining()  Skill : " + mce2.getResourceName() + " is not available for offline training.");
            return 3;
        }
        if (mce2.bFD() >= sFMeditationInfo.getMaxLevel()) {
            dkh.c(5, this.getClass().getSimpleName(), "SKILL : setMeditationObjectForTraining() Skill : " + mce2.getResourceName() + " is maxed out.");
            return 5;
        }
        if ((this.gT.bQL() || this.gT.bQK()) && (gms2 = (gms)this.kwY.get(mce2.getResourceName())) != null && (f2 = ((Float)gms2.fGI).floatValue()) >= sFMeditationInfo.getMaxLevel()) {
            return 5;
        }
        this.a(lGu, mce2.getResourceName(), mce2.bFD(), 0.0f, null);
        this.lIp = mce2;
        this.lFx = 0.0f;
        if (this.gT.bQL() || this.gT.bQK()) {
            gms2 = (gms)this.kwY.get(this.lIp.getResourceName());
            if (gms2 != null && this.lIp.bFD() < ((Float)gms2.fGI).floatValue()) {
                f2 = izc.r(((Float)gms2.fGI).floatValue(), 1.0f, sFMeditationInfo.getMaxLevel());
                this.a(lGz, this.lIp.getResourceName(), f2, 0.0f, null);
                this.lIp.ka(f2);
            }
            this.kwY.put(this.lIp.getResourceName(), new gms(Float.valueOf(this.lIp.bFD()), Boolean.TRUE));
        }
        this.fJj = this.MessageDelegator.yx().TotalTime;
        return 13;
    }

    public final String pW(boolean bl2) {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.lIp != null) {
            stringBuffer.append(this.lIp.getResourceName() + ":" + this.lIp.bFD() + ":" + String.valueOf(1));
        }
        if (bl2 && !this.kwY.isEmpty()) {
            for (Map.Entry entry : this.kwY.entrySet()) {
                String string = (String)entry.getKey();
                if (this.lIp != null && this.lIp.getResourceName().equalsIgnoreCase(string)) continue;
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
        int n2 = bl2 ? 1 : 0;
        String string2 = "Insert Into meditation_player(GameID,WorldID,CharacterID,CurrentMeditationPoints,SkillProgressList,OfflineSkillingEnabled,ContinueSkilling) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + this.fJf + "," + "'" + string + "'" + "," + (this.iRs ? 1 : 0) + "," + (this.iRr ? 1 : 0) + ")" + " On Duplicate Key Update CurrentMeditationPoints=" + this.fJf + ",SkillProgressList=" + "'" + string + "'" + ",OfflineSkillingEnabled=" + (this.iRs ? 1 : 0) + ",ContinueSkilling=" + (this.iRr ? 1 : 0);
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

    private void cwi() {
        Object object;
        if (this.aKR() != 13) {
            return;
        }
        if (this.lIp != null) {
            switch (this.lIp.getType()) {
                case 0: {
                    Object object2;
                    if (this.gT.atU() == null || (object2 = this.gT.atU().jm(this.lIp.br())) == null) break;
                    float f2 = ((kor)object2).NM();
                    if (f2 < this.lIp.bFD()) {
                        object = new lns(arc.eY(this.lIp.br()));
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, new hbe[]{object});
                        ((kor)object2).cq(this.lIp.bFD());
                        break;
                    }
                    if (!(f2 > this.lIp.bFD())) break;
                    this.lIp.ka(f2);
                    assert (false) : "Current skill level : " + f2 + " for skill : " + this.lIp.getResourceName() + " is higher than the one system calculated : " + this.lIp.bFD();
                    break;
                }
                case 1: {
                    Object object2;
                    if (this.gT.baZ() == null || (object2 = this.gT.baZ().js(this.lIp.br())) == null || !(object2 instanceof efr)) break;
                    float f2 = ((efr)object2).aBS();
                    if (f2 < this.lIp.bFD()) {
                        object = new lns(nc.bg(this.lIp.br()));
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_ATTRIBUTE_MEDITATION_PROGRESS, new hbe[]{object});
                        this.gT.bQR().baZ().l(this.lIp.br(), this.lIp.bFD());
                        break;
                    }
                    if (!(f2 > this.lIp.bFD())) break;
                    this.lIp.ka(f2);
                    assert (false) : "Current skill level : " + f2 + " for skill : " + this.lIp.getResourceName() + " is higher than the one system calculated : " + this.lIp.bFD();
                    break;
                }
            }
        }
        block8: for (Map.Entry entry : this.kwY.entrySet()) {
            object = (String)entry.getKey();
            SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)lIr.get(object);
            if (sFMeditationInfo == null) {
                assert (false) : "ResourceName :" + (String)object + " is not a meditation object.";
                continue;
            }
            float f3 = sFMeditationInfo.getMaxLevel();
            gms gms2 = (gms)entry.getValue();
            float f4 = izc.r(((Float)gms2.fGI).floatValue(), 1.0f, f3);
            int n2 = sFMeditationInfo.getMeditationType();
            int n3 = sFMeditationInfo.br();
            if (this.lIp != null && this.lIp.br() == n3) continue;
            switch (n2) {
                case 0: {
                    lns lns2;
                    if (this.gT.atU() == null) break;
                    Object object3 = this.gT.atU().jm(n3);
                    if (object3 == null) continue block8;
                    float f5 = ((kor)object3).NM();
                    if (f5 < f4) {
                        lns2 = new lns(arc.eY(n3));
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, lns2);
                        ((kor)object3).cq(f4);
                        break;
                    }
                    if (!(f5 > f4)) continue block8;
                    gms2.fGI = Float.valueOf(f4);
                    assert (false) : "Current skill level : " + f5 + " for skill : " + (String)object + " is higher than the one system calculated : " + f4;
                    continue block8;
                }
                case 1: {
                    lns lns2;
                    Object object3;
                    if (this.gT.baZ() == null || (object3 = this.gT.baZ().js(n3)) == null || !(object3 instanceof efr)) break;
                    float f5 = ((efr)object3).aBS();
                    if (f5 < f4) {
                        lns2 = new lns(nc.bg(n3));
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, lns2);
                        this.gT.bQR().baZ().l(n3, f4);
                        break;
                    }
                    if (!(f5 > f4)) break;
                    gms2.fGI = Float.valueOf(f4);
                    assert (false) : "Current level : " + f5 + " for Attribute : " + ((dsy)object3).getName() + " is higher than the one system calculated : " + f4;
                    break;
                }
            }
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
                if (this.lIp == null) {
                    n2 = 15;
                    break;
                }
                if (this.gT.bQL() || this.gT.bQK()) {
                    this.i(false, false);
                    if (this.lIp != null && this.lIp.bFD() > this.lIp.cwu()) {
                        object = new gms(Float.valueOf(this.lIp.bFD()), Boolean.FALSE);
                        this.kwY.put(this.lIp.getResourceName(), object);
                    }
                }
                this.a(lGv, null, 0.0f, 0.0f, null);
                this.lIp = null;
                this.lFx = 0.0f;
                n2 = 13;
                break;
            }
            case 2: {
                boolean bl2 = this.iRs != crt2.dYe && this.iRs;
                this.iRs = crt2.dYe;
                this.iRr = crt2.dYf;
                int n4 = crt2.tF;
                if (n4 != -1) {
                    int n5 = this.Mu(n4);
                    if (n5 == -1) {
                        n2 = 4;
                        break;
                    }
                    if (this.lIp == null) {
                        n2 = this.cz(n5, n4);
                        break;
                    }
                    if (this.lIp.br() != n4) {
                        if (this.gT.bQL() || this.gT.bQK()) {
                            this.i(false, false);
                            if (this.lIp != null && this.lIp.bFD() > this.lIp.cwu()) {
                                gms gms2 = new gms(Float.valueOf(this.lIp.bFD()), Boolean.FALSE);
                                this.kwY.put(this.lIp.getResourceName(), gms2);
                            }
                        }
                        n2 = this.cz(n5, n4);
                        break;
                    }
                    n2 = 16;
                } else if (bl2 && this.lIp != null) {
                    if (this.gT.bQL() || this.gT.bQK()) {
                        this.i(false, true);
                        if (this.lIp != null && this.lIp.bFD() > this.lIp.cwu()) {
                            gms gms3 = new gms(Float.valueOf(this.lIp.bFD()), Boolean.FALSE);
                            this.kwY.put(this.lIp.getResourceName(), gms3);
                        }
                    }
                    this.a(lGA, null, 0.0f, 0.0f, null);
                }
                if (n2 != -1) break;
                n2 = 13;
                break;
            }
            case 3: {
                int n6;
                object = this.gT.cww();
                if (object == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Player state not valid:" + this.gT.bQJ());
                    n2 = 11;
                    break;
                }
                if (crt2.dYh <= 0 || this.fJf + (float)crt2.dYh > 100000.0f) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() MeditationPoints=" + (this.fJf + (float)crt2.dYh) + " exceed the maximum points :" + 100000);
                    n2 = 9;
                    break;
                }
                int n7 = ((fec)object).sN(lft.las);
                if (n7 < (n6 = 1 * crt2.dYh)) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Not enough gold in bank :" + n7 + " while the cost is :" + n6);
                    n2 = 10;
                    break;
                }
                boolean bl3 = ((fec)object).aU(lft.las, n6);
                if (!bl3) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [Removal Failed] Not enough gold in bank :" + n7 + " while the cost is :" + n6);
                    n2 = 10;
                    break;
                }
                this.a(lGw, null, 0.0f, this.fJf + (float)crt2.dYh, null);
                this.fJf += (float)crt2.dYh;
                break;
            }
            case 4: {
                if (crt2.dYh <= 0 || this.fJf + (float)crt2.dYh > 100000.0f) {
                    dkh.c(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [EARNED] MeditationPoints=" + (this.fJf + (float)crt2.dYh) + " exceed the maximum points :" + 100000);
                    return;
                }
                this.a(lIo, null, 0.0f, this.fJf + (float)crt2.dYh, null);
                this.fJf += (float)crt2.dYh;
                return;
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
        Object object4;
        if (this.aKR() != 13) {
            this.a(null, null, null, 0L, null, false, null, null, 0L, gqm2.cC());
            return;
        }
        Map map2 = kvs.cgz();
        if (this.lIp != null) {
            this.i(false, true);
            if (this.lIp != null) {
                object4 = this.cA(this.lIp.getType(), this.lIp.br());
                if (object4 == null) {
                    assert (false) : "CAN NOT HAPPEN : Player does not have meditation object with name :" + this.lIp.getResourceName();
                    this.a(null, null, null, 0L, null, false, null, null, 0L, gqm2.cC());
                    return;
                }
                if (this.gT.bQJ()) {
                    this.lIp.ka(((mce)object4).bFD());
                }
                map2.put(this.lIp.br(), this.lIp);
            }
        }
        for (Map.Entry object32 : lIr.entrySet()) {
            float fec2;
            int fArray;
            object2 = (String)object32.getKey();
            object = (SFMeditationInfo)object32.getValue();
            int lArray = ((SFMeditationInfo)object).getMeditationType();
            mce bl2 = this.cA(lArray, fArray = ((SFMeditationInfo)object).br());
            if (bl2 == null) continue;
            gms n4 = (gms)this.kwY.get(object2);
            float f2 = fec2 = this.gT.bQJ() || n4 == null ? bl2.bFD() : ((Float)n4.fGI).floatValue();
            if (map2.containsKey(fArray)) continue;
            bl2.ka(fec2);
            map2.put(bl2.br(), bl2);
        }
        object4 = new int[map2.size()];
        float[] fArray = new float[map2.size()];
        object2 = new boolean[map2.size()];
        object = new long[map2.size()];
        long[] lArray = new long[]{0L, 0L, 0L, 0L};
        float[] fArray2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        boolean bl2 = false;
        int n2 = 0;
        for (mce l2 : map2.values()) {
            int n3 = l2.br();
            String l3 = l2.getResourceName();
            float f3 = l2.bFD();
            boolean bl3 = this.lIp != null && l2.br() == this.lIp.br();
            SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)lIr.get(l3);
            if (sFMeditationInfo == null) {
                assert (false) : "CAN NOT HAPPEN : No meditation object for ResourceType:" + n3;
                continue;
            }
            float f4 = l2.isAttribute() ? 1.0f : 1.0f;
            float f5 = sFMeditationInfo.getAdvancementRate();
            float f6 = fIY.a(0.5f, f4, f5, f3, sFMeditationInfo.getMaxLevel());
            float f7 = f6 * sFMeditationInfo.cvQ();
            if (bl3) {
                float f8;
                if (l2.bFD() < 25.0f) {
                    f8 = fIY.a(0.5f, f4, f5, f3, 25.0f);
                    lArray[0] = (long)Math.ceil(f8 / sFMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                    fArray2[0] = f8;
                }
                if (l2.bFD() < 50.0f) {
                    f8 = fIY.a(0.5f, f4, f5, f3, 50.0f);
                    lArray[1] = (long)Math.ceil(f8 / sFMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                    fArray2[1] = f8;
                }
                if (l2.bFD() < 75.0f) {
                    f8 = fIY.a(0.5f, f4, f5, f3, 75.0f);
                    lArray[2] = (long)Math.ceil(f8 / sFMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                    fArray2[2] = f8;
                }
                lArray[3] = (long)Math.ceil(f6 / sFMeditationInfo.getTicksPerMinute() * 60.0f - this.lFx / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                fArray2[3] = f6;
                bl2 = this.fJf >= sFMeditationInfo.cvQ() && (this.gT.bQL() || this.gT.bQK());
            }
            object4[n2] = n3;
            fArray[n2] = f3;
            object2[n2] = bl3;
            object[n2] = (long)Math.ceil(f7);
            ++n2;
        }
        fec fec2 = this.gT.cww();
        long l2 = fec2 == null ? 0L : (long)fec2.sN(lft.las);
        long l3 = (long)Math.ceil(this.fJf);
        this.a((int[])object4, fArray, (boolean[])object2, l3, (long[])object, bl2, lArray, fArray2, l2, gqm2.cC());
    }

    private void a(int[] nArray, float[] fArray, boolean[] blArray, long l2, long[] lArray, boolean bl2, long[] lArray2, float[] fArray2, long l3, SFGUID sFGUID) {
        aqt aqt2 = (aqt)this.MessageDelegator.a(27394, this.getGUID(), sFGUID);
        aqt2.aPJ = nArray;
        aqt2.aPK = fArray;
        aqt2.aPL = blArray;
        aqt2.aPO = l2;
        aqt2.aPN = lArray;
        aqt2.Enabled = bl2;
        aqt2.aPQ = this.iRs;
        aqt2.aPR = this.iRr;
        aqt2.aPS = this.gT.IM();
        aqt2.jBL = lArray2;
        aqt2.cJC = fArray2;
        aqt2.aPP = l3;
        this.MessageDelegator.w(aqt2);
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

    private mce cA(int n2, int n3) {
        if (!this.gT.bQJ() || this.gT.bQR() == null) {
            mce mce2 = (mce)this.lIq.get(n3);
            if (mce2 != null) {
                return mce2.cwt();
            }
            dkh.c(5, this.getClass().getSimpleName(), "getPlayerMeditationSkillAttributeInfo() Player :" + this.gT.getGUID() + " in cached map does not have skill/attribute type : " + n3);
            dkh.c(5, this.getClass().getSimpleName(), "getPlayerMeditationSkillAttributeInfo() Meditation Type Is :" + n2);
            return null;
        }
        switch (n2) {
            case 0: {
                SFMeditationInfo sFMeditationInfo;
                kor kor2;
                Map map2 = this.gT.bWP();
                if (map2 == null || (kor2 = (kor)map2.get(n3)) == null || (sFMeditationInfo = (SFMeditationInfo)lIr.get(kor2.getName())) == null) break;
                return new mce(n2, n3, kor2.NM());
            }
            case 1: {
                dsy dsy2;
                Map map3 = this.gT.getAttributeMap();
                if (map3 == null || (dsy2 = (dsy)map3.get(n3)) == null || !(dsy2 instanceof efr)) break;
                efr efr2 = (efr)dsy2;
                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)lIr.get(dsy2.getName());
                if (sFMeditationInfo == null) break;
                return new mce(n2, n3, efr2.aBS());
            }
            default: {
                assert (false) : "No valid entry for Type [" + n2 + "] And ResourceType [" + n3 + "]";
                break;
            }
        }
        return null;
    }

    private int Mu(int n2) {
        dsy dsy2;
        Object object;
        if (!this.gT.bQJ() || this.gT.bQR() == null) {
            mce mce2 = (mce)this.lIq.get(n2);
            if (mce2 == null) {
                return -1;
            }
            return mce2.getType();
        }
        Map map2 = this.gT.bWP();
        if (map2 != null && (object = (kor)map2.get(n2)) != null) {
            return 0;
        }
        object = this.gT.getAttributeMap();
        if (object != null && (dsy2 = (dsy)object.get(n2)) != null) {
            return 1;
        }
        return -1;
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
            this.e(string6, 0, "Darkfall");
            return;
        }
        if (string.equals(lGy)) {
            string = "'" + string + "'";
            String string7 = "''";
            if (this.lIp != null) {
                string7 = "'" + this.lIp.getResourceName() + ":" + this.lIp.bFD() + "'";
            }
            String string8 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string7 + "," + this.fJf + ")";
            this.e(string8, 0, "Darkfall");
            return;
        }
        if (string.equals(lGt)) {
            if (!this.gT.bQJ() && this.iRs && this.fJf > 10.0f) {
                string = "'" + string + "'";
                String string9 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + "'" + string3 + "'" + "," + this.fJf + ")";
                this.e(string9, 0, "Darkfall");
            }
            return;
        }
        if (string.equals(lGu)) {
            string = "'" + string + "'";
            String string10 = "''";
            if (this.lIp != null) {
                string10 = "'" + this.lIp.getResourceName() + ":" + this.lIp.bFD() + "'";
            }
            String string11 = "";
            if (string2 != null) {
                string11 = "'" + string2 + ":" + f2 + "'";
            }
            String string12 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string10 + "," + string11 + "," + this.fJf + ")";
            this.e(string12, 0, "Darkfall");
            return;
        }
        if (string.equals(lGz)) {
            string = "'" + string + "'";
            String string13 = "''";
            if (this.lIp != null) {
                string13 = "'" + this.lIp.getResourceName() + ":" + this.lIp.bFD() + "'";
            }
            String string14 = "";
            if (string2 != null) {
                string14 = "'" + string2 + ":" + f2 + "'";
            }
            String string15 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string13 + "," + string14 + "," + this.fJf + ")";
            this.e(string15, 0, "Darkfall");
            return;
        }
        if (string.equals(lGA)) {
            string = "'" + string + "'";
            string5 = "''";
            if (this.lIp != null) {
                string5 = "'" + this.lIp.getResourceName() + ":" + this.lIp.bFD() + "'";
            }
            string4 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string5 + "," + this.fJf + ")";
            this.e(string4, 0, "Darkfall");
        }
        if (string.equals(lGv)) {
            string = "'" + string + "'";
            string5 = "''";
            if (this.lIp != null) {
                string5 = "'" + this.lIp.getResourceName() + ":" + this.lIp.bFD() + "'";
            }
            string4 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + string5 + "," + this.fJf + ")";
            this.e(string4, 0, "Darkfall");
            return;
        }
        if (string.equals(lGw) || string.equals(lIo)) {
            string = "'" + string + "'";
            string5 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentPoints,NewPoints)  Values(" + hip.bba + "," + hip.bbb + "," + this.gT.getGUID().getObjectSpaceGUID() + "," + string + "," + this.fJf + "," + f3 + ")";
            this.e(string5, 0, "Darkfall");
            return;
        }
    }

    public final float cvJ() {
        return this.fJf;
    }

    public final boolean cqf() {
        return this.iRr;
    }

    public final boolean cvT() {
        return this.iRs;
    }
}

