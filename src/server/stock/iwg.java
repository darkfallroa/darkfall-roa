// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;

public class iwg
extends hwv {
    public static final String jjS = ".dfscript";
    private static final int jjT = 0;
    private static final int jjU = 1;
    private static final int jjV = 2;
    private static final int jjW = 3;
    private static final int jjX = 4;
    protected static final int Iw = 5;
    private static final ezp[] eH = new ezp[0];
    public static final ahr jjY = new ahr(iwg.class, hwv.iDE, "ChatProxyChatInterpreter", eH, null);
    private static final aan[] jjZ = new aan[]{new aan("command", SFChatCommandParameter$TYPE.STRING, true, eab.ePx)};
    private static final aan[] jka = new aan[]{new aan("filename", SFChatCommandParameter$TYPE.STRING, false, eab.ePB)};
    private static final aan[] jkb = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.ePC)};
    private final aps jkc = new wn(this);
    private boolean Initialized;

    public iwg() {
        super(jjY);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.aD(true);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 1: {
                if (objectArray.length == 0) {
                    this.oA("");
                } else {
                    if (objectArray.length != 1) {
                        assert (false);
                        return;
                    }
                    this.oA((String)objectArray[0]);
                }
                return;
            }
            case 0: {
                if (objectArray.length != 1) {
                    assert (false);
                    return;
                }
                this.oy((String)objectArray[0]);
                return;
            }
            case 2: {
                this.bKO();
                return;
            }
            case 3: {
                this.bKP();
                return;
            }
            case 4: {
                if (objectArray.length != 1) {
                    assert (false);
                    return;
                }
                this.oz((String)objectArray[0]);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    private void oy(String string) {
        int n2 = string.lastIndexOf(File.pathSeparatorChar);
        if (n2 == -1) {
            n2 = 0;
        }
        if ((n2 = string.indexOf(46, n2)) == -1) {
            string = string + jjS;
        }
        awv awv2 = (awv)this.n(11536, bvd.cUQ);
        awv2.aL("gamelogic_scripts/" + string);
        this.a(awv2);
    }

    private void bKO() {
        assert (this.Initialized);
        lyp lyp2 = (lyp)this.MessageDelegator.a(2310, this.GUID, bvd.cXO);
        this.MessageDelegator.w(lyp2);
    }

    private void bKP() {
        assert (this.Initialized);
        cze.ams().shutdown();
    }

    private void oz(String string) {
        dkh.c(5, "/log>", string);
    }

    public void V(String string, String string2) {
        assert (this.Initialized);
        khd khd2 = (khd)this.n(2308, bvd.cXN);
        khd2.bni = string2;
        khd2.krl = string;
        this.a(khd2);
    }

    private void oA(String string) {
        assert (this.Initialized);
        kbp kbp2 = (kbp)this.n(2337, bvd.cXN);
        kbp2.gUW = string;
        this.a(kbp2);
    }

    private void aD(boolean bl2) {
        this.fq.dIH.a(bl2, fkz.class, this.jkc);
        if (bl2) {
            this.a(SFPlayerAccessLevelType.PLAYER, 1, "help", eab.ePs, jjZ);
            this.a(SFPlayerAccessLevelType.PLAYER, 0, "exec", eab.ePy, jka);
            this.a(SFPlayerAccessLevelType.PLAYER, 2, "clear", eab.ePA, iDF);
            this.a(SFPlayerAccessLevelType.PLAYER, 3, "quit", eab.ePv, iDF);
            this.a(SFPlayerAccessLevelType.PLAYER, 4, "log", eab.ePz, jkb);
        } else {
            this.byv();
        }
    }
}

