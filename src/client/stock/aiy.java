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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class aiy
extends cgf {
    private static final String ead = "StateSaved";
    private static final String eae = "SkillChanged";
    private static final String eaf = "SkillRemoved";
    private static final String eag = "PointsBought";
    private static final String eah = "PlayerOnline";
    private static final String eai = "PlayerOffline";
    private static final String eaj = "SkillLevelAdjusted";
    private static final String eak = "SkillFreezed";
    private static final int eal = 0;
    private static final int eam = 1;
    private static final int ean = 2;
    private static final int eao = 0;
    private static final int eap = 1;
    private static final int eaq = 2;
    private static final int ear = 3;
    private static final int eas = 4;
    private final aiq eat;
    private static final dhj eau = new dhj(true);
    private static final dhr eav = new dhr();
    private static final Map eaw = SFGamelogicInfo.sen();
    private Map eax = ner.rzk();
    private final Random eay = new Random();
    private float dzm = 0.0f;
    private boolean eaz = false;
    private Map eba = ner.rzk();
    private boolean ebb = false;
    private boolean dzp = true;
    private dhf ebc = null;
    private double dzr = 0.0;
    private boolean dzs = false;
    private boolean dzt = false;
    private float dzu = 0.0f;

    public aiy(aiq aiq2) {
        this.eat = aiq2;
    }

    public void bco() {
        String string = "Call getMeditationPlayerInfo(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + ")";
        this.aab(string, 0, "Darkfall_Read");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.eat.awb());
            this.dzp = false;
            assert (false);
            return;
        }
        if (noo2.lrj() != 0) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage()  Result NULL, Meditation will be disabled for player : " + this.eat.awb());
            this.dzp = false;
            assert (false);
            return;
        }
        if (man2.qqw() == 1 || man2.qqw() == 2) {
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length != 1 || nopArray[0] == null) {
            this.dzp = false;
            assert (false);
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null) {
            this.dzp = false;
            assert (false);
            return;
        }
        block9: for (int i = 0; i < nojArray.length; ++i) {
            try {
                switch (i) {
                    case 0: {
                        if (nojArray[i].sqi()) {
                            this.dzm = 0.0f;
                            continue block9;
                        }
                        this.dzm = Float.valueOf(nojArray[i].toString()).floatValue();
                        continue block9;
                    }
                    case 1: {
                        if (nojArray[i].sqi()) continue block9;
                        String string = nojArray[i].toString();
                        if (string.length() <= 0) break;
                        StringTokenizer stringTokenizer = new StringTokenizer(string, "|");
                        while (stringTokenizer.hasMoreTokens()) {
                            int n;
                            String string2;
                            SFSkillMeditationInfo sFSkillMeditationInfo;
                            String string3 = stringTokenizer.nextToken();
                            String[] stringArray = string3.split(":");
                            if (stringArray.length != 3 || stringArray[0] == null || stringArray[1] == null || stringArray[2] == null || (sFSkillMeditationInfo = (SFSkillMeditationInfo)eaw.get(string2 = stringArray[0])) == null || (n = SFGamelogicInfo.sbz().arm(string2)) == -1) continue;
                            Float f = Float.valueOf(stringArray[1]);
                            Boolean bl = stringArray[2].equals("1");
                            this.eba.put(string2, new nhz(f, bl));
                        }
                        continue block9;
                    }
                    case 2: {
                        if (nojArray[i].sqi()) {
                            this.ebb = false;
                            continue block9;
                        }
                        this.ebb = nojArray[i].toString().equals("1");
                        continue block9;
                    }
                    case 3: {
                        if (nojArray[i].sqi()) {
                            this.eaz = false;
                            continue block9;
                        }
                        this.eaz = nojArray[i].toString().equals("1");
                        continue block9;
                    }
                    case 4: {
                        if (nojArray[i].sqi()) {
                            this.dzs = false;
                            assert (false);
                            continue block9;
                        }
                        this.dzs = nojArray[i].toString().equals("1");
                    }
                }
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleSqlResultMessage() NumberFormatException For Field : " + String.valueOf(nojArray[i]));
            }
        }
        if (!this.dzs) {
            this.dzp = false;
            return;
        }
        if (this.eat.bas()) {
            // empty if block
        }
        gif gif2 = (gif)this.MessageDelegator.aap(7220, this.getGUID(), net.tzr);
        gif2.dfe = this.eat.getGUID().getObjectSpaceGUID();
        gif2.fnr = 1;
        this.MessageDelegator.abd(gif2);
    }

    private void aaa(gig gig2) {
        if (this.eat.awu()) {
            return;
        }
        if (!gig2.agf) {
            nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Request failed. Meditation system will stay disabled for player :" + this.eat.awb());
            this.dzp = false;
            return;
        }
        mbi mbi2 = gig2.ajdd;
        if (mbi2 != null && mbi2.xqc != null && mbi2.bjbo != null && mbi2.xqc.length != 0 && mbi2.bjbo.length != 0) {
            Object object = mbi2.xqc;
            float[] object2 = mbi2.bjbo;
            for (int i = 0; i < ((Object)object).length; ++i) {
                dhf f2;
                Object object3 = object[i];
                String string = SFGamelogicInfo.sbz().dww((int)object3);
                if (!eaw.containsKey(string) || (f2 = eau.bxw((int)object3)) == null) continue;
                dhf dhf2 = f2.ion();
                dhf2.aku(object2[i]);
                this.eax.put(f2.aod(), dhf2);
            }
        }
        this.dzt = true;
        for (Map.Entry entry : this.eba.entrySet()) {
            float f;
            String string = (String)entry.getKey();
            nhz nhz2 = (nhz)entry.getValue();
            boolean bl = (Boolean)nhz2.bszw;
            if (!bl) continue;
            if (this.ebc == null) {
                int n = SFGamelogicInfo.sbz().arm(string);
                this.ebc = this.ahd(n);
            }
            if (this.ebc == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Player does not have skill : " + string);
                return;
            }
            float f2 = this.ebc.cce();
            if (f2 <= (f = nhd.aax(((Float)nhz2.bszv).floatValue(), 1.0f, 100.0f))) {
                this.ebc.aku(f);
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "handlePersistenceManagerOfflineCharacterDataResponseMessage() Skill Level: " + this.ebc.cce() + " for skill :" + string + " is higher than the stored one in the db");
                nhz2.bszv = Float.valueOf(f2);
            }
            if (this.ebc.cce() >= 100.0f) {
                this.ebc = null;
                this.dzu = 0.0f;
            }
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
    }

    public void adk(boolean bl) {
        if (bl) {
            this.dzt = true;
            this.eax.clear();
            this.aae(true, false);
            this.aaa(eah, null, 0.0f, 0.0f, this.adn(true));
            this.bcq();
            return;
        }
        this.aaa(eai, null, 0.0f, 0.0f, null);
        this.dzr = this.MessageDelegator.fcs().TotalTime;
    }

    public void bch() {
        assert (this.eat.axi() != null);
        assert (this.eat.axi().hbg() != null);
        if (this.eat.axi() != null && this.eat.axi().hgt()) {
            this.dzt = false;
            return;
        }
        if (this.eat.axi() != null && this.eat.axi().hbg() != null) {
            Map map2 = this.eat.axi().hbg().itf();
            for (dhf dhf2 : map2.values()) {
                if (!eaw.containsKey(dhf2.getSkillName())) continue;
                this.eax.put(dhf2.aod(), dhf2.ion());
                if (this.ebc == null || this.ebc.aod() != dhf2.aod()) continue;
                this.ebc.aku(dhf2.cce());
            }
        }
    }

    private int bci() {
        if (this.eat.axi() != null && this.eat.axi().hgt()) {
            return 17;
        }
        if (!this.dzt) {
            return 1;
        }
        if (!this.dzs) {
            return 14;
        }
        if (this.eat.bas()) {
            // empty if block
        }
        if (!this.dzp) {
            return 0;
        }
        return 13;
    }

    public void baq() {
        if (this.bci() != 13) {
            return;
        }
        if (this.eat.awu()) {
            this.eba.clear();
            this.adm(true);
            return;
        }
        this.aae(false, true);
        this.adm(false);
    }

    private void aae(boolean bl, boolean bl2) {
        if (this.bci() != 13) {
            return;
        }
        if (!this.ebb) {
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        if (this.ebc == null) {
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)eaw.get(this.ebc.getSkillName());
        if (sFSkillMeditationInfo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "calculateXPGained() Skill : " + this.ebc.getSkillName() + " is not a meditation skill.");
            assert (false);
            this.ebc = null;
            this.dzu = 0.0f;
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        if (!(this.eat.aww() || this.eat.awv() || bl)) {
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        dhf dhf2 = this.ahd(this.ebc.aod());
        if (dhf2 != null && dhf2.cce() >= sFSkillMeditationInfo.getMaxLevel()) {
            if (bl2) {
                this.bcp();
            } else {
                this.ebc = null;
                this.dzu = 0.0f;
            }
        }
        if (this.ebc == null) {
            this.dzr = this.MessageDelegator.fcs().TotalTime;
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        double d2 = SFGameTime.getNumberOfMinutesDouble(d) - SFGameTime.getNumberOfMinutesDouble(this.dzr);
        if (d2 > amr.fdd) {
            d2 = amr.fdd;
        }
        this.dzu += sFSkillMeditationInfo.getTicksPerMinute() * (float)d2;
        int n = 0;
        if (this.dzu >= 1.0f) {
            n = (int)Math.floor(this.dzu);
            this.dzu -= (float)((int)Math.floor(this.dzu));
        }
        float f = sFSkillMeditationInfo.getSkillMeditationPoints();
        float f2 = (double)sFSkillMeditationInfo.getAdvancementRate() == 0.0 ? this.ebc.getAdvancementRate() : sFSkillMeditationInfo.getAdvancementRate();
        for (int i = 0; i < n; ++i) {
            if (this.ebc.cce() < sFSkillMeditationInfo.getMaxLevel()) {
                if (this.dzm < f) {
                    this.dzr = this.MessageDelegator.fcs().TotalTime;
                    return;
                }
                this.dzm -= f;
                float f3 = this.ebc.cce();
                float f4 = eav.aab(f3, f2, 1.0f, SFSkillConstants.bwy(this.ebc.aod()), false, this.eat.bas());
                float f5 = nhd.aax(f3 + f4, 1.0f, 100.0f);
                this.ebc.aku(f5);
            }
            if (!(this.ebc.cce() >= sFSkillMeditationInfo.getMaxLevel())) continue;
            nhz nhz2 = new nhz(Float.valueOf(this.ebc.cce()), Boolean.FALSE);
            this.eba.put(this.ebc.getSkillName(), nhz2);
            if (bl2) {
                this.bcp();
                break;
            }
            this.ebc = null;
            this.dzu = 0.0f;
            break;
        }
        this.dzr = this.MessageDelegator.fcs().TotalTime;
    }

    private void bcp() {
        if (this.bci() != 13) {
            this.ebc = null;
            this.dzu = 0.0f;
            return;
        }
        if (this.eaz) {
            String string;
            int n;
            ArrayList arrayList = ner.rzj();
            for (Map.Entry object2 : eaw.entrySet()) {
                nhz nhz2;
                SFSkillMeditationInfo n2 = (SFSkillMeditationInfo)object2.getValue();
                int n3 = SFGamelogicInfo.sbz().arm(n2.getSkillResourceName());
                dhf dhf2 = this.ahd(n3);
                if (dhf2 == null || dhf2.cce() >= n2.getMaxLevel() || n2.getSkillMeditationPoints() > this.dzm || (nhz2 = (nhz)this.eba.get(n2.getSkillResourceName())) != null && ((Float)nhz2.bszv).floatValue() >= n2.getMaxLevel() || this.ebc != null && this.ebc.getSkillName().equals(n2.getSkillResourceName())) continue;
                arrayList.add(n2.getSkillResourceName());
            }
            if (arrayList.isEmpty()) {
                this.ebc = null;
                this.dzu = 0.0f;
                return;
            }
            int n3 = this.eay.nextInt(arrayList.size());
            if (n3 >= arrayList.size()) {
                --n3;
            }
            if ((n = this.ade(string = (String)arrayList.get(n3))) != 13) {
                nhv.aav(5, this.getClass().getSimpleName(), "setNextSkillForTraining() Changing skill failed. System will be disabled.");
                this.ebc = null;
                this.dzu = 0.0f;
            }
            return;
        }
        this.ebc = null;
        this.dzu = 0.0f;
    }

    private int ade(String string) {
        float f;
        nhz nhz2;
        int n = this.bci();
        if (this.bci() != 13) {
            return n;
        }
        ngx ngx2 = SFGamelogicInfo.sbz().brf(string);
        if (ngx2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining()  Skill : " + string + " is not a valid skill");
            return 2;
        }
        SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)eaw.get(ngx2.getName());
        if (sFSkillMeditationInfo == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining()  Skill : " + string + " is not available for offline training.");
            return 3;
        }
        dhf dhf2 = this.ahd(ngx2.getType());
        if (dhf2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining() : Player does not have Skill : " + ngx2.getName());
            return 4;
        }
        if ((this.eat.aww() || this.eat.awv()) && (nhz2 = (nhz)this.eba.get(dhf2.getSkillName())) != null && (f = ((Float)nhz2.bszv).floatValue()) >= sFSkillMeditationInfo.getMaxLevel()) {
            return 5;
        }
        if (dhf2.cce() >= sFSkillMeditationInfo.getMaxLevel()) {
            nhv.aav(5, this.getClass().getSimpleName(), "SKILL : setMeditationSkillForTraining() Skill : " + string + " is maxed out.");
            return 5;
        }
        this.aaa(eae, dhf2.getSkillName(), dhf2.cce(), 0.0f, null);
        this.ebc = dhf2;
        this.dzu = 0.0f;
        if ((this.eat.aww() || this.eat.awv()) && (nhz2 = (nhz)this.eba.get(this.ebc.getSkillName())) != null) {
            if (this.ebc.cce() < ((Float)nhz2.bszv).floatValue()) {
                f = nhd.aax(((Float)nhz2.bszv).floatValue(), 1.0f, 100.0f);
                this.aaa(eaj, this.ebc.getSkillName(), f, 0.0f, null);
                this.ebc.aku(f);
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "setMeditationSkillForTraining() Skill Level: " + this.ebc.cce() + " for skill :" + this.ebc.getSkillName() + " is higher than the stored one in the db");
            }
        }
        if (this.eat.aww() || this.eat.awv()) {
            this.eba.put(this.ebc.getSkillName(), new nhz(Float.valueOf(this.ebc.cce()), Boolean.TRUE));
        }
        this.dzr = this.MessageDelegator.fcs().TotalTime;
        return 13;
    }

    public final String adn(boolean bl) {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.ebc != null) {
            stringBuffer.append(this.ebc.getSkillName() + ":" + this.ebc.cce() + ":" + String.valueOf(1));
        }
        if (bl && !this.eba.isEmpty()) {
            for (Map.Entry entry : this.eba.entrySet()) {
                String string = (String)entry.getKey();
                if (this.ebc != null && this.ebc.getSkillName().equalsIgnoreCase(string)) continue;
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
        String string = this.adn(!bl);
        int n = bl ? 2 : 1;
        String string2 = "Insert Into meditation_player(GameID,WorldID,CharacterID,CurrentMeditationPoints,SkillProgressList,OfflineSkillingEnabled,ContinueSkilling) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + this.dzm + ",'" + string + "'," + (this.ebb ? 1 : 0) + "," + (this.eaz ? 1 : 0) + ") On Duplicate Key Update CurrentMeditationPoints=" + this.dzm + ",SkillProgressList='" + string + "',OfflineSkillingEnabled=" + (this.ebb ? 1 : 0) + ",ContinueSkilling=" + (this.eaz ? 1 : 0);
        this.aab(string2, n, "Darkfall");
        this.aaa(ead, null, 0.0f, 0.0f, string);
    }

    private void aab(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void bcq() {
        Object object;
        Object object2;
        if (this.bci() != 13) {
            return;
        }
        if (this.ebc != null && (object2 = this.eat.axi().hbg().bzj(this.ebc.aod())) != null) {
            float f = ((dhf)object2).cce();
            if (f < this.ebc.cce()) {
                object = new nly(SFSkillConstants.bwo(this.ebc.aod()));
                this.eat.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, new nlg[]{object});
                ((dhf)object2).aku(this.ebc.cce());
            } else if (f > this.ebc.cce()) {
                this.ebc.aku(f);
                assert (false) : "Current skill level : " + f + " for skill : " + this.ebc.getSkillName() + " is higher than the one system calculated : " + this.ebc.cce();
            }
        }
        for (Map.Entry entry : this.eba.entrySet()) {
            dhf dhf2;
            object = (String)entry.getKey();
            nhz nhz2 = (nhz)entry.getValue();
            float f = nhd.aax(((Float)nhz2.bszv).floatValue(), 1.0f, 100.0f);
            int n = SFGamelogicInfo.sbz().arm((String)object);
            if (n == -1 || this.ebc != null && this.ebc.aod() == n || (dhf2 = this.eat.axi().hbg().bzj(n)) == null) continue;
            float f2 = dhf2.cce();
            if (f2 < f) {
                nly nly2 = new nly(SFSkillConstants.bwo(dhf2.aod()));
                this.eat.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MEDITATION_PROGRESS, nly2);
                dhf2.aku(f);
                continue;
            }
            if (!(f2 > f)) continue;
            nhz2.bszv = Float.valueOf(f);
            assert (false) : "Current skill level : " + f2 + " for skill : " + dhf2.getSkillName() + " is higher than the one system calculated : " + f;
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
                if (this.ebc == null) {
                    n = 15;
                    break;
                }
                if (this.eat.aww() || this.eat.awv()) {
                    this.aae(false, false);
                    if (this.ebc != null) {
                        object = this.ahd(this.ebc.aod());
                        assert (object != null);
                        if (object != null && this.ebc.cce() >= ((dhf)object).cce()) {
                            nhz nhz2 = new nhz(Float.valueOf(this.ebc.cce()), Boolean.FALSE);
                            this.eba.put(this.ebc.getSkillName(), nhz2);
                        }
                    }
                }
                this.aaa(eaf, null, 0.0f, 0.0f, null);
                this.ebc = null;
                this.dzu = 0.0f;
                n = 13;
                break;
            }
            case 2: {
                boolean bl = this.ebb != gjx2.ajgb && this.ebb;
                this.ebb = gjx2.ajgb;
                this.eaz = gjx2.eaz;
                int n3 = gjx2.nxt;
                String string = SFGamelogicInfo.sbz().dww(gjx2.nxt);
                if (string != null) {
                    if (this.ebc == null) {
                        n = this.ade(string);
                        break;
                    }
                    if (this.ebc.aod() != n3) {
                        if (this.eat.aww() || this.eat.awv()) {
                            this.aae(false, false);
                            if (this.ebc != null) {
                                dhf dhf2 = this.ahd(this.ebc.aod());
                                assert (dhf2 != null);
                                if (dhf2 != null && this.ebc.cce() >= dhf2.cce()) {
                                    nhz nhz3 = new nhz(Float.valueOf(this.ebc.cce()), Boolean.FALSE);
                                    this.eba.put(this.ebc.getSkillName(), nhz3);
                                }
                            }
                        }
                        n = this.ade(string);
                        break;
                    }
                    n = 16;
                } else if (bl && this.ebc != null) {
                    if (this.eat.aww() || this.eat.awv()) {
                        this.aae(false, true);
                        if (this.ebc != null) {
                            dhf dhf3 = this.ahd(this.ebc.aod());
                            assert (dhf3 != null);
                            if (dhf3 != null && this.ebc.cce() >= dhf3.cce()) {
                                nhz nhz4 = new nhz(Float.valueOf(this.ebc.cce()), Boolean.FALSE);
                                this.eba.put(this.ebc.getSkillName(), nhz4);
                            }
                        }
                    }
                    this.aaa(eak, null, 0.0f, 0.0f, null);
                }
                if (n != -1) break;
                n = 13;
                break;
            }
            case 3: {
                int n4;
                if (!this.eat.awu() || this.eat.axi() == null || this.eat.axi().hgs() == null || this.eat.axi().hgs().bet() == null || this.eat.axi().hgs().bet().hag() == null || this.eat.axi().hgs().bet().hag().fgb() == null || this.eat.axi().hgs().bet().hag().fgb().fmk() == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Player state not valid:" + this.eat.awu());
                    n = 11;
                    break;
                }
                if (gjx2.MeditationPoints <= 0 || this.dzm + (float)gjx2.MeditationPoints > 500000.0f) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() MeditationPoints=" + (this.dzm + (float)gjx2.MeditationPoints) + " exceed the maximum points :500000");
                    n = 9;
                    break;
                }
                if (this.eat.bas() && this.dzm + (float)gjx2.MeditationPoints > 100000.0f) {
                    n = 18;
                    break;
                }
                object = this.eat.axi().hgs().bet().hag().fgb().fmk();
                int n5 = ((cea)object).bck(SFResourceConstants.ukv);
                if (n5 < (n4 = 2 * gjx2.MeditationPoints)) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() Not enough gold in bank :" + n5 + " while the cost is :" + n4);
                    n = 10;
                    break;
                }
                boolean bl = ((cea)object).acv(SFResourceConstants.ukv, n4);
                if (!bl) {
                    nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationUpdateInfoRequestMessage() [Removal Failed] Not enough gold in bank :" + n5 + " while the cost is :" + n4);
                    n = 10;
                    break;
                }
                this.aaa(eag, null, 0.0f, this.dzm + (float)gjx2.MeditationPoints, null);
                this.dzm += (float)gjx2.MeditationPoints;
                break;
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
        Object object3;
        Object object5;
        if (this.bci() != 13) {
            gju gju2 = (gju)this.MessageDelegator.aap(27394, this.getGUID(), gjt2.aej());
            gju2.pil = null;
            gju2.pim = null;
            gju2.pin = null;
            gju2.pip = 0L;
            gju2.pio = null;
            gju2.Enabled = false;
            gju2.pir = this.ebb;
            gju2.pis = this.eaz;
            gju2.pit = this.eat.bas();
            gju2.piu = null;
            this.MessageDelegator.aab(gjt2, gju2);
            this.MessageDelegator.abd(gju2);
            return;
        }
        this.aae(false, true);
        boolean bl = false;
        Map map2 = ner.rzk();
        if (this.ebc != null) {
            object5 = this.ahd(this.ebc.aod());
            assert (object5 != null);
            if (object5 != null) {
                if (this.eat.awu()) {
                    this.ebc.aku(((dhf)object5).cce());
                }
                map2.put(this.ebc.aod(), new nlc(Float.valueOf(this.ebc.cce()), Boolean.TRUE, Boolean.TRUE));
            }
        }
        for (Map.Entry object42 : eaw.entrySet()) {
            boolean l2;
            object3 = (String)object42.getKey();
            int lArray = SFGamelogicInfo.sbz().arm((String)object3);
            assert (lArray != -1) : "SkillName :" + (String)object3;
            if (lArray == -1 || (object2 = (Object)this.ahd(lArray)) == null) continue;
            nhz l = (nhz)this.eba.get(object3);
            float f = this.eat.awu() || l == null ? ((dhf)object2).cce() : ((Float)l.bszv).floatValue();
            boolean bl2 = l2 = l != null && (this.eat.aww() || this.eat.awv());
            if (map2.containsKey(lArray)) continue;
            map2.put(lArray, new nlc(Float.valueOf(f), Boolean.FALSE, l2));
        }
        object5 = new int[map2.size()];
        float[] fArray = new float[map2.size()];
        object3 = new boolean[map2.size()];
        long[] lArray = new long[map2.size()];
        object2 = new boolean[map2.size()];
        long l = 0L;
        long l2 = 0L;
        long l3 = 0L;
        long l4 = 0L;
        long l5 = -1L;
        int n = 0;
        for (Map.Entry entry : map2.entrySet()) {
            int n2 = (Integer)entry.getKey();
            String string = SFGamelogicInfo.sbz().dww(n2);
            float f = ((Float)((nlc)entry.getValue()).bszv).floatValue();
            boolean bl3 = (Boolean)((nlc)entry.getValue()).bszw;
            boolean bl4 = (Boolean)((nlc)entry.getValue()).bszx;
            SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)eaw.get(string);
            dhf dhf2 = this.ahd(n2);
            if (dhf2 != null) {
                float f2 = (double)sFSkillMeditationInfo.getAdvancementRate() == 0.0 ? dhf2.getAdvancementRate() : sFSkillMeditationInfo.getAdvancementRate();
                float f3 = eav.aaa(0.5f, 1.0f, f2, f, sFSkillMeditationInfo.getMaxLevel(), this.eat.bas());
                float f4 = f3 * sFSkillMeditationInfo.getSkillMeditationPoints();
                if (bl3) {
                    float f5;
                    if (dhf2.cce() < 25.0f) {
                        f5 = eav.aaa(0.5f, 1.0f, f2, f, 25.0f, this.eat.bas());
                        l = (long)Math.ceil(f5 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.dzu / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    }
                    if (dhf2.cce() < 50.0f) {
                        f5 = eav.aaa(0.5f, 1.0f, f2, f, 50.0f, this.eat.bas());
                        l2 = (long)Math.ceil(f5 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.dzu / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    }
                    if (dhf2.cce() < 75.0f) {
                        f5 = eav.aaa(0.5f, 1.0f, f2, f, 75.0f, this.eat.bas());
                        l3 = (long)Math.ceil(f5 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.dzu / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    }
                    l4 = (long)Math.ceil(f3 / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f - this.dzu / sFSkillMeditationInfo.getTicksPerMinute() * 60.0f);
                    bl = this.dzm >= sFSkillMeditationInfo.getSkillMeditationPoints() && (this.eat.aww() || this.eat.awv());
                }
                object5[n] = n2;
                fArray[n] = f;
                object3[n] = bl3;
                lArray[n] = (long)f4;
                object2[n] = bl4;
                ++n;
                continue;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "handlePlayerMeditationInfoRequestMessage() Player does not have Skill : " + string);
            assert (false);
        }
        if (this.eat.awu() && this.eat.axi() != null && this.eat.axi().hgs() != null && this.eat.axi().hgs().bet() != null && this.eat.axi().hgs().bet().hag() != null && this.eat.axi().hgs().bet().hag().fgb() != null && this.eat.axi().hgs().bet().hag().fgb().fmk() != null) {
            object = this.eat.axi().hgs().bet().hag().fgb().fmk();
            l5 = ((cea)object).bck(SFResourceConstants.ukv);
        }
        object = (gju)this.MessageDelegator.aap(27394, this.getGUID(), gjt2.aej());
        ((gju)object).pil = (int[])object5;
        ((gju)object).pim = fArray;
        ((gju)object).pin = (boolean[])object3;
        ((gju)object).pio = lArray;
        ((gju)object).pip = (long)Math.ceil(this.dzm);
        ((gju)object).Enabled = bl;
        ((gju)object).pir = this.ebb;
        ((gju)object).pis = this.eaz;
        ((gju)object).pit = this.eat.bas();
        ((gju)object).piu = new long[]{l, l2, l3, l4};
        ((gju)object).piq = l5;
        this.MessageDelegator.aab(gjt2, (SFMessageBase)object);
        this.MessageDelegator.abd((SFMessageBase)object);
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

    private dhf ahd(int n) {
        if (this.eat.awu() && this.eat.axi() != null && this.eat.axi().hbg() != null) {
            Map map2 = this.eat.axi().hbg().itf();
            dhf dhf2 = (dhf)map2.get(n);
            if (dhf2 != null) {
                return dhf2.ion();
            }
            return null;
        }
        dhf dhf3 = (dhf)this.eax.get(n);
        return dhf3;
    }

    public final float bcr() {
        return this.dzm;
    }

    public final boolean bcs() {
        return this.eaz;
    }

    public final boolean bct() {
        return this.ebb;
    }

    private void aaa(String object, String string, float f, float f2, String string2) {
        String string3;
        Object object2;
        if (this.bci() != 13) {
            return;
        }
        if (((String)object).equals(eah)) {
            object = "'" + (String)object + "'";
            String string4 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + ",'" + string2 + "'," + this.dzm + ")";
            this.aab(string4, 1, "Darkfall");
            return;
        }
        if (((String)object).equals(eai)) {
            object = "'" + (String)object + "'";
            Object object3 = "''";
            if (this.ebc != null) {
                object3 = "'" + this.ebc.getSkillName() + ":" + this.ebc.cce() + "'";
            }
            String string5 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object3 + "," + this.dzm + ")";
            this.aab(string5, 1, "Darkfall");
            return;
        }
        if (((String)object).equals(ead)) {
            if (!this.eat.awu() && this.ebb && this.dzm > 10.0f) {
                object = "'" + (String)object + "'";
                String string6 = "Insert Into meditation_player_log(GameID,WorldID,CharacterID,Type,ProgressList,CurrentPoints) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + ",'" + string2 + "'," + this.dzm + ")";
                this.aab(string6, 1, "Darkfall");
            }
            return;
        }
        if (((String)object).equals(eae)) {
            object = "'" + (String)object + "'";
            Object object4 = "''";
            if (this.ebc != null) {
                object4 = "'" + this.ebc.getSkillName() + ":" + this.ebc.cce() + "'";
            }
            Object object5 = "";
            if (string != null) {
                object5 = "'" + string + ":" + f + "'";
            }
            String string7 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object4 + "," + (String)object5 + "," + this.dzm + ")";
            this.aab(string7, 1, "Darkfall");
            return;
        }
        if (((String)object).equals(eaj)) {
            object = "'" + (String)object + "'";
            Object object6 = "''";
            if (this.ebc != null) {
                object6 = "'" + this.ebc.getSkillName() + ":" + this.ebc.cce() + "'";
            }
            Object object7 = "";
            if (string != null) {
                object7 = "'" + string + ":" + f + "'";
            }
            String string8 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,NewSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object6 + "," + (String)object7 + "," + this.dzm + ")";
            this.aab(string8, 1, "Darkfall");
            return;
        }
        if (((String)object).equals(eak)) {
            object = "'" + (String)object + "'";
            object2 = "''";
            if (this.ebc != null) {
                object2 = "'" + this.ebc.getSkillName() + ":" + this.ebc.cce() + "'";
            }
            string3 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object2 + "," + this.dzm + ")";
            this.aab(string3, 1, "Darkfall");
        }
        if (((String)object).equals(eaf)) {
            object = "'" + (String)object + "'";
            object2 = "''";
            if (this.ebc != null) {
                object2 = "'" + this.ebc.getSkillName() + ":" + this.ebc.cce() + "'";
            }
            string3 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentSkill,CurrentPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + (String)object2 + "," + this.dzm + ")";
            this.aab(string3, 1, "Darkfall");
            return;
        }
        if (((String)object).equals(eag)) {
            object = "'" + (String)object + "'";
            object2 = "Insert into meditation_player_log(GameID,WorldID,CharacterID,Type,CurrentPoints,NewPoints)  Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.eat.getGUID().getObjectSpaceGUID() + "," + (String)object + "," + this.dzm + "," + f2 + ")";
            this.aab((String)object2, 1, "Darkfall");
            return;
        }
    }
}

