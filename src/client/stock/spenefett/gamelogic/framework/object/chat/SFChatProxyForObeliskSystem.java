// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForObeliskSystem$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class SFChatProxyForObeliskSystem
extends bkm {
    private boolean Initialized = false;
    private SFGUID kfg;

    public SFChatProxyForObeliskSystem() {
        super(new bbf(SFChatProxyForObeliskSystem.class, bja.jtu, "ChatProxyForObeliskSystem", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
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
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            default: 
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        SFChatProxyForObeliskSystem$CommandTypes[] sFChatProxyForObeliskSystem$CommandTypesArray = (SFChatProxyForObeliskSystem$CommandTypes[])SFChatProxyForObeliskSystem$CommandTypes.class.getEnumConstants();
        SFChatProxyForObeliskSystem$CommandTypes sFChatProxyForObeliskSystem$CommandTypes = sFChatProxyForObeliskSystem$CommandTypesArray[n];
        switch (sFChatProxyForObeliskSystem$CommandTypes.ordinal()) {
            case 0: {
                this.afw(objectArray);
                break;
            }
            case 1: {
                this.afx(objectArray);
                break;
            }
            case 2: {
                this.afy(objectArray);
                break;
            }
            case 3: {
                this.afz(objectArray);
                break;
            }
            case 4: {
                this.aga(objectArray);
                break;
            }
            case 5: {
                this.agb(objectArray);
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
        super.cnd();
        this.Initialized = true;
        this.kfg = net.acu(net.bpau, 102);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForObeliskSystem$CommandTypes.GM_OBELISK_LIST_ALL, new nmc("Lists all existing obelisks"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForObeliskSystem$CommandTypes.GM_OBELISK_LIST_PENDING_SPAWN, new nmc("Lists obelisk chests that haven't successfully spawned yet"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForObeliskSystem$CommandTypes.GM_OBELISK_LIST_SPAWNED_CHESTS, new nmc("Lists obelisk chests that have successfully spawned"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForObeliskSystem$CommandTypes.GM_OBELISK_LIST_EXCLUDING_CHESTS, new nmc("Lists obelisks ignoring all chests"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForObeliskSystem$CommandTypes.GM_OBELISK_LIST_UNCLAIMED_ALTAR_OBELISKS, new nmc("Lists all altars that have an obelisk according to obelisk system manager, but have not reported to it"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForObeliskSystem$CommandTypes.GM_OBELISK_PURGE_UNCLAIMED_ALTAR_OBELISKS, new nmc("Deletes all obelisks listed by GM_OBELISK_LIST_UNCLAIMED_ALTAR_OBELISKS"), new SFChatCommandParameter[0]);
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForObeliskSystem$CommandTypes sFChatProxyForObeliskSystem$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForObeliskSystem$CommandTypes.ordinal(), sFChatProxyForObeliskSystem$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void afw(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.kfg);
        feg2.rjq = 55;
        this.MessageDelegator.abd(feg2);
    }

    private void afx(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.kfg);
        feg2.rjq = 56;
        this.MessageDelegator.abd(feg2);
    }

    private void afy(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.kfg);
        feg2.rjq = 57;
        this.MessageDelegator.abd(feg2);
    }

    private void afz(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.kfg);
        feg2.rjq = 58;
        this.MessageDelegator.abd(feg2);
    }

    private void aga(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.kfg);
        feg2.rjq = 59;
        this.MessageDelegator.abd(feg2);
    }

    private void agb(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.kfg);
        feg2.rjq = 60;
        this.MessageDelegator.abd(feg2);
    }
}

