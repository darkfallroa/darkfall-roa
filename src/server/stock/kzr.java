// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kzr
extends esw {
    private List kRh = kvs.cgy();
    private String kRi = "";
    private String kRj = "";
    private String kRk = "";
    private String kRl = "";
    private float kRm = 10.0f;
    private float kRn = 10.0f;
    private boolean kRo = false;
    private boolean kRp = false;
    private boolean kRq = false;
    private SFGUID kRr = null;
    private boolean dxP = false;
    private List kRs = kvs.cgy();
    private boolean kRt = false;

    public kzr() {
        this.ObjectType = 141;
        this.ObjectDescriptionFilename = "Untitled Road";
    }

    @Override
    public void initialize() {
        super.initialize();
        for (SFVector3 sFVector3 : this.kRs) {
            this.c(sFVector3, -1);
        }
        this.kRs.clear();
        this.ciS();
    }

    public void c(SFVector3 sFVector3, int n2) {
        fir fir2 = new fir(this);
        fir2.setGUID(this.MessageDelegator.DT());
        fir2.setPosition(sFVector3);
        if (n2 != -1) {
            this.kRh.add(n2, fir2);
        } else {
            this.kRh.add(fir2);
        }
        this.MessageDelegator.a(fir2);
    }

    public void IA(int n2) {
        this.MessageDelegator.bv(((fir)this.kRh.get(n2)).getGUID());
        this.kRh.remove(n2);
    }

    public void ciS() {
        if (this.kRh.size() < 2) {
            return;
        }
        cck cck2 = (cck)this.MessageDelegator.ef(1043);
        cck2.dxO = this.ciX();
        cck2.ada = this.GUID;
        cck2.dxP = this.dxP;
        if (this.kRr == null) {
            if (this.kRt) {
                return;
            }
            cck2.awP = true;
            cck2.bT = this.GUID;
            cck2.dxM = 1;
            this.kRt = true;
        } else {
            cck2.bT = this.kRr;
            cck2.awP = false;
            cck2.dxM = 2;
        }
        cck2.dxN = new SFVector3[this.cjg().size()];
        int n2 = 0;
        for (fir fir2 : this.cjg()) {
            if (n2 == 0) {
                cck2.Position = fir2.getPosition().createCopy();
            }
            cck2.dxN[n2] = fir2.getPosition().createCopy();
            cck2.dxN[n2].subtract(cck2.Position);
            cck2.dxN[n2].add(new SFVector3(0.0f, 1.0f, 0.0f));
            ++n2;
        }
        this.MessageDelegator.a(cck2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.cW != -1) {
            this.kRr = sFResponseBase.Jr();
            this.kRt = false;
        }
    }

    public String ciT() {
        return this.kRi;
    }

    public void rf(String string) {
        this.kRi = string;
    }

    public String ciU() {
        return this.kRj;
    }

    public void rg(String string) {
        this.kRj = string;
    }

    public String ciV() {
        return this.kRk;
    }

    public void rh(String string) {
        this.kRk = string;
    }

    public String ciW() {
        return this.kRl;
    }

    public void ri(String string) {
        this.kRl = string;
    }

    public float ciX() {
        return this.kRm;
    }

    public void jN(float f2) {
        this.kRm = f2;
    }

    public float ciY() {
        return this.kRn;
    }

    public void jO(float f2) {
        this.kRn = f2;
    }

    public boolean ciZ() {
        return this.kRo;
    }

    public void os(boolean bl2) {
        this.kRo = bl2;
    }

    public boolean cja() {
        return this.kRp;
    }

    public void ot(boolean bl2) {
        this.kRp = bl2;
    }

    public boolean cjb() {
        return this.kRq;
    }

    public void ou(boolean bl2) {
        this.kRq = bl2;
    }

    public String cjc() {
        return this.ObjectDescriptionFilename;
    }

    public void rj(String string) {
        this.ObjectDescriptionFilename = string;
    }

    public boolean cjd() {
        return this.dxP;
    }

    public void ov(boolean bl2) {
        this.dxP = bl2;
    }

    public List cje() {
        return this.kRs;
    }

    public SFGUID cjf() {
        return this.kRr;
    }

    public List cjg() {
        return this.kRh;
    }
}

