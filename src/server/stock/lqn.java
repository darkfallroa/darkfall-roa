// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lqn
extends esw {
    private fxj lrf = null;
    public static final int lrg = 10;
    public static final long lrh = 259200000L;
    public static final long lri = 1123200000L;
    public static final double lrj = 3600.0;
    public static final long lrk = 21600000L;
    public static final float lrl = 1.1f;
    private double lrm = 0.0;
    private long lrn = 0L;
    private SFVector3 lro = null;
    private jei lrp = null;
    private fwj lrq = null;
    private fwj lrr = null;
    private static final int lrs = 1;
    private static final int lrt = 2;
    private boolean lru = false;
    private boolean lrv = false;
    private guu lrw = null;
    private String lrx = null;

    public lqn(fxj fxj2) {
        assert (fxj2 != null);
        this.lrf = fxj2;
        this.lrn = System.currentTimeMillis();
        this.rd();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.gs(1);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.lrq != null) {
            this.c(this.lrq);
            this.lrq = null;
        }
        if (this.lrr != null) {
            this.c(this.lrr);
            this.lrr = null;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19458: {
                this.c((hgk)sFMessageBase);
                break;
            }
            case 23825: {
                this.a((huj)sFMessageBase);
                break;
            }
            case 23823: {
                this.a((guu)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.lrf.aXR() && !this.lru) {
            this.cpq();
        }
    }

    public void cpo() {
    }

    private void a(String string, String string2, SFGUID sFGUID, int n2) {
        this.lrm = this.MessageDelegator.yx().TotalTime;
        this.lrn = System.currentTimeMillis();
        assert (this.lrr != null);
        if (this.lrr != null) {
            this.c(this.lrr);
            this.lrr = null;
        }
        assert (this.lrq == null);
        if (this.lrq == null) {
            this.gs(1);
        }
        this.lrx = string + " " + string2;
        if (this.lrf.aYd() == null) {
            return;
        }
        this.lrf.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAX_PAID_BY_PLAYER, new fsj(this.lrx), new fsj(Integer.toString(n2)));
    }

    protected void cpp() {
        this.lrm = this.MessageDelegator.yx().TotalTime;
        this.lrn = System.currentTimeMillis();
        this.lrx = null;
        if (this.lrr != null) {
            this.c(this.lrr);
            this.lrr = null;
        }
        if (this.lrq == null) {
            this.gs(1);
        }
    }

    private void cpq() {
        boolean bl2;
        if (this.lrm + 3600.0 > this.MessageDelegator.yx().TotalTime) {
            return;
        }
        this.lrm = this.MessageDelegator.yx().TotalTime;
        long l2 = System.currentTimeMillis() - this.lrn;
        boolean bl3 = bl2 = l2 < 259200000L;
        if (bl2) {
            if (this.lrr != null) {
                this.c(this.lrr);
                this.lrr = null;
                assert (this.lrq == null);
                this.gs(1);
            } else if (this.lrq == null) {
                // empty if block
            }
        } else {
            if (this.lrq != null) {
                this.c(this.lrq);
                this.lrq = null;
                assert (this.lrr == null);
                this.gs(2);
            } else if (this.lrr == null) {
                // empty if block
            }
            if (this.lrn + 1123200000L > System.currentTimeMillis()) {
                String string = "";
                long l3 = this.lrn + 1123200000L - System.currentTimeMillis();
                if (l3 <= 0L) {
                    l3 = 1L;
                }
                if ((l3 /= 1000L) <= 0L) {
                    l3 = 1L;
                }
                if ((l3 /= 60L) <= 0L) {
                    l3 = 1L;
                }
                if ((l3 /= 60L) < 24L) {
                    string = l3 <= 1L ? "Less than 1 hour." : l3 + " hours left.";
                }
                this.lrf.e(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TAX_REMINDER, new fsj(Integer.toString(this.cpr())));
                this.sb("Taxes Not Paid: " + this.cpr() + " Gold. " + string);
            } else {
                this.aXQ();
            }
        }
    }

    private void sa(String string) {
        if (this.lrq == null) {
            return;
        }
        dsy dsy2 = this.lrq.baZ().js(1328);
        if (dsy2 instanceof eme) {
            eme eme2 = (eme)dsy2;
            eme2.ib(string);
        }
    }

    private void sb(String string) {
        if (this.lrr == null) {
            return;
        }
        dsy dsy2 = this.lrr.baZ().js(1328);
        if (dsy2 instanceof eme) {
            eme eme2 = (eme)dsy2;
            eme2.ib(string);
        }
    }

    private void aXQ() {
        this.lrf.aXQ();
        this.cpp();
    }

    private boolean aXP() {
        if (this.lrq == null && this.lrr == null) {
            return true;
        }
        return this.lrq != null;
    }

    private int cpr() {
        if (this.aXP()) {
            return 0;
        }
        long l2 = System.currentTimeMillis() - (this.lrn + 259200000L);
        if (l2 < 0L) {
            // empty if block
        }
        assert (l2 >= 0L);
        if (l2 <= 0L) {
            l2 = 1L;
        }
        long l3 = 259200000L;
        assert (l3 > 0L);
        if (l3 <= 0L) {
            l3 = 1L;
        }
        l2 /= 1000L;
        l3 /= 1000L;
        l2 /= 60L;
        l3 /= 60L;
        int n2 = (int)(l3 /= 60L) * 10;
        int n3 = (int)((float)((int)(l2 /= 60L) * 10) * 1.1f);
        if (n2 <= 0) {
            n2 = 1;
        }
        assert (n2 > 0);
        assert (n3 >= 0);
        int n4 = n2 + n3;
        if (n4 <= 0) {
            n4 = 1;
        }
        return n4;
    }

    private void rd() {
        this.lro = new SFVector3();
        this.lrp = new jei();
        assert (this.lrf.bu() != null);
        if (this.lrf.bu() == null) {
            return;
        }
        Map map2 = ezk.iG(this.lrf.bu().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        dqc dqc2 = (dqc)map2.get("AttachPoint House Flag");
        if (dqc2 == null) {
            assert (false);
        } else {
            this.lro = new SFVector3(dqc2.kD());
            this.lrp = new jei(dqc2.getRotation());
        }
    }

    private void gs(int n2) {
        this.lru = true;
        SFVector3 sFVector3 = new SFVector3(this.lrf.bu().Js());
        jei jei2 = new jei(this.lrf.bu().Jt());
        sFVector3.add(jei2.cx(this.lro));
        jei2.P(this.lrp);
        hyl hyl2 = (hyl)this.MessageDelegator.a(19457, this.getGUID(), bvd.cWB);
        hyl2.j(n2);
        if (n2 == 1) {
            hyl2.S(lft.lfW);
        } else {
            hyl2.S(lft.lfX);
        }
        hyl2.setPosition(sFVector3);
        hyl2.setRotation(jei2);
        hyl2.ep(true);
        hyl2.eu(this.getGUID());
        this.MessageDelegator.w(hyl2);
    }

    private void c(fwj fwj2) {
        assert (fwj2 != null);
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWB);
        cjx2.ex(true);
        cjx2.aw(fwj2.getGUID());
        this.MessageDelegator.w(cjx2);
        this.MessageDelegator.bv(fwj2.getGUID());
    }

    private void c(hgk hgk2) {
        this.lru = false;
        if (hgk2.ac() == 1) {
            if (this.lrr != null) {
                this.c(this.lrr);
                this.lrr = null;
            }
            if (this.lrq != null) {
                assert (false);
                this.c(this.lrq);
                this.lrq = null;
            }
            this.lrq = hgk2.bpJ();
            if (this.lrx != null) {
                this.sa("Taxes paid by " + this.lrx);
            }
        } else if (hgk2.ac() == 2) {
            if (this.lrq != null) {
                this.c(this.lrq);
                this.lrq = null;
            }
            if (this.lrr != null) {
                assert (false);
                this.c(this.lrr);
                this.lrr = null;
            }
            this.lrr = hgk2.bpJ();
            if (this.lrf.aXR()) {
                this.sb("Taxes Not Paid. Currently owing: " + this.cpr() + " Gold");
            } else {
                this.sb("Taxes Not Paid.");
            }
        } else assert (false);
        this.MessageDelegator.a(hgk2.bpJ());
        hgk2.bpJ().jo();
    }

    private void a(huj huj2) {
        hep hep2 = (hep)this.MessageDelegator.a(23826, this.lrf.getGUID(), huj2.cC());
        this.MessageDelegator.a(huj2, hep2);
        if (!this.lrf.aXR()) {
            hep2.hWc = 0;
        }
        hep2.hWc = this.lrv || this.aXP() ? 0 : this.cpr();
        this.MessageDelegator.w(hep2);
    }

    private void a(guu guu2) {
        if (!this.lrf.aXR()) {
            bbc bbc2 = (bbc)this.MessageDelegator.a(23824, this.lrf.getGUID(), guu2.cC());
            this.MessageDelegator.a(guu2, bbc2);
            bbc2.cW = 5;
            bbc2.Amount = 0;
            this.MessageDelegator.w(bbc2);
            return;
        }
        if (this.lrv || this.aXP()) {
            bbc bbc3 = (bbc)this.MessageDelegator.a(23824, this.lrf.getGUID(), guu2.cC());
            this.MessageDelegator.a(guu2, bbc3);
            bbc3.cW = 1;
            bbc3.Amount = 0;
            this.MessageDelegator.w(bbc3);
            return;
        }
        assert (this.cpr() > 0);
        this.lrw = guu2;
        this.lrv = true;
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), guu2.mD);
        kja2.jse = true;
        kja2.ResourceType = lft.las;
        kja2.jW = this.cpr();
        this.MessageDelegator.w(kja2);
    }

    private void b(dmz dmz2) {
        assert (this.lrv);
        assert (this.lrw != null);
        bbc bbc2 = (bbc)this.MessageDelegator.a(23824, this.lrf.getGUID(), this.lrw.cC());
        this.MessageDelegator.a(dmz2, bbc2);
        if (!dmz2.ewz) {
            bbc2.cW = 2;
            bbc2.Amount = this.cpr();
        } else {
            bbc2.cW = 3;
            bbc2.Amount = this.cpr();
            this.a(this.lrw.kV, this.lrw.kW, this.lrw.mD, bbc2.Amount);
        }
        this.MessageDelegator.w(bbc2);
        this.lrv = false;
        this.lrw = null;
    }

    public final long cps() {
        return this.lrn;
    }

    public final void D(long l2) {
        this.lrn = l2;
        long l3 = System.currentTimeMillis() - this.lrn;
        if (l3 <= 0L) {
            this.lrn = System.currentTimeMillis();
        } else {
            long l4 = 1123200000L - l3;
            if (l4 < 21600000L) {
                this.lrn += 21600000L - l4;
            }
        }
    }
}

