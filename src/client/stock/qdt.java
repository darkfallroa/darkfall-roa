// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class qdt
extends cgf
implements cgj {
    public static final int cdzn = 7101;
    public static final int cdzo = 7102;
    private static qdt cdzp;
    private qds cdzq = null;
    private final nfo cdzr = new nfo();
    private final nfr cdzs = new nfr();

    public static qdt uts() {
        return cdzp;
    }

    public nfo fzg() {
        return this.cdzr;
    }

    public nfr fzh() {
        return this.cdzs;
    }

    public qds utt() {
        return this.cdzq;
    }

    public qdt() {
        cdzp = this;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 10268: {
                this.aab((glr)sFMessageBase);
            }
        }
    }

    private void aab(glr glr2) {
        boolean bl;
        if (glr2 == null) {
            return;
        }
        boolean bl2 = bl = glr2.hqo() == 7101 || glr2.ljw() != null;
        if (bl) {
            this.cdzq = new qds(glr2.buo(), glr2.ljw(), glr2.ljx());
            this.cdzr.say();
        } else {
            this.cdzs.abt(new qdr(glr2.ljv(), glr2.aftk));
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }
}

