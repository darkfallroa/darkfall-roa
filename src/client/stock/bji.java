// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gui.darkfall.chat.SFChatUICommand;

public class bji
extends bja {
    private static bjj[] jww = new bjj[]{new bjj(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_CONFIGURE_GLOBAL, "Configure global chat options", new SFChatCommandParameter[0]), new bjj(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_CONFIGURE_WINDOW, "Configure the current chat window", new SFChatCommandParameter[0]), new bjj(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_CONFIGURE_TAB, "Configure the current chat tab", new SFChatCommandParameter[0]), new bjj(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_RENAME_WINDOW, "Rename the current chat window", new SFChatCommandParameter("title", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("New window title"))), new bjj(SFPlayerAccessLevelType.ADMIN, SFChatUICommand.GM_DYNAMIC_PORTALS, "Open the dynamic portal manager", new SFChatCommandParameter[0]), new bjj(SFPlayerAccessLevelType.ADMIN, SFChatUICommand.GM_PLAY_SOUND, "Open the GM play sound window", new SFChatCommandParameter[0])};

    public bji() {
        super(new bbf(bji.class, bja.jtu, "ChatProxyForChatGui", new dao[0], null));
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        if (n < 0 || n >= SFChatUICommand.values().length) {
            super.aab(n, objectArray, string);
            return;
        }
        evb evb2 = (evb)this.MessageDelegator.aap(2329, this.getGUID(), net.bpct);
        evb2.agdh = SFChatUICommand.values()[n];
        evb2.agdi = objectArray;
        evb2.jtj = string;
        this.MessageDelegator.abc(evb2);
    }

    @Override
    protected final void cnd() {
        super.cnd();
        for (int i = 0; i < jww.length; ++i) {
            this.aaa(bji.jww[i].jwz, bji.jww[i].jwx.ordinal(), bji.jww[i].jwx.name().toLowerCase(), new nmc(bji.jww[i].Description), bji.jww[i].jwy);
        }
    }

    @Override
    protected final void cne() {
        this.dta();
        super.cne();
    }
}

