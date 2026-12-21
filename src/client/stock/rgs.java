// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;
import spenefett.util.instrument.SFMidiCommand;

public class rgs
extends bja {
    private static final int cmqw = 1;
    private static final int cmqx = 2;
    boolean Initialized = false;
    private SFGUID eiy = null;

    public rgs() {
        super(new bbf(rgs.class, bja.jtu, "ChatProxyForInstrument", new dao[0], null));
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
    protected final void aab(int n, Object[] objectArray, String string) {
        nhv.aav(0, "SFChatProxyForInstrument", "onChatCommand() CommandID=" + n + " PlayerObjectGUID=" + String.valueOf(this.eiy));
        if (this.eiy == null) {
            return;
        }
        if (n == 1) {
            rsl rsl2 = (rsl)this.MessageDelegator.aap(16662, this.GUID, net.bpbg);
            rsl2.NoteIndex = -3;
            this.MessageDelegator.abd(rsl2);
            return;
        }
        if (n == 2) {
            String string2 = objectArray != null && objectArray.length > 0 ? (String)objectArray[0] : null;
            this.aaa(SFMidiCommand.csc(string2), string2);
            return;
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected final void cne() {
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void cnd() {
        super.cnd();
        this.Initialized = true;
        nmc nmc2 = new nmc("chatcommand_play_instrument");
        this.aaa(SFPlayerAccessLevelType.PLAYER, 1, "play", nmc2, new SFChatCommandParameter[0]);
        SFChatCommandParameter[] sFChatCommandParameterArray = new SFChatCommandParameter[]{new SFChatCommandParameter("setting", SFChatCommandParameter$TYPE.STRING, true, new nmc("chatcommand_midi_param"))};
        this.aaa(SFPlayerAccessLevelType.PLAYER, 2, "midi", new nmc("chatcommand_midi"), sFChatCommandParameterArray);
        nhv.aav(0, "SFChatProxyForInstrument", "onInitialize() registered chat commands 'play' and 'midi'.");
    }

    private void aaa(ett ett2) {
        if (ett2.eiy == null) {
            return;
        }
        this.eiy = ett2.eiy;
    }

    private void aaa(SFMidiCommand sFMidiCommand, String string) {
        snn snn2 = snn.cyny;
        switch (sFMidiCommand.cyni) {
            case ALL: {
                snn2.csd("");
                this.aab(new nmc("chat_midi_use_all"));
                return;
            }
            case ON: {
                snn2.setEnabled(true);
                this.aab(new nmc("chat_midi_turned_on"));
                return;
            }
            case OFF: {
                snn2.setEnabled(false);
                this.aab(new nmc("chat_midi_turned_off"));
                return;
            }
            case SELECT: {
                int n = sFMidiCommand.cynj;
                smw.aaa(new rgt(this, n, string));
                return;
            }
            case INVALID: {
                this.aac(new nhl("chat_midi_no_such_device", 1).aad(new nly(string == null ? "" : string.trim())));
                return;
            }
        }
        if (!snn2.isEnabled()) {
            this.aab(new nmc("chat_midi_status_off"));
        } else if (snn2.ysr().length() == 0) {
            this.aab(new nhl("chat_midi_status_on", 1).aad(new nmc("chat_midi_all_devices")));
        } else {
            this.aab(new nhl("chat_midi_status_on", 1).aad(new nly(snn2.ysr())));
        }
        smw.aaa(new rgu(this));
    }
}

