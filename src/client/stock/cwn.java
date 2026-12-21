// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class cwn
extends cwl {
    private static final double sas = 10.0;
    private boolean ouo = false;
    private int sat = -1;
    private List sau = null;
    private int dah = 0;
    private Map sav = ner.rzk();

    public cwn() {
        super(true);
    }

    public boolean hlp() {
        return this.ouo;
    }

    public void aph(boolean bl) {
        this.ouo = bl;
    }

    public int hlq() {
        return this.sat;
    }

    public void bku(int n) {
        this.sat = n;
    }

    public List hlr() {
        return this.sau;
    }

    public void acm(List list) {
        this.sau = list;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 23044: {
                this.aaa((gli)sFMessageBase);
                break;
            }
            case 23046: {
                this.aaa((gln)sFMessageBase);
                break;
            }
            case 9251: {
                this.aab((fov)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFVector3 cvt() {
        assert (!this.sau.isEmpty());
        int n = (int)((double)this.sau.size() * Math.random());
        if (n >= this.sau.size()) {
            n = this.sau.size() - 1;
        } else if (n < 0) {
            n = 0;
        }
        return new SFVector3((SFVector3)this.sau.get(n));
    }

    private void aaa(gli gli2) {
        glj glj2 = (glj)this.MessageDelegator.aap(23045, this.getGUID(), gli2.aej());
        this.MessageDelegator.aab(gli2, glj2);
        glj2.sat = this.ouo ? this.sat : 0;
        int n = this.dah++;
        glk[] glkArray = new glk[]{gli2, glj2};
        this.sav.put(n, glkArray);
        fou fou2 = (fou)this.MessageDelegator.aap(9250, this.GUID, gli2.SourceObjectGUID);
        fou2.blt(n);
        fou2.awv(true);
        fou2.agv(10.0);
        this.MessageDelegator.abd(fou2);
    }

    private void aab(fov fov2) {
        glk[] glkArray = (glk[])this.sav.remove(fov2.hqo());
        if (glkArray == null) {
            return;
        }
        gli gli2 = (gli)glkArray[0];
        glj glj2 = (glj)glkArray[1];
        if (!fov2.lcb()) {
            glj2.sat = -1;
        }
        this.MessageDelegator.abd(glj2);
    }

    private void aaa(gln gln2) {
        glo glo2 = (glo)this.MessageDelegator.aap(23047, this.getGUID(), gln2.aej());
        this.MessageDelegator.aab(gln2, glo2);
        glo2.aak = this.cvt();
        this.MessageDelegator.abd(glo2);
    }
}

