// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSkill$CommandTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class hlg
extends hwv {
    private boolean Initialized = false;
    private SFGUID aAY = null;
    private SFGUID Ix = null;
    private ayo ioA = new ayo();
    private dux Xl = hsj.bvK();

    public hlg() {
        super(new ahr(hlg.class, hwv.iDE, "ChatProxyAlignment", new ezp[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            case 2305: {
                sFMessageBase.hD(bvd.cXO);
                this.MessageDelegator.d(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        if (this.Ix == null) {
            return;
        }
        SFChatProxyForSkill$CommandTypes[] sFChatProxyForSkill$CommandTypesArray = (SFChatProxyForSkill$CommandTypes[])SFChatProxyForSkill$CommandTypes.class.getEnumConstants();
        SFChatProxyForSkill$CommandTypes sFChatProxyForSkill$CommandTypes = sFChatProxyForSkill$CommandTypesArray[n2];
        switch (sFChatProxyForSkill$CommandTypes) {
            case SKILL_ADD_TO_PLAYER: {
                this.bi(objectArray);
                break;
            }
            case SKILL_SET_LEVEL_FOR_PLAYER: {
                this.bj(objectArray);
                break;
            }
            case SKILL_ADD: {
                this.bk(objectArray);
                break;
            }
            case SKILL_ADD_ALL: {
                this.bh(objectArray);
                break;
            }
            case SKILL_ALWAYS_FAIL: {
                this.bq(objectArray);
                break;
            }
            case SKILL_ALWAYS_FAIL_ALL: {
                this.bsh();
                break;
            }
            case SKILL_ALWAYS_SUCCEED: {
                this.br(objectArray);
                break;
            }
            case SKILL_ALWAYS_SUCCEED_ALL: {
                this.bsi();
                break;
            }
            case SKILL_EXTENSION_ADD: {
                this.bl(objectArray);
                break;
            }
            case SKILL_EXTENSION_PRINT: {
                this.bn(objectArray);
                break;
            }
            case SKILL_EXTENSION_PRINT_AVAILABLE: {
                this.bm(objectArray);
                break;
            }
            case SKILL_EXTENSION_REMOVE: {
                this.bp(objectArray);
                break;
            }
            case SKILL_PRINT_LEVEL: {
                this.bo(objectArray);
                break;
            }
            case SKILL_REMOVE_COOLDOWN_TIMERS: {
                this.bsg();
                break;
            }
            case SKILL_REMOVE_SKILL_CHECK_RULES: {
                this.bsf();
                break;
            }
            case SKILL_SET_LEVEL: {
                this.bs(objectArray);
                break;
            }
            case SKILL_SET_LEVEL_FOR_ALL: {
                this.bt(objectArray);
                break;
            }
            case SKILL_SET_MAX_LEVEL: {
                this.bu(objectArray);
                break;
            }
            case SKILL_SET_MIN_LEVEL: {
                this.bv(objectArray);
                break;
            }
            case SKILL_SET_POWER_GROUP_FOR_ALL: {
                this.bw(objectArray);
                break;
            }
            case SKILL_SET_SYNCHRONIZED_STATE_CHANGE_VALUE: {
                this.bx(objectArray);
                break;
            }
            case SKILL_STOP_ALL: {
                this.bsj();
                break;
            }
            default: {
                super.a(n2, objectArray, string);
            }
        }
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForSkill$CommandTypes.SKILL_ADD_TO_PLAYER, (hbe)new fsj("adds the specified skill to a player"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill")), new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of a character"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForSkill$CommandTypes.SKILL_SET_LEVEL_FOR_PLAYER, (hbe)new fsj("sets the level of the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill")), new aan("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the level of the skill")), new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of a character"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForSkill$CommandTypes.SKILL_ADD, (hbe)new fsj("adds the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill")), new aan("skill_level", SFChatCommandParameter$TYPE.FLOAT, true, new fsj("the level of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ADD_ALL, (hbe)new fsj("adds all the skills the player does not have"), new aan[]{new aan("skill_level", SFChatCommandParameter$TYPE.FLOAT, true, new fsj("the level of the skills"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_FAIL, (hbe)new fsj("configures the specified skill to always fail"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_FAIL_ALL, (hbe)new fsj("configures all the skills to always fail"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_SUCCEED, (hbe)new fsj("configures the specified skill to always succeed"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_ALWAYS_SUCCEED_ALL, (hbe)new fsj("configures all the skills to always succeed"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_ADD, (hbe)new fsj("add the specified skillextension to the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill")), new aan("skill_extension_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skillextension"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_PRINT, (hbe)new fsj("prints all the skillextensions for the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_PRINT_AVAILABLE, (hbe)new fsj("prints all the available skillextensions for the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_EXTENSION_REMOVE, (hbe)new fsj("removes the specified skillextension from the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill")), new aan("skill_extension_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skillextension"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_PRINT_LEVEL, (hbe)new fsj("prints the level of the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_REMOVE_COOLDOWN_TIMERS, (hbe)new fsj("removes all the cooldown timers created for the specified skill"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_REMOVE_SKILL_CHECK_RULES, (hbe)new fsj("removes all the rules set making skills either fail or succeed"), new aan[0]);
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForSkill$CommandTypes.SKILL_SET_LEVEL, (hbe)new fsj("sets the level of the specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill")), new aan("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the level of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_LEVEL_FOR_ALL, (hbe)new fsj("sets the level of all the skills"), new aan[]{new aan("skill_level", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the level of the skills"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_MAX_LEVEL, (hbe)new fsj("sets the level of the specified skill to its max level"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_MIN_LEVEL, (hbe)new fsj("sets the level of the specified skill to its min level"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the skill"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_POWER_GROUP_FOR_ALL, (hbe)new fsj("sets the power group and then indirectly the level for all the skills"), new aan[]{new aan("power group", SFChatCommandParameter$TYPE.INTEGER, false, new fsj("the power group from which the new level is computed"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_SET_SYNCHRONIZED_STATE_CHANGE_VALUE, (hbe)new fsj("sets the synchronized state change value for a specified skill"), new aan[]{new aan("skill_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the skill to modify")), new aan("state_change_value", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new synchronized state change value"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSkill$CommandTypes.SKILL_STOP_ALL, (hbe)new fsj("stops all the skills currently running"), new aan[0]);
    }

    private List b(String string, float f2) {
        assert (string != null);
        assert (f2 >= 1.0f);
        ArrayList arrayList = kvs.cgy();
        StringTokenizer stringTokenizer = new StringTokenizer(string.trim(), ";");
        String string2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String string3 = stringTokenizer.nextToken().trim();
            amg amg2 = new amg();
            int n2 = string3.indexOf(58);
            if (n2 < 0) {
                string2 = string3;
                amg2.SkillLevel = f2;
            } else {
                string2 = string3.substring(0, n2);
                String string4 = string3.substring(n2 + 1, string3.length());
                amg2.SkillLevel = this.lW(string4);
            }
            if (string2.startsWith("*")) {
                string2 = string2.replace("*", "");
                this.ioA.a(string2, amg2.SkillLevel, (List)arrayList);
                continue;
            }
            amg2.SkillType = this.Xl.getType(string2);
            if (amg2.SkillType < 0) {
                dkh.c(5, "SFChatProxyForSkill", "createSkillItems() SkillName '" + string2 + "' is invalid.");
                continue;
            }
            this.ioA.a(amg2.SkillType, amg2.SkillLevel, (List)arrayList);
        }
        return arrayList;
    }

    private SFGUID eE(boolean bl2) {
        if (bl2) {
            return this.Ix;
        }
        hiv hiv2 = (hiv)this.MessageDelegator.aKm().bkz().br(bvd.cWV);
        SFGUID sFGUID = hiv2.bqR();
        if (sFGUID == null) {
            return null;
        }
        return bvd.i(sFGUID, this.Ix.getNodeID());
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            dkh.c(5, "SFChatProxyForSkill", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.aAY = bvd.i(lzl2.Ix, this.GUID.getNodeID());
        this.Ix = lzl2.Ix;
    }

    private float lW(String string) {
        try {
            float f2 = Float.parseFloat(string);
            if (f2 < 1.0f || f2 > 100.0f) {
                dkh.c(5, "SFChatProxyForSkill", "parseSkillLevelString() SkillLevelString '" + string + "' is invalid.");
                return 1.0f;
            }
            return f2;
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFChatProxyForSkill", "parseSkillLevelString() " + numberFormatException);
            return 1.0f;
        }
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForSkill$CommandTypes sFChatProxyForSkill$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForSkill$CommandTypes.ordinal(), sFChatProxyForSkill$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void bh(Object[] objectArray) {
        String string;
        List list;
        float f2 = 1.0f;
        if (objectArray.length > 0) {
            try {
                f2 = ((koz)objectArray[0]).floatValue();
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFChatProxyForSkill", "addAllSkills() " + numberFormatException);
                return;
            }
        }
        if ((list = this.b(string = this.Xl.awh().getName(), f2)).isEmpty()) {
            return;
        }
        amg[] amgArray = list.toArray(new amg[list.size()]);
        afn afn2 = (afn)this.MessageDelegator.a(9235, this.GUID, this.Ix.getOSGUID());
        afn2.bt = lmr.lnU;
        afn2.SourceObjectGUID = this.Ix;
        afn2.TargetObjectGUID = this.Ix;
        afn2.apl = amgArray;
        afn2.apm = true;
        this.a(this.Ix, afn2);
    }

    private void bi(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.getGUID(), this.Ix);
        gnw2.FO = 14;
        gnw2.cV = (String)objectArray[1];
        gnw2.hwi = (String)objectArray[0];
        this.MessageDelegator.d(gnw2);
    }

    private void bj(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.getGUID(), this.Ix);
        gnw2.FO = 15;
        gnw2.cV = (String)objectArray[2];
        gnw2.hwi = (String)objectArray[0];
        gnw2.hwk = ((koz)objectArray[1]).floatValue();
        this.MessageDelegator.d(gnw2);
    }

    private void bk(Object[] objectArray) {
        List list;
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "addSkill() SkillName '" + string + "' is invalid.");
            return;
        }
        float f2 = 1.0f;
        if (objectArray.length == 2) {
            try {
                f2 = ((koz)objectArray[1]).floatValue();
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFChatProxyForSkill", "addSkill() " + numberFormatException);
                return;
            }
        }
        if ((list = this.b(string, f2)).isEmpty()) {
            return;
        }
        amg[] amgArray = list.toArray(new amg[list.size()]);
        afn afn2 = (afn)this.MessageDelegator.a(9235, this.GUID, this.Ix.getOSGUID());
        afn2.bt = lmr.lnU;
        afn2.SourceObjectGUID = this.Ix;
        afn2.TargetObjectGUID = this.Ix;
        afn2.apl = amgArray;
        afn2.apm = true;
        this.a(this.Ix, afn2);
    }

    private void bl(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "addSkillExtension() SkillName '" + string + "' is invalid.");
            return;
        }
        String string2 = (String)objectArray[1];
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(string2);
        if (sFSkillExtension$ExtensionType == null) {
            dkh.c(5, "SFChatProxyForSkill", "addSkillExtension() ExtensionName '" + string2 + "' is invalid.");
            return;
        }
        efc efc2 = lji.f(n2, sFSkillExtension$ExtensionType);
        if (efc2 == null) {
            dkh.c(5, "SFChatProxyForSkill", "addSkillExtension() Extension " + (Object)((Object)sFSkillExtension$ExtensionType) + " is not defined for skill '" + string + "'");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 1;
        hhh2.SkillType = efc2.SkillType;
        hhh2.hnG = sFSkillExtension$ExtensionType.ordinal();
        this.a(this.Ix, hhh2);
    }

    private void bm(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "printAvailableSkillExtensions() SkillName '" + string + "' is invalid.");
            return;
        }
        int n3 = n2;
        boolean bl2 = false;
        while (n3 > 0) {
            efc efc2 = lji.Lc(n3);
            if (efc2 != null) {
                if (!bl2) {
                    this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new lns("Available skillextensions for skill '" + arc.eY(n2) + "':"));
                }
                bl2 = true;
                StringBuilder stringBuilder = new StringBuilder("Skill '");
                stringBuilder.append(arc.eY(n3));
                stringBuilder.append("': [");
                int n4 = efc2.fil.length;
                for (int i2 = 0; i2 < n4; ++i2) {
                    if (i2 > 0) {
                        stringBuilder.append(", ");
                    }
                    stringBuilder.append(efc2.fil[i2].name());
                }
                stringBuilder.append("]");
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new lns(stringBuilder.toString()));
            }
            n3 = this.Xl.ph(n3);
        }
        if (!bl2) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new lns("Skill '" + arc.eY(n2) + "' has no skillextensions."));
        }
    }

    private void bn(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "printSkillExtension() SkillName '" + string + "' is invalid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.aAY);
        hhh2.ConfigType = 2;
        hhh2.SkillType = n2;
        this.a(hhh2);
    }

    private void bo(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "printSkillLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        dgb dgb2 = (dgb)this.MessageDelegator.a(4626, this.GUID, this.Ix);
        dgb2.SkillType = n2;
        this.a(this.Ix, dgb2);
    }

    private void bsf() {
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 3;
        this.a(this.Ix, hhh2);
    }

    private void bp(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "removeSkillExtension() SkillName '" + string + "' is invalid.");
            return;
        }
        String string2 = (String)objectArray[1];
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.getExtensionType(string2);
        if (sFSkillExtension$ExtensionType == null) {
            dkh.c(5, "SFChatProxyForSkill", "removeSkillExtension() ExtensionName '" + string2 + "' is invalid.");
            return;
        }
        efc efc2 = lji.f(n2, sFSkillExtension$ExtensionType);
        if (efc2 == null) {
            dkh.c(5, "SFChatProxyForSkill", "removeSkillExtension() Extension " + (Object)((Object)sFSkillExtension$ExtensionType) + " is not defined for skill '" + string + "'");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 5;
        hhh2.SkillType = efc2.SkillType;
        hhh2.hnG = sFSkillExtension$ExtensionType.ordinal();
        this.a(this.Ix, hhh2);
    }

    private void bsg() {
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.aAY);
        hhh2.ConfigType = 4;
        this.a(hhh2);
        hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 4;
        this.a(this.Ix, hhh2);
    }

    private void bq(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "setAlwaysFail() SkillName '" + string + "' is invalid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 6;
        hhh2.SkillType = n2;
        this.a(this.Ix, hhh2);
    }

    private void bsh() {
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 6;
        hhh2.SkillType = 0;
        this.a(this.Ix, hhh2);
    }

    private void br(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "setAlwaysSucceed() SkillName '" + string + "' is invalid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 7;
        hhh2.SkillType = n2;
        this.a(this.Ix, hhh2);
    }

    private void bsi() {
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 7;
        hhh2.SkillType = 0;
        this.a(this.Ix, hhh2);
    }

    private void bs(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "setLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        float f2 = 1.0f;
        if (objectArray.length == 2) {
            try {
                f2 = ((koz)objectArray[1]).floatValue();
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFChatProxyForSkill", "setLevel() " + numberFormatException);
                return;
            }
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 8;
        hhh2.SkillType = n2;
        hhh2.SkillLevel = f2;
        this.a(this.Ix, hhh2);
    }

    private void bt(Object[] objectArray) {
        float f2 = 1.0f;
        try {
            f2 = ((koz)objectArray[0]).floatValue();
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFChatProxyForSkill", "setLevelForAll() " + numberFormatException);
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 9;
        hhh2.SkillLevel = f2;
        this.a(this.Ix, hhh2);
    }

    private void bu(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "setMaxLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 8;
        hhh2.SkillType = n2;
        hhh2.SkillLevel = 100.0f;
        this.a(this.Ix, hhh2);
    }

    private void bv(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "setMinLevel() SkillName '" + string + "' is invalid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 8;
        hhh2.SkillType = n2;
        hhh2.SkillLevel = 1.0f;
        this.a(this.Ix, hhh2);
    }

    private void bw(Object[] objectArray) {
        int n2 = ((lth)objectArray[0]).intValue();
        if (n2 <= 0 || n2 > 5) {
            dkh.c(5, "SFChatProxyForSkill", "setPowerGroupForAll() PowerGroup is invalid.");
            return;
        }
        float f2 = hhi.zj(n2);
        if (f2 <= 0.0f) {
            dkh.c(5, "SFChatProxyForSkill", "setPowerGroupForAll() Invalid powergroup provided: " + n2);
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.Ix);
        hhh2.ConfigType = 9;
        hhh2.SkillLevel = f2;
        this.a(this.Ix, hhh2);
    }

    private void bx(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.Xl.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForSkill", "setSynchronizedStateChangeValue() SkillName '" + string + "' is invalid.");
            return;
        }
        float f2 = ((koz)objectArray[1]).floatValue();
        if (f2 < 0.0f || f2 > 1.0f) {
            dkh.c(5, "SFChatProxyForSkill", "setSynchronizedStateChangeValue() SynchronizedStateChangeValue is invalid.");
            return;
        }
        hhh hhh2 = (hhh)this.MessageDelegator.a(4624, this.GUID, this.aAY);
        hhh2.ConfigType = 10;
        hhh2.SkillType = n2;
        hhh2.hXI = f2;
        this.a(hhh2);
    }

    private void bsj() {
        lgn lgn2 = (lgn)this.MessageDelegator.a(16641, this.GUID, this.Ix);
        lgn2.mL = 13;
        this.MessageDelegator.w(lgn2);
    }
}

