// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForSubscription$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class SFChatProxyForSubscription
extends bja {
    private boolean Initialized = false;
    private SFGUID jva = null;
    private SFGUID del = null;

    public SFChatProxyForSubscription() {
        super(new bbf(SFChatProxyForSubscription.class, bja.jtu, "ChatProxyForSubscription", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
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
        SFChatProxyForSubscription$CommandTypes[] sFChatProxyForSubscription$CommandTypesArray = (SFChatProxyForSubscription$CommandTypes[])SFChatProxyForSubscription$CommandTypes.class.getEnumConstants();
        SFChatProxyForSubscription$CommandTypes sFChatProxyForSubscription$CommandTypes = sFChatProxyForSubscription$CommandTypesArray[n];
        switch (sFChatProxyForSubscription$CommandTypes.ordinal()) {
            case 0: {
                this.bgp();
                break;
            }
            case 1: {
                this.agy(objectArray);
                break;
            }
            case 2: {
                this.agz(objectArray);
                break;
            }
            case 3: {
                this.aha(objectArray);
                break;
            }
            case 4: {
                this.ahb(objectArray);
                break;
            }
            case 5: {
                this.ahc(objectArray);
                break;
            }
            case 6: {
                this.dwh();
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
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_DUMP_STATE, new nmc("dumps all subscription state to server logs"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_IGNORED_UPDATE_PROPERTYIDS, new nmc("prints the propertyname of all the ignored properties for all the subscriptions for a specified subscriber"), new SFChatCommandParameter[]{new SFChatCommandParameter("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the nodeid of the subscriber"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_STATEOBJECT, new nmc("prints the content of the stateobject for a specified object"), new SFChatCommandParameter[]{new SFChatCommandParameter("object_guid", SFChatCommandParameter$TYPE.STRING, false, new nmc("the guid of the object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIBER, new nmc("prints the content of a specified subscriber"), new SFChatCommandParameter[]{new SFChatCommandParameter("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the nodeID of the subscriber"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIPTION, new nmc("prints the content of a subscription object for a subscriber"), new SFChatCommandParameter[]{new SFChatCommandParameter("object_guid", SFChatCommandParameter$TYPE.STRING, false, new nmc("the guid of the object")), new SFChatCommandParameter("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the nodeid of the subscriber"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUBSCRIPTIONS_NOT_YET_CREATED, new nmc("prints the content of all the subscriptions for a subscriber where the state is not CREATED"), new SFChatCommandParameter[]{new SFChatCommandParameter("subscriber_nodeid", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the nodeid of the subscriber"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForSubscription$CommandTypes.SUBSCRIPTION_PRINT_SUPPRESSED_UPDATE_PROPERTYIDS, new nmc("prints the propertyname of all the properties where its updates are being suppressed for all the stateobjects"), new SFChatCommandParameter[0]);
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            nhv.aav(5, "SFChatProxyForSubscription", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.jva = ett2.jva;
        this.del = ett2.aej();
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForSubscription$CommandTypes sFChatProxyForSubscription$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForSubscription$CommandTypes.ordinal(), sFChatProxyForSubscription$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void bgp() {
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyz);
        feq2.rjq = 1;
        feq2.eeq = this.del;
        this.aad(this.jva, feq2);
    }

    private void agy(Object[] objectArray) {
        SFGUID sFGUID = this.del;
        if (objectArray.length == 1) {
            int n = ((ngj)objectArray[0]).sfm();
            if (n <= 0) {
                nhv.aav(5, "SFChatProxyForSubscription", "printIgnoredUpdatePropertyIDs() Invalid nodeID provided: " + n);
                return;
            }
            sFGUID = net.acu(this.del, n);
        }
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyz);
        feq2.rjq = 2;
        feq2.eeq = sFGUID;
        this.aad(this.jva, feq2);
    }

    private void agz(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            nhv.aav(5, "SFChatProxyForSubscription", "printStateObject() Invalid objectGUID provided: '" + string + "'");
            return;
        }
        sFGUID = net.acu(sFGUID, this.jva.getNodeID());
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyy);
        feq2.rjq = 3;
        feq2.eer = sFGUID;
        this.aad(this.jva, feq2);
    }

    private void aha(Object[] objectArray) {
        SFGUID sFGUID = this.del;
        if (objectArray.length == 1) {
            int n = ((ngj)objectArray[0]).sfm();
            if (n <= 0) {
                nhv.aav(5, "SFChatProxyForSubscription", "printSubscriber() Invalid nodeID provided: " + n);
                return;
            }
            sFGUID = net.acu(this.del, n);
        }
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyz);
        feq2.rjq = 4;
        feq2.eeq = sFGUID;
        this.aad(this.jva, feq2);
    }

    private void ahb(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFGUID sFGUID = SFGUID.fromString(string);
        if (sFGUID == null) {
            nhv.aav(5, "SFChatProxyForSubscription", "printSubscription() Invalid objectGUID provided: '" + string + "'");
            return;
        }
        sFGUID = net.acu(sFGUID, this.jva.getNodeID());
        SFGUID sFGUID2 = this.del;
        if (objectArray.length == 2) {
            int n = ((ngj)objectArray[1]).sfm();
            if (n <= 0) {
                nhv.aav(5, "SFChatProxyForSubscription", "printSubscription() Invalid nodeID provided: " + n);
                return;
            }
            sFGUID2 = net.acu(this.del, n);
        }
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyz);
        feq2.rjq = 5;
        feq2.eeq = sFGUID2;
        feq2.eer = sFGUID;
        this.aad(this.jva, feq2);
    }

    private void ahc(Object[] objectArray) {
        SFGUID sFGUID = this.del;
        if (objectArray.length == 1) {
            int n = ((ngj)objectArray[0]).sfm();
            if (n <= 0) {
                nhv.aav(5, "SFChatProxyForSubscription", "printSubscriptionsNotYetCreated() Invalid nodeID provided: " + n);
                return;
            }
            sFGUID = net.acu(this.del, n);
        }
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyz);
        feq2.rjq = 6;
        feq2.eeq = sFGUID;
        this.aad(this.jva, feq2);
    }

    private void dwh() {
        feq feq2 = (feq)this.MessageDelegator.aap(16652, this.GUID, net.boyy);
        feq2.rjq = 7;
        this.aad(this.jva, feq2);
    }
}

