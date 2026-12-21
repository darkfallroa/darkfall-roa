// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lle
extends esw {
    private List lmZ = kvs.cgy();
    private Map lna = kvs.cgz();
    private jkf inM = null;
    private hko bcC = null;
    private kxd lnb = null;
    private jij lnc = null;

    public void a(jkf jkf2) {
        this.inM = jkf2;
    }

    public void a(hko hko2) {
        this.bcC = hko2;
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11009: {
                this.a((qb)sFMessageBase);
                break;
            }
            case 11065: {
                this.a((cvo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void l(dll dll2) {
        assert (dll2 != null);
        cxo cxo2 = this.bcC.jb(dll2.getGUID());
        if (cxo2 == null) {
            this.lmZ.add(dll2);
            return;
        }
        this.a(dll2, cxo2);
    }

    public void m(dll dll2) {
        assert (dll2 != null);
        cxo cxo2 = this.bcC.jb(dll2.getGUID());
        if (cxo2 == null) {
            this.lmZ.remove(dll2);
            return;
        }
        hrz hrz2 = (hrz)this.lna.remove(cxo2.GUID);
        if (hrz2 != null && hrz2.ivJ) {
            this.inM.b(cxo2.K, hrz2.ivI);
        }
        if (hrz2 != null) {
            this.lnb.i(hrz2.ivI);
        }
    }

    public dll mN(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (hrz hrz2 : this.lna.values()) {
            if (hrz2 == null || hrz2.ivI == null || !sFGUID.equals(hrz2.ivI.getGUID())) continue;
            return hrz2.ivI;
        }
        return null;
    }

    public void c(cxo cxo2) {
        assert (cxo2 != null);
        if (this.lmZ.isEmpty()) {
            return;
        }
        Iterator iterator = this.lmZ.iterator();
        while (iterator.hasNext()) {
            dll dll2 = (dll)iterator.next();
            if (!cxo2.cKV.equalsObjectSpace(dll2.getGUID())) continue;
            this.a(dll2, cxo2);
            iterator.remove();
            return;
        }
    }

    public void d(cxo cxo2) {
        assert (cxo2 != null);
        hrz hrz2 = (hrz)this.lna.remove(cxo2.GUID);
        if (hrz2 == null) {
            return;
        }
        if (hrz2.ivJ) {
            this.inM.b(cxo2.K, hrz2.ivI);
        }
        this.lnb.i(hrz2.ivI);
    }

    public void b(cxo cxo2) {
        assert (cxo2 != null);
        hrz hrz2 = (hrz)this.lna.get(cxo2.GUID);
        if (hrz2 == null) {
            return;
        }
        if (hrz2.ivJ) {
            if (cxo2.K == null) {
                hrz2.ivJ = false;
                this.inM.d(hrz2.ivI);
            }
        } else if (cxo2.K != null) {
            hrz2.ivJ = true;
            this.inM.a(cxo2.K, hrz2.ivI);
        }
    }

    private void a(dll dll2, cxo cxo2) {
        assert (dll2 != null);
        assert (cxo2 != null);
        if (this.lna.containsKey(dll2)) {
            return;
        }
        hrz hrz2 = new hrz();
        hrz2.ivI = dll2;
        hrz2.boW = cxo2.GUID;
        hrz2.ivJ = cxo2.K != null;
        this.lna.put(hrz2.boW, hrz2);
        if (hrz2.ivJ) {
            this.inM.a(cxo2.K, dll2);
        }
        this.lnb.h(dll2);
    }

    private void a(cvo cvo2) {
        assert (this.Initialized);
        if (this.lnc == null) {
            return;
        }
        this.cmY();
        this.lnc = null;
    }

    private void a(qb qb2) {
        assert (this.Initialized);
        if (qb2.Lh <= 0) {
            return;
        }
        if (qb2.Li == null) {
            return;
        }
        if (this.lnc == null) {
            this.lnc = new jij();
            this.lnc.Color = new SFColorRGBA(Color.pink);
            this.lnc.aFm = new lzk(16, 16, "gui/targeticons/take.dds");
        }
        block7: for (enm enm2 : qb2.Li) {
            switch (enm2.tj) {
                case 5: {
                    SFVector3 sFVector3;
                    mq mq2 = ((ckd)enm2).dHj;
                    this.lnc.Position = sFVector3 = mq2.jH();
                    continue block7;
                }
                case 1: {
                    this.lnc.FirstName = ((cho)enm2).Value;
                    continue block7;
                }
                case 2: {
                    this.lnc.LastName = ((cho)enm2).Value;
                    continue block7;
                }
                case 3: {
                    this.lnc.K = ((cho)enm2).Value;
                    continue block7;
                }
                case 4: {
                    this.lnc.aFl = ((cho)enm2).Value;
                    continue block7;
                }
                default: {
                    return;
                }
            }
        }
        this.cmZ();
    }

    private void cmY() {
        assert (this.lnc != null);
        assert (this.lnc.GUID != null);
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        jly2.abu = this.lnc.GUID;
        this.MessageDelegator.w(jly2);
        this.MessageDelegator.gA(this.lnc.GUID);
    }

    private void cmZ() {
        assert (this.lnc != null);
        assert (this.lnc.FirstName != null);
        assert (this.lnc.LastName != null);
        if (!hip.icS) {
            return;
        }
        jly jly2 = (jly)this.MessageDelegator.a(2571, this.GUID, bvd.cXH);
        if (this.lnc.GUID == null) {
            jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.CREATE;
            this.lnc.GUID = this.MessageDelegator.DT();
        } else {
            jly2.jKl = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        }
        jly2.abu = this.lnc.GUID;
        jly2.Ou = new lns(this.lnc.FirstName + " " + this.lnc.LastName + " " + this.lnc.K + " " + this.lnc.aFl);
        jly2.hO = this.lnc.aFm;
        jly2.egB = this.lnc.Position;
        jly2.ResourceType = lft.lbN;
        jly2.Rotation = 0.0f;
        jly2.auR = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.w(jly2);
    }

    public final kxd cna() {
        return this.lnb;
    }

    public final void a(kxd kxd2) {
        assert (kxd2 != null);
        this.lnb = kxd2;
        this.lnb.a(this);
    }
}

