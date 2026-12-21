// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSkill$CommandTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillPowerConstants;
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFChatProxyForSkill
extends bja {
    private boolean Initialized = false;
    private SFGUID jvy = null;
    private SFGUID jva = null;
    private dhp kpr = new dhp();
    private SFListItemTree kps = SFGamelogicInfo.sbz();

    public SFChatProxyForSkill() {
        super(new bbf(SFChatProxyForSkill.class, bja.jtu, "ChatProxyAlignment", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            case 2305: {
                sFMessageBase.bfa(net.bpdb);
                this.MessageDelegator.abc(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        if (this.jva == null) {
            return;
        }
        SFChatProxyForSkill$CommandTypes[] sFChatProxyForSkill$CommandTypesArray = (SFChatProxyForSkill$CommandTypes[])SFChatProxyForSkill$CommandTypes.class.getEnumConstants();
        SFChatProxyForSkill$CommandTypes sFChatProxyForSkill$CommandTypes = sFChatProxyForSkill$CommandTypesArray[n];
        switch (sFChatProxyForSkill$CommandTypes.ordinal()) {
            case 0: {
                this.agg(objectArray);
                break;
            }
            case 1: {
                this.agh(objectArray);
                break;
            }
            case 2: {
                this.ail(objectArray);
                break;
            }
            case 3: {
                this.aim(objectArray);
                break;
            }
            case 4: {
                this.agi(objectArray);
                break;
            }
            case 5: {
                this.agf(objectArray);
                break;
            }
            case 6: {
                this.ago(objectArray);
                break;
            }
            case 7: {
                this.dwc();
                break;
            }
            case 8: {
                this.agp(objectArray);
                break;
            }
            case 9: {
                this.dwd();
                break;
            }
            case 10: {
                this.agj(objectArray);
                break;
            }
            case 11: {
                this.agl(objectArray);
                break;
            }
            case 12: {
                this.agk(objectArray);
                break;
            }
            case 13: {
                this.agn(objectArray);
                break;
            }
            case 14: {
                this.agm(objectArray);
                break;
            }
            case 15: {
                this.dwb();
                break;
            }
            case 16: {
                this.dwa();
                break;
            }
            case 17: {
                this.agq(objectArray);
                break;
            }
            case 18: {
                this.agr(objectArray);
                break;
            }
            case 19: {
                this.ags(objectArray);
                break;
            }
            case 20: {
                this.agt(objectArray);
                break;
            }
            case 21: {
                this.agu(objectArray);
                break;
            }
            case 22: {
                this.agv(objectArray);
                break;
            }
            case 23: {
                this.dwe();
                break;
            }
            case 26: {
                this.dwf();
                break;
            }
            case 24: {
                this.agw(objectArray);
                break;
            }
            case 25: {
                this.agx(objectArray);
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForSkill$CommandTypes.SKILL_ADD_TO_PLAYER, new nmc("adds the specified skill to a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForSkill$CommandTypes.SKILL_SET_LEVEL_FOR_PLAYER, new nmc("sets the level of the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill")), new SFChatCommandParameter("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the level of the skill")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ADD_ALL_PLAYER, new nmc("adds all the skills to a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_ALL_PLAYER, new nmc("sets the level of all the skills for a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the level of the skills")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForSkill$CommandTypes.SKILL_ADD, new nmc("adds the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill")), new SFChatCommandParameter("skill_level", SFChatCommandParameter$TYPE.FLOAT, true, new nmc("the level of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ADD_ALL, new nmc("adds all the skills the player does not have"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_level", SFChatCommandParameter$TYPE.FLOAT, true, new nmc("the level of the skills"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_FAIL, new nmc("configures the specified skill to always fail"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_FAIL_ALL, new nmc("configures all the skills to always fail"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_SUCCEED, new nmc("configures the specified skill to always succeed"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_SUCCEED_ALL, new nmc("configures all the skills to always succeed"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_ADD, new nmc("add the specified skillextension to the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill")), new SFChatCommandParameter("skill_extension_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skillextension"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_PRINT, new nmc("prints all the skillextensions for the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_PRINT_AVAILABLE, new nmc("prints all the available skillextensions for the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_REMOVE, new nmc("removes the specified skillextension from the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill")), new SFChatCommandParameter("skill_extension_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skillextension"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_PRINT_LEVEL, new nmc("prints the level of the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_REMOVE_COOLDOWN_TIMERS, new nmc("removes all the cooldown timers created for the specified skill"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_REMOVE_SKILL_CHECK_RULES, new nmc("removes all the rules set making skills either fail or succeed"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForSkill$CommandTypes.SKILL_SET_LEVEL, new nmc("sets the level of the specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill")), new SFChatCommandParameter("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the level of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_LEVEL_FOR_ALL, new nmc("sets the level of all the skills"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the level of the skills"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_MAX_LEVEL, new nmc("sets the level of the specified skill to its max level"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_MIN_LEVEL, new nmc("sets the level of the specified skill to its min level"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the skill"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_POWER_GROUP_FOR_ALL, new nmc("sets the power group and then indirectly the level for all the skills"), new SFChatCommandParameter[]{new SFChatCommandParameter("power group", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the power group from which the new level is computed"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_SYNCHRONIZED_STATE_CHANGE_VALUE, new nmc("sets the synchronized state change value for a specified skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the skill to modify")), new SFChatCommandParameter("state_change_value", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new synchronized state change value"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_STOP_ALL, new nmc("stops all the skills currently running"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_RESEARCH_WIPE, new nmc("removes all skills being researched from queue"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_XP_GAIN_MODIFIER_PRINT, new nmc("prints the current value of the skill XP-gain modifier(s)"), new SFChatCommandParameter[]{new SFChatCommandParameter("modifier_category", SFChatCommandParameter$TYPE.SINGLE_STRING, true, new nmc("the modifier category, or categories, to print the value of"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_XP_GAIN_MODIFIER_SET, new nmc("sets the value of the skill XP-gain modifiers(s)"), new SFChatCommandParameter[]{new SFChatCommandParameter("modifier_category_and_value", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the category and value of the modifier(s) to set, in the format <Category>:<Value>, multiple categories can be set at the same time by using ';' to separate entries!"))});
    }

    private List aaa(String string, float f) {
        assert (string != null);
        assert (f >= 1.0f);
        ArrayList arrayList = ner.rzj();
        StringTokenizer stringTokenizer = new StringTokenizer(string.trim(), ";");
        String string2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String string3 = stringTokenizer.nextToken().trim();
            dni dni2 = new dni();
            int n = string3.indexOf(58);
            if (n < 0) {
                string2 = string3;
                dni2.SkillLevel = f;
            } else {
                string2 = string3.substring(0, n);
                String string4 = string3.substring(n + 1, string3.length());
                dni2.SkillLevel = this.aiy(string4);
            }
            if (string2.startsWith("*")) {
                string2 = string2.replace("*", "");
                this.kpr.aaa(string2, dni2.SkillLevel, (List)arrayList);
                continue;
            }
            dni2.SkillType = this.kps.arm(string2);
            if (dni2.SkillType < 0) {
                nhv.aav(5, "SFChatProxyForSkill", "createSkillItems() SkillName '" + string2 + "' is invalid.");
                continue;
            }
            this.kpr.aaa(dni2.SkillType, dni2.SkillLevel, (List)arrayList);
        }
        return arrayList;
    }

    private SFGUID ahq(boolean bl) {
        if (bl) {
            return this.jva;
        }
        cho cho2 = (cho)this.MessageDelegator.kbw().kbs().aad(net.bpbf);
        SFGUID sFGUID = cho2.fvw();
        if (sFGUID == null) {
            return null;
        }
        return net.acu(sFGUID, this.jva.getNodeID());
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            nhv.aav(5, "SFChatProxyForSkill", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.jvy = net.acu(ett2.jva, this.GUID.getNodeID());
        this.jva = ett2.jva;
    }

    private float aiy(String string) {
        try {
            float f = Float.parseFloat(string);
            if (f < 1.0f || f > 100.0f) {
                nhv.aav(5, "SFChatProxyForSkill", "parseSkillLevelString() SkillLevelString '" + string + "' is invalid.");
                return 1.0f;
            }
            return f;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyForSkill", "parseSkillLevelString() " + String.valueOf(numberFormatException));
            return 1.0f;
        }
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForSkill$CommandTypes sFChatProxyForSkill$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForSkill$CommandTypes.ordinal(), sFChatProxyForSkill$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void agf(Object[] objectArray) {
        String string;
        List list;
        float f = 1.0f;
        if (objectArray.length > 0) {
            try {
                f = ((nfu)objectArray[0]).sbe();
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatProxyForSkill", "addAllSkills() " + String.valueOf(numberFormatException));
                return;
            }
        }
        if ((list = this.aaa(string = this.kps.sgl().getName(), f)).isEmpty()) {
            return;
        }
        dni[] dniArray = list.toArray(new dni[list.size()]);
        fok fok2 = (fok)this.MessageDelegator.aap(9235, this.GUID, this.jva.getOSGUID());
        fok2.hig = SFFunctionConstants.nip;
        fok2.SourceObjectGUID = this.jva;
        fok2.TargetObjectGUID = this.jva;
        fok2.nsh = dniArray;
        fok2.ahwh = true;
        this.aad(this.jva, fok2);
    }

    private void agg(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 14;
        feg2.dqb = (String)objectArray[1];
        feg2.agzy = (String)objectArray[0];
        this.MessageDelegator.abc(feg2);
    }

    private void agh(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 15;
        feg2.dqb = (String)objectArray[2];
        feg2.agzy = (String)objectArray[0];
        feg2.ahaa = ((nfu)objectArray[1]).sbe();
        this.MessageDelegator.abc(feg2);
    }

    private void ail(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 105;
        feg2.dqb = (String)objectArray[0];
        this.MessageDelegator.abc(feg2);
    }

    private void aim(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 106;
        feg2.dqb = (String)objectArray[1];
        feg2.ahaa = ((nfu)objectArray[0]).sbe();
        this.MessageDelegator.abc(feg2);
    }

    private void agi(Object[] objectArray) {
        List list;
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "addSkill() SkillName '" + string + "' is invalid.");
            return;
        }
        float f = 1.0f;
        if (objectArray.length == 2) {
            try {
                f = ((nfu)objectArray[1]).sbe();
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatProxyForSkill", "addSkill() " + String.valueOf(numberFormatException));
                return;
            }
        }
        if ((list = this.aaa(string, f)).isEmpty()) {
            return;
        }
        dni[] dniArray = list.toArray(new dni[list.size()]);
        fok fok2 = (fok)this.MessageDelegator.aap(9235, this.GUID, this.jva.getOSGUID());
        fok2.hig = SFFunctionConstants.nip;
        fok2.SourceObjectGUID = this.jva;
        fok2.TargetObjectGUID = this.jva;
        fok2.nsh = dniArray;
        fok2.ahwh = true;
        this.aad(this.jva, fok2);
    }

    private void agj(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "addSkillExtension() SkillName '" + string + "' is invalid.");
            return;
        }
        String string2 = (String)objectArray[1];
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(string2);
        if (sFSkillExtension$ExtensionType == null) {
            nhv.aav(5, "SFChatProxyForSkill", "addSkillExtension() ExtensionName '" + string2 + "' is invalid.");
            return;
        }
        SFSkillExtension sFSkillExtension = dho.aad(n, sFSkillExtension$ExtensionType);
        if (sFSkillExtension == null) {
            nhv.aav(5, "SFChatProxyForSkill", "addSkillExtension() Extension " + String.valueOf((Object)sFSkillExtension$ExtensionType) + " is not defined for skill '" + string + "'");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 1;
        gqm2.SkillType = sFSkillExtension.xqv;
        gqm2.afvc = sFSkillExtension$ExtensionType.ordinal();
        this.aad(this.jva, gqm2);
    }

    private void agk(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "printAvailableSkillExtensions() SkillName '" + string + "' is invalid.");
            return;
        }
        int n2 = n;
        boolean bl = false;
        while (n2 > 0) {
            SFSkillExtension sFSkillExtension = dho.byo(n2);
            if (sFSkillExtension != null) {
                if (!bl) {
                    this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Available skillextensions for skill '" + SFSkillConstants.bwo(n) + "':"));
                }
                bl = true;
                StringBuilder stringBuilder = new StringBuilder("Skill '");
                stringBuilder.append(SFSkillConstants.bwo(n2));
                stringBuilder.append("': [");
                int n3 = sFSkillExtension.xqw.length;
                for (int i = 0; i < n3; ++i) {
                    if (i > 0) {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(sFSkillExtension.xqw[i].name());
                }
                stringBuilder.append("]");
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(stringBuilder.toString()));
            }
            n2 = this.kps.dxi(n2);
        }
        if (!bl) {
            this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Skill '" + SFSkillConstants.bwo(n) + "' has no skillextensions."));
        }
    }

    private void agl(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "printSkillExtension() SkillName '" + string + "' is invalid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jvy);
        gqm2.ConfigType = 2;
        gqm2.SkillType = n;
        this.aaj(gqm2);
    }

    private void agm(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "printSkillLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        grc grc2 = (grc)this.MessageDelegator.aap(4626, this.GUID, this.jva);
        grc2.SkillType = n;
        this.aad(this.jva, grc2);
    }

    private void dwa() {
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 3;
        this.aad(this.jva, gqm2);
    }

    private void agn(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "removeSkillExtension() SkillName '" + string + "' is invalid.");
            return;
        }
        String string2 = (String)objectArray[1];
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(string2);
        if (sFSkillExtension$ExtensionType == null) {
            nhv.aav(5, "SFChatProxyForSkill", "removeSkillExtension() ExtensionName '" + string2 + "' is invalid.");
            return;
        }
        SFSkillExtension sFSkillExtension = dho.aad(n, sFSkillExtension$ExtensionType);
        if (sFSkillExtension == null) {
            nhv.aav(5, "SFChatProxyForSkill", "removeSkillExtension() Extension " + String.valueOf((Object)sFSkillExtension$ExtensionType) + " is not defined for skill '" + string + "'");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 5;
        gqm2.SkillType = sFSkillExtension.xqv;
        gqm2.afvc = sFSkillExtension$ExtensionType.ordinal();
        this.aad(this.jva, gqm2);
    }

    private void dwb() {
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jvy);
        gqm2.ConfigType = 4;
        this.aaj(gqm2);
        gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 4;
        this.aad(this.jva, gqm2);
    }

    private void ago(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "setAlwaysFail() SkillName '" + string + "' is invalid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 6;
        gqm2.SkillType = n;
        this.aad(this.jva, gqm2);
    }

    private void dwc() {
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 6;
        gqm2.SkillType = 0;
        this.aad(this.jva, gqm2);
    }

    private void agp(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "setAlwaysSucceed() SkillName '" + string + "' is invalid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 7;
        gqm2.SkillType = n;
        this.aad(this.jva, gqm2);
    }

    private void dwd() {
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 7;
        gqm2.SkillType = 0;
        this.aad(this.jva, gqm2);
    }

    private void agq(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "setLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        float f = 1.0f;
        if (objectArray.length == 2) {
            try {
                f = ((nfu)objectArray[1]).sbe();
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatProxyForSkill", "setLevel() " + String.valueOf(numberFormatException));
                return;
            }
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 8;
        gqm2.SkillType = n;
        gqm2.SkillLevel = f;
        this.aad(this.jva, gqm2);
    }

    private void agr(Object[] objectArray) {
        float f = 1.0f;
        try {
            f = ((nfu)objectArray[0]).sbe();
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyForSkill", "setLevelForAll() " + String.valueOf(numberFormatException));
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 9;
        gqm2.SkillLevel = f;
        this.aad(this.jva, gqm2);
    }

    private void ags(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "setMaxLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 8;
        gqm2.SkillType = n;
        gqm2.SkillLevel = 100.0f;
        this.aad(this.jva, gqm2);
    }

    private void agt(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "setMinLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 8;
        gqm2.SkillType = n;
        gqm2.SkillLevel = 1.0f;
        this.aad(this.jva, gqm2);
    }

    private void agu(Object[] objectArray) {
        int n = ((ngj)objectArray[0]).sfm();
        if (n <= 0 || n > 5) {
            nhv.aav(5, "SFChatProxyForSkill", "setPowerGroupForAll() PowerGroup is invalid.");
            return;
        }
        float f = SFSkillPowerConstants.bxz(n);
        if (f <= 0.0f) {
            nhv.aav(5, "SFChatProxyForSkill", "setPowerGroupForAll() Invalid powergroup provided: " + n);
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jva);
        gqm2.ConfigType = 9;
        gqm2.SkillLevel = f;
        this.aad(this.jva, gqm2);
    }

    private void agv(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForSkill", "setSynchronizedStateChangeValue() SkillName '" + string + "' is invalid.");
            return;
        }
        float f = ((nfu)objectArray[1]).sbe();
        if (f < 0.0f || f > 1.0f) {
            nhv.aav(5, "SFChatProxyForSkill", "setSynchronizedStateChangeValue() SynchronizedStateChangeValue is invalid.");
            return;
        }
        gqm gqm2 = (gqm)this.MessageDelegator.aap(4624, this.GUID, this.jvy);
        gqm2.ConfigType = 10;
        gqm2.SkillType = n;
        gqm2.ajqp = f;
        this.aaj(gqm2);
    }

    private void dwe() {
        fdv fdv2 = (fdv)this.MessageDelegator.aap(16641, this.GUID, this.jva);
        fdv2.agur = 13;
        this.MessageDelegator.abd(fdv2);
    }

    private void dwf() {
        fdv fdv2 = (fdv)this.MessageDelegator.aap(16641, this.GUID, this.jva);
        fdv2.agur = 14;
        this.MessageDelegator.abd(fdv2);
    }

    private void agw(Object[] objectArray) {
        grm grm2 = (grm)this.MessageDelegator.aap(4633, this.GUID, this.jva);
        grm2.ayn(false);
        grm2.ayo(false);
        grm2.ayp(true);
        if (objectArray.length > 0) {
            if (!grm2.aam((String)objectArray[0], true)) {
                this.aac(new nmc("XP-Gain Categories Print Command Parameter Contains Invalid Entries!!!"));
                return;
            }
        } else {
            grm2.aaa(SFXPGainCategories.values());
        }
        this.aad(this.jva, grm2);
    }

    private void agx(Object[] objectArray) {
        gro gro2 = (gro)this.MessageDelegator.aap(4635, this.GUID, this.jva);
        gro2.ayp(true);
        gro2.aam(false);
        if (!gro2.aam((String)objectArray[0], true)) {
            this.aac(new nmc("XP-Gain Categories Set Command Parameter Contains Invalid Entries!!!"));
            return;
        }
        this.aad(this.jva, gro2);
    }
}

