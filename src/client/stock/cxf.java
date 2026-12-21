// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cxf
extends cxj
implements cdu {
    public static final float sgg = 5.0f;
    public static final float sgh = 30.0f;
    public static final float sgi = 600.0f;
    public static final float sgj = 7200.0f;
    public static final float sgk = 600.0f;
    public static final float sgl = 14400.0f;
    public static final float sgm = 15.0f;
    public static final float sgn = 7140.0f;
    public static final float sgo = 60.0f;
    public static final float sgp = 0.0f;
    public static final float sgq = 120.0f;
    public static final boolean sgr = true;
    private int sgs = 0;
    private boolean sgt = false;
    private boolean sgu = true;
    private boolean sgv = false;
    private boolean sgw = false;
    private boolean sgx = false;
    private ddr[] sgy = null;
    private cej[] sgz = null;
    private Map cobq = null;
    private boolean sha = false;
    private double shb = 0.0;
    private SFGameTime shc = null;
    private SFGUID evk = null;
    private double shd = 0.0;
    private SFGUID nqe = null;
    private double she = 0.0;
    private double shf = 0.0;
    private boolean cobr = false;
    double shg = 0.0;

    public cxf() {
        this.setObjectType(117);
    }

    public int hnk() {
        return this.sgs;
    }

    public void bli(int n) {
        this.sgs = n;
    }

    public void apj(boolean bl) {
        this.sgt = bl;
    }

    public void apk(boolean bl) {
        this.sgu = bl;
    }

    public boolean hnl() {
        return this.sgw;
    }

    public void apl(boolean bl) {
        this.sgw = bl;
        if (this.Initialized && this.evk != null) {
            this.hnp();
        }
    }

    public boolean hnm() {
        return this.sgv;
    }

    public void apm(boolean bl) {
        this.sgv = bl;
        if (this.Initialized && this.evk != null) {
            this.hnp();
        }
    }

    public void aad(ddr[] ddrArray) {
        this.sgy = ddrArray;
    }

    public void aaa(cej[] cejArray) {
        this.sgz = cejArray;
    }

    public int ant(int n, int n2) {
        int n3;
        Comparable[] comparableArray;
        if (n2 <= 0) {
            return 0;
        }
        if (this.cobq == null) {
            Comparable comparable;
            int n4;
            this.cobq = new HashMap();
            if (this.sgy != null) {
                comparableArray = this.sgy;
                n3 = comparableArray.length;
                for (n4 = 0; n4 < n3; ++n4) {
                    comparable = comparableArray[n4];
                    if (comparable == null) continue;
                    this.anu(((ddr)comparable).ResourceType, ((ddr)comparable).gjm);
                }
            }
            if (this.sgz != null) {
                comparableArray = this.sgz;
                n3 = comparableArray.length;
                for (n4 = 0; n4 < n3; ++n4) {
                    comparable = comparableArray[n4];
                    if (comparable == null) continue;
                    this.anu(((cej)comparable).ResourceType, ((cej)comparable).gjm);
                }
            }
        }
        if ((comparableArray = (ddr[])this.cobq.get(n)) == null || comparableArray.intValue() <= 0) {
            return 0;
        }
        n3 = Math.min(comparableArray.intValue(), n2);
        this.cobq.put(n, comparableArray.intValue() - n3);
        return n3;
    }

    private void anu(int n, int n2) {
        Integer n3;
        Integer n4 = (Integer)this.cobq.get(n3 = Integer.valueOf(n));
        this.cobq.put(n3, (n4 != null ? n4 : 0) + Math.max(1, n2));
    }

    public void aev(double d) {
        this.she = d;
    }

    public void ady(double d) {
        this.shd = d;
    }

    public SFGUID hnn() {
        return this.nqe;
    }

    public void axy(SFGUID sFGUID) {
        this.nqe = sFGUID;
        afw afw2 = this.gvx().adk(2512);
        if (afw2 == null) {
            afw2 = new afw();
            afw2.setType(2512);
            this.gvx().aab(afw2);
        }
        afw2.abk(sFGUID);
    }

    public boolean xbo() {
        return this.cobr;
    }

    public void bwx(boolean bl) {
        this.cobr = bl;
    }

    private void hno() {
        afw afw2 = this.gvx().adk(2512);
        if (afw2 != null) {
            afw2.abk(null);
        }
        this.nqe = null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.sha) {
            this.hnq();
            return;
        }
        this.shc = sFGameTime;
        if (this.shc.TotalTime >= this.shg) {
            this.shg = this.shc.TotalTime + 1.0;
            if (SFResourceConstants.buk(this.hnk())) {
                double d = this.shb - this.shc.TotalTime;
                this.aew(d);
            }
            if (this.nqe != null && sFGameTime.TotalTime >= this.shf && SFResourceConstants.buk(this.hnk())) {
                this.hno();
            }
        }
        if (this.sgu && this.sgw && !this.hog()) {
            this.hnp();
        }
        if (this.sgx && this.hog()) {
            this.hnt();
            this.sgx = false;
            this.aao(this.shd);
        }
    }

    private void aew(double d) {
        if (ResourceTree.adz(this.getResourceType(), SFResourceConstants.ukc)) {
            return;
        }
        String string = this.gwo();
        if (string.contains("::st::")) {
            string = string.substring(0, string.indexOf("::st::"));
        }
        this.aoh(string + "::st::[" + SFGameTime.getFormattedTimeRemainingFromSeconds(d) + "]");
    }

    public void aae(ddr[] ddrArray) {
        int n;
        if (this.sgy == null) {
            this.sgy = ddrArray;
            return;
        }
        ddr[] ddrArray2 = new ddr[this.sgy.length + ddrArray.length];
        int n2 = 0;
        for (n = 0; n < ddrArray.length; ++n) {
            ddrArray2[n2] = ddrArray[n];
            ++n2;
        }
        for (n = 0; n < this.sgy.length; ++n) {
            ddrArray2[n2] = this.sgy[n];
            ++n2;
        }
        this.sgy = ddrArray2;
    }

    @Override
    public void initialize() {
        assert (this.evk == null);
        assert (this.shd > 0.0);
        super.initialize();
        this.hag().fgb().akt(true);
        boolean bl = true;
        if (this.sgt) {
            bl = false;
        } else if (!this.hag().fgb().fmm()) {
            bl = false;
        } else if (this.sgy != null) {
            bl = false;
        } else if (this.sgz != null) {
            bl = false;
        }
        if (bl) {
            this.aao(5.0);
            this.hns();
        } else {
            this.aao(this.shd);
            if (this.sgy != null && this.sgy.length > 0) {
                this.aaa(this.sgy);
            }
            if (this.sgz != null) {
                ddr[] ddrArray = new ddr[this.sgz.length];
                int n = this.sgz.length;
                for (int i = 0; i < n; ++i) {
                    ddrArray[i] = new ddr();
                    ddrArray[i].ResourceType = this.sgz[i].ResourceType;
                    ddrArray[i].gjm = this.sgz[i].gjm;
                }
                this.aaa(ddrArray);
            }
            if (this.nqe != null) {
                this.shf = this.MessageDelegator.fcs().TotalTime + this.she;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4354: {
                this.aaa((hbn)sFMessageBase);
                break;
            }
            case 4357: {
                this.hnr();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aap(SFPhysicalObject sFPhysicalObject) {
        super.aap(sFPhysicalObject);
        cxf cxf2 = (cxf)sFPhysicalObject;
        cxf2.bli(this.sgs);
        cxf2.apj(this.sgt);
        cxf2.ady(this.shd);
        cxf2.bwx(this.cobr);
    }

    private void hnp() {
        if (this.evk == null) {
            return;
        }
        if (this.sgt && !this.sgv) {
            return;
        }
        if (!this.hag().fgb().fmm()) {
            if (!this.sgx && this.sgu && this.sgw && !this.hog()) {
                this.hnt();
                this.sgx = true;
                this.aao(30.0);
                if (this.nqe != null) {
                    this.hno();
                }
            }
            return;
        }
        if (!this.siq) {
            this.hnt();
            this.hns();
            this.aew(0.0);
            this.sha = true;
        }
    }

    private void hnq() {
        assert (this.hag().fgb() != null);
        if (this.hag().fgb().fmj().foo()) {
            return;
        }
        this.MessageDelegator.aoi(this.hag().getGUID());
        this.MessageDelegator.aoi(this.GUID);
    }

    private void aaa(hbn hbn2) {
        if (hbn2.evk == null) {
            nhv.aav(5, "SFStorageObjectCorpse", "handleTimerCreateResponse() TimerGUID is null.");
            return;
        }
        this.evk = hbn2.evk;
    }

    private void hnr() {
        this.evk = null;
        if (this.hag() == null) {
            nhv.aav(5, "SFStorageObjectCorpse", "handleTimerTimeoutMessage() InventoryManager is null.");
            return;
        }
        if (this.hag().fgb() == null) {
            nhv.aav(5, "SFStorageObjectCorpse", "handleTimerTimeoutMessage() Inventory is null.");
            return;
        }
        this.sha = true;
        if (!this.siq) {
            this.hns();
        }
    }

    private void hns() {
        this.siq = true;
        this.hag().fgb().fmj().fon();
        this.hoh();
    }

    private void aaa(ddr[] ddrArray) {
        assert (ddrArray != null);
        assert (ddrArray.length > 0);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.hig = SFFunctionConstants.nin;
        fnr2.SourceObjectGUID = this.GUID;
        fnr2.TargetObjectGUID = this.GUID;
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
    }

    private void aao(double d) {
        assert (this.evk == null);
        assert (d > 0.0);
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
        this.shb = this.MessageDelegator.fcs().TotalTime + d;
    }

    private void hnt() {
        assert (this.evk != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = this.evk;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
        this.evk = null;
    }

    @Override
    public final void aaf(cej cej2) {
        if (this.siq) {
            this.siq = false;
            this.hnt();
            this.aao(this.shd);
            this.hag().fgb().fmj().fom();
        }
    }

    @Override
    public final void aaa(cej cej2, int n) {
    }

    @Override
    public final void aab(cej cej2, int n) {
    }

    @Override
    public final void aag(cej cej2) {
        this.sgw = true;
        this.hnp();
    }
}

