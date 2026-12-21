// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bdm {
    private final float iow = 0.05f;
    private final double iox = 0.08;
    private final double ioy = 1.0;
    private double ioz = 1.5707963267948966;
    private double ipa = 2.0;
    private double ipb = 7.0;
    private double ipc;
    private SFGUID ieq;
    private SFGUID GUID;
    private final bfw ipd;
    private SFVector3 ipe = new SFVector3();
    private SFVector3 Position;
    private float avg;
    private float ipf;
    private boolean ipg;
    private boolean cjmz = true;
    private final bgi iph = new bgi(12, 4);
    private final bgi ipi = new bgi(60, 20);
    private final bgi ipj = new bgi(60, 20);
    private ekm MessageDelegator;
    private int ipk;

    public SFVector3 getPosition() {
        return this.Position;
    }

    public float dci() {
        return this.avg;
    }

    public int rgi() {
        return this.ipk;
    }

    public void abn(double d) {
        this.ipa = d;
    }

    public void ago(boolean bl) {
        this.ipg = bl;
    }

    public void bug(boolean bl) {
        this.cjmz = bl;
    }

    public void abo(double d) {
        this.ipb = d;
    }

    public void abp(double d) {
        this.ioz = d;
    }

    public boolean dcj() {
        return this.MessageDelegator == null || this.GUID == null || this.ieq == null;
    }

    public void aaa(ekm ekm2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.MessageDelegator = ekm2;
        this.GUID = sFGUID;
        this.ieq = sFGUID2;
    }

    public bdm(SFVector3 sFVector3, float f, bfw bfw2) {
        this.ipd = bfw2;
        this.ipk = 0;
        this.Position = sFVector3.createCopy();
        this.avg = f;
        this.ipc = 0.0;
    }

    private void aca(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        if (this.ipd == null) {
            return;
        }
        float f = this.ipd.dmb();
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.x = (float)((double)sFVector32.x - (double)f * Math.sin(this.avg));
        sFVector32.z = (float)((double)sFVector32.z - (double)f * Math.cos(this.avg));
        sFVector32.y = this.ipd.acl(sFVector32);
        if (sFVector32.y == -3.4028235E38f || sFVector3.y == -3.4028235E38f) {
            return;
        }
        sFVector32.subtract(sFVector3);
        sFVector32.normalize();
        this.ipf = 0.8f * (float)this.ipj.aac(this.ipk, Math.asin(sFVector32.y));
    }

    private void acb(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        if (this.ipd == null) {
            return;
        }
        float f = this.ipd.acl(sFVector3);
        if (f == -3.4028235E38f) {
            return;
        }
        sFVector3.y = f;
    }

    private void abq(double d) {
        if (d > 0.08 * this.ipc) {
            d = 0.08 * this.ipc;
        }
        this.Position.x = (float)((double)this.Position.x - d * Math.sin(this.avg));
        this.Position.z = (float)((double)this.Position.z - d * Math.cos(this.avg));
        float f = this.Position.y;
        this.acb(this.Position);
        this.Position.y = 0.05f + (float)this.iph.aac(this.ipk, this.Position.y);
    }

    private void agp(boolean bl) {
        this.ipc = this.ipa;
        if (bl) {
            this.ipc = this.ipb;
        }
        if (this.cjmz) {
            double d = Math.max(0.0, Math.cos(this.ipf));
            this.ipc = Math.max(this.ipa / 4.0, d * this.ipc);
        }
        this.ipc = this.ipi.aac(this.ipk, this.ipc);
    }

    private boolean aei(float f) {
        boolean bl = false;
        float f2 = (float)(0.08 * this.ioz);
        float f3 = f - this.avg;
        while ((double)f3 > Math.PI) {
            f3 = (float)((double)f3 - Math.PI * 2);
        }
        while ((double)f3 < -Math.PI) {
            f3 = (float)((double)f3 + Math.PI * 2);
        }
        if ((double)Math.abs(f3) >= 0.7853981633974483) {
            bl = true;
        }
        if (f3 > f2) {
            f3 = f2;
        }
        if (f3 < -f2) {
            f3 = -f2;
        }
        this.avg += f3;
        while ((double)this.avg > Math.PI) {
            this.avg = (float)((double)this.avg - Math.PI * 2);
        }
        while ((double)this.avg < -Math.PI) {
            this.avg = (float)((double)this.avg + Math.PI * 2);
        }
        return bl;
    }

    public boolean abr(double d) {
        int n = nsl.ajp(d) + 10;
        if (this.ipk == 0) {
            this.ipk = n;
        }
        if (this.ipk < n - 1) {
            this.ipk += 2;
            return true;
        }
        return false;
    }

    public boolean aaa(SFVector2 sFVector2, boolean bl) {
        if (sFVector2 == null) {
            return false;
        }
        this.ipe.x = sFVector2.x - this.Position.x;
        this.ipe.y = 0.0f;
        this.ipe.z = sFVector2.y - this.Position.z;
        double d = this.ipe.length();
        this.agp(bl);
        boolean bl2 = this.aei(SFAIConstants.aci(this.ipe));
        this.abq(d);
        double d2 = 1.0;
        if (bl2) {
            d2 = Math.max(d2, 0.1 + this.ipc / this.ioz);
        }
        this.aca(this.Position);
        return d < d2;
    }

    public void dck() {
        if (this.ieq == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        if (this.GUID == null) {
            return;
        }
        gdb gdb2 = (gdb)this.MessageDelegator.aap(1039, this.GUID, this.ieq);
        gdb2.afva = 3;
        gdb2.Position = this.Position.createCopy();
        float f = 0.0f;
        if (this.ipg) {
            f = nhd.aax(this.ipf, -0.7853982f, 0.7853982f);
        }
        gdb2.Rotation = new nir(f, this.avg, 0.0f);
        gdb2.ipk = this.ipk;
        this.MessageDelegator.abg(gdb2);
    }
}

