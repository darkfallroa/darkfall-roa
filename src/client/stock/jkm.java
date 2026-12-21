// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkm
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausa;

    public jkm(SFManagerForCharacter sFManagerForCharacter) {
        this.ausa = sFManagerForCharacter;
    }

    public void aad(ffd ffd2) {
        int n;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa && (n = ((bqa)bpz2).mfe) == 0 && this.ausa.auqq.mkz().anux.myo()) {
            nsf.sum().shutdown();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aad((ffd)object);
    }
}

