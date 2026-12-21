// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class kgj
extends esw
implements dtt {
    private static final Integer kqL = new Integer(0);
    private final Set kqM = kvs.cgA();
    private SFVector3 Position;
    private final int ResourceType;
    protected Integer kqN;
    protected Boolean kqO;
    protected SFGUID L;
    protected boolean kqP;
    protected final SFGUID Nr;
    protected SFGUID kqQ;
    protected final SFGUID kT;
    protected SFGUID bcr;
    protected boolean kqw;
    protected boolean Np;
    protected boolean kqR;

    public kgj(SFGUID sFGUID, SFGUID sFGUID2, int n2, boolean bl2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n2 > 0);
        this.Nr = sFGUID;
        this.kT = sFGUID2;
        this.ResourceType = n2;
        this.Np = false;
        this.kqR = bl2;
    }

    @Override
    public void a(iwa iwa2) {
        this.kqM.add(iwa2);
    }

    public SFGUID nu() {
        return this.L;
    }

    public float q(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (this.Position == null) {
            return -1.0f;
        }
        if (sFVector3 == null) {
            return -1.0f;
        }
        sFVector32.x = this.Position.x - sFVector3.x;
        sFVector32.y = this.Position.y - sFVector3.y;
        sFVector32.z = this.Position.z - sFVector3.z;
        return (float)Math.sqrt(sFVector32.x * sFVector32.x + sFVector32.y * sFVector32.y + sFVector32.z * sFVector32.z);
    }

    public SFGUID cp() {
        return this.Nr;
    }

    public SFGUID yc() {
        return this.kT;
    }

    public int br() {
        return this.ResourceType;
    }

    public boolean car() {
        return kqL.compareTo(this.kqN) <= 0;
    }

    public boolean bRk() {
        return this.kqO;
    }

    public boolean cas() {
        return this.kqR;
    }

    public boolean isGM() {
        return this.Np;
    }

    @Override
    public void a(hin hin2) {
        if (hin2 == null) {
            return;
        }
        if (!hin2.mR()) {
            return;
        }
        for (iwa iwa2 : this.kqM) {
            iwa2.b(hin2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8195: {
                this.a((cqa)sFMessageBase);
                break;
            }
            case 8196: {
                this.a((bii)sFMessageBase);
                break;
            }
            case 8197: {
                this.a((jbs)sFMessageBase);
                break;
            }
            case 5636: {
                this.d((apm)sFMessageBase);
                break;
            }
            case 12548: {
                this.a((kpu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void b(iwa iwa2) {
        this.kqM.remove(iwa2);
    }

    public void cat() {
        if (this.kqQ == null) {
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.GUID, this.Nr);
            ggn2.wb(1);
            ggn2.hkm = true;
            this.MessageDelegator.w(ggn2);
        } else {
            this.caw();
        }
    }

    public void cau() {
        if (this.kqP) {
            knj knj2 = (knj)this.MessageDelegator.a(12547, this.GUID, this.kqQ);
            knj2.NP = this.GUID;
            this.MessageDelegator.w(knj2);
            this.kqP = false;
        }
    }

    public void terminate() {
        this.cav();
        this.cau();
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    @Override
    public String toString() {
        return null;
    }

    private void cav() {
        if (this.kqw) {
            cik cik2 = (cik)this.MessageDelegator.a(8194, this.GUID, this.kT);
            cik2.bcr = this.bcr;
            this.MessageDelegator.w(cik2);
            this.kqw = false;
            this.MessageDelegator.gA(this.bcr);
            this.bcr = null;
        }
    }

    private void a(int n2, dsy dsy2) {
        assert (n2 > 0);
        if (n2 <= 0) {
            return;
        }
        if (dsy2 == null) {
            dkh.c(5, "SFAITowerTarget", "handleAttribute() attribute==null");
            assert (false);
            return;
        }
        block0 : switch (n2) {
            case 1: {
                switch (dsy2.getType()) {
                    case 1296: {
                        this.kqN = (Integer)dsy2.getValue();
                        if (this.kqN == null) break block0;
                        this.a(new rx(this.kqN, this.kqO, this.Nr, this.Np, this.kqR));
                        break;
                    }
                    case 9840: {
                        this.L = (SFGUID)dsy2.getValue();
                        this.a(new dat(this.L, this.kT, this.Nr, this.Np));
                        break;
                    }
                    case 1312: {
                        this.kqO = (Boolean)dsy2.getValue();
                        if (this.kqO == null) break block0;
                        this.a(new rx(this.kqN, this.kqO, this.Nr, this.Np, this.kqR));
                        break;
                    }
                    case 1488: {
                        if (dsy2.getValue() == null) break block0;
                        this.Position = new SFVector3(((dph)dsy2.getValue()).Position);
                        this.Position.y += 1.2f;
                        break;
                    }
                    case 1136: {
                        if (dsy2.getValue() == null) break block0;
                        this.Np = ((biu)dsy2).NS() > SFPlayerAccessLevelType.PLAYER.ordinal();
                        this.a(new rx(this.kqN, this.kqO, this.Nr, this.Np, this.kqR));
                        this.a(new dat(this.L, this.kT, this.Nr, this.Np));
                        break;
                    }
                }
                break;
            }
            case 2: {
                switch (dsy2.getType()) {
                    case 1296: {
                        this.kqN = (Integer)dsy2.getValue();
                        this.a(new rx(this.kqN, this.kqO, this.Nr, this.Np, this.kqR));
                        break;
                    }
                    case 1312: {
                        this.kqO = (Boolean)dsy2.getValue();
                        this.a(new rx(this.kqN, this.kqO, this.Nr, this.Np, this.kqR));
                        break;
                    }
                    case 9840: {
                        this.L = (SFGUID)dsy2.getValue();
                        this.a(new dat(this.L, this.kT, this.Nr, this.Np));
                        break;
                    }
                    case 1488: {
                        if (this.Position == null) {
                            this.Position = new SFVector3(((dph)dsy2.getValue()).Position);
                        } else {
                            this.Position.copyFrom(((dph)dsy2.getValue()).Position);
                        }
                        this.Position.y += 1.2f;
                        break;
                    }
                    case 1136: {
                        if (dsy2.getValue() == null) break block0;
                        this.Np = ((biu)dsy2).NS() > SFPlayerAccessLevelType.PLAYER.ordinal();
                        break;
                    }
                }
                break;
            }
            default: {
                assert (false) : "Invalid EventType provided: " + n2;
                break;
            }
        }
    }

    private void d(apm apm2) {
        if (apm2.aau == null) {
            return;
        }
        this.kqQ = apm2.aau;
        this.caw();
    }

    private void a(jbs jbs2) {
        if (jbs2.juD == 1) {
            // empty if block
        }
    }

    private void caw() {
        if (!this.kqP) {
            sg sg2 = (sg)this.MessageDelegator.a(12545, this.GUID, this.kqQ);
            sg2.NP = this.GUID;
            int[] nArray = new int[]{5, 6, 7, 9};
            sg2.NQ = nArray;
            this.MessageDelegator.w(sg2);
            this.kqP = true;
        }
    }

    protected void a(cqa cqa2) {
        if (cqa2.aGI <= 0) {
            return;
        }
        if (cqa2.dF == null) {
            return;
        }
        if (!this.bcr.equals(cqa2.cC())) {
            return;
        }
        this.a(cqa2.aGI, cqa2.dF);
    }

    protected void a(bii bii2) {
        dsy[] dsyArray;
        if (bii2.jZ == null) {
            return;
        }
        if (!this.bcr.equals(bii2.cC())) {
            return;
        }
        this.kqw = true;
        for (dsy dsy2 : dsyArray = bii2.jZ) {
            this.a(1, dsy2);
        }
    }

    protected abstract void a(kpu var1);

    protected void om() {
        throw new UnsupportedOperationException("Not supported! (Maybe you should overwrite this.)");
    }
}

