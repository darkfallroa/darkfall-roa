// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class jrx
extends esw
implements lct {
    private static final int jOR = 50;
    private static final int jOS = 250;
    private static final double jOT = 10500.0;
    private static final double jOU = 600.0;
    private static final int lKj = 6;
    private static final int lKk = 30;
    private static final double lKl = 18000.0;
    private static final double lKm = 6000.0;
    private Map jOV = kvs.cgz();
    private Map lKn = kvs.cgz();

    public void doTick(SFGameTime sFGameTime) {
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6157: {
                this.a((jik)sFMessageBase);
                break;
            }
            case 6166: {
                this.a((mca)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(mca mca2) {
        cer cer2 = (cer)this.MessageDelegator.a(6167, this.getGUID(), mca2.cC());
        this.MessageDelegator.a((SFMessageBase)mca2, (SFMessageBase)cer2);
        cer2.kQU = true;
        if (mca2.mG == null || mca2.ResourceType == 0) {
            this.MessageDelegator.w((SFMessageBase)cer2);
            return;
        }
        SFGUID sFGUID = new SFGUID(0, mca2.mG.getObjectSpaceGUID(), mca2.mG.getObjectGUID());
        cer2.kQU = this.ac(sFGUID, mca2.ResourceType);
        this.MessageDelegator.w((SFMessageBase)cer2);
    }

    private void a(jik jik2) {
        kzg kzg2 = (kzg)this.MessageDelegator.a(6158, this.getGUID(), jik2.cC());
        this.MessageDelegator.a((SFMessageBase)jik2, (SFMessageBase)kzg2);
        kzg2.kQU = true;
        if (jik2.mG == null || jik2.ResourceType == 0) {
            this.MessageDelegator.w((SFMessageBase)kzg2);
            return;
        }
        SFGUID sFGUID = new SFGUID(0, jik2.mG.getObjectSpaceGUID(), jik2.mG.getObjectGUID());
        kzg2.kQU = this.N(sFGUID, jik2.ResourceType);
        this.MessageDelegator.w((SFMessageBase)kzg2);
    }

    private boolean N(SFGUID sFGUID, int n) {
        if (DfHarvestNodes.active()) {
            return DfHarvestNodes.consume(sFGUID, n);
        }
        ext ext2 = (ext)this.jOV.get(sFGUID);
        if (ext2 == null) {
            ext2 = new ext(this);
            ext2.ResourceType = n;
            ext2.fHc = n == lft.lfo ? 250 : 50;
            this.jOV.put(sFGUID, ext2);
        }
        if (ext2.fHc <= 0) {
            if (ext2.fHd + 10500.0 < this.MessageDelegator.yx().TotalTime) {
                ext2.fHd = this.MessageDelegator.yx().TotalTime;
                ext2.fHc = ext2.ResourceType == lft.lfo ? 250 : 50;
                return true;
            }
            return false;
        }
        --ext2.fHc;
        double d = this.MessageDelegator.yx().TotalTime - (ext2.fHd + 600.0);
        if (d > 0.0) {
            ext2.fHc += (int)(d / 600.0);
            if (ext2.ResourceType == lft.lfo) {
                if (ext2.fHc > 250 || ext2.fHc < 0) {
                    ext2.fHc = 250;
                }
            } else if (ext2.fHc > 50 || ext2.fHc < 0) {
                ext2.fHc = 50;
            }
        }
        ext2.fHd = this.MessageDelegator.yx().TotalTime;
        return true;
    }

    private boolean ac(SFGUID sFGUID, int n) {
        ext ext2 = (ext)this.lKn.get(sFGUID);
        if (ext2 == null) {
            ext2 = new ext(this);
            ext2.ResourceType = n;
            ext2.fHc = 30;
            this.lKn.put(sFGUID, ext2);
        }
        if (ext2.fHc <= 0) {
            if (ext2.fHd + 18000.0 < this.MessageDelegator.yx().TotalTime) {
                ext2.fHd = this.MessageDelegator.yx().TotalTime;
                ext2.fHc = 30;
                return true;
            }
            return false;
        }
        --ext2.fHc;
        double d = this.MessageDelegator.yx().TotalTime - (ext2.fHd + 6000.0);
        if (d > 0.0) {
            ext2.fHc += (int)(d / 6000.0);
            if (ext2.fHc > 30 || ext2.fHc < 0) {
                ext2.fHc = 30;
            }
        }
        ext2.fHd = this.MessageDelegator.yx().TotalTime;
        return true;
    }
}

