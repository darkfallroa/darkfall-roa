// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class ahf
extends cgf {
    private final int dhe;
    private static final int cfbb = -1;
    private final int dhf = -12305;
    private final int dhg;
    private static final int cfiw = -1974465;
    private final int dhh = -1978577;
    private Map dhi = ner.rzk();
    private Set dhj = ner.rzl();
    protected SFGUID dhk = null;
    private final float OuterRadius;
    private float InnerRadius = 0.0f;
    private mnf dhl = null;
    private final Set dhm = ner.rzl();

    protected ahf(float f) {
        this(f, -1, -1974465);
    }

    protected ahf(float f, int n, int n2) {
        this.OuterRadius = f;
        this.InnerRadius = f;
        this.dhe = n;
        this.dhg = n2;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void aaa(ahg ahg2) {
        this.dhm.add(ahg2);
    }

    public void aso() {
        LinkedList linkedList = ner.rzo();
        linkedList.addAll(this.dhi.keySet());
        for (SFGUID sFGUID : linkedList) {
            this.adc(sFGUID);
        }
    }

    public void asp() {
        LinkedList linkedList = ner.rzo();
        linkedList.addAll(this.dhj);
        for (SFGUID sFGUID : linkedList) {
            this.adc(sFGUID);
        }
    }

    public void aab(ahg ahg2) {
        this.dhm.remove(ahg2);
    }

    public boolean acy(SFGUID sFGUID) {
        return this.dhi.containsKey(sFGUID);
    }

    public boolean acz(SFGUID sFGUID) {
        return this.dhj.contains(sFGUID);
    }

    public int ada(SFGUID sFGUID) {
        Integer n = (Integer)this.dhi.get(sFGUID);
        return n == null ? -1 : n;
    }

    public Map asq() {
        return this.dhi;
    }

    @Override
    public void cleanUp() {
        if (this.dhk != null) {
            this.asr();
            this.dhk = null;
        }
        super.cleanUp();
    }

    private void asr() {
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.blu(this.GUID);
        mmm2.bjk(false);
        mmm2.bll(this.dhk);
        this.MessageDelegator.aaa(mmm2);
    }

    public final void aan(float f) {
        if (this.dhk == null) {
            nhv.aav(5, "SFEngineAOI", "changeInnerRadius(): " + String.valueOf(this.getGUID()) + ": No sensor guid");
            return;
        }
        assert (this.dhl != null);
        if ((double)Math.abs(f - this.InnerRadius) < 0.1) {
            return;
        }
        this.InnerRadius = f;
        mmt mmt2 = (mmt)this.MessageDelegator.aae(540);
        mmt2.blu(this.GUID);
        mmt2.avf(false);
        mmt2.bjk(false);
        mmt2.ayg(false);
        mmt2.bni(false);
        mmt2.bll(this.dhk);
        mmt2.bmgc = this.dhe;
        mmt2.bmgd = this.dhg;
        mmt2.InnerRadius = this.InnerRadius;
        mmt2.OuterRadius = this.OuterRadius;
        this.MessageDelegator.aaa(mmt2);
    }

    public final void aao(float f) {
        if (this.dhk == null) {
            nhv.aav(5, "SFEngineAOI", "changeInnerRadius(): " + String.valueOf(this.getGUID()) + ": No sensor guid");
            return;
        }
        assert (this.dhl != null);
        if ((double)Math.abs(f - this.InnerRadius) < 0.1) {
            return;
        }
        this.InnerRadius = f;
        mmt mmt2 = (mmt)this.MessageDelegator.aae(540);
        mmt2.blu(this.GUID);
        mmt2.avf(false);
        mmt2.bjk(false);
        mmt2.ayg(false);
        mmt2.bni(false);
        mmt2.bll(this.dhk);
        mmt2.bmgc = this.dhe;
        mmt2.bmgd = this.dhg;
        mmt2.InnerRadius = this.InnerRadius;
        mmt2.OuterRadius = this.InnerRadius;
        this.MessageDelegator.aaa(mmt2);
    }

    protected final void aau(SFVector3 sFVector3) {
        assert (this.dhk == null);
        assert (this.dhl == null);
        mmj mmj2 = (mmj)this.MessageDelegator.aae(532);
        mmj2.bmgb = true;
        mmj2.blu(this.GUID);
        mmj2.bjk(true);
        mmj2.ayg(true);
        mmj2.bni(false);
        mmj2.bll(net.bovp);
        mmj2.bmgc = -12305;
        mmj2.bmgd = -1978577;
        mmj2.InnerRadius = this.InnerRadius;
        mmj2.OuterRadius = this.OuterRadius;
        mmj2.bmgz = sFVector3;
        this.MessageDelegator.aaa(mmj2);
        this.dhl = mmj2;
    }

    protected final void adb(SFGUID sFGUID) {
        assert (this.dhk == null);
        assert (this.dhl == null);
        mmf mmf2 = (mmf)this.MessageDelegator.aae(531);
        mmf2.bmgb = true;
        mmf2.afs = this.GUID;
        mmf2.ajnu = true;
        mmf2.njs = true;
        mmf2.bmle = false;
        mmf2.dhk = net.bovp;
        mmf2.OuterRadius = this.OuterRadius;
        mmf2.InnerRadius = this.InnerRadius;
        mmf2.bmgd = this.dhg;
        mmf2.bmgc = this.dhe;
        mmf2.nkl = sFGUID;
        this.MessageDelegator.aaa(mmf2);
        this.dhl = mmf2;
    }

    private boolean afl(int n) {
        return n == SFResourceConstants.uvz;
    }

    protected boolean emk(int n) {
        return !this.afl(n);
    }

    protected boolean gxn() {
        return true;
    }

    public boolean jdg() {
        return true;
    }

    private void aag(SFGUID sFGUID, int n) {
        if (!this.emk(n)) {
            return;
        }
        if (this.dhi.containsKey(sFGUID)) {
            return;
        }
        this.dhi.put(sFGUID, n);
        for (ahg ahg2 : this.dhm) {
            ahg2.aaa(this, sFGUID, n);
        }
    }

    private void adc(SFGUID sFGUID) {
        Integer n = (Integer)this.dhi.get(sFGUID);
        if (n == null) {
            return;
        }
        this.dhi.remove(sFGUID);
        for (ahg ahg2 : this.dhm) {
            ahg2.aab(this, sFGUID, n);
        }
    }

    private void add(SFGUID sFGUID) {
        if (!this.gxn()) {
            return;
        }
        if (this.dhj.contains(sFGUID)) {
            return;
        }
        this.dhj.add(sFGUID);
        for (ahg ahg2 : this.dhm) {
            ahg2.aaa(this, sFGUID);
        }
    }

    private void ade(SFGUID sFGUID) {
        if (!this.gxn()) {
            return;
        }
        if (!this.dhj.contains(sFGUID)) {
            return;
        }
        this.dhj.remove(sFGUID);
        for (ahg ahg2 : this.dhm) {
            ahg2.aab(this, sFGUID);
        }
    }

    private void aaa(mtm mtm2) {
        if (this.dhl == null) {
            return;
        }
        if (!this.dhl.getGUID().equals(mtm2.qvs())) {
            return;
        }
        if (mtm2.kph() != 0) {
            return;
        }
        if (this.dhk != null) {
            return;
        }
        this.dhk = mtm2.gau();
        assert (this.dhk != null);
    }

    private void aaa(msr msr2) {
        int n;
        SFGUID[] sFGUIDArray;
        if (msr2.bnek != null) {
            sFGUIDArray = msr2.bnek;
            int[] nArray = msr2.bnel;
            if (nArray == null) {
                return;
            }
            if (sFGUIDArray.length != nArray.length) {
                return;
            }
            int n2 = sFGUIDArray.length;
            for (n = 0; n < n2; ++n) {
                this.aag(sFGUIDArray[n], nArray[n]);
            }
        }
        if (msr2.bnen != null) {
            sFGUIDArray = msr2.bnen;
            n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                this.adc(sFGUIDArray[i]);
            }
        }
    }

    private void aaa(mss mss2) {
        int n;
        int n2;
        SFGUID[] sFGUIDArray;
        if (mss2.bneo != null) {
            sFGUIDArray = mss2.bneo;
            n2 = sFGUIDArray.length;
            for (n = 0; n < n2; ++n) {
                this.add(sFGUIDArray[n]);
            }
        }
        if (mss2.bnep != null) {
            sFGUIDArray = mss2.bnep;
            n2 = sFGUIDArray.length;
            for (n = 0; n < n2; ++n) {
                this.ade(sFGUIDArray[n]);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 530: {
                this.aaa((msr)sFResponseBase);
                break;
            }
            case 531: {
                this.aaa((mss)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }
}

