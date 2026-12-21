// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.gamelogic.framework.object.ai.monster.SFAIWildlife$FakeMoveState;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class dx
extends bem {
    private boolean gi;
    private SFVector2[] gj = null;
    private SFAIInternalMessage$SFAIInternalMessageTypes gk;
    private final lfb gl;
    private int gm;
    private double gn;
    private SFAIWildlife$FakeMoveState go;
    private boolean gp;
    private SFGUID gq;
    private SFGUID gr;
    private boolean gs = false;
    private final Map gt = kvs.cgz();

    public boolean cj() {
        if (this.go == SFAIWildlife$FakeMoveState.IDLE) {
            return true;
        }
        return this.go == SFAIWildlife$FakeMoveState.DEEP_IDLE;
    }

    public boolean ck() {
        return this.go == SFAIWildlife$FakeMoveState.ROAM;
    }

    public boolean isCreated() {
        return this.gi;
    }

    public boolean cl() {
        return this.gp;
    }

    public void cm() {
        this.gp = false;
    }

    public boolean cn() {
        if (this.cmB == null) {
            return true;
        }
        return this.cmB.aHk;
    }

    public boolean F(int n2) {
        if (this.cmB == null) {
            return false;
        }
        Set set = this.cmB.zp();
        if (set == null) {
            return false;
        }
        return set.contains(n2);
    }

    public boolean G(int n2) {
        if (this.cmB == null) {
            return false;
        }
        Set set = this.cmB.zq();
        if (set == null) {
            return false;
        }
        return set.contains(n2);
    }

    public void a(SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes, SFVector2[] sFVector2Array) {
        this.gk = sFAIInternalMessage$SFAIInternalMessageTypes;
        this.gj = sFVector2Array;
        this.gm = 0;
    }

    public int co() {
        if (this.cmB == null) {
            return 1;
        }
        return this.cmB.aHg;
    }

    public SFGUID cp() {
        return this.cmv;
    }

    public SFVector3 getPosition() {
        return this.gl.getPosition();
    }

    public boolean cq() {
        return this.gk == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE || this.gk == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING || this.gk == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
    }

    public dx(String string, exv exv2, SFVector3 sFVector3, eqw eqw2) {
        super(string, exv2, sFVector3);
        this.gl = new lfb(this.cmy, this.cmx, eqw2);
        this.gk = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
        this.go = SFAIWildlife$FakeMoveState.NONE;
        this.gn = 0.0;
        if (this.cmB != null) {
            this.gl.bU(this.cmB.aHh);
            this.gl.bT(this.cmB.aHi);
            this.gl.oC(this.cmB.aHj);
        }
    }

    private void cr() {
        if (this.gq == null) {
            return;
        }
        int[] nArray = new int[]{2, 3, 7, 5, 6};
        sg sg2 = (sg)this.MessageDelegator.a(12545, this.GUID, this.gq);
        sg2.NP = this.GUID;
        sg2.NQ = nArray;
        this.MessageDelegator.w(sg2);
    }

    private void cs() {
        if (this.gq == null) {
            return;
        }
        knj knj2 = (knj)this.MessageDelegator.a(12547, this.GUID, this.gq);
        knj2.NP = this.GUID;
        this.MessageDelegator.w(knj2);
    }

    private void j(boolean bl2) {
        if (this.cmw == null) {
            return;
        }
        if (!bl2 && !this.gi) {
            return;
        }
        fsb fsb2 = (fsb)this.MessageDelegator.a(11097, this.GUID, bvd.cVZ);
        fsb2.HV = bvd.cUN;
        fsb2.bT = this.cmw;
        fsb2.ResourceType = this.ResourceType;
        fsb2.gls = bl2;
        this.MessageDelegator.w(fsb2);
    }

    @Override
    public void ct() {
        super.ct();
        this.j(false);
        this.cs();
        this.gt.clear();
    }

    private void a(apm apm2) {
        this.gr = apm2.aau;
        this.gq = bvd.j(this.gr, this.cmw.getNodeID());
        this.cr();
    }

    private void b(double d2) {
        if (this.go == SFAIWildlife$FakeMoveState.NONE) {
            return;
        }
        SFVector2 sFVector2 = null;
        boolean bl2 = false;
        if (this.go == SFAIWildlife$FakeMoveState.PANIC) {
            bl2 = true;
        }
        if (this.gk == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY && this.gj != null) {
            if (this.gm < this.gj.length) {
                sFVector2 = this.gj[this.gm];
            } else {
                this.go = SFAIWildlife$FakeMoveState.NONE;
                this.a(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH, null);
                return;
            }
        }
        boolean bl3 = false;
        boolean bl4 = false;
        while (this.gl.bX(d2)) {
            if (this.go == SFAIWildlife$FakeMoveState.DEEP_IDLE) continue;
            if (this.go != SFAIWildlife$FakeMoveState.IDLE && this.go != SFAIWildlife$FakeMoveState.AFRAID && this.go != SFAIWildlife$FakeMoveState.DEAD) {
                bl3 = this.gl.a(sFVector2, bl2);
            }
            bl4 = true;
        }
        if (bl4) {
            this.gl.ckL();
        }
        if (bl3) {
            ++this.gm;
        }
    }

    public void a(SFVector3 sFVector3, double d2, float f2) {
        if (sFVector3 == null) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.PANIC) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.AFRAID) {
            return;
        }
        if (this.getPosition().distanceLength(sFVector3) > f2) {
            return;
        }
        this.c(d2);
    }

    public void c(double d2) {
        if (this.go == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.PANIC) {
            return;
        }
        if (hpf.iuf) {
            return;
        }
        if (this.go != SFAIWildlife$FakeMoveState.AFRAID) {
            this.hl(65907);
        }
        this.go = SFAIWildlife$FakeMoveState.AFRAID;
        this.a(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH, null);
        this.gn = d2 + 0.6 + 0.6 * Math.random();
    }

    public void cu() {
        if (this.go == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (hpf.iuf) {
            return;
        }
        if (this.go != SFAIWildlife$FakeMoveState.PANIC) {
            this.hl(0x10000E);
        }
        this.go = SFAIWildlife$FakeMoveState.PANIC;
        this.gn += 10.0 * (1.0 + Math.random());
    }

    public void cv() {
        if (this.go == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.PANIC) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.AFRAID) {
            return;
        }
        if (hpf.iuf) {
            return;
        }
        if (this.go != SFAIWildlife$FakeMoveState.ROAM) {
            this.hl(983046);
        }
        this.go = SFAIWildlife$FakeMoveState.ROAM;
        this.gn += 10.0 * (1.0 + Math.random());
    }

    private void a(kpu kpu2) {
        assert (kpu2 != null);
        kcj kcj2 = kpu2.kGu;
        assert (kcj2 != null);
        switch (kcj2.Type) {
            case 2: 
            case 3: {
                if (this.go != SFAIWildlife$FakeMoveState.PANIC) {
                    this.a(SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH, null);
                }
                this.cu();
                if (!this.cn()) {
                    this.gs = true;
                }
                this.gp = true;
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                this.go = SFAIWildlife$FakeMoveState.DEAD;
            }
        }
    }

    @Override
    protected void a(dbo dbo2) {
        this.gi = true;
    }

    @Override
    protected void a(lkc lkc2) {
        super.a(lkc2);
        this.j(true);
    }

    public void a(jen jen2) {
        if (jen2 == null) {
            return;
        }
        if (jen2.bp == null) {
            return;
        }
        if (jen2.jxl) {
            this.gt.put(jen2.bp, jen2.Position);
        } else {
            this.gt.remove(jen2.bp);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12548: {
                this.a((kpu)sFMessageBase);
                break;
            }
            case 13314: {
                this.a((dbo)sFMessageBase);
                break;
            }
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            case 13333: {
                this.a((jen)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private boolean d(double d2) {
        if (this.gt.isEmpty()) {
            return false;
        }
        if (!this.cn() && !this.gs) {
            if (this.go == SFAIWildlife$FakeMoveState.ROAM || this.go == SFAIWildlife$FakeMoveState.PANIC || this.go == SFAIWildlife$FakeMoveState.AFRAID) {
                return false;
            }
            this.cv();
            return true;
        }
        if (this.gn <= d2 && this.go == SFAIWildlife$FakeMoveState.PANIC) {
            this.cu();
            return true;
        }
        if (this.go != SFAIWildlife$FakeMoveState.PANIC && this.go != SFAIWildlife$FakeMoveState.AFRAID) {
            if (this.gs) {
                this.cu();
            } else {
                this.c(d2);
            }
            return true;
        }
        return false;
    }

    private void e(double d2) {
        if (this.d(d2)) {
            return;
        }
        if (this.go == SFAIWildlife$FakeMoveState.DEAD) {
            return;
        }
        if (this.go != SFAIWildlife$FakeMoveState.NONE && this.gn > d2) {
            return;
        }
        double d3 = Math.random();
        if (hpf.iuf) {
            d3 = 0.0;
        }
        switch (this.go) {
            case IDLE: {
                this.go = SFAIWildlife$FakeMoveState.DEEP_IDLE;
                break;
            }
            case AFRAID: {
                this.go = SFAIWildlife$FakeMoveState.PANIC;
                break;
            }
            case NONE: 
            case DEEP_IDLE: 
            case ROAM: 
            case PANIC: {
                this.go = d3 > 0.9 && this.cn() ? SFAIWildlife$FakeMoveState.PANIC : (d3 > 0.7 ? SFAIWildlife$FakeMoveState.ROAM : SFAIWildlife$FakeMoveState.IDLE);
            }
        }
        switch (this.go) {
            case IDLE: {
                if (Math.random() > 0.3) {
                    this.hl(65539);
                } else {
                    this.hl(65537);
                }
                this.gn = d2 + 0.5;
                break;
            }
            case DEEP_IDLE: {
                this.gn = d2 + 5.0 * (1.0 + 2.0 * Math.random());
                break;
            }
            case ROAM: {
                this.hl(983046);
                this.gn = d2 + 5.0 * (1.0 + 7.0 * Math.random());
                break;
            }
            case PANIC: {
                this.hl(0x10000E);
                this.gn = d2 + 5.0 * (1.0 + 3.0 * Math.random());
            }
        }
    }

    private void cw() {
        if (!this.gl.ckK()) {
            return;
        }
        if (this.cmv != null) {
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, this.cmv);
            ggn2.wb(1);
            ggn2.hkm = true;
            this.MessageDelegator.w(ggn2);
        }
        this.gl.a(this.MessageDelegator, this.GUID, this.cmv);
    }

    public void f(double d2) {
        if (this.isTerminated()) {
            return;
        }
        if (!this.isCreated()) {
            return;
        }
        this.cw();
        this.e(d2);
        this.b(d2);
    }
}

