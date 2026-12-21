// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class aix
extends cgf {
    private static final String dza = "StateSaved";
    private static final String dzb = "SkillChanged";
    private static final String dzc = "SkillRemoved";
    private static final String dzd = "PointsBought";
    private static final String dze = "PlayerOnline";
    private static final String dzf = "PlayerOffline";
    private static final String dzg = "SkillLevelAdjusted";
    private static final String dzh = "SkillFreezed";
    private static final String dzi = "PointsEarned";
    private static final int dzj = 0;
    private static final int dzk = 1;
    private final aiq dzl;
    private float dzm = 0.0f;
    private boolean dzn = false;
    private boolean dzo = false;
    private boolean dzp = true;
    private Map dzq = ner.rzk();
    private double dzr = 0.0;
    private boolean dzs = true;
    private boolean dzt = false;
    private float dzu = 0.0f;
    private aiz dzv = null;
    private Map dzw = ner.rzk();
    private static final dhr dzx = new dhr();
    private static final Random dzy = new Random();
    private static final Map dzz = SFGamelogicInfo.seo();
    private static double eaa = 10.0;
    private double eab = 0.0;

    public aix(aiq aiq2) {
        this.dzl = aiq2;
    }

    public void aaa(float f, boolean bl, boolean bl2, boolean bl3, Map map2) {
        this.dzm = f;
        this.dzn = bl;
        this.dzo = bl2;
        this.dzp = bl3;
        this.dzq = ner.rzk();
        if (map2 != null) {
            this.dzq.putAll(map2);
        }
        if (this.dzl.bas()) {
            // empty if block
        }
        if (this.dzq == null || !this.dzq.isEmpty()) {
            // empty if block
        }
        if (!this.dzp) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage() : For some reason meditation is disabled for player :" + this.dzl.awb());
            return;
        }
        gif gif2 = (gif)this.MessageDelegator.aap(7220, this.getGUID(), net.tzr);
        gif2.dfe = this.dzl.getGUID().getObjectSpaceGUID();
        gif2.fnr = 3;
        this.MessageDelegator.abd(gif2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.dzl.awb());
            this.dzp = false;
            assert (false);
            return;
        }
        if (noo2.lrj() != 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.dzl.awb());
            this.dzp = false;
            assert (false);
            return;
        }
        if (man2.qqw() == 0 || man2.qqw() == 1) {
            return;
        }
        assert (false) : "Context :" + man2.qqw();
    }

    private void aaa(gig gig2) {
        Object object;
        SFMeditationInfo sFMeditationInfo;
        Object object2;
        Object[] objectArray;
        if (this.dzl.awu()) {
            return;
        }
        if (!gig2.agf) {
            nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Request failed. Meditation system will stay disabled for player :" + this.dzl.awb());
            this.dzp = false;
            return;
        }
        mbi mbi2 = gig2.ajdd;
        if (mbi2 != null && mbi2.xqc != null && mbi2.bjbo != null && mbi2.xqc.length != 0 && mbi2.bjbo.length != 0) {
            objectArray = mbi2.xqc;
            Object object3 = mbi2.bjbo;
            for (int i = 0; i < objectArray.length; ++i) {
                afm afm2 = objectArray[i];
                object2 = SFGamelogicInfo.sbz().dww((int)afm2);
                if (object2 == null) {
                    nhv.aav(5, "SFPlayerMeditationManager", "handlePersistenceManagerOfflineCharacterDataResponseMessage() SkillType: " + (int)afm2 + " is not valid");
                    continue;
                }
                sFMeditationInfo = (SFMeditationInfo)dzz.get(object2);
                if (sFMeditationInfo == null) continue;
                object = new aiz(0, (int)afm2, (float)object3[i]);
                this.dzw.put((int)afm2, object);
            }
        }
        if ((objectArray = gig2.caq) != null) {
            for (int i = 0; i < objectArray.length; ++i) {
                afu afu2;
                afm afm3 = objectArray[i];
                if (!(afm3 instanceof afu) || (sFMeditationInfo = (SFMeditationInfo)dzz.get(object2 = (afu2 = (afu)afm3).anh())) == null) continue;
                object = new aiz(1, afm3.getType(), afu2.aon());
                this.dzw.put(afu2.getType(), object);
            }
        }
        this.dzt = true;
        for (Map.Entry entry : this.dzq.entrySet()) {
            float f;
            String string = (String)entry.getKey();
            object2 = (nhz)entry.getValue();
            boolean bl = (Boolean)((nhz)object2).bszw;
            if (!bl) continue;
            object = (SFMeditationInfo)dzz.get(string);
            if (object == null) {
                assert (false) : "can not happen.";
                continue;
            }
            if (this.dzv != null) {
                assert (false);
                continue;
            }
            this.dzv = this.aat(((SFMeditationInfo)object).getMeditationType(), ((SFMeditationInfo)object).getResourceType());
            if (this.dzv == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Player does not have skill/attribute : " + string);
                nhv.aav(5, "SFPlayerMeditationManager", "handlePersistenceManagerOfflineCharacterDataResponseMessage() PlayerGUID: " + String.valueOf(this.dzl.getGUID()));
                for (aiz aiz2 : this.dzw.values()) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Skill " + aiz2.bcz());
                }
                assert (false);
                continue;
            }
            float f2 = this.dzv.bcw();
            if (f2 <= (f = nhd.aax(((Float)((nhz)object2).bszv).floatValue(), 1.0f, ((SFMeditationInfo)object).getMaxLevel()))) {
                this.dzv.abe(f);
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Player : " + String.valueOf(this.dzl.getGUID()) + " Skill Level: " + this.dzv.bcw() + " for skill :" + string + " is higher than the stored one in the db which is :" + f);
                ((nhz)object2).bszv = Float.valueOf(f2);
                if ((double)Math.abs(f2 - f) > 0.1) assert (false) : "Diff is: " + Math.abs(f2 - f);
            }
            if (this.dzv.bcw() >= ((SFMeditationInfo)object).getMaxLevel()) {
                this.dzq.put(this.dzv.bcz(), new nhz(Float.valueOf(this.dzv.bcw()), false));
                this.dzv = null;
                this.dzu = 0.0f;
            }
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
    }

    public void adk(boolean bl) {
        if (bl) {
            this.dzt = true;
            this.vuc();
            this.aaa(true, false, false);
            this.aaa(dze, null, 0.0f, 0.0f, this.adl(true));
            this.bck();
            this.dzw.clear();
            this.eab = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        this.aaa(dzf, null, 0.0f, 0.0f, null);
        this.dzr = this.MessageDelegator.fcs().TotalTime;
    }

    private void vuc() {
        if (this.dzv != null) {
            return;
        }
        if (this.dzq == null || this.dzq.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.dzq.entrySet()) {
            SFMeditationInfo sFMeditationInfo;
            nhz nhz2 = (nhz)entry.getValue();
            if (nhz2 == null || nhz2.bszw == null || !((Boolean)nhz2.bszw).booleanValue() || (sFMeditationInfo = (SFMeditationInfo)dzz.get(entry.getKey())) == null) continue;
            aiz aiz2 = this.aat(sFMeditationInfo.getMeditationType(), sFMeditationInfo.getResourceType());
            if (aiz2 != null) {
                float f = nhd.aax(((Float)nhz2.bszv).floatValue(), 1.0f, sFMeditationInfo.getMaxLevel());
                if (aiz2.bcw() < f) {
                    aiz2.abe(f);
                }
                this.dzv = aiz2;
            }
            return;
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.eab > eaa * 60.0) {
            this.aaa(true, true, true);
        }
    }

    public void bch() {
        Object object;
        Object object2;
        if (this.dzl.axi() == null) {
            this.dzt = false;
            return;
        }
        if (this.dzl.axi().hgt()) {
            this.dzt = false;
            return;
        }
        this.aaa(true, true, true);
        Map map2 = this.dzl.axo();
        if (map2 == null) {
            this.dzt = false;
            return;
        }
        Map map3 = this.dzl.anq();
        if (map3 == null) {
            this.dzt = false;
            return;
        }
        for (Object object3 : map2.values()) {
            object2 = (SFMeditationInfo)dzz.get(((dhf)object3).getSkillName());
            if (object2 == null) continue;
            object = new aiz(0, ((dhf)object3).aod(), ((dhf)object3).cce());
            this.dzw.put(((dhf)object3).aod(), object);
            if (this.dzv == null || this.dzv.bcx() != ((dhf)object3).aod()) continue;
            this.dzv.abe(((dhf)object3).cce());
        }
        for (Object object3 : map3.values()) {
            if (!(object3 instanceof afu) || (object = (SFMeditationInfo)dzz.get(((afm)(object2 = (afu)object3)).anh())) == null) continue;
            aiz aiz2 = new aiz(1, ((afm)object3).getType(), ((afu)object2).aon());
            this.dzw.put(((afm)object3).getType(), aiz2);
            if (this.dzv == null || this.dzv.bcx() != ((afm)object2).getType()) continue;
            this.dzv.abe(((afu)object2).aon());
        }
    }

    private int bci() {
        if (this.MessageDelegator == null || this.MessageDelegator.fcs() == null) {
            return 1;
        }
        if (this.dzl.axi() != null && this.dzl.axi().hgt()) {
            return 17;
        }
        if (!this.dzt) {
            return 1;
        }
        if (!this.dzs) {
            return 14;
        }
        if (!this.dzp) {
            return 0;
        }
        if (this.dzl.bas()) {
            // empty if block
        }
        return 13;
    }

    public void baq() {
        if (this.bci() != 13) {
            return;
        }
        if (this.dzl.awu()) {
            this.dzq.clear();
            this.adm(true);
            return;
        }
        this.aaa(false, true, false);
        this.adm(false);
    }

    private void aaa(boolean bl, boolean bl2, boolean bl3) {
        double d;
        if (this.bci() != 13) {
            this.dzu = 0.0f;
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            this.eab = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        if (!this.dzo) {
            this.dzu = 0.0f;
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            this.eab = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        if (!(this.dzl.aww() || this.dzl.awv() || bl || bl3)) {
            this.dzu = 0.0f;
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        if (this.dzv == null) {
            this.dzu = 0.0f;
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            this.eab = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)dzz.get(this.dzv.bcz());
        if (sFMeditationInfo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "calculateXPGained() Skill : " + this.dzv.bcz() + " is not a meditation skill.");
            assert (false);
            this.dzv = null;
            this.dzu = 0.0f;
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            this.eab = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        double d2 = this.MessageDelegator.fcs().TotalTime;
        if (bl3) {
            d = SFGameTime.getNumberOfMinutesDouble(d2) - SFGameTime.getNumberOfMinutesDouble(this.eab);
            if (d > eaa) {
                d = eaa;
            }
        } else {
            d = SFGameTime.getNumberOfMinutesDouble(d2) - SFGameTime.getNumberOfMinutesDouble(this.dzr);
            if (d > amr.fdd) {
                d = amr.fdd;
            }
        }
        float f = 1.0f;
        this.dzu += sFMeditationInfo.getTicksPerMinute() * (float)d * f;
        int n = 0;
        if (this.dzu >= 1.0f) {
            n = (int)Math.floor(this.dzu);
            this.dzu -= (float)((int)Math.floor(this.dzu));
        }
        float f2 = !this.dzv.bcv() ? 1.0f : 1.0f;
        float f3 = 0.0f;
        int n2 = this.dzv.bcy();
        int n3 = this.dzv.bcx();
        if (bl3) {
            this.aar(n2, n3);
        }
        for (int i = 0; i < n; ++i) {
            if (this.dzv.bcw() < sFMeditationInfo.getMaxLevel()) {
                if (this.dzm < sFMeditationInfo.getMeditationPoints() / 1.0f) {
                    this.dzu = 0.0f;
                    break;
                }
                this.dzm -= sFMeditationInfo.getMeditationPoints() / 1.0f;
                float f4 = this.dzv.bcw();
                float f5 = dzx.aab(f4, sFMeditationInfo.getAdvancementRate(), f2, SFSkillConstants.bwy(this.dzv.bcy()), this.dzv.bcv(), this.dzl.bas());
                float f6 = nhd.aax(f4 + f5, 1.0f, sFMeditationInfo.getMaxLevel());
                this.dzv.abe(f6);
                f3 = f6;
            }
            if (!(this.dzv.bcw() >= sFMeditationInfo.getMaxLevel())) continue;
            nhz nhz2 = new nhz(Float.valueOf(this.dzv.bcw()), Boolean.FALSE);
            this.dzq.put(this.dzv.bcz(), nhz2);
            this.dzv = bl2 ? this.bcj() : null;
            this.dzu = !bl2 ? 0.0f : this.dzu;
            break;
        }
        if (bl3 && f3 != 0.0f) {
            this.aaa(n2, n3, f3);
            if (this.dzl.awu()) {
                giu giu2 = (giu)this.MessageDelegator.aap(7185, this.dzl.getGUID(), net.tzr);
                giu2.dfe = this.dzl.getGUID().getObjectSpaceGUID();
                giu2.ajes = true;
                this.MessageDelegator.abc(giu2);
            }
        }
        if (bl3) {
            this.eab = this.MessageDelegator.fcs().TotalTime;
        } else {
            this.dzr = this.MessageDelegator.fcs().TotalTime;
        }
    }

    private void aar(int n, int n2) {
        switch (n) {
            case 0: {
                if (this.dzl.axn() == null) break;
                dhf dhf2 = this.dzl.axn().bzj(n2);
                this.dzv.abe(dhf2.cce());
                break;
            }
            case 1: {
                if (this.dzl.axp() == null) break;
                afm afm2 = this.dzl.axp().acx(n2);
                this.dzv.abe(((afu)afm2).aon());
            }
        }
    }

    private void aaa(int n, int n2, float f) {
        switch (n) {
            case 0: {
                dhf dhf2;
                if (this.dzl.axn() == null || (dhf2 = this.dzl.axn().bzj(n2)) == null) break;
                if (dhf2 instanceof dhe) {
                    ((dhe)dhf2).aks(f);
                    break;
                }
                if (!(dhf2 instanceof djq)) break;
                ((djq)dhf2).ama(f);
                break;
            }
            case 1: {
                afm afm2;
                if (this.dzl.axp() == null || (afm2 = this.dzl.axp().acx(n2)) == null || !(afm2 instanceof afu)) break;
                ((afu)afm2).aak(f);
            }
        }
    }

    private aiz bcj() {
        if (this.bci() != 13) {
            this.dzv = null;
            this.dzu = 0.0f;
            return null;
        }
        if (this.dzn) {
            ArrayList arrayList = ner.rzj();
            for (Map.Entry entry : dzz.entrySet()) {
                nhz nhz2;
                int n;
                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)entry.getValue();
                int n2 = sFMeditationInfo.getMeditationType();
                aiz aiz2 = this.aat(n2, n = sFMeditationInfo.getResourceType());
                if (aiz2 == null || aiz2.bcw() >= sFMeditationInfo.getMaxLevel() || sFMeditationInfo.getMeditationPoints() > this.dzm || (nhz2 = (nhz)this.dzq.get(sFMeditationInfo.getResourceName())) != null && ((Float)nhz2.bszv).floatValue() >= sFMeditationInfo.getMaxLevel() || this.dzv != null && this.dzv.bcz().equals(sFMeditationInfo.getResourceName())) continue;
                arrayList.add(aiz2);
            }
            if (arrayList.isEmpty()) {
                this.dzv = null;
                this.dzu = 0.0f;
                return null;
            }
            int n = dzy.nextInt(arrayList.size());
            if (n >= arrayList.size()) {
                --n;
            }
            return (aiz)arrayList.get(n);
        }
        this.dzv = null;
        this.dzu = 0.0f;
        return null;
    }

    private int aas(int n, int n2) {
        float f;
        nhz nhz2;
        int n3 = this.bci();
        if (this.bci() != 13) {
            return n3;
        }
        aiz aiz2 = this.aat(n, n2);
        if (aiz2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setMeditationObjectForTraining()  Player does not have meditation object with type :" + n + " and ResourceType :" + n2);
            return 4;
        }
        SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)dzz.get(aiz2.bcz());
        if (sFMeditationInfo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setMeditationObjectForTraining()  Skill : " + aiz2.bcz() + " is not available for offline training.");
            return 3;
        }
        if (aiz2.bcw() >= sFMeditationInfo.getMaxLevel()) {
            nhv.aav(5, this.getClass().getSimpleName(), "SKILL : setMeditationObjectForTraining() Skill : " + aiz2.bcz() + " is maxed out.");
            return 5;
        }
        if ((this.dzl.aww() || this.dzl.awv()) && (nhz2 = (nhz)this.dzq.get(aiz2.bcz())) != null && (f = ((Float)nhz2.bszv).floatValue()) >= sFMeditationInfo.getMaxLevel()) {
            return 5;
        }
        this.aaa(dzb, aiz2.bcz(), aiz2.bcw(), 0.0f, null);
        this.dzv = aiz2;
        this.dzu = 0.0f;
        if (this.dzl.aww() || this.dzl.awv()) {
            nhz2 = (nhz)this.dzq.get(this.dzv.bcz());
            if (nhz2 != null && this.dzv.bcw() < ((Float)nhz2.bszv).floatValue()) {
                f = nhd.aax(((Float)nhz2.bszv).floatValue(), 1.0f, sFMeditationInfo.getMaxLevel());
                this.aaa(dzg, this.dzv.bcz(), f, 0.0f, null);
                this.dzv.abe(f);
            }
            this.dzq.put(this.dzv.bcz(), new nhz(Float.valueOf(this.dzv.bcw()), Boolean.TRUE));
        }
        this.dzr = this.MessageDelegator.fcs().TotalTime;
        this.eab = this.MessageDelegator.fcs().TotalTime;
        return 13;
    }

    public final String adl(boolean bl) {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.dzv != null) {
            stringBuffer.append(this.dzv.bcz() + ":" + this.dzv.bcw() + ":" + String.valueOf(1));
        }
        if (bl && !this.dzq.isEmpty()) {
            for (Map.Entry entry : this.dzq.entrySet()) {
                String string = (String)entry.getKey();
                if (this.dzv != null && this.dzv.bcz().equalsIgnoreCase(string)) continue;
                nhz nhz2 = (nhz)entry.getValue();
                float f = ((Float)nhz2.bszv).floatValue();
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("|" + string + ":" + f + ":" + String.valueOf(0));
                    continue;
                }
                stringBuffer.append(string + ":" + f + ":" + String.valueOf(0));
            }
        }
        return stringBuffer.toString();
    }

    private void adm(boolean bl) {
        if (this.bci() != 13) {
            return;
        }
        String string = this.adl(!bl);
        int n = bl ? 1 : 0;
        String string2 = "Insert Into meditation_player(GameID,WorldID,CharacterID,CurrentMeditationPoints,SkillProgressList,OfflineSkillingEnabled,ContinueSkilling) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + this.dzm + ",'" + string + "'," + (this.dzo ? 1 : 0) + "," + (this.dzn ? 1 : 0) + ") On Duplicate Key Update CurrentMeditationPoints=" + this.dzm + ",SkillProgressList='" + string + "',OfflineSkillingEnabled=" + (this.dzo ? 1 : 0) + ",ContinueSkilling=" + (this.dzn ? 1 : 0);
        this.aab(string2, n, "Darkfall");
        this.aaa(dza, null, 0.0f, 0.0f, string);
    }

    private void aab(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void bck() {
        Object object;
        if (this.bci() != 13) {
            return;
        }
        if (this.dzv != null) {
            switch (this.dzv.bcy()) {
                case 0: {
                    Object object2;
                    if (this.dzl.axn() == null || (object2 = this.dzl.axn().bzj(this.dzv.bcx())) == null) break;
                    float f = ((dhf)object2).cce();
                    if (f < this.dzv.bcw()) {
                        object = new nly(SFSkillConstants.bwo(this.dzv.bcx()));
                        this.dzl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, new nlg[]{object});
                        if (object2 instanceof dhe) {
                            ((dhe)object2).aks(this.dzv.bcw());
                            break;
                        }
                        if (!(object2 instanceof djq)) break;
                        ((djq)object2).ama(this.dzv.bcw());
                        break;
                    }
                    if (!(f > this.dzv.bcw())) break;
                    this.dzv.abe(f);
                    assert (false) : "Current skill level : " + f + " for skill : " + this.dzv.bcz() + " is higher than the one system calculated : " + this.dzv.bcw();
                    break;
                }
                case 1: {
                    Object object2;
                    if (this.dzl.axp() == null || (object2 = this.dzl.axp().acx(this.dzv.bcx())) == null || !(object2 instanceof afu)) break;
                    float f = ((afu)object2).aon();
                    if (f < this.dzv.bcw()) {
                        object = new nly(SFAttributeTypes.adx(this.dzv.bcx()));
                        this.dzl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_ATTRIBUTE_MEDITATION_PROGRESS, new nlg[]{object});
                        this.dzl.axi().gvz().aac(this.dzv.bcx(), this.dzv.bcw());
                        break;
                    }
                    if (!(f > this.dzv.bcw())) break;
                    this.dzv.abe(f);
                    assert (false) : "Current skill level : " + f + " for skill : " + this.dzv.bcz() + " is higher than the one system calculated : " + this.dzv.bcw();
                    break;
                }
            }
        }
        block8: for (Map.Entry entry : this.dzq.entrySet()) {
            object = (String)entry.getKey();
            SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)dzz.get(object);
            if (sFMeditationInfo == null) {
                assert (false) : "ResourceName :" + (String)object + " is not a meditation object.";
                continue;
            }
            float f = sFMeditationInfo.getMaxLevel();
            nhz nhz2 = (nhz)entry.getValue();
            float f2 = nhd.aax(((Float)nhz2.bszv).floatValue(), 1.0f, f);
            int n = sFMeditationInfo.getMeditationType();
            int n2 = sFMeditationInfo.getResourceType();
            if (this.dzv != null && this.dzv.bcx() == n2) continue;
            switch (n) {
                case 0: {
                    nly nly2;
                    if (this.dzl.axn() == null) break;
                    Object object3 = this.dzl.axn().bzj(n2);
                    if (object3 == null) continue block8;
                    float f3 = ((dhf)object3).cce();
                    if (f3 < f2) {
                        nly2 = new nly(SFSkillConstants.bwo(n2));
                        this.dzl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, nly2);
                        if (object3 instanceof dhe) {
                            ((dhe)object3).aks(f2);
                            break;
                        }
                        if (!(object3 instanceof djq)) continue block8;
                        ((djq)object3).ama(f2);
                        break;
                    }
                    if (!(f3 > f2)) continue block8;
                    nhz2.bszv = Float.valueOf(f2);
                    assert (false) : "Current skill level : " + f3 + " for skill : " + (String)object + " is higher than the one system calculated : " + f2;
                    continue block8;
                }
                case 1: {
                    nly nly2;
                    Object object3;
                    if (this.dzl.axp() == null || (object3 = this.dzl.axp().acx(n2)) == null || !(object3 instanceof afu)) break;
                    float f3 = ((afu)object3).aon();
                    if (f3 < f2) {
                        nly2 = new nly(SFAttributeTypes.adx(n2));
                        this.dzl.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, nly2);
                        this.dzl.axi().gvz().aac(n2, f2);
                        break;
                    }
                    if (!(f3 > f2)) break;
                    nhz2.bszv = Float.valueOf(f2);
                    assert (false) : "Current level : " + f3 + " for Attribute : " + ((afm)object3).anh() + " is higher than the one system calculated : " + f2;
                    break;
                }
            }
        }
    }

    private void aaa(gjx gjx2) {
        Object object;
        int n = this.bci();
        if (n != 13) {
            gjy gjy2 = (gjy)this.MessageDelegator.aap(27396, this.getGUID(), gjx2.aej());
            this.MessageDelegator.aab(gjx2, gjy2);
            gjy2.agn = n;
            this.MessageDelegator.abd(gjy2);
            return;
        }
        int n2 = gjx2.aft;
        switch (n2) {
            case 1: {
                if (this.dzv == null) {
                    n = 15;
                    break;
                }
                if (this.dzl.awu()) {
                    this.aaa(true, false, true);
                } else if (this.dzl.aww() || this.dzl.awv()) {
                    this.aaa(false, false, false);
                    if (this.dzv != null && this.dzv.bcw() > this.dzv.bdb()) {
                        object = new nhz(Float.valueOf(this.dzv.bcw()), Boolean.FALSE);
                        this.dzq.put(this.dzv.bcz(), object);
                    }
                }
                this.aaa(dzc, null, 0.0f, 0.0f, null);
                this.dzv = null;
                this.dzu = 0.0f;
                n = 13;
                break;
            }
            case 2: {
                boolean bl = this.dzo != gjx2.ajgb && this.dzo;
                this.dzo = gjx2.ajgb;
                this.dzn = gjx2.eaz;
                int n3 = gjx2.nxt;
                if (n3 != -1) {
                    int n4 = this.ahc(n3);
                    if (n4 == -1) {
                        n = 4;
                        break;
                    }
                    if (this.dzv == null) {
                        n = this.aas(n4, n3);
                        break;
                    }
                    if (this.dzv.bcx() != n3) {
                        if (this.dzl.awu()) {
                            this.aaa(true, false, true);
                        } else if (this.dzl.aww() || this.dzl.awv()) {
                            this.aaa(false, false, false);
                            if (this.dzv != null && this.dzv.bcw() > this.dzv.bdb()) {
                                nhz nhz2 = new nhz(Float.valueOf(this.dzv.bcw()), Boolean.FALSE);
                                this.dzq.put(this.dzv.bcz(), nhz2);
                            }
                        }
                        n = this.aas(n4, n3);
                        break;
                    }
                    n = 16;
                } else if (bl && this.dzv != null) {
                    if (this.dzl.awu()) {
                        this.aaa(true, true, true);
                    } else if (this.dzl.aww() || this.dzl.awv()) {
                        this.aaa(false, true, false);
                        if (this.dzv != null && this.dzv.bcw() > this.dzv.bdb()) {
                            nhz nhz3 = new nhz(Float.valueOf(this.dzv.bcw()), Boolean.FALSE);
                            this.dzq.put(this.dzv.bcz(), nhz3);
                        }
                    }
                    this.aaa(dzh, null, 0.0f, 0.0f, null);
                }
                if (n != -1) break;
                n = 13;
                break;
            }
            case 3: {
                object = this.dzl.azy();
                if (object == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Player state not valid:" + this.dzl.awu());
                    n = 11;
                    break;
                }
                if (gjx2.MeditationPoints <= 0 || this.dzm + (float)gjx2.MeditationPoints > 500000.0f) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() MeditationPoints=" + (this.dzm + (float)gjx2.MeditationPoints) + " exceed the maximum points :500000");
                    n = 9;
                    break;
                }
                if (this.dzl.bas() && this.dzm + (float)gjx2.MeditationPoints > 100000.0f) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() MeditationPoints=" + (this.dzm + (float)gjx2.MeditationPoints) + " exceed the maximum points for trial accounts :100000");
                    n = 18;
                    break;
                }
                int n5 = 2 * gjx2.MeditationPoints;
                if (!((cfd)object).bcz(n5)) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Not enough gold in wallet :" + ((cff)object).ftq() + " while the cost is :" + n5);
                    n = 10;
                    break;
                }
                boolean bl = ((cff)object).bda(n5);
                if (!bl) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [Removal Failed] Not enough gold in bank :" + ((cff)object).ftq() + " while the cost is :" + n5);
                    n = 10;
                    break;
                }
                this.aaa(dzd, null, 0.0f, this.dzm + (float)gjx2.MeditationPoints, null);
                this.dzm += (float)gjx2.MeditationPoints;
                this.adm(false);
                if (!this.dzl.awu()) break;
                giu giu2 = (giu)this.MessageDelegator.aap(7185, this.dzl.getGUID(), net.tzr);
                giu2.dfe = this.dzl.getGUID().getObjectSpaceGUID();
                giu2.ajes = true;
                this.MessageDelegator.abc(giu2);
                break;
            }
            case 4: {
                if (gjx2.MeditationPoints <= 0 || this.dzm + (float)gjx2.MeditationPoints > 500000.0f) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [EARNED] MeditationPoints=" + (this.dzm + (float)gjx2.MeditationPoints) + " exceed the maximum points :500000");
                    return;
                }
                this.aaa(dzi, null, 0.0f, this.dzm + (float)gjx2.MeditationPoints, null);
                this.dzm += (float)gjx2.MeditationPoints;
                return;
            }
            case 5: {
                if (gjx2.MeditationPoints <= 0) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [EARNED] MeditationPoints=" + gjx2.MeditationPoints + " is equal or lesser than zero");
                    return;
                }
                if (this.dzl.bas() && this.dzm + (float)gjx2.MeditationPoints > 100000.0f) {
                    n = 18;
                    if (!(this.dzm < 100000.0f)) break;
                    this.dzm = 100000.0f;
                    break;
                }
                if (this.dzm + (float)gjx2.MeditationPoints >= 500000.0f) {
                    this.aaa(dzi, null, 0.0f, 500000.0f, null);
                    this.dzm = 500000.0f;
                } else {
                    this.aaa(dzi, null, 0.0f, this.dzm + (float)gjx2.MeditationPoints, null);
                    this.dzm += (float)gjx2.MeditationPoints;
                }
                return;
            }
        }
        object = (gjy)this.MessageDelegator.aap(27396, this.getGUID(), gjx2.aej());
        this.MessageDelegator.aab(gjx2, (SFMessageBase)object);
        ((gjy)object).agn = n;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(gjt gjt2) {
        Object object;
        Object object2;
        Object object4;
        if (this.bci() != 13) {
            this.aaa(null, null, null, 0L, null, false, null, null, 0L, gjt2.aej());
            return;
        }
        Map map2 = ner.rzk();
        if (this.dzv != null) {
            this.aaa(false, true, true);
            if (this.dzv != null) {
                object4 = this.aat(this.dzv.bcy(), this.dzv.bcx());
                if (object4 == null) {
                    assert (false) : "CAN NOT HAPPEN : Player does not have meditation object with name :" + this.dzv.bcz();
                    this.aaa(null, null, null, 0L, null, false, null, null, 0L, gjt2.aej());
                    return;
                }
                if (this.dzl.awu()) {
                    this.dzv.abe(((aiz)object4).bcw());
                }
                map2.put(this.dzv.bcx(), this.dzv);
            }
        }
        for (Map.Entry object32 : dzz.entrySet()) {
            Object n;
            int fArray;
            object2 = (String)object32.getKey();
            object = (SFMeditationInfo)object32.getValue();
            int lArray = ((SFMeditationInfo)object).getMeditationType();
            aiz bl = this.aat(lArray, fArray = ((SFMeditationInfo)object).getResourceType());
            if (bl != null) {
                float cea2;
                n = (nhz)this.dzq.get(object2);
                float f = cea2 = this.dzl.awu() || n == null ? bl.bcw() : ((Float)((nhz)n).bszv).floatValue();
                if (map2.containsKey(fArray)) continue;
                bl.abe(cea2);
                map2.put(bl.bcx(), bl);
                continue;
            }
            if (map2.containsKey(fArray)) continue;
            n = new aiz(lArray, fArray, -1.0f);
            map2.put(fArray, n);
        }
        object4 = new int[map2.size()];
        float[] fArray = new float[map2.size()];
        object2 = new boolean[map2.size()];
        object = new long[map2.size()];
        long[] lArray = new long[]{0L, 0L, 0L, 0L};
        float[] fArray2 = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        boolean bl = false;
        int n = 0;
        for (aiz l : map2.values()) {
            int n2 = l.bcx();
            String l2 = l.bcz();
            float f = l.bcw();
            boolean bl2 = this.dzv != null && l.bcx() == this.dzv.bcx();
            SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)dzz.get(l2);
            if (sFMeditationInfo == null) {
                assert (false) : "CAN NOT HAPPEN : No meditation object for ResourceType:" + n2;
                continue;
            }
            if (f < 0.0f) {
                object4[n] = n2;
                fArray[n] = -1.0f;
                object2[n] = false;
                object[n] = 0L;
                ++n;
                continue;
            }
            float f2 = 1.0f;
            float f3 = l.bcv() ? 1.0f : 1.0f;
            float f4 = l.bcv() ? 1.0f : 0.5f;
            float f5 = sFMeditationInfo.getAdvancementRate();
            float f6 = dzx.aaa(f4, f3, f5, f, sFMeditationInfo.getMaxLevel(), this.dzl.bas());
            float f7 = f6 * sFMeditationInfo.getMeditationPoints() / f2;
            if (bl2) {
                float f8;
                if (l.bcw() < 25.0f) {
                    f8 = dzx.aaa(f4, f3, f5, f, 25.0f, this.dzl.bas());
                    lArray[0] = (long)Math.ceil(f8 / (sFMeditationInfo.getTicksPerMinute() * f2) * 60.0f - this.dzu / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                    fArray2[0] = f8;
                }
                if (l.bcw() < 50.0f) {
                    f8 = dzx.aaa(f4, f3, f5, f, 50.0f, this.dzl.bas());
                    lArray[1] = (long)Math.ceil(f8 / (sFMeditationInfo.getTicksPerMinute() * f2) * 60.0f - this.dzu / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                    fArray2[1] = f8;
                }
                if (l.bcw() < 75.0f) {
                    f8 = dzx.aaa(f4, f3, f5, f, 75.0f, this.dzl.bas());
                    lArray[2] = (long)Math.ceil(f8 / (sFMeditationInfo.getTicksPerMinute() * f2) * 60.0f - this.dzu / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                    fArray2[2] = f8;
                }
                lArray[3] = (long)Math.ceil(f6 / (sFMeditationInfo.getTicksPerMinute() * f2) * 60.0f - this.dzu / sFMeditationInfo.getTicksPerMinute() * 60.0f);
                fArray2[3] = f6;
                bl = this.dzm >= sFMeditationInfo.getMeditationPoints();
            }
            object4[n] = n2;
            fArray[n] = f;
            object2[n] = bl2;
            object[n] = (long)Math.ceil(f7);
            ++n;
        }
        if (this.dzl == null || this.dzl.axi() == null || this.dzl.axi().haj() == null || ((cdx)this.dzl.axi().haj()).fmk() == null) {
            return;
        }
        cea cea2 = ((cdx)this.dzl.axi().haj()).fmk();
        long l = cea2 == null ? 0L : (long)cea2.bck(SFResourceConstants.ukv);
        long l2 = (long)Math.ceil(this.dzm);
        this.aaa((int[])object4, fArray, (boolean[])object2, l2, (long[])object, bl, lArray, fArray2, l, gjt2.aej());
    }

    private void aaa(int[] nArray, float[] fArray, boolean[] blArray, long l, long[] lArray, boolean bl, long[] lArray2, float[] fArray2, long l2, SFGUID sFGUID) {
        gju gju2 = (gju)this.MessageDelegator.aap(27394, this.getGUID(), sFGUID);
        gju2.pil = nArray;
        gju2.pim = fArray;
        gju2.pin = blArray;
        gju2.pip = l;
        gju2.pio = lArray;
        gju2.Enabled = bl;
        gju2.pir = this.dzo;
        gju2.pis = this.dzn;
        gju2.pit = this.dzl.bas();
        gju2.piu = lArray2;
        gju2.ajga = fArray2;
        gju2.piq = l2;
        this.MessageDelegator.abd(gju2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7221: {
                this.aaa((gig)sFMessageBase);
                break;
            }
            case 27395: {
                this.aaa((gjx)sFMessageBase);
                break;
            }
            case 27393: {
                this.aaa((gjt)sFMessageBase);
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
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private aiz aat(int n, int n2) {
        if (!this.dzl.awu() || this.dzl.axi() == null) {
            aiz aiz2 = (aiz)this.dzw.get(n2);
            if (aiz2 != null) {
                return aiz2.bda();
            }
            nhv.aav(5, this.getClass().getSimpleName(), "getPlayerMeditationSkillAttributeInfo() Player :" + String.valueOf(this.dzl.getGUID()) + " in cached map does not have skill/attribute type : " + n2);
            nhv.aav(5, this.getClass().getSimpleName(), "getPlayerMeditationSkillAttributeInfo() Meditation Type Is :" + n);
            return null;
        }
        switch (n) {
            case 0: {
                SFMeditationInfo sFMeditationInfo;
                dhf dhf2;
                Map map2 = this.dzl.axo();
                if (map2 == null || (dhf2 = (dhf)map2.get(n2)) == null || (sFMeditationInfo = (SFMeditationInfo)dzz.get(dhf2.ioq())) == null) break;
                return new aiz(n, n2, dhf2.cce());
            }
            case 1: {
                afm afm2;
                Map map3 = this.dzl.anq();
                if (map3 == null || (afm2 = (afm)map3.get(n2)) == null || !(afm2 instanceof afu)) break;
                afu afu2 = (afu)afm2;
                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)dzz.get(afm2.anh());
                if (sFMeditationInfo == null) break;
                return new aiz(n, n2, afu2.aon());
            }
            default: {
                assert (false) : "No valid entry for Type [" + n + "] And ResourceType [" + n2 + "]";
                break;
            }
        }
        return null;
    }

    private int ahc(int n) {
        afm afm2;
        Object object;
        if (!this.dzl.awu() || this.dzl.axi() == null) {
            aiz aiz2 = (aiz)this.dzw.get(n);
            if (aiz2 == null) {
                return -1;
            }
            return aiz2.bcy();
        }
        Map map2 = this.dzl.axo();
        if (map2 != null && (object = (dhf)map2.get(n)) != null) {
            return 0;
        }
        object = this.dzl.anq();
        if (object != null && (afm2 = (afm)object.get(n)) != null) {
            return 1;
        }
        return -1;
    }

    private void aaa(String object, String string, float f, float f2, String string2) {
        String string3;
        Object object2;
        if (this.bci() != 13) {
            return;
        }
        if (((String)object).equals(dze)) {
            object = "'" + (String)object + "'";
            String string4 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + ",'" + string2 + "'," + this.dzm + ")";
            this.aab(string4, 0, "Darkfall");
            return;
        }
        if (((String)object).equals(dzf)) {
            object = "'" + (String)object + "'";
            Object object3 = "''";
            if (this.dzv != null) {
                object3 = "'" + this.dzv.bcz() + ":" + this.dzv.bcw() + "'";
            }
            String string5 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object3 + "," + this.dzm + ")";
            this.aab(string5, 0, "Darkfall");
            return;
        }
        if (((String)object).equals(dza)) {
            if (!this.dzl.awu() && this.dzo && this.dzm > 10.0f) {
                object = "'" + (String)object + "'";
                String string6 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + ",'" + string2 + "'," + this.dzm + ")";
                this.aab(string6, 0, "Darkfall");
            }
            return;
        }
        if (((String)object).equals(dzb)) {
            object = "'" + (String)object + "'";
            Object object4 = "''";
            if (this.dzv != null) {
                object4 = "'" + this.dzv.bcz() + ":" + this.dzv.bcw() + "'";
            }
            Object object5 = "";
            if (string != null) {
                object5 = "'" + string + ":" + f + "'";
            }
            String string7 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object4 + "," + (String)object5 + "," + this.dzm + ")";
            this.aab(string7, 0, "Darkfall");
            return;
        }
        if (((String)object).equals(dzg)) {
            object = "'" + (String)object + "'";
            Object object6 = "''";
            if (this.dzv != null) {
                object6 = "'" + this.dzv.bcz() + ":" + this.dzv.bcw() + "'";
            }
            Object object7 = "";
            if (string != null) {
                object7 = "'" + string + ":" + f + "'";
            }
            String string8 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object6 + "," + (String)object7 + "," + this.dzm + ")";
            this.aab(string8, 0, "Darkfall");
            return;
        }
        if (((String)object).equals(dzh)) {
            object = "'" + (String)object + "'";
            object2 = "''";
            if (this.dzv != null) {
                object2 = "'" + this.dzv.bcz() + ":" + this.dzv.bcw() + "'";
            }
            string3 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object2 + "," + this.dzm + ")";
            this.aab(string3, 0, "Darkfall");
        }
        if (((String)object).equals(dzc)) {
            object = "'" + (String)object + "'";
            object2 = "''";
            if (this.dzv != null) {
                object2 = "'" + this.dzv.bcz() + ":" + this.dzv.bcw() + "'";
            }
            string3 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object2 + "," + this.dzm + ")";
            this.aab(string3, 0, "Darkfall");
            return;
        }
        if (((String)object).equals(dzd) || ((String)object).equals(dzi)) {
            object = "'" + (String)object + "'";
            object2 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentPoints,NewPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.dzl.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + this.dzm + "," + f2 + ")";
            this.aab((String)object2, 0, "Darkfall");
            return;
        }
    }

    public final float bcl() {
        return this.dzm;
    }

    public final boolean bcm() {
        return this.dzn;
    }

    public final boolean bcn() {
        return this.dzo;
    }
}

