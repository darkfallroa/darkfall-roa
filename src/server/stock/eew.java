// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eew
extends ktx {
    public List fhe = kvs.cgy();
    public List fhf = kvs.cgy();
    public List fhg = kvs.cgy();
    public Map dHv = kvs.cgz();
    public Map dHw = kvs.cgz();
    public List fhh = kvs.cgy();
    public List fhi = kvs.cgy();
    public List fhj = kvs.cgy();
    public List fhk = kvs.cgy();
    public List fhl = kvs.cgy();
    public Map fhm = kvs.cgz();
    public int fhn = 0;
    public List fho = kvs.cgy();
    public SFGUID fhp = null;
    public SFGUID gQ = null;
    public String kV;
    public String kW;
    public String K;
    public String ank;
    public int kS;
    public int anl;
    public int kX;
    public SFGUID L = null;
    public jol[] fhq = null;
    public gkw[] lv = null;
    private boolean fhr = false;
    private boolean fhs = false;
    private boolean fht = false;
    protected boolean cET = false;
    private int[] fhu = null;
    public boolean fhv = false;
    public int mz = 0;
    public int[] mA = null;
    public int[] mB = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    public void B(SFGUID sFGUID, SFGUID sFGUID2) {
        this.fhp = sFGUID;
        this.gQ = sFGUID2;
        this.fht = true;
        this.fhs = true;
        if (!this.fhr) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
            gmi2.mP(true);
            this.MessageDelegator.w(gmi2);
        }
    }

    public void b(SFGUID sFGUID, SFGUID sFGUID2, int[] nArray, int[] nArray2, List list) {
        this.fhp = sFGUID;
        this.gQ = sFGUID2;
        this.fhu = nArray;
        ejq[] ejqArray = new ejq[nArray2.length];
        for (int i2 = 0; i2 < nArray2.length; ++i2) {
            ejq ejq2 = new ejq();
            ejq2.ctT = (int[])list.get(i2);
            ejqArray[i2] = ejq2;
        }
        if (!this.fhr) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
            gmi2.mP(true);
            this.MessageDelegator.w(gmi2);
        }
        if (nArray2.length > 0) {
            if (!this.fht) {
                hdo hdo2 = (hdo)this.MessageDelegator.a(10242, this.getGUID(), this.fhp);
                hdo2.mP(true);
                hdo2.ctT = nArray2;
                this.MessageDelegator.w(hdo2);
            }
        } else {
            this.fht = true;
        }
        if (nArray != null && nArray.length > 0) {
            if (!this.fhs) {
                djj djj2 = (djj)this.MessageDelegator.a(4615, this.getGUID(), this.gQ);
                djj2.mP(true);
                djj2.ia = 2;
                djj2.aCq = this.fhu;
                this.MessageDelegator.w(djj2);
            }
        } else {
            this.fhs = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 10241: {
                this.a((gfv)sFMessageBase);
                break;
            }
            case 12812: {
                this.c((aem)sFMessageBase);
                break;
            }
            case 4616: {
                this.a((kqm)sFMessageBase);
                break;
            }
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                dkh.c(5, "SFQuestVerifyDataHarvest", "receiveMessage() FAILED in some of the dataharvest. MessageType: " + lpv2.cpa() + " ErrorType: " + lpv2.bkN());
                this.cET = true;
                break;
            }
            default: {
                dkh.c(5, "SFQuestVerifyDataHarvest", "receiveMessage() Unknown message received: " + sFMessageBase.caC() + " SuperType:" + sFMessageBase.caF());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(gfv gfv2) {
        this.dHw.clear();
        this.dHv.clear();
        this.fhf.clear();
        this.fhg.clear();
        this.fho.clear();
        this.fhm.clear();
        this.fhn = gfv2.hjo;
        int[] nArray = gfv2.ctT;
        int[] nArray2 = gfv2.hjm;
        int[] nArray3 = gfv2.hjl;
        long[] lArray = gfv2.hjn;
        if (nArray == null) {
            this.fht = true;
            return;
        }
        assert (nArray2 != null);
        assert (nArray3 != null);
        block14: for (int i2 = 0; i2 < nArray3.length; ++i2) {
            int n2 = nArray3[i2];
            switch (n2) {
                case 3: {
                    this.fhf.add(nArray[i2]);
                    continue block14;
                }
                case 4: {
                    this.fhg.add(nArray[i2]);
                    continue block14;
                }
                case 0: {
                    this.dHv.put(nArray[i2], nArray2[i2]);
                    continue block14;
                }
                case 1: {
                    this.dHw.put(nArray[i2], nArray2[i2]);
                    continue block14;
                }
                case 5: {
                    this.fho.add(nArray[i2]);
                    continue block14;
                }
                case 2: {
                    this.fhh.add(nArray[i2]);
                    continue block14;
                }
                case 6: {
                    this.fhe.add(nArray[i2]);
                    continue block14;
                }
                case 7: {
                    this.fhi.add(nArray[i2]);
                    continue block14;
                }
                case 8: {
                    this.fhj.add(nArray[i2]);
                    continue block14;
                }
                case 9: {
                    this.fhk.add(nArray[i2]);
                    continue block14;
                }
                case 10: {
                    this.fhl.add(nArray[i2]);
                    continue block14;
                }
                case 11: {
                    this.fhm.put(nArray[i2], lArray[i2]);
                }
            }
        }
        this.fht = true;
    }

    private void a(kqm kqm2) {
        this.fhq = kqm2.kHo;
        this.fhs = true;
    }

    private void c(aem aem2) {
        this.kV = aem2.us();
        this.kW = aem2.ut();
        this.K = aem2.oP();
        this.ank = aem2.uv();
        this.kS = aem2.getAlignment();
        this.anl = aem2.ux();
        this.kX = aem2.uw();
        this.L = aem2.nu();
        this.fhr = true;
    }

    @Override
    public boolean xd() {
        return this.cET;
    }

    @Override
    public boolean xe() {
        return this.fhr && this.fhs && this.fht;
    }

    @Override
    public int Du() {
        return 0;
    }
}

