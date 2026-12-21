// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class clq
extends clo {
    Map qae = ner.rzk();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28929: {
                this.aaa((gcl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gcl gcl2) {
        clm clm2 = new clm(gcl2.Name, gcl2.Position, gcl2.Radius, this);
        clm2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(clm2);
        int n = SFResourceConstants.uoh;
        String string = SFDarkfallConfig.ajj(clm2.getPosition());
        if (string != null && SFGamelogicInfo.btel.contains(string.toLowerCase())) {
            n = SFResourceConstants.uog;
        }
        gwz gwz2 = (gwz)this.MessageDelegator.aap(11119, this.GUID, net.bpgu);
        gwz2.pjv = clm2.getGUID();
        gwz2.DisplayName = clm2.getName();
        gwz2.Position = clm2.getPosition();
        gwz2.ResourceType = n;
        gwz2.ajwp = 0;
        this.MessageDelegator.abd(gwz2);
        this.qae.put(gcl2.Name, clm2);
        qtb.aaa(this.MessageDelegator, this.getGUID(), clm2.getGUID(), 3, clm2.getName(), "", true);
        qtb.aaa(this.MessageDelegator, clm2.getGUID(), clm2.getPosition());
        dus.aab(gcl2.Name, gcl2.Position);
    }
}

