// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForAttribute$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class cnr
extends hwv {
    private boolean Initialized = false;
    private SFGUID aAY = null;
    private SFGUID Ix = null;

    public cnr() {
        super(new ahr(cnr.class, hwv.iDE, "ChatProxyForAttribute", new ezp[0], null));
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
        SFChatProxyForAttribute$CommandTypes[] sFChatProxyForAttribute$CommandTypesArray = (SFChatProxyForAttribute$CommandTypes[])SFChatProxyForAttribute$CommandTypes.class.getEnumConstants();
        SFChatProxyForAttribute$CommandTypes sFChatProxyForAttribute$CommandTypes = sFChatProxyForAttribute$CommandTypesArray[n2];
        switch (sFChatProxyForAttribute$CommandTypes) {
            case ATTRIBUTE_ADD: {
                this.o(objectArray);
                break;
            }
            case ATTRIBUTE_ADD_FULL_BLOCKING: {
                this.p(objectArray);
                break;
            }
            case ATTRIBUTE_PRINT_EFFECTIVE_VALUE: {
                this.q(objectArray);
                break;
            }
            case ATTRIBUTE_PRINT_VALUE: {
                this.r(objectArray);
                break;
            }
            case ATTRIBUTE_REMOVE_FULL_BLOCKING: {
                this.t(objectArray);
                break;
            }
            case ATTRIBUTE_SET: {
                this.v(objectArray);
                break;
            }
            case ATTRIBUTE_SET_FOR_PLAYER: {
                this.u(objectArray);
                break;
            }
            case ATTRIBUTE_SET_MAX: {
                this.w(objectArray);
                break;
            }
            case ATTRIBUTE_SET_MIN: {
                this.x(objectArray);
                break;
            }
            case ATTRIBUTE_SET_VITALSTATS: {
                this.z(objectArray);
                break;
            }
            case ATTRIBUTE_SET_VITALSTATS_MAX: {
                this.A(objectArray);
                break;
            }
            case ITEM_ATTRIBUTE_PRINT_VALUE: {
                this.s(objectArray);
                break;
            }
            case ITEM_ATTRIBUTE_SET: {
                this.y(objectArray);
                break;
            }
            case MODIFIER_ADD_FIXED: {
                this.a(objectArray, false);
                break;
            }
            case MODIFIER_ADD_FIXED_AND_PERMANENT: {
                this.a(objectArray, true);
                break;
            }
            case MODIFIER_ADD_TICKABLE: {
                this.b(objectArray, false);
                break;
            }
            case MODIFIER_ADD_TICKABLE_AND_PERMANENT: {
                this.b(objectArray, true);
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
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET, (hbe)new fsj("sets the value of the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new fsj("the value of the attribute"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_FOR_PLAYER, (hbe)new fsj("sets the value of the specified attribute for a player"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new fsj("the value of the attribute")), new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("name of a player"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_ADD, (hbe)new fsj("adds the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new fsj("the value of the attribute")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_ADD_FULL_BLOCKING, (hbe)new fsj("adds an attributeblockingmodifier with full blocking to the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_PRINT_EFFECTIVE_VALUE, (hbe)new fsj("prints the effective value of the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_PRINT_VALUE, (hbe)new fsj("prints the value of the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_REMOVE_FULL_BLOCKING, (hbe)new fsj("removes the attributeblockingmodifier with full blocking from the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_MAX, (hbe)new fsj("sets the value of the specified attribute to its max value"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_MIN, (hbe)new fsj("sets the value of the specified attribute to its min value"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_VITALSTATS, (hbe)new fsj("sets the value of all the vitalstats attributes"), new aan[]{new aan("attribute_value", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the common value of the vitalstats attributes")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ATTRIBUTE_SET_VITALSTATS_MAX, (hbe)new fsj("sets the value of all the vitalstats attributes to their max value"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ITEM_ATTRIBUTE_PRINT_VALUE, (hbe)new fsj("prints the value of the specified attribute for a specified item"), new aan[]{new aan("item_guid", SFChatCommandParameter$TYPE.STRING, false, new fsj("the guid of the item")), new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.ITEM_ATTRIBUTE_SET, (hbe)new fsj("sets the value of the specified attribute for a specified item"), new aan[]{new aan("item_guid", SFChatCommandParameter$TYPE.STRING, false, new fsj("the guid of the item")), new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("attribute_value", SFChatCommandParameter$TYPE.STRING, false, new fsj("the value of the attribute"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_FIXED, (hbe)new fsj("adds a fixed modifier to the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("duration", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the duration of the modifier")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_FIXED_AND_PERMANENT, (hbe)new fsj("adds a fixed modifier to the specified attribute which is converted into a permanent modification on timeout"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("duration", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the duration of the modifier")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_TICKABLE, (hbe)new fsj("adds a tickable modifier to the specified attribute"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("duration", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the duration of the modifier")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForAttribute$CommandTypes.MODIFIER_ADD_TICKABLE_AND_PERMANENT, (hbe)new fsj("adds a tickable modifier to the specified attribute which is converted into a permanent modification on timeout"), new aan[]{new aan("attribute_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the attribute")), new aan("duration", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the duration of the modifier")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
    }

    private SFGUID fv(String string) {
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            dkh.c(5, "SFChatProxyForAttribute", "getItemGUID() Invalid GUIDString provided: '" + string + "'");
            return null;
        }
        if (sFGUID.getNodeID() == this.GUID.getNodeID()) {
            return bvd.i(sFGUID, this.Ix.getNodeID());
        }
        return sFGUID;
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
            dkh.c(5, "SFChatProxyForAttribute", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.aAY = bvd.i(lzl2.Ix, this.GUID.getNodeID());
        this.Ix = lzl2.Ix;
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForAttribute$CommandTypes sFChatProxyForAttribute$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForAttribute$CommandTypes.ordinal(), sFChatProxyForAttribute$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void o(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "addAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 3) {
            bl2 = ((hnz)objectArray[2]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        dsy dsy2 = null;
        int n3 = nc.bf(n2);
        switch (n3) {
            case 0: {
                boolean bl3 = Boolean.parseBoolean((String)objectArray[1]);
                exf exf2 = new exf();
                exf2.setType(n2);
                exf2.hL(bl3);
                dsy2 = exf2;
                break;
            }
            case 2: {
                float f2 = 0.0f;
                try {
                    f2 = Float.valueOf((String)objectArray[1]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFChatProxyForAttribute", "addAttribute() " + numberFormatException);
                    return;
                }
                hmp hmp2 = (hmp)this.MessageDelegator.a(10753, this.GUID, sFGUID);
                hmp2.AttributeType = n2;
                hmp2.AttributeValue = f2;
                this.a(this.Ix, hmp2);
                return;
            }
            case 7: {
                String string2 = (String)objectArray[1];
                eme eme2 = new eme();
                eme2.setType(n2);
                eme2.ib(string2);
                dsy2 = eme2;
                break;
            }
            default: {
                dkh.c(5, "SFChatProxyForAttribute", "addAttribute() Invalid datatype provided: " + n3);
                return;
            }
        }
        dlo dlo2 = (dlo)this.MessageDelegator.a(10754, this.GUID, sFGUID);
        dlo2.dF = dsy2;
        this.a(this.Ix, dlo2);
    }

    private void a(Object[] objectArray, boolean bl2) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "addFixedModifier() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFChatProxyForAttribute", "addFixedModifier() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!nc.bl(n2)) {
            dkh.c(5, "SFChatProxyForAttribute", "addFixedModifier() Attribute '" + string + "' has no related types.");
            return;
        }
        float f2 = ((koz)objectArray[1]).floatValue();
        if (f2 <= 0.0f) {
            dkh.c(5, "SFChatProxyForAttribute", "addFixedModifier() Duration is invalid.");
            return;
        }
        boolean bl3 = true;
        if (objectArray.length == 3) {
            bl3 = ((hnz)objectArray[2]).booleanValue();
        }
        if ((sFGUID = this.eE(bl3)) == null) {
            return;
        }
        float f3 = 15.0f;
        int n3 = mk.ui;
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.Ix);
        dsr2.bm(f2);
        dsr2.Cb(1);
        dsr2.kF(0);
        dsr2.Cc(0);
        dsr2.jU(this.Ix);
        dsr2.Ce(arc.aRB);
        dsr2.ab(n3);
        dsr2.lR(1);
        dsr2.fU(n2);
        dsr2.Cc(0);
        dsr2.fe(0.0f);
        dsr2.fd(f3);
        dsr2.ff(f3);
        if (bl2) {
            dsr2.kF(1);
        }
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, sFGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{dsr2};
        this.a(this.Ix, knr2);
    }

    private void p(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "addFullBlockingForAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFChatProxyForAttribute", "addFullBlockingForAttribute() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!nc.bl(n2)) {
            dkh.c(5, "SFChatProxyForAttribute", "addFullBlockingForAttribute() Attribute '" + string + "' has no related types.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        dkx dkx2 = new dkx();
        dkx2.setGUID(this.Ix);
        dkx2.bm(120.0);
        dkx2.Cb(1);
        dkx2.fU(n2);
        dkx2.Cc(0);
        dkx2.jU(this.Ix);
        dkx2.Cd(lft.kYQ);
        dkx2.Ce(0);
        dkx2.ab(mk.uC);
        dkx2.lR(1);
        dkx2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, sFGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{dkx2};
        this.a(this.Ix, knr2);
    }

    private void b(Object[] objectArray, boolean bl2) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "addTickableModifier() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFChatProxyForAttribute", "addTickableModifier() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!nc.bl(n2)) {
            dkh.c(5, "SFChatProxyForAttribute", "addTickableModifier() Attribute '" + string + "' has no related types.");
            return;
        }
        float f2 = ((koz)objectArray[1]).floatValue();
        if (f2 <= 0.0f) {
            dkh.c(5, "SFChatProxyForAttribute", "addTickableModifier() Duration is invalid.");
            return;
        }
        boolean bl3 = true;
        if (objectArray.length == 3) {
            bl3 = ((hnz)objectArray[2]).booleanValue();
        }
        if ((sFGUID = this.eE(bl3)) == null) {
            return;
        }
        float f3 = 15.0f;
        int n3 = mk.ui;
        int n4 = (int)f2 * 1;
        float f4 = f3 / (float)n4;
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.Ix);
        dsr2.bm(f2);
        dsr2.Cb(1);
        dsr2.kF(4);
        dsr2.Cc(0);
        dsr2.jU(this.Ix);
        dsr2.Ce(arc.aRB);
        dsr2.ab(n3);
        dsr2.lR(1);
        dsr2.fU(n2);
        dsr2.Cc(n4);
        dsr2.fe(f4);
        dsr2.fd(0.0f);
        dsr2.ff(f3);
        if (bl2) {
            dsr2.kF(dsr2.aaB() | 1);
        }
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, sFGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{dsr2};
        this.a(this.Ix, knr2);
    }

    private void q(Object[] objectArray) {
        Object object;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "printAttributeEffectiveValue() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFChatProxyForAttribute", "printAttributeEffectiveValue() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        dll dll2 = (dll)this.MessageDelegator.aKm().bkz().br(this.aAY);
        if (dll2 == null) {
            dkh.c(5, "SFChatProxyForAttribute", "printAttributeEffectiveValue() PlayerObject " + this.aAY + " was not found.");
            return;
        }
        float f2 = 0.0f;
        switch (n2) {
            case 768: {
                f2 = dll2.atL();
                break;
            }
            case 720: 
            case 736: 
            case 752: {
                object = dll2.oD(n2);
                if (object == null) break;
                f2 = ((efr)object).OX();
                break;
            }
            default: {
                if (nc.bt((int)n2).fsN) {
                    object = dll2.oE(n2);
                    if (object == null) break;
                    f2 = ((efr)object).OX();
                    break;
                }
                object = dll2.aup().jt(n2);
                if (object == null) break;
                f2 = ((efr)object).OX();
            }
        }
        object = new lns("Value of attribute '" + string + "' for " + this.aAY + " is " + f2);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{object};
        this.a(heu2);
    }

    private void r(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "printAttributeValue() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        low low2 = (low)this.MessageDelegator.a(10756, this.GUID, sFGUID);
        low2.AttributeType = n2;
        this.a(this.Ix, low2);
    }

    private void s(Object[] objectArray) {
        SFGUID sFGUID = this.fv((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        String string = (String)objectArray[1];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "printItemAttributeValue() AttributeName '" + string + "' is invalid.");
            return;
        }
        low low2 = (low)this.MessageDelegator.a(10756, this.GUID, sFGUID);
        low2.AttributeType = n2;
        this.a(this.Ix, low2);
    }

    private void t(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "removeFullBlockingForAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        if (nc.bf(n2) != 2) {
            dkh.c(5, "SFChatProxyForAttribute", "removeFullBlockingForAttribute() Attribute '" + string + "' is not a floatattribute.");
            return;
        }
        if (!nc.bl(n2)) {
            dkh.c(5, "SFChatProxyForAttribute", "removeFullBlockingForAttribute() Attribute '" + string + "' has no related types.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        hgs hgs2 = (hgs)this.MessageDelegator.a(5379, this.GUID, sFGUID);
        hgs2.hXf = true;
        hgs2.apW = new SFGUID[]{this.Ix};
        this.a(this.Ix, hgs2);
    }

    private void u(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            this.m(new lns("Invalid attribute name"));
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.getGUID(), this.Ix);
        gnw2.FO = 16;
        gnw2.cV = ((String)objectArray[2]).trim();
        gnw2.hwi = string;
        int n3 = nc.bf(n2);
        switch (n3) {
            case 0: {
                boolean bl2;
                gnw2.hwl = bl2 = Boolean.parseBoolean((String)objectArray[1]);
                break;
            }
            case 2: {
                float f2 = 0.0f;
                try {
                    f2 = Float.valueOf((String)objectArray[1]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    this.m(new lns("Invalid attribute value"));
                    return;
                }
                gnw2.hwk = f2;
                break;
            }
            case 3: {
                int n4 = 0;
                try {
                    n4 = Integer.valueOf((String)objectArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    this.m(new lns("Invalid attribute value"));
                    return;
                }
                gnw2.hwj = n4;
                break;
            }
            default: {
                this.m(new lns("Invalid attribute data type"));
                return;
            }
        }
        this.MessageDelegator.d(gnw2);
    }

    private void v(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "setAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl2 = true;
        SFGUID sFGUID = this.eE(bl2);
        if (sFGUID == null) {
            return;
        }
        dsy dsy2 = null;
        int n3 = nc.bf(n2);
        switch (n3) {
            case 0: {
                boolean bl3 = Boolean.parseBoolean((String)objectArray[1]);
                exf exf2 = new exf();
                exf2.setType(n2);
                exf2.hL(bl3);
                dsy2 = exf2;
                break;
            }
            case 2: {
                float f2 = 0.0f;
                try {
                    f2 = Float.valueOf((String)objectArray[1]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFChatProxyForAttribute", "setAttribute() " + numberFormatException);
                    return;
                }
                cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
                cds2.cpc = 2;
                cds2.AttributeType = n2;
                cds2.dzS = f2;
                this.a(this.Ix, cds2);
                return;
            }
            case 3: {
                int n4 = 0;
                try {
                    n4 = Integer.valueOf((String)objectArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFChatProxyForAttribute", "setAttribute() " + numberFormatException);
                    return;
                }
                biu biu2 = new biu();
                biu2.setType(n2);
                biu2.hT(n4);
                dsy2 = biu2;
                break;
            }
            case 7: {
                String string2 = (String)objectArray[1];
                eme eme2 = new eme();
                eme2.setType(n2);
                eme2.ib(string2);
                dsy2 = eme2;
                break;
            }
            default: {
                dkh.c(5, "SFChatProxyForAttribute", "setAttribute() Invalid datatype provided: " + n3);
                return;
            }
        }
        cn cn2 = (cn)this.MessageDelegator.a(10757, this.GUID, sFGUID);
        cn2.dF = dsy2;
        this.a(this.Ix, cn2);
    }

    private void w(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "setAttributeToMax() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 4;
        cds2.AttributeType = n2;
        this.a(this.Ix, cds2);
    }

    private void x(Object[] objectArray) {
        SFGUID sFGUID;
        String string = (String)objectArray[0];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "setAttributeToMin() AttributeName '" + string + "' is invalid.");
            return;
        }
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 5;
        cds2.AttributeType = n2;
        this.a(this.Ix, cds2);
    }

    private void y(Object[] objectArray) {
        SFGUID sFGUID = this.fv((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        String string = (String)objectArray[1];
        int n2 = nc.ai(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForAttribute", "setItemAttribute() AttributeName '" + string + "' is invalid.");
            return;
        }
        dsy dsy2 = null;
        int n3 = nc.bf(n2);
        switch (n3) {
            case 0: {
                boolean bl2 = Boolean.parseBoolean((String)objectArray[2]);
                exf exf2 = new exf();
                exf2.setType(n2);
                exf2.hL(bl2);
                dsy2 = exf2;
                break;
            }
            case 2: {
                float f2 = 0.0f;
                try {
                    f2 = Float.valueOf((String)objectArray[2]).floatValue();
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFChatProxyForAttribute", "setItemAttribute() " + numberFormatException);
                    return;
                }
                cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
                cds2.cpc = 2;
                cds2.AttributeType = n2;
                cds2.dzS = f2;
                this.a(this.Ix, cds2);
                return;
            }
            case 3: {
                int n4 = 0;
                try {
                    n4 = Integer.valueOf((String)objectArray[2]);
                }
                catch (NumberFormatException numberFormatException) {
                    dkh.c(5, "SFChatProxyForAttribute", "setItemAttribute() " + numberFormatException);
                    return;
                }
                biu biu2 = new biu();
                biu2.setType(n2);
                biu2.hT(n4);
                dsy2 = biu2;
                break;
            }
            case 7: {
                String string2 = (String)objectArray[2];
                eme eme2 = new eme();
                eme2.setType(n2);
                eme2.ib(string2);
                dsy2 = eme2;
                break;
            }
            default: {
                dkh.c(5, "SFChatProxyForAttribute", "setItemAttribute() Invalid datatype provided: " + n3);
                return;
            }
        }
        cn cn2 = (cn)this.MessageDelegator.a(10757, this.GUID, sFGUID);
        cn2.dF = dsy2;
        this.a(this.Ix, cn2);
    }

    private void z(Object[] objectArray) {
        SFGUID sFGUID;
        float f2 = ((koz)objectArray[0]).floatValue();
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 2;
        cds2.AttributeType = 352;
        cds2.dzS = f2;
        this.a(this.Ix, cds2);
        cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 2;
        cds2.AttributeType = 384;
        cds2.dzS = f2;
        this.a(this.Ix, cds2);
        cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 2;
        cds2.AttributeType = 400;
        cds2.dzS = f2;
        this.a(this.Ix, cds2);
    }

    private void A(Object[] objectArray) {
        SFGUID sFGUID;
        boolean bl2 = true;
        if (objectArray.length == 1) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        cds cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 4;
        cds2.AttributeType = 352;
        this.a(this.Ix, cds2);
        cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 4;
        cds2.AttributeType = 384;
        this.a(this.Ix, cds2);
        cds2 = (cds)this.MessageDelegator.a(10755, this.GUID, sFGUID);
        cds2.cpc = 4;
        cds2.AttributeType = 400;
        this.a(this.Ix, cds2);
    }
}

