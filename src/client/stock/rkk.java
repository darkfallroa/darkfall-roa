// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class rkk
extends bzj {
    public rkk(boolean bl) {
        super(bl);
        this.ObjectType = 167;
        this.nuy = 1024;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 11781) {
            this.aaa((fun)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    protected abstract void aaa(fun var1);
}

