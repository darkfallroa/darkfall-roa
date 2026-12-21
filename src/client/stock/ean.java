// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class ean
extends eam {
    private final Map aavz = ner.rzk();
    private final Map aawa = ner.rzk();
    private final List aawb = ner.rzj();
    private Map aawc = ner.rzt();

    public ean() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28161: {
                this.aaa((hat)sFMessageBase);
                break;
            }
            case 28162: {
                this.aaa((har)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    private void aaa(hat hat2) {
        cce cce2 = hat2.akfj;
        this.aawc.put(cce2.ID, cce2);
        if (cce2.fft) {
            this.aawb.add(cce2.ID);
        } else {
            this.aavz.put(cce2.ID, cce2.CurrentStage);
        }
        for (int i = 0; i < cce2.ofp.length; ++i) {
            this.aawa.put(cce2.ofp[i], cce2.ofr[i]);
        }
        this.kii();
    }

    private void aaa(har har2) {
        this.kii();
    }

    private void kii() {
        has has2 = (has)this.MessageDelegator.aap(28163, this.getGUID(), net.bpct);
        has2.akfi = this.aawc;
        has2.aawb = this.aawb;
        this.MessageDelegator.abd(has2);
    }
}

