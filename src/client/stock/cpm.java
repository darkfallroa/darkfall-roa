// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class cpm
extends cgf {
    private static final boolean qpv = false;
    private dxc qpw = null;
    private ArrayList qpx;

    public final void aaa(SFGUID sFGUID, boolean bl, int n, String string, boolean bl2) {
        assert (sFGUID != null);
        assert (string != null);
        enj enj2 = (enj)this.MessageDelegator.aap(7430, this.GUID, sFGUID);
        enj2.afqd = bl ? 1 : 1;
        enj2.afqc = n;
        enj2.afqe = string;
        enj2.afqf = bl2;
        this.MessageDelegator.abd(enj2);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n, afk afk2, double d) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        assert (n >= 0);
        assert (afk2 != null);
        if (d > 0.0) {
            cpn cpn2 = new cpn(this);
            cpn2.qpz = this.MessageDelegator.fcs().TotalTime + d;
            cpn2.qqa = true;
            cpn2.RelationGUID = sFGUID;
            cpn2.qqb = sFGUID2;
            cpn2.qqc = sFGUID3;
            cpn2.gpt = n;
            cpn2.qqd = afk2;
            cpn2.Name = afk2.getName();
            this.aaa(cpn2);
            return;
        }
        if (this.qpx != null && !this.qpx.isEmpty()) {
            int n2 = 0;
            while (n2 < this.qpx.size()) {
                cpn cpn3 = (cpn)this.qpx.get(n2);
                if (!cpn3.Name.equals(afk2.getName())) {
                    ++n2;
                    continue;
                }
                if (cpn3.qqa) {
                    this.qpx.remove(n2);
                    continue;
                }
                this.qpx.remove(n2);
                this.qpw.bef(cpn3.RelationGUID);
            }
        }
        dxr dxr2 = new dxr();
        dxr2.RelationType = 1281;
        dxr2.GUID = sFGUID;
        dxr2.aok = sFGUID2;
        dxr2.ssa = sFGUID3;
        dxr2.gqp = false;
        dxr2.gpt = n;
        dxr2.bgz = afk2.amx();
        dxr2.gpu = afk2.amy();
        dxr2.gpv = afk2.getRotation();
        dxr2.zrn = afk2.getScale();
        dxr2.gpw = false;
        this.qpw.aaa(dxr2);
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (SFDarkfallConfig.sah()) {
            SFGUID sFGUID = net.acu(net.bpbv, this.GUID.getNodeID());
            this.qpw = (dxc)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        } else {
            assert (net.bpbv.getNodeID() == this.GUID.getNodeID()) : "NODES NOT THE SAME!";
            this.qpw = (dxc)this.MessageDelegator.kbw().kbs().aad(net.bpbv);
        }
    }

    public final void aar(SFGUID sFGUID, String string) {
        assert (sFGUID != null);
        gdg gdg2 = (gdg)this.MessageDelegator.aap(1027, this.GUID, sFGUID);
        this.MessageDelegator.abd(gdg2);
    }

    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, String string, double d) {
        if (d > 0.0) {
            cpn cpn2 = new cpn(this);
            cpn2.qpz = this.MessageDelegator.fcs().TotalTime + d;
            cpn2.qqa = false;
            cpn2.RelationGUID = sFGUID;
            cpn2.qqb = sFGUID2;
            cpn2.qqc = sFGUID3;
            cpn2.Name = string;
            this.aaa(cpn2);
            return;
        }
        if (this.qpx != null && !this.qpx.isEmpty()) {
            int n = 0;
            while (n < this.qpx.size()) {
                cpn cpn3 = (cpn)this.qpx.get(n);
                if (!cpn3.Name.equals(string)) {
                    ++n;
                    continue;
                }
                if (cpn3.qqa) {
                    this.qpx.remove(n);
                    continue;
                }
                this.qpx.remove(n);
                this.qpw.bef(cpn3.RelationGUID);
            }
        }
        this.qpw.bef(sFGUID);
    }

    public void gsf() {
        if (this.qpx == null || this.qpx.isEmpty()) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        while (!this.qpx.isEmpty() && ((cpn)this.qpx.get((int)0)).qpz <= d) {
            cpn cpn2 = (cpn)this.qpx.get(0);
            if (cpn2.qqa) {
                dxr dxr2 = new dxr();
                dxr2.RelationType = 1281;
                dxr2.GUID = cpn2.RelationGUID;
                dxr2.aok = cpn2.qqb;
                dxr2.ssa = cpn2.qqc;
                dxr2.gqp = false;
                dxr2.gpt = cpn2.gpt;
                dxr2.bgz = cpn2.qqd.amx();
                dxr2.gpu = cpn2.qqd.amy();
                dxr2.gpv = cpn2.qqd.getRotation();
                dxr2.zrn = cpn2.qqd.getScale();
                dxr2.gpw = false;
                this.qpw.aaa(dxr2);
            } else {
                this.qpw.bef(cpn2.RelationGUID);
            }
            this.qpx.remove(0);
        }
    }

    private void aaa(cpn cpn2) {
        if (this.qpx == null) {
            this.qpx = ner.rzj();
        }
        for (int i = 0; i < this.qpx.size(); ++i) {
            if (!(((cpn)this.qpx.get((int)i)).qpz > cpn2.qpz)) continue;
            this.qpx.add(i, cpn2);
            return;
        }
        this.qpx.add(cpn2);
    }

    public final void aaa(SFGUID sFGUID, dyw[] dywArray) {
        assert (sFGUID != null);
        assert (dywArray != null);
        gqh gqh2 = (gqh)this.MessageDelegator.aap(6918, this.GUID, sFGUID);
        gqh2.ajqa = dywArray;
        this.MessageDelegator.abd(gqh2);
    }

    public final void aaa(SFGUID sFGUID, int n, int n2, dyy dyy2) {
        assert (sFGUID != null);
        assert (dyy2 != null);
        gqi gqi2 = (gqi)this.MessageDelegator.aap(6919, this.GUID, sFGUID);
        gqi2.gpt = n;
        gqi2.qnt = n2;
        gqi2.qnz = dyy2;
        this.MessageDelegator.abd(gqi2);
    }

    public final void aaa(SFGUID sFGUID, int n, int n2, String string) {
        assert (sFGUID != null);
        gqi gqi2 = (gqi)this.MessageDelegator.aap(6919, this.GUID, sFGUID);
        gqi2.gpt = n;
        gqi2.ajqb = string;
        gqi2.qnt = n2;
        this.MessageDelegator.abd(gqi2);
    }

    public final void aaa(SFGUID sFGUID, dyz[] dyzArray) {
        assert (sFGUID != null);
        assert (dyzArray != null);
        gqk gqk2 = (gqk)this.MessageDelegator.aap(6917, this.GUID, sFGUID);
        gqk2.ajqc = dyzArray;
        this.MessageDelegator.abd(gqk2);
    }
}

