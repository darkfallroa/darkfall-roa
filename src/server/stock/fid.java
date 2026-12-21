// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class fid
extends esw
implements lct {
    private bjr gcV = null;
    private fel gcW = null;
    private boolean gcX;
    private double aoi;
    private int aok = 0;
    private double gcY;
    private boolean gcZ = false;
    private String gda = null;
    private SFVector3 gdb = null;
    private int gdc = -1;
    private int gdd = -1;
    private boolean gde = false;
    private String gdf = null;
    private String gdg = null;
    private Map gdh = kvs.cgz();
    private double StartTime;
    private double Duration;
    private static final String gdi = "%CITYNAME%";
    private static final String gdj = "%RABBITFIRSTNAME%";
    private static final String gdk = "%RABBITLASTNAME%";
    private static final String gdl = "%POWERPOINTSGATHERED%";
    private static final String gdm = "%POWERPOINTSTOTAL%";
    private lcn gdn = null;
    private Map gdo = kvs.cgz();

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 19979: {
                this.b((lxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void b(lxy lxy2) {
        if (lxy2.lBm == 1) {
            this.c(lxy2);
        } else if (lxy2.lBm == 2) {
            if (!this.gcZ) {
                return;
            }
            if (lxy2.lBo == null || lxy2.lBp == null || lxy2.lBq == null) {
                return;
            }
            if (lxy2.lBo.length != lxy2.lBp.length || lxy2.lBq.length != lxy2.lBo.length) {
                return;
            }
            this.aPc();
            this.gdh.clear();
            for (int i2 = 0; i2 < lxy2.lBo.length; ++i2) {
                this.gdh.put(lxy2.lBo[i2], new gms(lxy2.lBp[i2], lxy2.lBq[i2]));
            }
            this.aPd();
        } else if (lxy2.lBm == 3) {
            this.gdd = lxy2.gdd;
            if (this.gdn != null) {
                String string = this.aOY();
                String string2 = this.aOZ();
                this.gdn.rs(string);
                this.gdn.rr(string2);
            }
        }
    }

    private void c(lxy lxy2) {
        if (!lxy2.gcZ) {
            this.aPb();
            return;
        }
        this.gcZ = true;
        this.gcX = lxy2.gcX;
        this.aok = lxy2.aok;
        this.aoi = lxy2.aoi;
        this.gcY = lxy2.gcY;
        this.gda = lxy2.gda;
        this.gdb = lxy2.gdb;
        this.gdc = lxy2.gdc;
        this.gde = lxy2.lBn;
        this.gdf = lxy2.gdf;
        this.gdg = lxy2.gdg;
        this.gdd = lxy2.gdd;
        this.nU();
        this.StartTime = lxy2.aoi;
        this.Duration = lxy2.gcY;
        if (lxy2.lBo != null && lxy2.lBp != null && lxy2.lBq != null && lxy2.lBo.length == lxy2.lBp.length && lxy2.lBq.length == lxy2.lBo.length) {
            for (int i2 = 0; i2 < lxy2.lBo.length; ++i2) {
                this.gdh.put(lxy2.lBo[i2], new gms(lxy2.lBp[i2], lxy2.lBq[i2]));
            }
        }
        this.aPa();
        this.aPd();
    }

    private String iS(String string) {
        if (this.gda != null) {
            string = string.replace(gdi, this.gda);
        }
        if (this.gdf != null) {
            string = string.replace(gdj, this.gdf);
        }
        if (this.gdg != null) {
            string = string.replace(gdk, this.gdg);
        }
        if (this.gdc >= 0) {
            string = string.replace(gdm, Integer.toString(this.gdc));
        }
        if (this.gdd >= 0) {
            string = string.replace(gdl, Integer.toString(this.gdd));
        }
        return string;
    }

    private String aOY() {
        String string;
        if (this.aok == 5) {
            string = this.gcX ? (this.gde ? eab.eZK.h() : eab.eZI.h()) : (this.gde ? eab.eZS.h() : eab.eZQ.h());
        } else {
            assert (this.aok == 6);
            string = this.gcX ? (this.gde ? eab.eZO.h() : eab.eZM.h()) : (this.gde ? eab.eZW.h() : eab.eZU.h());
        }
        string = this.iS(string);
        return string;
    }

    private String aOZ() {
        String string;
        if (this.aok == 5) {
            string = this.gcX ? (this.gde ? eab.eZL.h() : eab.eZJ.h()) : (this.gde ? eab.eZT.h() : eab.eZR.h());
        } else {
            assert (this.aok == 6);
            string = this.gcX ? (this.gde ? eab.eZP.h() : eab.eZN.h()) : (this.gde ? eab.eZX.h() : eab.eZV.h());
        }
        string = this.iS(string);
        return string;
    }

    private void aPa() {
        if (this.aok == 0) {
            return;
        }
        if (!ewv.rQ(this.aok)) {
            return;
        }
        String string = this.aOY();
        String string2 = this.aOZ();
        this.gdn = new lcn();
        this.gdn.setGUID(this.MessageDelegator.DT());
        this.gdn.B(this.aoi + this.Duration);
        this.gdn.rr(string2);
        this.gdn.rs(string);
        this.MessageDelegator.a(this.gdn);
    }

    private void aPb() {
        if (!this.gcZ) {
            return;
        }
        this.nU();
        this.gcZ = false;
        this.aok = 0;
        this.aPc();
    }

    private void aPc() {
        for (SFGUID sFGUID : this.gdo.values()) {
            this.cj(sFGUID);
        }
        this.gdo.clear();
    }

    private void nU() {
        if (this.gdn != null) {
            this.MessageDelegator.bv(this.gdn.getGUID());
            this.gdn = null;
        }
        this.aPc();
    }

    private void aPd() {
        if (this.gda != null && this.gdb != null) {
            this.a(this.MessageDelegator.DT(), this.gdb, this.gda, this.gdc, lft.lbR);
        }
        for (Map.Entry entry : this.gdh.entrySet()) {
            this.a(this.MessageDelegator.DT(), (SFVector3)((gms)entry.getValue()).fGI, (String)entry.getKey(), (Integer)((gms)entry.getValue()).fGJ, lft.lbQ);
        }
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3, String string, int n2, int n3) {
        if (this.gdo.containsKey(string)) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID;
        jly2.Ou = new lns(string + " (" + n2 + ")");
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = n3;
        jly2.egB = sFVector3;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
        this.gdo.put(string, sFGUID);
    }

    private void cj(SFGUID sFGUID) {
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = sFGUID;
        this.MessageDelegator.w(jly2);
        this.MessageDelegator.gA(sFGUID);
    }
}

