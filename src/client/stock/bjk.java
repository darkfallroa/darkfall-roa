// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage;

public class bjk
extends bja {
    public static final String jxa = ".dfscript";
    private static final int jxb = 0;
    private static final int jxc = 1;
    private static final int jxd = 2;
    private static final int jxe = 3;
    private static final int jxf = 4;
    protected static final int jxg = 5;
    private static final dao[] jxh = new dao[0];
    public static final bbf jxi = new bbf(bjk.class, bja.jtu, "ChatProxyChatInterpreter", jxh, null);
    private static final SFChatCommandParameter[] jxj = new SFChatCommandParameter[]{new SFChatCommandParameter("command", SFChatCommandParameter$TYPE.STRING, true, nfb.bqhi)};
    private static final SFChatCommandParameter[] jxk = new SFChatCommandParameter[]{new SFChatCommandParameter("filename", SFChatCommandParameter$TYPE.STRING, false, nfb.bqhm)};
    private static final SFChatCommandParameter[] jxl = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqhn)};
    private final ndf jxm = new bjl(this);
    private boolean Initialized;

    public bjk() {
        super(jxi);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.ahp(true);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 1: {
                if (objectArray.length == 0) {
                    this.ahy("");
                } else {
                    if (objectArray.length != 1) {
                        assert (false);
                        return;
                    }
                    this.ahy((String)objectArray[0]);
                }
                return;
            }
            case 0: {
                if (objectArray.length != 1) {
                    assert (false);
                    return;
                }
                this.ahw((String)objectArray[0]);
                return;
            }
            case 2: {
                this.dtf();
                return;
            }
            case 3: {
                this.dtg();
                return;
            }
            case 4: {
                if (objectArray.length != 1) {
                    assert (false);
                    return;
                }
                this.ahx((String)objectArray[0]);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    private void ahw(String object) {
        int n = ((String)object).lastIndexOf(File.pathSeparatorChar);
        if (n == -1) {
            n = 0;
        }
        if ((n = ((String)object).indexOf(46, n)) == -1) {
            object = (String)object + jxa;
        }
        fye fye2 = (fye)this.aag(11536, net.bowh);
        fye2.avo("gamelogic_scripts/" + (String)object);
        this.aaj(fye2);
    }

    private void dtf() {
        assert (this.Initialized);
        eue eue2 = (eue)this.MessageDelegator.aap(2310, this.GUID, net.bpdb);
        this.MessageDelegator.abd(eue2);
    }

    private void dtg() {
        assert (this.Initialized);
        nsf.sum().shutdown();
    }

    private void ahx(String string) {
        nhv.aav(5, "/log>", string);
    }

    public void aas(String string, String string2) {
        assert (this.Initialized);
        eua eua2 = (eua)this.aag(2308, net.bpda);
        eua2.mfb = string2;
        eua2.agbj = string;
        this.aaj(eua2);
    }

    private void ahy(String string) {
        assert (this.Initialized);
        etx etx2 = (etx)this.aag(2337, net.bpda);
        etx2.agaw = string;
        this.aaj(etx2);
    }

    private void ahp(boolean bl) {
        this.jua.btpz.aab(bl, SFIOTextFileLoadResponseMessage.class, this.jxm);
        if (bl) {
            this.aaa(SFPlayerAccessLevelType.PLAYER, 1, "help", nfb.bqhd, jxj);
            this.aaa(SFPlayerAccessLevelType.PLAYER, 0, "exec", nfb.bqhj, jxk);
            this.aaa(SFPlayerAccessLevelType.PLAYER, 2, "clear", nfb.bqhl, jtv);
            this.aaa(SFPlayerAccessLevelType.PLAYER, 3, "quit", nfb.bqhg, jtv);
            this.aaa(SFPlayerAccessLevelType.PLAYER, 4, "log", nfb.bqhk, jxl);
        } else {
            this.dta();
        }
    }
}

