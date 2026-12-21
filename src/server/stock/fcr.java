// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class fcr
extends esw
implements lct {
    private int fWr = 1;
    private cir fWs = new cir();
    private Map fWt = kvs.cgJ();
    private Map fWu = kvs.cgJ();
    private double fWv;
    private static hub[] fWw = new hub[0];

    private int aMY() {
        return this.fWr++;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void u(String string, int n2) {
        if (n2 < 50000) {
            return;
        }
        if (n2 >= 0x100000) {
            return;
        }
        gcm gcm2 = new gcm(string, n2);
        gcm2.hdu = this.aMY();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.setContext(gcm2.hdu);
        bck2.dw("Darkfall_Read");
        bck2.dx("SELECT Resources from login_onetimeresource where GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND AccountName='" + string + "'");
        this.MessageDelegator.b(bck2);
        this.fWu.put(gcm2.hdu, gcm2);
    }

    public void g(ekn ekn2) {
        gcm gcm2 = (gcm)this.fWu.remove(ekn2.getContext());
        if (gcm2 == null) {
            return;
        }
        if (ekn2.getContext() == gcm2.hdu) {
            gcm2.hds = 0;
            boolean bl2 = gcm2.hdq = ekn2.aDP().bxb() != null && ekn2.aDP().bxb().length > 0;
            if (gcm2.hdq) {
                if (ekn2.aDP().bxb().length != 1) {
                    return;
                }
                gcm2.hds = ((cwa)ekn2.aDP().bxb()[0].bqM()[0]).getValue();
            }
            for (int i2 = 0; i2 < fWw.length; ++i2) {
                int n2 = 1 << i2;
                if ((gcm2.hds & n2) != 0) continue;
                gcm2.hdt |= n2;
            }
            if (gcm2.hdt == 0) {
                return;
            }
            gcm2.hdu = 0;
            gcm2.hdr = this.fWv + 300.0;
            this.fWs.a(this.fWv + 10.0, gcm2);
        } else if (ekn2.getContext() == gcm2.hdv) {
            SFGUID sFGUID = bvd.jH(gcm2.M);
            for (int i3 = 0; i3 < fWw.length; ++i3) {
                int n3 = 1 << i3;
                if ((gcm2.hdt & n3) == 0) continue;
                ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), sFGUID);
                int[] nArray = new int[1];
                int[] nArray2 = new int[1];
                nArray[0] = hsj.bvJ().getType(fcr.fWw[i3].ResourceName);
                nArray2[0] = fcr.fWw[i3].cxD;
                ceu2.aMt = nArray2;
                ceu2.ResourceTypes = nArray;
                ceu2.jse = true;
                this.MessageDelegator.w(ceu2);
            }
            gcm2.hdv = 0;
        } else assert (false);
    }

    private void a(apm apm2) {
        gcm gcm2 = (gcm)this.fWt.remove(apm2.cC());
        if (gcm2 == null) {
            return;
        }
        if (apm2.bp != null) {
            gcm2.hdp = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.a((apm)sFMessageBase);
                return;
            }
            case 7956: {
                return;
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.getMessageType() == 260) {
            this.g((ekn)sFMiddlewareMessage);
        } else {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fWv = sFGameTime.TotalTime;
        gcm gcm2 = (gcm)this.fWs.V(this.fWv);
        if (gcm2 == null) {
            return;
        }
        if (!gcm2.hdp) {
            if (this.fWv > gcm2.hdr) {
                return;
            }
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), bvd.jH(gcm2.M));
            ggn2.aNN = 2;
            this.MessageDelegator.d(ggn2);
            this.fWt.put(ggn2.alC(), gcm2);
            this.fWs.a(this.fWv + 10.0, gcm2);
            return;
        }
        gcm2.hds |= gcm2.hdt;
        String string = !gcm2.hdq ? "INSERT INTO login_onetimeresource(GameID, WorldID, AccountName, Resources) VALUES(" + hip.bba + "," + hip.bbb + "," + "'" + gcm2.gS + "'," + gcm2.hds + ")" : "UPDATE login_onetimeresource SET Resources=" + gcm2.hds + " WHERE " + "GameID=" + hip.bba + " AND WorldID=" + hip.bbb + " AND AccountName='" + gcm2.gS + "'";
        gcm2.hdv = this.aMY();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), bvd.cUx);
        bck2.setContext(gcm2.hdv);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
        this.fWu.put(gcm2.hdv, gcm2);
    }
}

