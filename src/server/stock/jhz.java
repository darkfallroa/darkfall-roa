// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class jhz
extends esw
implements lct {
    private boolean gcX;
    private boolean jza;
    private double aoi;
    private int aok = 0;
    private double gcY;
    private boolean gcZ = false;
    private String gda = null;
    private SFVector3 gdb = null;
    private int gdc = -1;
    private int aYW;
    private int aYV;
    private int jAF;
    private int gdd = -1;
    private Map gdh = kvs.cgz();
    private List jAG = kvs.cgy();
    private double StartTime;
    private double Duration;
    private static final String gdi = "%CITYNAME%";
    private static final String gdl = "%POWERPOINTSGATHERED%";
    private static final String gdm = "%POWERPOINTSTOTAL%";
    private static final String jAH = "%WALLSLEFT%";
    private static final String jAI = "%SIEGESTONESLEFT%";
    private lcn gdn = null;
    private Map gdo = kvs.cgz();
    private Set jAJ = kvs.cgA();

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
    public void doTick(SFGameTime sFGameTime) {
        if (!hip.icS) {
            this.bQh();
            this.bQi();
            return;
        }
        if (this.gcZ) {
            if ((!this.gdh.isEmpty() || this.gda != null) && this.gdo.isEmpty()) {
                this.aPd();
            }
            if (!this.jAG.isEmpty() && this.jAJ.isEmpty()) {
                this.bQj();
            }
        }
    }

    private void b(lxy lxy2) {
        this.c(lxy2);
    }

    private void c(lxy lxy2) {
        int n2;
        if (!lxy2.gcZ) {
            this.aPb();
            return;
        }
        this.gcZ = true;
        this.gcX = lxy2.gcX;
        this.jza = lxy2.lzE;
        this.aok = lxy2.aok;
        this.aoi = lxy2.aoi;
        this.gcY = lxy2.gcY;
        this.gda = lxy2.gda;
        this.gdb = lxy2.gdb;
        this.gdc = lxy2.gdc;
        this.gdd = lxy2.gdd;
        this.aYV = lxy2.aYV;
        this.aYW = lxy2.aYW;
        this.jAF = lxy2.lBr;
        this.nU();
        this.StartTime = lxy2.aoi;
        this.Duration = lxy2.gcY;
        this.gdh.clear();
        if (lxy2.lBo != null && lxy2.lBp != null && lxy2.lBq != null) {
            if (lxy2.lBo.length == lxy2.lBp.length && lxy2.lBq.length == lxy2.lBo.length) {
                for (n2 = 0; n2 < lxy2.lBo.length; ++n2) {
                    this.gdh.put(lxy2.lBo[n2], new gms(lxy2.lBp[n2], lxy2.lBq[n2]));
                }
            } else assert (false);
        }
        this.jAG.clear();
        if (lxy2.kJg != null && lxy2.lzD != null) {
            if (lxy2.kJg.length == lxy2.lzD.length) {
                for (n2 = 0; n2 < lxy2.lzD.length; ++n2) {
                    this.jAG.add(new gms(lxy2.lzD[n2], lxy2.kJg[n2]));
                }
            } else assert (false);
        }
        this.aPa();
        this.aPd();
        this.bQj();
    }

    private String iS(String string) {
        int n2;
        if (this.gda != null) {
            string = string.replace(gdi, this.gda);
        }
        if (this.gdc >= 0) {
            string = string.replace(gdm, Integer.toString(this.gdc));
        }
        if (this.gdd >= 0) {
            string = string.replace(gdl, Integer.toString(this.gdd));
        }
        if ((n2 = this.aYW - this.jAF) < 0) {
            n2 = 0;
        }
        string = string.replace(jAH, Integer.toString(n2));
        string = string.replace(jAI, Integer.toString(this.jAG.size()));
        return string;
    }

    private String aOY() {
        String string;
        if (this.aok == 1) {
            string = this.gcX ? eab.eZg.h() : eab.eZi.h();
        } else if (this.aok == 2) {
            string = this.gcX ? (this.aYV <= 0 ? eab.eZk.h() : eab.eZm.h()) : (this.aYV <= 0 ? eab.eZo.h() : eab.eZq.h());
        } else if (this.aok == 3) {
            string = this.gcX ? (!this.jza ? (this.aYV <= 0 ? eab.eZs.h() : eab.eZu.h()) : (this.aYV <= 0 ? eab.eZA.h() : eab.eZC.h())) : (!this.jza ? (this.aYV <= 0 ? eab.eZw.h() : eab.eZy.h()) : (this.aYV <= 0 ? eab.eZE.h() : eab.eZG.h()));
        } else {
            assert (this.aok == 4);
            string = this.gcX ? eab.eZM.h() : eab.eZU.h();
        }
        string = this.iS(string);
        return string;
    }

    private String aOZ() {
        String string;
        if (this.aok == 1) {
            string = this.gcX ? eab.eZh.h() : eab.eZj.h();
        } else if (this.aok == 2) {
            string = this.gcX ? (this.aYV <= 0 ? eab.eZl.h() : eab.eZn.h()) : (this.aYV <= 0 ? eab.eZp.h() : eab.eZr.h());
        } else if (this.aok == 3) {
            string = this.gcX ? (!this.jza ? (this.aYV <= 0 ? eab.eZt.h() : eab.eZv.h()) : (this.aYV <= 0 ? eab.eZB.h() : eab.eZD.h())) : (!this.jza ? (this.aYV <= 0 ? eab.eZx.h() : eab.eZz.h()) : (this.aYV <= 0 ? eab.eZF.h() : eab.eZH.h()));
        } else {
            assert (this.aok == 4);
            string = this.gcX ? eab.eZN.h() : eab.eZV.h();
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
        this.gdh.clear();
        this.jAG.clear();
        this.gda = null;
        this.gdb = null;
        this.gdc = 0;
        this.gcZ = false;
        this.aok = 0;
    }

    private void bQh() {
        for (SFGUID sFGUID : this.gdo.values()) {
            this.cj(sFGUID);
            this.MessageDelegator.gA(sFGUID);
        }
        this.gdo.clear();
    }

    private void bQi() {
        for (SFGUID sFGUID : this.jAJ) {
            this.cj(sFGUID);
            this.MessageDelegator.gA(sFGUID);
        }
        this.jAJ.clear();
    }

    private void nU() {
        if (this.gdn != null) {
            this.MessageDelegator.bv(this.gdn.getGUID());
            this.gdn = null;
        }
        this.bQh();
        this.bQi();
    }

    private void aPd() {
        if (this.gda != null && this.gdb != null) {
            this.b(this.MessageDelegator.DT(), this.gdb, this.gda, this.gdc, lft.lbR);
        }
        for (Map.Entry entry : this.gdh.entrySet()) {
            this.b(this.MessageDelegator.DT(), (SFVector3)((gms)entry.getValue()).fGI, (String)entry.getKey(), (Integer)((gms)entry.getValue()).fGJ, lft.lbQ);
        }
    }

    private void bQj() {
        for (gms gms2 : this.jAG) {
            this.b(this.MessageDelegator.DT(), (SFVector3)gms2.fGJ, lft.Jn((Integer)gms2.fGI), lft.lbW);
        }
    }

    private void b(SFGUID sFGUID, SFVector3 sFVector3, String string, int n2) {
        if (this.jAJ.contains(sFGUID)) {
            assert (false);
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        jly2.abu = sFGUID;
        jly2.Ou = new lns(string);
        jly2.hO = new lzk(16, 16, "gui/targeticons/take.dds");
        jly2.ResourceType = n2;
        jly2.egB = sFVector3;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
        this.jAJ.add(sFGUID);
    }

    private void b(SFGUID sFGUID, SFVector3 sFVector3, String string, int n2, int n3) {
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

