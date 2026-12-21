// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bqc
extends cgf
implements cgj {
    private static final nhw mff = new nhw("Confirmation Server");
    private final Map mfg = new HashMap();
    private final fey mfh = new fey();
    private final List mfi = ner.dwb(5);
    private boolean Initialized;
    private SFGUID mfj;
    private boolean mfk;

    public bqc() {
        this.setGUID(net.nlu);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void doTick(SFGameTime sFGameTime) {
        Object object;
        assert (this.Initialized);
        assert (nfe.ahn(sFGameTime));
        LinkedList<Cloneable> linkedList = new LinkedList<Cloneable>();
        for (SFGUID sFGUID : this.mfg.keySet()) {
            object = (ffc)this.mfg.get(sFGUID);
            if (!(((ffc)object).ahcr.mex > 0.0) || !(sFGameTime.TotalTime > ((ffc)object).ahcr.mex)) continue;
            linkedList.add(sFGUID);
        }
        if (!this.mfi.isEmpty()) {
            int n = this.mfi.size();
            for (int i = 0; i < n; ++i) {
                object = (SFGUID)this.mfi.get(i);
                linkedList.add((Cloneable)object);
            }
            this.mfi.clear();
        }
        for (SFGUID sFGUID : linkedList) {
            object = (ffc)this.mfg.get(sFGUID);
            if (object == null) continue;
            this.aaa(ffd.aaa(this.mfh, ((SFMessageBase)object).aej(), new bqb(sFGUID), ((ffc)object).nhn));
            this.mfg.remove(sFGUID);
            this.mfk = true;
        }
        if (this.mfk) {
            if (this.mfj != null) {
                void var4_9;
                Iterator<Object> iterator = new bpx[this.mfg.size()];
                boolean n = false;
                for (ffc ffc2 : this.mfg.values()) {
                    iterator[++var4_9] = ffc2.ahcr;
                }
                assert (var4_9 == ((Iterator<Object>)iterator).length);
                this.aaa(fez.aaa(this.mfh, this.mfj, iterator));
            }
            this.mfk = false;
        }
    }

    @Override
    public void initialize() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.initialize();
    }

    @Override
    public void cleanUp() {
        assert (this.Initialized);
        super.cleanUp();
        this.Initialized = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized);
        switch (sFMessageBase.kor()) {
            case 18177: {
                this.aaa((ffa)sFMessageBase);
                break;
            }
            case 18179: {
                this.aaa((ffc)sFMessageBase);
                break;
            }
            case 18181: {
                this.aaa((ffe)sFMessageBase);
                break;
            }
            case 18182: {
                this.aaa((ffb)sFMessageBase);
                break;
            }
            default: {
                assert (false);
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ffa ffa2) {
        if (ffa2.afsn) {
            assert (this.mfj == null);
            this.mfj = ffa2.aej();
        } else {
            assert (this.mfj == ffa2.aej());
            this.mfj = null;
        }
    }

    private void aaa(ffb ffb2) {
        SFGUID sFGUID = ffb2.aej();
        this.mfi.add(sFGUID);
    }

    private void aaa(ffc ffc2) {
        SFGUID sFGUID = ffc2.ahcr.mew;
        if (sFGUID == null) {
            return;
        }
        if (this.mfg.containsKey(sFGUID)) {
            return;
        }
        this.mfg.put(sFGUID, ffc2);
        this.mfk = true;
    }

    private void aaa(ffe ffe2) {
        bpz bpz2 = ffe2.ahcs;
        SFGUID sFGUID = bpz2.mfc;
        ffc ffc2 = (ffc)this.mfg.get(sFGUID);
        if (ffc2 == null) {
            mff.bro("no request found for " + String.valueOf(sFGUID) + ", ConfirmationSatisfyMessage=" + String.valueOf(ffe2));
            return;
        }
        this.mfg.remove(sFGUID);
        this.mfk = true;
        bpz2.aft = ffc2.ahcr.aft;
        this.aaa(ffd.aaa(this.mfh, ffc2.aej(), bpz2, ffc2.nhn));
    }

    private void aaa(SFMessageBase sFMessageBase) {
        this.MessageDelegator.abd(sFMessageBase);
    }
}

