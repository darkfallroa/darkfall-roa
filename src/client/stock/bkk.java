// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGamelogicInfo;

public class bkk
extends bja {
    private static final int kry = 0;
    private static final int krz = 2;
    private static final SFChatCommandParameter[] ksa = new SFChatCommandParameter[]{new SFChatCommandParameter("Traderoute Name", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("Gold Spent", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp), new SFChatCommandParameter("Time Completed In", SFChatCommandParameter$TYPE.DOUBLE, false, nfb.bqdp), new SFChatCommandParameter("Packages Bought", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final dao[] ksb = new dao[0];
    public static final bbf ksc = new bbf(bkk.class, bja.jtu, "ChatProxyTradeRouteSystem", ksb, null);
    private boolean Initialized;

    public bkk() {
        super(ksc);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "traderoute_rewards", nfb.bqdp, ksa);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                assert (objectArray.length == 4) : objectArray.length;
                double d = ((nfi)objectArray[1]).sas();
                int n2 = ((ngj)objectArray[2]).sfm();
                int n3 = ((ngj)objectArray[3]).sfm();
                List list = ((dre)SFGamelogicInfo.ser().get(objectArray[0])).aaa(d, n2, n3);
                for (nhz nhz2 : list) {
                    nly nly2 = new nly("You would have got " + String.valueOf(nhz2.bszv) + " " + String.valueOf(nhz2.bszw) + ".");
                    this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nly2);
                }
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25602: {
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

