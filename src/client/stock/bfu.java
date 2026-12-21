// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer;
import spenefett.gamelogic.framework.object.ai.util.timer.SFAITimer$SFAITimerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class bfu
extends cgf
implements cgj {
    private static final double jbi = 45.0;
    private static final double jbj = 60.0;
    private static final bfu jbk = new bfu();
    private static int jbl;
    private final Map jbm = ner.rzk();
    private final nkt jbn = new nkt();

    public static bfu dlj() {
        return jbk;
    }

    private bfu() {
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.jbn.clear();
        this.jbm.clear();
    }

    public int aac(int n, SFVector3 sFVector3, nir nir2) {
        if (sFVector3 == null) {
            return -1;
        }
        if (nir2 == null) {
            return -1;
        }
        SFGUID sFGUID = net.acu(net.bpaz, net.dlr.getNodeID());
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.GUID, sFGUID);
        fpa2.blt(++jbl);
        fpa2.ResourceType = n;
        fpa2.afuh = null;
        fpa2.afsg = true;
        fpa2.Position = sFVector3.createCopy();
        fpa2.Rotation = new nir(nir2);
        fpa2.ahxb = 60.0;
        this.MessageDelegator.abd(fpa2);
        this.jbm.put(jbl, null);
        return jbl;
    }

    public void aaa(int n, int n2, SFVector3 sFVector3, nir nir2) {
        if (sFVector3 == null) {
            return;
        }
        if (nir2 == null) {
            return;
        }
        if (this.jbm.containsKey(n)) {
            return;
        }
        SFGUID sFGUID = net.acu(net.bpaz, net.dlr.getNodeID());
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.GUID, sFGUID);
        fpa2.blt(n);
        fpa2.ResourceType = n2;
        fpa2.afuh = null;
        fpa2.afsg = true;
        fpa2.Position = sFVector3.createCopy();
        fpa2.Rotation = new nir(nir2);
        fpa2.ahxb = 60.0;
        this.MessageDelegator.abd(fpa2);
        this.jbm.put(n, null);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.acl(sFGameTime.TotalTime);
    }

    public SFGUID asn(int n) {
        return (SFGUID)this.jbm.get(n);
    }

    public boolean aso(int n) {
        return this.jbm.get(n) != null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jbn.aaa(45.0, bgp.aaa(SFAITimer$SFAITimerType.UPDATE_GPO, false));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aab((fpb)sFMessageBase);
                break;
            }
            case 12548: {
                this.aaa((fme)sFMessageBase);
            }
        }
    }

    public void dlk() {
        for (SFGUID sFGUID : this.jbm.values()) {
            this.ajv(sFGUID);
        }
        this.jbm.clear();
    }

    public void asp(int n) {
        this.ajv((SFGUID)this.jbm.remove(n));
    }

    private void acl(double d) {
        List list = this.jbn.aiz(d);
        if (list == null) {
            return;
        }
        for (SFAITimer sFAITimer : list) {
            switch (sFAITimer.dqk()) {
                case UPDATE_GPO: {
                    this.acm(d);
                }
            }
        }
    }

    private void aaa(fme fme2) {
        bse bse2 = fme2.ahsd;
        if (bse2 == null) {
            return;
        }
        int n = bse2.Type;
        switch (n) {
            case 5: {
                Iterator iterator = this.jbm.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry entry = iterator.next();
                    if (bse2.TargetObjectGUID == null || !bse2.TargetObjectGUID.equals(entry.getValue())) continue;
                    this.ajv((SFGUID)entry.getValue());
                    iterator.remove();
                    return;
                }
                break;
            }
        }
    }

    private void aab(fpb fpb2) {
        this.jbm.put(fpb2.hqo(), fpb2.ahxc);
        fmb fmb2 = (fmb)this.MessageDelegator.aap(12545, this.GUID, fpb2.ahxc);
        fmb2.ahsc = this.GUID;
        fmb2.msu = new int[]{5};
        this.MessageDelegator.abd(fmb2);
    }

    private void ajv(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID2 = net.acu(net.bpaz, net.dlr.getNodeID());
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.GUID, sFGUID2);
        fpe2.ahmv = false;
        fpe2.ahxc = sFGUID;
        this.MessageDelegator.abd(fpe2);
    }

    private void acm(double d) {
        this.jbn.aaa(d + 45.0, bgp.aaa(SFAITimer$SFAITimerType.UPDATE_GPO, false));
        SFGUID sFGUID = net.acu(net.bpaz, net.dlr.getNodeID());
        for (SFGUID sFGUID2 : this.jbm.values()) {
            if (sFGUID2 == null) continue;
            fpf fpf2 = (fpf)this.MessageDelegator.aap(25348, this.GUID, sFGUID);
            fpf2.ahxf = 60.0;
            fpf2.ahxc = sFGUID2;
            this.MessageDelegator.abd(fpf2);
        }
    }
}

