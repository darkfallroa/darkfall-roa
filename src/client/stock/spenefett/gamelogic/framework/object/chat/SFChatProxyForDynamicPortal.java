// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForDynamicPortal$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class SFChatProxyForDynamicPortal
extends bkm {
    private SFGUID jva = null;

    public SFChatProxyForDynamicPortal() {
        super(new bbf(SFChatProxyForDynamicPortal.class, bja.jtu, "ChatProxyForDynamicPortal", new dao[0], null));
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
            nhv.aav(5, "SFChatProxyForDynamicPortal", "onChatCommand() PlayerObjectServerGUID not known yet");
            return;
        }
        SFChatProxyForDynamicPortal$CommandTypes[] sFChatProxyForDynamicPortal$CommandTypesArray = (SFChatProxyForDynamicPortal$CommandTypes[])SFChatProxyForDynamicPortal$CommandTypes.class.getEnumConstants();
        SFChatProxyForDynamicPortal$CommandTypes sFChatProxyForDynamicPortal$CommandTypes = sFChatProxyForDynamicPortal$CommandTypesArray[n];
        switch (sFChatProxyForDynamicPortal$CommandTypes.ordinal()) {
            case 0: {
                this.ack(objectArray);
                break;
            }
            case 1: {
                this.acl(objectArray);
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public final void cnd() {
        super.cnd();
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForDynamicPortal$CommandTypes.PORTAL_CREATE, new nmc("Spawns a dynamic portal at your position that teleports to the given destination"), new SFChatCommandParameter[]{new SFChatCommandParameter("type", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("portal type ordinal")), new SFChatCommandParameter("dest_x", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("destination x")), new SFChatCommandParameter("dest_y", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("destination y")), new SFChatCommandParameter("dest_z", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("destination z")), new SFChatCommandParameter("channel", SFChatCommandParameter$TYPE.FLOAT, true, new nmc("channel time in seconds (optional)")), new SFChatCommandParameter("name", SFChatCommandParameter$TYPE.SINGLE_STRING, true, new nmc("optional label"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForDynamicPortal$CommandTypes.PORTAL_DESTROY, new nmc("Destroys the dynamic portal with the given id"), new SFChatCommandParameter[]{new SFChatCommandParameter("id", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("portal id"))});
    }

    @Override
    public final void cne() {
        this.dta();
        super.cne();
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForDynamicPortal$CommandTypes sFChatProxyForDynamicPortal$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForDynamicPortal$CommandTypes.ordinal(), sFChatProxyForDynamicPortal$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            return;
        }
        this.jva = ett2.jva;
    }

    private void ack(Object[] objectArray) {
        int n = ((ngj)objectArray[0]).sfm();
        float f = ((nfu)objectArray[1]).sbe();
        float f2 = ((nfu)objectArray[2]).sbe();
        float f3 = ((nfu)objectArray[3]).sbe();
        float f4 = objectArray.length > 4 ? ((nfu)objectArray[4]).sbe() : 0.0f;
        String string = objectArray.length > 5 ? (String)objectArray[5] : "";
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 67;
        feg2.agzz = n;
        feg2.ahaa = f4;
        feg2.agzy = f + ";" + f2 + ";" + f3 + ";" + string;
        this.MessageDelegator.abc(feg2);
    }

    private void acl(Object[] objectArray) {
        int n = ((ngj)objectArray[0]).sfm();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), this.jva);
        feg2.rjq = 68;
        feg2.agzz = n;
        this.MessageDelegator.abc(feg2);
    }
}

