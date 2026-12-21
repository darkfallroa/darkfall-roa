// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForAttribute$CommandTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class SFChatProxyForAttribute
extends bja {
    private boolean Initialized = false;
    private SFGUID jvy = null;
    private SFGUID jva = null;

    public SFChatProxyForAttribute() {
        super(new bbf(SFChatProxyForAttribute.class, bja.jtu, "ChatProxyForAttribute", new dao[0], null));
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
        SFChatProxyForAttribute$CommandTypes[] sFChatProxyForAttribute$CommandTypesArray = (SFChatProxyForAttribute$CommandTypes[])SFChatProxyForAttribute$CommandTypes.class.getEnumConstants();
        SFChatProxyForAttribute$CommandTypes sFChatProxyForAttribute$CommandTypes = sFChatProxyForAttribute$CommandTypesArray[n];
        switch (sFChatProxyForAttribute$CommandTypes.ordinal()) {
            case 0: {
                this.abj(objectArray);
                break;
            }
            case 1: {
                this.abk(objectArray);
                break;
            }
            case 2: {
                this.abl(objectArray);
                break;
            }
            case 3: {
                this.abm(objectArray);
                break;
            }
            case 4: {
                this.abo(objectArray);
                break;
            }
            case 5: {
                this.abr(objectArray);
                break;
            }
            case 10: {
                this.abp(objectArray);
                break;
            }
            case 6: {
                this.abs(objectArray);
                break;
            }
            case 7: {
                this.abt(objectArray);
                break;
            }
            case 8: {
                this.abv(objectArray);
                break;
            }
            case 9: {
                this.abw(objectArray);
                break;
            }
            case 11: {
                this.abn(objectArray);
                break;
            }
            case 12: {
                this.abu(objectArray);
                break;
            }
            case 14: {
                this.aaa(objectArray, false);
                break;
            }
            case 15: {
                this.aaa(objectArray, true);
                break;
            }
            case 16: {
                this.aab(objectArray, false);
                break;
            }
            case 17: {
                this.aab(objectArray, true);
                break;
            }
            case 13: {
                this.abi(objectArray);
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
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET, new nmc("sets the value of the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new nmc("the value of the attribute"))});
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_FOR_PLAYER, new nmc("sets the value of the specified attribute for a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new nmc("the value of the attribute")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("name of a player"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_ADD, new nmc("adds the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new nmc("the value of the attribute")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_ADD_FULL_BLOCKING, new nmc("adds an attributeblockingmodifier with full blocking to the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_PRINT_EFFECTIVE_VALUE, new nmc("prints the effective value of the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_PRINT_VALUE, new nmc("prints the value of the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_REMOVE_FULL_BLOCKING, new nmc("removes the attributeblockingmodifier with full blocking from the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_MAX, new nmc("sets the value of the specified attribute to its max value"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_MIN, new nmc("sets the value of the specified attribute to its min value"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_VITALSTATS, new nmc("sets the value of all the vitalstats attributes"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_value", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the common value of the vitalstats attributes")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_VITALSTATS_MAX, new nmc("sets the value of all the vitalstats attributes to their max value"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ITEM_ATTRIBUTE_PRINT_VALUE, new nmc("prints the value of the specified attribute for a specified item"), new SFChatCommandParameter[]{new SFChatCommandParameter("item_guid", SFChatCommandParameter$TYPE.STRING, false, new nmc("the guid of the item")), new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ITEM_ATTRIBUTE_SET, new nmc("sets the value of the specified attribute for a specified item"), new SFChatCommandParameter[]{new SFChatCommandParameter("item_guid", SFChatCommandParameter$TYPE.STRING, false, new nmc("the guid of the item")), new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new nmc("the value of the attribute"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ITEM_TINT_SET, new nmc("sets the coloring on paperdoll item"), new SFChatCommandParameter[]{new SFChatCommandParameter("item_guid", SFChatCommandParameter$TYPE.STRING, false, new nmc("the item name that specifies the item to select")), new SFChatCommandParameter("tint_param", SFChatCommandParameter$TYPE.STRING, false, new nmc("primary;primaryAmount;secondary;secondaryAmount;tertiary;tertiaryAmount;skin index"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_FIXED, new nmc("adds a fixed modifier to the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the duration of the modifier")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_FIXED_AND_PERMANENT, new nmc("adds a fixed modifier to the specified attribute which is converted into a permanent modification on timeout"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the duration of the modifier")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_TICKABLE, new nmc("adds a tickable modifier to the specified attribute"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the duration of the modifier")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_TICKABLE_AND_PERMANENT, new nmc("adds a tickable modifier to the specified attribute which is converted into a permanent modification on timeout"), new SFChatCommandParameter[]{new SFChatCommandParameter("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the attribute")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the duration of the modifier")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
    }

    private SFGUID ahv(String string) {
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            nhv.aav(5, "SFChatProxyForAttribute", "getItemGUID() Invalid GUIDString provided: '" + string + "'");
            return null;
        }
        if (sFGUID.getNodeID() == this.GUID.getNodeID()) {
            return net.acu(sFGUID, this.jva.getNodeID());
        }
        return sFGUID;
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
            nhv.aav(5, "SFChatProxyForAttribute", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.jvy = net.acu(ett2.jva, this.GUID.getNodeID());
        this.jva = ett2.jva;
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForAttribute$CommandTypes sFChatProxyForAttribute$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForAttribute$CommandTypes.ordinal(), sFChatProxyForAttribute$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    protected void abi(Object[] objectArray) {
        SFGUID sFGUID = this.ahv((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        String[] stringArray = ((String)objectArray[1]).split(";");
        if (stringArray.length < 2) {
            nhv.aav(5, "SFChatProxyForAttribute", "setItemTint() '" + String.valueOf(objectArray[1]) + "' is invalid color specification.");
            return;
        }
        if (!this.aar(stringArray[0], stringArray[1])) {
            return;
        }
        if (stringArray.length > 2 && !this.aar(stringArray[2], stringArray[3])) {
            return;
        }
        if (stringArray.length > 4 && !this.aar(stringArray[4], stringArray[5])) {
            return;
        }
        if (stringArray.length > 6) {
            try {
                int n = Integer.parseInt(stringArray[6]);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFChatProxyForAttribute", "setItemTint() '" + String.valueOf(objectArray[6]) + "' is invalid texture index specification.");
                return;
            }
        }
        Object[] objectArray2 = new Object[]{objectArray[0], "Item Color", objectArray[1]};
        this.abu(objectArray2);
    }

    protected boolean aar(String string, String string2) {
        SFColorRGBA sFColorRGBA = null;
        try {
            sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (sFColorRGBA == null) {
            nhv.aav(5, "SFChatProxyForAttribute", "setItemTint() '" + string + "' is invalid color.");
            return false;
        }
        float f = 0.0f;
        try {
            f = Float.parseFloat(string2);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFChatProxyForAttribute", "setItemTint() invalid colorAmount specification " + string2);
            return false;
        }
        if (f < 0.0f || f > 1.0f) {
            nhv.aav(5, "SFChatProxyForAttribute", "setItemTint() invalid colorAmount " + f);
            return false;
        }
        return true;
    }

    private void abj(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "addAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl = true;
        if (objectArray.length == 3) {
            bl = ((nek)objectArray[2]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        afm afm2 = null;
        int n2 = SFAttributeTypes.adw(n);
        switch (n2) {
            case 0: {
                boolean bl2 = Boolean.parseBoolean((String)objectArray[1]);
                afs afs2 = new afs();
                afs2.setType(n);
                afs2.acc(bl2);
                afm2 = afs2;
                break;
            }
            case 2: {
                float f = 0.0f;
                try {
                    f = Float.valueOf((String)objectArray[1]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFChatProxyForAttribute", "addAttribute() " + String.valueOf(numberFormatException));
                    return;
                }
                eny eny2 = (eny)this.MessageDelegator.aap(10753, this.GUID, sFGUID);
                eny2.AttributeType = n;
                eny2.AttributeValue = f;
                this.aad(this.jva, eny2);
                return;
            }
            case 7: {
                String string2 = (String)objectArray[1];
                agi agi2 = new agi();
                agi2.setType(n);
                agi2.ach(string2);
                afm2 = agi2;
                break;
            }
            default: {
                nhv.aav(5, "SFChatProxyForAttribute", "addAttribute() Invalid datatype provided: " + n2);
                return;
            }
        }
        enz enz2 = (enz)this.MessageDelegator.aap(10754, this.GUID, sFGUID);
        enz2.gqd = afm2;
        this.aad(this.jva, enz2);
    }

    private void aaa(Object[] objectArray, boolean bl) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFixedModifier() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFixedModifier() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!SFAttributeTypes.aec(n)) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFixedModifier() Attribute '" + string + "' has no related types.");
            return;
        }
        float f = ((nfu)objectArray[1]).sbe();
        if (f <= 0.0f) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFixedModifier() Duration is invalid.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 3) {
            bl2 = ((nek)objectArray[2]).rzh();
        }
        if ((sFGUID = this.ahq(bl2)) == null) {
            return;
        }
        float f2 = 15.0f;
        int n2 = bsb.mpu;
        azz azz2 = new azz();
        azz2.aiu(this.jva);
        azz2.abc(f);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.aiv(this.jva);
        azz2.aoy(SFSkillConstants.waa);
        azz2.aoz(n2);
        azz2.apa(1);
        azz2.aot(n);
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.ack(f2);
        azz2.acm(f2);
        if (bl) {
            azz2.aov(1);
        }
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azz2};
        this.aad(this.jva, gbd2);
    }

    private void abk(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFullBlockingForAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFullBlockingForAttribute() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!SFAttributeTypes.aec(n)) {
            nhv.aav(5, "SFChatProxyForAttribute", "addFullBlockingForAttribute() Attribute '" + string + "' has no related types.");
            return;
        }
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        azw azw2 = new azw();
        azw2.aiu(this.jva);
        azw2.abc(120.0);
        azw2.aou(1);
        azw2.aot(n);
        azw2.aow(0);
        azw2.aiv(this.jva);
        azw2.aox(SFResourceConstants.uew);
        azw2.aoy(0);
        azw2.aoz(bsb.mqq);
        azw2.apa(1);
        azw2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azw2};
        this.aad(this.jva, gbd2);
    }

    private void aab(Object[] objectArray, boolean bl) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "addTickableModifier() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFChatProxyForAttribute", "addTickableModifier() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!SFAttributeTypes.aec(n)) {
            nhv.aav(5, "SFChatProxyForAttribute", "addTickableModifier() Attribute '" + string + "' has no related types.");
            return;
        }
        float f = ((nfu)objectArray[1]).sbe();
        if (f <= 0.0f) {
            nhv.aav(5, "SFChatProxyForAttribute", "addTickableModifier() Duration is invalid.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 3) {
            bl2 = ((nek)objectArray[2]).rzh();
        }
        if ((sFGUID = this.ahq(bl2)) == null) {
            return;
        }
        float f2 = 15.0f;
        int n2 = bsb.mpu;
        int n3 = (int)f * 1;
        float f3 = f2 / (float)n3;
        azz azz2 = new azz();
        azz2.aiu(this.jva);
        azz2.abc(f);
        azz2.aou(1);
        azz2.aov(4);
        azz2.aow(0);
        azz2.aiv(this.jva);
        azz2.aoy(SFSkillConstants.waa);
        azz2.aoz(n2);
        azz2.apa(1);
        azz2.aot(n);
        azz2.aow(n3);
        azz2.acl(f3);
        azz2.ack(0.0f);
        azz2.acm(f2);
        if (bl) {
            azz2.aov(azz2.cin() | 1);
        }
        gbd gbd2 = (gbd)this.MessageDelegator.aap(5377, this.GUID, sFGUID);
        gbd2.airo = true;
        gbd2.airp = new baa[]{azz2};
        this.aad(this.jva, gbd2);
    }

    private void abl(Object[] objectArray) {
        Object object;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "printAttributeEffectiveValue() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFChatProxyForAttribute", "printAttributeEffectiveValue() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        cuv cuv2 = (cuv)this.MessageDelegator.kbw().kbs().aad(this.jvy);
        if (cuv2 == null) {
            nhv.aav(5, "SFChatProxyForAttribute", "printAttributeEffectiveValue() PlayerObject " + String.valueOf(this.jvy) + " was not found.");
            return;
        }
        float f = 0.0f;
        switch (n) {
            case 768: {
                f = cuv2.haw();
                break;
            }
            case 720: 
            case 736: 
            case 752: {
                object = cuv2.bio(n);
                if (object == null) break;
                f = ((afu)object).aom();
                break;
            }
            default: {
                if (SFAttributeTypes.aen((int)n).cbj) {
                    object = cuv2.bip(n);
                    if (object == null) break;
                    f = ((afu)object).aom();
                    break;
                }
                object = cuv2.gvx().adb(n);
                if (object == null) break;
                f = ((afu)object).aom();
            }
        }
        object = new nly("Value of attribute '" + string + "' for " + String.valueOf(this.jvy) + " is " + f);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{object};
        this.aaj(euj2);
    }

    private void abm(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "printAttributeValue() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        eod eod2 = (eod)this.MessageDelegator.aap(10756, this.GUID, sFGUID);
        eod2.AttributeType = n;
        this.aad(this.jva, eod2);
    }

    private void abn(Object[] objectArray) {
        SFGUID sFGUID = this.ahv((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        String string = (String)objectArray[1];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "printItemAttributeValue() AttributeName '" + string + "' is invalid.");
            return;
        }
        eod eod2 = (eod)this.MessageDelegator.aap(10756, this.GUID, sFGUID);
        eod2.AttributeType = n;
        this.aad(this.jva, eod2);
    }

    private void abo(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "removeFullBlockingForAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (SFAttributeTypes.adw(n) != 2) {
            nhv.aav(5, "SFChatProxyForAttribute", "removeFullBlockingForAttribute() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!SFAttributeTypes.aec(n)) {
            nhv.aav(5, "SFChatProxyForAttribute", "removeFullBlockingForAttribute() Attribute '" + string + "' has no related types.");
            return;
        }
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, sFGUID);
        gbh2.airo = true;
        gbh2.nlw = new SFGUID[]{this.jva};
        this.aad(this.jva, gbh2);
    }

    private void abp(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            this.aac(new nly("Invalid attribute name"));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 16;
        feg2.dqb = ((String)objectArray[2]).trim();
        feg2.agzy = string;
        int n2 = SFAttributeTypes.adw(n);
        switch (n2) {
            case 0: {
                boolean bl;
                feg2.ahab = bl = Boolean.parseBoolean((String)objectArray[1]);
                break;
            }
            case 2: {
                float f = 0.0f;
                try {
                    f = Float.valueOf((String)objectArray[1]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    this.aac(new nly("Invalid attribute value"));
                    return;
                }
                feg2.ahaa = f;
                break;
            }
            case 3: {
                int n3 = 0;
                try {
                    n3 = Integer.valueOf((String)objectArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    this.aac(new nly("Invalid attribute value"));
                    return;
                }
                feg2.agzz = n3;
                break;
            }
            default: {
                this.aac(new nly("Invalid attribute data type"));
                return;
            }
        }
        this.MessageDelegator.abc(feg2);
    }

    private void abq(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = 0;
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyForAttribute", "setPVPAttribute() " + String.valueOf(numberFormatException));
        }
        if (n < 0) {
            n = 0;
        }
        if (n > 1) {
            n = 1;
        }
        afx afx2 = new afx();
        afx2.setType(11104);
        afx2.aet(n);
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, this.ahq(true));
        eof2.gqd = afx2;
        this.aad(this.jva, eof2);
    }

    private void abr(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "setAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl = true;
        SFGUID sFGUID = this.ahq(bl);
        if (sFGUID == null) {
            return;
        }
        afm afm2 = null;
        int n2 = SFAttributeTypes.adw(n);
        switch (n2) {
            case 0: {
                boolean bl2 = Boolean.parseBoolean((String)objectArray[1]);
                afs afs2 = new afs();
                afs2.setType(n);
                afs2.acc(bl2);
                afm2 = afs2;
                break;
            }
            case 2: {
                float f = 0.0f;
                try {
                    f = Float.valueOf((String)objectArray[1]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFChatProxyForAttribute", "setAttribute() " + String.valueOf(numberFormatException));
                    return;
                }
                eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
                eoc2.afrw = 2;
                eoc2.AttributeType = n;
                eoc2.afrx = f;
                this.aad(this.jva, eoc2);
                return;
            }
            case 3: {
                int n3 = 0;
                try {
                    n3 = Integer.valueOf((String)objectArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFChatProxyForAttribute", "setAttribute() " + String.valueOf(numberFormatException));
                    return;
                }
                afx afx2 = new afx();
                afx2.setType(n);
                afx2.aet(n3);
                afm2 = afx2;
                break;
            }
            case 7: {
                String string2 = (String)objectArray[1];
                agi agi2 = new agi();
                agi2.setType(n);
                agi2.ach(string2);
                afm2 = agi2;
                break;
            }
            default: {
                nhv.aav(5, "SFChatProxyForAttribute", "setAttribute() Invalid datatype provided: " + n2);
                return;
            }
        }
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, sFGUID);
        eof2.gqd = afm2;
        this.aad(this.jva, eof2);
    }

    private void abs(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "setAttributeToMax() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 4;
        eoc2.AttributeType = n;
        this.aad(this.jva, eoc2);
    }

    private void abt(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "setAttributeToMin() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 5;
        eoc2.AttributeType = n;
        this.aad(this.jva, eoc2);
    }

    private void abu(Object[] objectArray) {
        SFGUID sFGUID = this.ahv((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        String string = (String)objectArray[1];
        int n = SFAttributeTypes.ace(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForAttribute", "setItemAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        afm afm2 = null;
        int n2 = SFAttributeTypes.adw(n);
        switch (n2) {
            case 0: {
                boolean bl = Boolean.parseBoolean((String)objectArray[2]);
                afs afs2 = new afs();
                afs2.setType(n);
                afs2.acc(bl);
                afm2 = afs2;
                break;
            }
            case 2: {
                float f = 0.0f;
                try {
                    f = Float.valueOf((String)objectArray[2]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFChatProxyForAttribute", "setItemAttribute() " + String.valueOf(numberFormatException));
                    return;
                }
                eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
                eoc2.afrw = 2;
                eoc2.AttributeType = n;
                eoc2.afrx = f;
                this.aad(this.jva, eoc2);
                return;
            }
            case 3: {
                int n3 = 0;
                try {
                    n3 = Integer.valueOf((String)objectArray[2]);
                }
                catch (NumberFormatException numberFormatException) {
                    nhv.aav(5, "SFChatProxyForAttribute", "setItemAttribute() " + String.valueOf(numberFormatException));
                    return;
                }
                afx afx2 = new afx();
                afx2.setType(n);
                afx2.aet(n3);
                afm2 = afx2;
                break;
            }
            case 7: {
                String string2 = (String)objectArray[2];
                agi agi2 = new agi();
                agi2.setType(n);
                agi2.ach(string2);
                afm2 = agi2;
                break;
            }
            default: {
                nhv.aav(5, "SFChatProxyForAttribute", "setItemAttribute() Invalid datatype provided: " + n2);
                return;
            }
        }
        eof eof2 = (eof)this.MessageDelegator.aap(10757, this.GUID, sFGUID);
        eof2.gqd = afm2;
        this.aad(this.jva, eof2);
    }

    private void abv(Object[] objectArray) {
        SFGUID sFGUID;
        float f = ((nfu)objectArray[0]).sbe();
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 2;
        eoc2.AttributeType = 352;
        eoc2.afrx = f;
        this.aad(this.jva, eoc2);
        eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 2;
        eoc2.AttributeType = 384;
        eoc2.afrx = f;
        this.aad(this.jva, eoc2);
        eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 2;
        eoc2.AttributeType = 400;
        eoc2.afrx = f;
        this.aad(this.jva, eoc2);
    }

    private void abw(Object[] objectArray) {
        SFGUID sFGUID;
        boolean bl = true;
        if (objectArray.length == 1) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        eoc eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 4;
        eoc2.AttributeType = 352;
        this.aad(this.jva, eoc2);
        eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 4;
        eoc2.AttributeType = 384;
        this.aad(this.jva, eoc2);
        eoc2 = (eoc)this.MessageDelegator.aap(10755, this.GUID, sFGUID);
        eoc2.afrw = 4;
        eoc2.AttributeType = 400;
        this.aad(this.jva, eoc2);
    }
}

