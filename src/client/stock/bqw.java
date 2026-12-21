// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class bqw
extends cgf
implements cgj {
    private Map mig = ner.rzk();

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26369: {
                this.aaa((fji)sFMessageBase);
                break;
            }
            case 26371: {
                this.aaa((fjk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fji fji2) {
        fjj fjj2 = (fjj)this.MessageDelegator.aap(26370, this.getGUID(), fji2.aej());
        this.MessageDelegator.aab(fji2, fjj2);
        ark ark2 = (ark)SFGamelogicInfo.sck().get(fji2.gdu);
        if (ark2 == null) {
            assert (false);
            fjj2.agn = 2;
            this.MessageDelegator.abd(fjj2);
            return;
        }
        if (ark2.bxc() <= 0) {
            fjj2.agn = 3;
            this.MessageDelegator.abd(fjj2);
            return;
        }
        String string = SFDarkfallConfig.ajj(fji2.ahne);
        if (string == null) {
            assert (false);
            fjj2.agn = 1;
            this.MessageDelegator.abd(fjj2);
            return;
        }
        nhz nhz2 = new nhz(string, fji2.gdu);
        ngj ngj2 = (ngj)this.mig.get(nhz2);
        if (ngj2 == null) {
            ngj2 = new ngj(0);
            this.mig.put(nhz2, ngj2);
        }
        if (ngj2.sfm() >= ark2.bxc()) {
            fjj2.agn = 1;
            this.MessageDelegator.abd(fjj2);
            return;
        }
        ngj2.setValue(ngj2.sfm() + 1);
        fjj2.agn = 3;
        this.MessageDelegator.abd(fjj2);
    }

    private void aaa(fjk fjk2) {
        String string = SFDarkfallConfig.ajj(fjk2.ahne);
        if (string == null) {
            assert (false);
            return;
        }
        nhz nhz2 = new nhz(string, fjk2.gdu);
        ngj ngj2 = (ngj)this.mig.get(nhz2);
        if (ngj2 == null) {
            assert (false);
            return;
        }
        ngj2.setValue(ngj2.sfm() - 1);
        if (ngj2.sfm() < 0) {
            assert (false);
            ngj2.setValue(0);
        }
    }
}

