// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSubscription$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class dhh
extends hwv {
    private boolean Initialized = false;
    private SFGUID Ix = null;
    private SFGUID HV = null;

    public dhh() {
        super(new ahr(dhh.class, hwv.iDE, "ChatProxyForSubscription", new ezp[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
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
        SFChatProxyForSubscription$CommandTypes[] sFChatProxyForSubscription$CommandTypesArray = (SFChatProxyForSubscription$CommandTypes[])SFChatProxyForSubscription$CommandTypes.class.getEnumConstants();
        SFChatProxyForSubscription$CommandTypes sFChatProxyForSubscription$CommandTypes = sFChatProxyForSubscription$CommandTypesArray[n2];
        switch (sFChatProxyForSubscription$CommandTypes) {
            case SUBSCRIPTION_DUMP_STATE: {
                this.apM();
                break;
            }
            case SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS: {
                this.C(objectArray);
                break;
            }
            case SUBSCRIPTION_PRINT_STATEOBJECT: {
                this.D(objectArray);
                break;
            }
            case SUBSCRIPTION_PRINT_SUBSCRIBER: {
                this.E(objectArray);
                break;
            }
            case SUBSCRIPTION_PRINT_SUBSCRIPTION: {
                this.F(objectArray);
                break;
            }
            case SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED: {
                this.G(objectArray);
                break;
            }
            case SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS: {
                this.apN();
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
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_DUMP_STATE, (hbe)new fsj("dumps all subscription state to server logs"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS, (hbe)new fsj("prints the propertyname of all the ignored properties for all the subscriptions for a specified subscriber"), new aan[]{new aan("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new fsj("the nodeid of the subscriber"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_STATEOBJECT, (hbe)new fsj("prints the content of the stateobject for a specified object"), new aan[]{new aan("object_guid", SFChatCommandParameter$TYPE.STRING, false, new fsj("the guid of the object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIBER, (hbe)new fsj("prints the content of a specified subscriber"), new aan[]{new aan("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new fsj("the nodeID of the subscriber"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIPTION, (hbe)new fsj("prints the content of a subscription object for a subscriber"), new aan[]{new aan("object_guid", SFChatCommandParameter$TYPE.STRING, false, new fsj("the guid of the object")), new aan("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new fsj("the nodeid of the subscriber"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED, (hbe)new fsj("prints the content of all the subscriptions for a subscriber where the state is not CREATED"), new aan[]{new aan("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new fsj("the nodeid of the subscriber"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS, (hbe)new fsj("prints the propertyname of all the properties where its updates are being suppressed for all the stateobjects"), new aan[0]);
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            dkh.c(5, "SFChatProxyForSubscription", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.Ix = lzl2.Ix;
        this.HV = lzl2.cC();
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForSubscription$CommandTypes sFChatProxyForSubscription$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForSubscription$CommandTypes.ordinal(), sFChatProxyForSubscription$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void apM() {
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVZ);
        ern2.FO = 1;
        ern2.mv = this.HV;
        this.a(this.Ix, ern2);
    }

    private void C(Object[] objectArray) {
        SFGUID sFGUID = this.HV;
        if (objectArray.length == 1) {
            int n2 = ((lth)objectArray[0]).intValue();
            if (n2 <= 0) {
                dkh.c(5, "SFChatProxyForSubscription", "printIgnoredUpdatePropertyIDs() Invalid nodeID provided: " + n2);
                return;
            }
            sFGUID = bvd.i(this.HV, n2);
        }
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVZ);
        ern2.FO = 2;
        ern2.mv = sFGUID;
        this.a(this.Ix, ern2);
    }

    private void D(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            dkh.c(5, "SFChatProxyForSubscription", "printStateObject() Invalid objectGUID provided: '" + string + "'");
            return;
        }
        sFGUID = bvd.i(sFGUID, this.Ix.getNodeID());
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVY);
        ern2.FO = 3;
        ern2.bT = sFGUID;
        this.a(this.Ix, ern2);
    }

    private void E(Object[] objectArray) {
        SFGUID sFGUID = this.HV;
        if (objectArray.length == 1) {
            int n2 = ((lth)objectArray[0]).intValue();
            if (n2 <= 0) {
                dkh.c(5, "SFChatProxyForSubscription", "printSubscriber() Invalid nodeID provided: " + n2);
                return;
            }
            sFGUID = bvd.i(this.HV, n2);
        }
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVZ);
        ern2.FO = 4;
        ern2.mv = sFGUID;
        this.a(this.Ix, ern2);
    }

    private void F(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            dkh.c(5, "SFChatProxyForSubscription", "printSubscription() Invalid objectGUID provided: '" + string + "'");
            return;
        }
        sFGUID = bvd.i(sFGUID, this.Ix.getNodeID());
        SFGUID sFGUID2 = this.HV;
        if (objectArray.length == 2) {
            int n2 = ((lth)objectArray[1]).intValue();
            if (n2 <= 0) {
                dkh.c(5, "SFChatProxyForSubscription", "printSubscription() Invalid nodeID provided: " + n2);
                return;
            }
            sFGUID2 = bvd.i(this.HV, n2);
        }
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVZ);
        ern2.FO = 5;
        ern2.mv = sFGUID2;
        ern2.bT = sFGUID;
        this.a(this.Ix, ern2);
    }

    private void G(Object[] objectArray) {
        SFGUID sFGUID = this.HV;
        if (objectArray.length == 1) {
            int n2 = ((lth)objectArray[0]).intValue();
            if (n2 <= 0) {
                dkh.c(5, "SFChatProxyForSubscription", "printSubscriptionsNotYetCreated() Invalid nodeID provided: " + n2);
                return;
            }
            sFGUID = bvd.i(this.HV, n2);
        }
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVZ);
        ern2.FO = 6;
        ern2.mv = sFGUID;
        this.a(this.Ix, ern2);
    }

    private void apN() {
        ern ern2 = (ern)this.MessageDelegator.a(16652, this.GUID, bvd.cVY);
        ern2.FO = 7;
        this.a(this.Ix, ern2);
    }
}

