// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class bxf
extends bvy {
    private fnp nnk = null;
    private static SFListItemTree caw = SFGamelogicInfo.sbv();

    public bxf() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_LEECH_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2.kor() != 9227) {
            this.fdb();
            return;
        }
        this.nnk = (fnp)foo2;
        if (this.nnk.xsx) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        foo2.aal(this.GUID);
        foo2.ahvp |= 0xA;
        foo2.hig = SFFunctionConstants.nia;
        this.MessageDelegator.abd(foo2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(foa foa2) {
        if (foa2.ahvq == null) {
            this.fdb();
            return;
        }
        if (foa2.njt == null) {
            this.fdb();
            return;
        }
        if (foa2.ahvr <= 0.0f) {
            this.fdb();
            return;
        }
        this.agy(foa2.ahvr);
    }

    private int[] ayy(int n) {
        if (n == 3168) {
            return new int[]{352, 3136};
        }
        if (n == 3648) {
            return new int[]{384, 3584};
        }
        if (n == 5184) {
            return new int[]{400, 5120};
        }
        if (caw.adz(n, 4448)) {
            return new int[]{400, 5120};
        }
        if (caw.adz(n, 4000)) {
            return new int[]{384, 3584};
        }
        return new int[]{352, 3136};
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            this.fdb();
            return;
        }
        if (!fnl2.ahuc) {
            // empty if block
        }
        this.fdb();
    }

    private void agy(float f) {
        assert (f >= 0.0f);
        assert (this.nnk != null);
        int[] nArray = this.ayy(this.nnk.EffectType);
        int n = nArray[0];
        int n2 = nArray[1];
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        double d = this.nnk.EffectDuration;
        if (d == -3.0) {
            azz2.abc(-3.0);
            azz2.aou(1);
            azz2.aov(0);
            azz2.aot(n);
            azz2.aow(0);
            azz2.acl(0.0f);
            azz2.ack(f);
            azz2.acm(f);
        } else {
            azz2.abc(5.0);
            azz2.aou(1);
            azz2.aov(5);
            azz2.aot(n);
            int n3 = (int)azz2.cil() * 1;
            float f2 = f / (float)n3;
            azz2.aow(n3);
            azz2.acl(f2);
            azz2.ack(0.0f);
            azz2.acm(f);
        }
        azz2.aiv(this.nnk.hjk);
        azz2.aox(this.nnk.hjl);
        azz2.aoy(this.nnk.hjm);
        azz2.adc(this.nnk.drr);
        azz2.aoz(n2);
        azz2.apa(this.nnk.hjo);
        azz2.aiw(this.GUID);
        this.aaa(this.nnk.SourceObjectGUID, azz2, this.nnk.SourcePosition);
    }
}

