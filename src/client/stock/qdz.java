// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class qdz
extends cgf
implements cgj {
    private static qdz ceax;
    private final Map ceay = ner.rzk();
    private final nfr ceaz = new nfr();
    private final nfr ceba = new nfr();

    public static qdz uue() {
        return ceax;
    }

    public nfr uuf() {
        return this.ceaz;
    }

    public nfr uug() {
        return this.ceba;
    }

    public qdy ehm(int n) {
        return (qdy)this.ceay.get(n);
    }

    public qdz() {
        ceax = this;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 35074: {
                this.aaa((qed)sFMessageBase);
                break;
            }
            case 35076: {
                this.aaa((qeb)sFMessageBase);
            }
        }
    }

    private void aaa(qed qed2) {
        if (qed2 == null) {
            return;
        }
        int n = qed2.cecx > 0 ? qed2.cecx : 1;
        String[] stringArray = qed2.cecw != null ? qed2.cecw : new String[]{};
        int n2 = stringArray.length / n;
        String[][] stringArray2 = new String[n2][];
        for (int i = 0; i < n2; ++i) {
            String[] stringArray3 = new String[n];
            for (int j = 0; j < n; ++j) {
                stringArray3[j] = stringArray[i * n + j];
            }
            stringArray2[i] = stringArray3;
        }
        qdy qdy2 = new qdy(qed2.baad, qed2.ceas, stringArray2, qed2.ceau, qed2.ceav, qed2.atqs);
        this.ceay.put(qed2.baad, qdy2);
        this.ceaz.abt(qdy2);
    }

    private void aaa(qeb qeb2) {
        if (qeb2 == null) {
            return;
        }
        this.ceba.abt(new qdx(qeb2.baad, qeb2.agur, qeb2.agn, qeb2.ceao, qeb2.ceap, qeb2.ceaq));
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }
}

