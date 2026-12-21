// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bjq
extends bja {
    private boolean Initialized = false;
    private SFGUID eiy = null;
    private double kan = -2.0;
    private static final double kao = 3.0;

    public bjq() {
        super(new bbf(bjq.class, bja.jtu, "ChatProxyForEmotes", new dao[0], null));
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
        if (this.eiy == null) {
            return;
        }
        if (n == 0) {
            for (nfm nfm2 : SFGamelogicInfo.sdf().values()) {
                if (nfm2.bsys <= 0) continue;
                this.aab(new nmc(nfm2.bsyt));
            }
            return;
        }
        for (nfm nfm3 : SFGamelogicInfo.sdf().values()) {
            if (nfm3.bsys != n) continue;
            this.atp(nfm3.bsyu);
            return;
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        nmc nmc2 = new nmc("lists all emote chatcommands");
        this.aaa(SFPlayerAccessLevelType.PLAYER, 0, "list_emotes", nmc2, new SFChatCommandParameter[0]);
        nmc2 = new nmc("emote chatcommand");
        for (nfm nfm2 : SFGamelogicInfo.sdf().values()) {
            if (nfm2.bsyt.equals("war_cry_02_NOT-IN-YET")) continue;
            this.aaa(SFPlayerAccessLevelType.PLAYER, nfm2.bsys, nfm2.bsyt, nmc2, new SFChatCommandParameter[0]);
        }
    }

    private void aaa(ett ett2) {
        if (ett2.eiy == null) {
            return;
        }
        this.eiy = ett2.eiy;
    }

    private void atp(int n) {
        if (this.MessageDelegator.fcs().TotalTime < this.kan + 3.0) {
            return;
        }
        this.kan = this.MessageDelegator.fcs().TotalTime;
        fdz fdz2 = (fdz)this.aag(16643, this.eiy);
        fdz2.glg = n;
        fdz2.agvm = true;
        this.aaj(fdz2);
    }
}

