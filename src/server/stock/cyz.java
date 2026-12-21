// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cyz
extends esw
implements lct {
    private Map ehU = kvs.cgz();
    private Map ehV = kvs.cgz();
    private Map ehW = kvs.cgz();
    private Map ehX = kvs.cgz();

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.getGUID().getNodeID() == 102) {
            // empty if block
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17413: {
                this.a((ati)sFMessageBase);
                break;
            }
            case 17418: {
                this.a((aqd)sFMessageBase);
                break;
            }
            case 17420: {
                this.a((cij)sFMessageBase);
                break;
            }
            case 17426: {
                this.a((eor)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ati ati2) {
        switch (ati2.ta()) {
            case 2: {
                if (ati2.rV()) {
                    assert (ati2.AY() != null);
                    assert (ati2.wC() != null);
                    assert (ati2.tg() != null);
                    gdb gdb2 = new gdb(this);
                    gdb2.aNd = ati2.aNd;
                    gdb2.qo = ati2.qo;
                    gdb2.aik = ati2.aik;
                    gdb2.bcm = ati2.bcm;
                    gdb2.azg = ati2.azg;
                    this.ehV.put(ati2.AY(), gdb2);
                    this.ehX.put(ati2.wC(), gdb2);
                    break;
                }
                gdb gdb3 = (gdb)this.ehV.remove(ati2.AY());
                if (gdb3 == null) {
                    assert (false);
                    return;
                }
                String string = gdb3.qo;
                assert (string != null);
                if (this.ehX.remove(string) != null) break;
                assert (false);
                return;
            }
            case 1: {
                if (ati2.rV()) {
                    assert (ati2.AY() != null);
                    assert (ati2.wC() != null);
                    assert (ati2.tg() != null);
                    gdb gdb4 = new gdb(this);
                    gdb4.aNd = ati2.aNd;
                    gdb4.qo = ati2.qo;
                    gdb4.aik = ati2.aik;
                    gdb4.bcm = ati2.bcm;
                    gdb4.azg = ati2.azg;
                    this.ehU.put(ati2.AY(), gdb4);
                    this.ehW.put(ati2.wC(), gdb4);
                    break;
                }
                gdb gdb5 = (gdb)this.ehU.remove(ati2.AY());
                if (gdb5 == null) {
                    assert (false);
                    return;
                }
                if (this.ehW.remove(gdb5.qo) != null) break;
                assert (false);
                return;
            }
            case 3: {
                assert (false);
                break;
            }
            default: {
                assert (false) : "Unknown bindstonetype";
                break;
            }
        }
    }

    private void a(aqd aqd2) {
        ltr ltr2 = (ltr)this.MessageDelegator.a(17419, this.getGUID(), aqd2.cC());
        gdb gdb2 = (gdb)this.ehW.get(aqd2.qo);
        if (gdb2 == null) {
            gdb2 = (gdb)this.ehX.get(aqd2.qo);
        }
        ltr2.aNd = gdb2 == null ? null : gdb2.aNd;
        this.MessageDelegator.a(aqd2, ltr2);
        this.MessageDelegator.w(ltr2);
    }

    private void a(eor eor2) {
        kvx kvx2 = (kvx)this.MessageDelegator.a(17427, this.getGUID(), eor2.cC());
        kvx2.qo = eor2.qo;
        gdb gdb2 = (gdb)this.ehW.get(eor2.qo);
        if (gdb2 == null) {
            gdb2 = (gdb)this.ehX.get(eor2.qo);
        }
        kvx2.Position = gdb2 == null ? null : gdb2.aik;
        this.MessageDelegator.w(kvx2);
    }

    private void a(cij cij2) {
        Object object;
        SFGUID[] sFGUIDArray = null;
        SFVector3[] sFVector3Array = null;
        int n2 = 0;
        switch (cij2.azg) {
            case 2: {
                sFGUIDArray = new SFGUID[this.ehV.size()];
                sFVector3Array = new SFVector3[this.ehV.size()];
                for (gdb gdb2 : this.ehV.values()) {
                    sFGUIDArray[n2] = gdb2.aNd;
                    sFVector3Array[n2] = gdb2.aik;
                    ++n2;
                }
                break;
            }
            case 1: {
                object = kvs.cgy();
                ArrayList arrayList = kvs.cgy();
                for (gdb gdb3 : this.ehU.values()) {
                    if (!dvy.ax(gdb3.bcm, cij2.dFM)) continue;
                    object.add(gdb3.aNd);
                    arrayList.add(gdb3.aik);
                }
                sFGUIDArray = new SFGUID[object.size()];
                sFGUIDArray = object.toArray(sFGUIDArray);
                sFVector3Array = new SFVector3[arrayList.size()];
                sFVector3Array = arrayList.toArray(sFVector3Array);
                break;
            }
            default: {
                assert (false) : "UNknown bindstonetype!";
                break;
            }
        }
        object = (cit)this.MessageDelegator.a(17421, this.getGUID(), cij2.cC());
        this.MessageDelegator.a(cij2, (SFMessageBase)object);
        ((cit)object).dGm = sFGUIDArray;
        ((cit)object).dGn = sFVector3Array;
        ((cit)object).azg = cij2.azg;
        this.MessageDelegator.w((SFMessageBase)object);
    }
}

