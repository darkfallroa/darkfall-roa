// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gui.darkfall.chat.SFChatUICommand;

public class kzq
extends hwv {
    private static irt[] kRg = new irt[]{new irt(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_CONFIGURE_GLOBAL, "Configure global chat options", new aan[0]), new irt(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_CONFIGURE_WINDOW, "Configure the current chat window", new aan[0]), new irt(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_CONFIGURE_TAB, "Configure the current chat tab", new aan[0]), new irt(SFPlayerAccessLevelType.PLAYER, SFChatUICommand.CHAT_RENAME_WINDOW, "Rename the current chat window", new aan("title", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("New window title")))};

    public kzq() {
        super(new ahr(kzq.class, hwv.iDE, "ChatProxyForChatGui", new ezp[0], null));
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        if (n2 < 0 || n2 >= SFChatUICommand.values().length) {
            super.a(n2, objectArray, string);
            return;
        }
        hni hni2 = (hni)this.MessageDelegator.a(2329, this.getGUID(), bvd.cXH);
        hni2.irb = SFChatUICommand.values()[n2];
        hni2.irc = objectArray;
        hni2.bmb = string;
        this.MessageDelegator.d(hni2);
    }

    @Override
    protected final void A() {
        super.A();
        for (int i2 = 0; i2 < kRg.length; ++i2) {
            this.a(kzq.kRg[i2].jeY, kzq.kRg[i2].jeW.ordinal(), kzq.kRg[i2].jeW.name().toLowerCase(), (hbe)new fsj(kzq.kRg[i2].cIj), kzq.kRg[i2].jeX);
        }
    }

    @Override
    protected final void B() {
        this.byv();
        super.B();
    }
}

