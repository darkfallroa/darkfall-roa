// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gxk
extends esw {
    public static final int hMk = 1;
    public static final int hMl = 2;
    public static final int hMm = 3;
    private String hMn = "shaderdefault.xml";
    private SFVector3 hMo = new SFVector3(0.0f, 1500.0f, 0.0f);
    private je hMp = null;
    private je hMq = null;
    private je hMr = null;
    private boolean hMs = true;
    private SFGUID agr = null;
    private int hMt = 1;

    @Override
    public void initialize() {
        if (!this.Initialized && this.MessageDelegator != null) {
            this.bln();
            this.Initialized = true;
        }
    }

    private boolean bln() {
        if (act.agN) {
            this.hMp = new hgd();
            this.hMp.setGUID(this.MessageDelegator.DT());
            this.hMp.oS(this.hMn);
            this.hMp.setObjectDescriptionFilename("gizmos\\gizmo_arrows01.xml");
            this.hMp.setPosition(this.hMo);
            this.hMp.x(new SFVector3());
            this.hMp.setVisible(false);
            this.MessageDelegator.a(this.hMp);
            this.hMq = new isp();
            this.hMq.setGUID(this.MessageDelegator.DT());
            this.hMq.oS(this.hMn);
            this.hMq.setObjectDescriptionFilename("gizmos\\gizmo_rotate01.xml");
            this.hMq.setPosition(this.hMo);
            this.hMq.x(new SFVector3());
            this.hMq.setVisible(false);
            this.MessageDelegator.a(this.hMq);
        }
        return true;
    }

    public void dD(SFGUID sFGUID) {
        if (this.agr == null) {
            if (sFGUID != null) {
                this.v(sFGUID);
            }
        } else if (sFGUID == null) {
            this.w(this.agr);
            this.kT(false);
        } else if (!this.agr.equals(sFGUID)) {
            this.w(this.agr);
            this.v(sFGUID);
        }
        this.agr = sFGUID;
    }

    public void xZ(int n2) {
        int n3 = 0;
        switch (n2) {
            case 1: {
                n3 = n2;
                break;
            }
            case 2: {
                n3 = n2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (n3 != 0 && act.agr != null) {
            this.w(act.agr);
            this.hMt = n3;
            this.v(act.agr);
        }
    }

    private void v(SFGUID sFGUID) {
        je je2 = this.blr();
        if (je2 != null) {
            je2.x(sFGUID);
            je2.setVisible(true);
            bqd bqd2 = (bqd)this.MessageDelegator.ef(1027);
            bqd2.cLh = 3;
            bqd2.c(sFGUID);
            bqd2.i(je2.getGUID());
            bqd2.ey(true);
            this.MessageDelegator.a(bqd2);
        }
    }

    private void w(SFGUID sFGUID) {
        je je2 = this.blr();
        if (je2 != null) {
            je2.w(sFGUID);
            je2.setVisible(false);
        }
    }

    public boolean blo() {
        return this.hMs;
    }

    public void kT(boolean bl2) {
        this.hMs = bl2;
    }

    public SFGUID blp() {
        je je2 = this.blr();
        if (je2 != null) {
            return je2.getGUID();
        }
        return null;
    }

    public int blq() {
        return this.hMt;
    }

    private je blr() {
        switch (this.hMt) {
            case 1: {
                return this.hMp;
            }
            case 2: {
                return this.hMq;
            }
            case 3: {
                return this.hMr;
            }
        }
        assert (false) : "Active Gizmo type [" + this.hMt + "] not found!";
        return null;
    }
}

