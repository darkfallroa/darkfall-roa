// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class bzl
extends bzj {
    public bzl(boolean bl) {
        super(bl);
        this.ObjectType = 66;
        this.nuy = 1;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 11782: {
                this.aaa((fuo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected abstract void aaa(fun var1);

    protected abstract void aaa(fuo var1);
}

