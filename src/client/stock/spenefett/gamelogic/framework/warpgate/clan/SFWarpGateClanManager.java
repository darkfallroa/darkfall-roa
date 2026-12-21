// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.warpgate.clan;

import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.gamelogic.message.SFMessageBase;

public class SFWarpGateClanManager
extends cgf {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18702: {
                this.aac((ewl)sFMessageBase);
                break;
            }
            case 13958: {
                this.aaa((fbn)sFMessageBase);
                break;
            }
            case 13956: {
                this.aaa((fdg)sFMessageBase);
                break;
            }
            case 13949: {
                this.aab((fcr)sFMessageBase);
                break;
            }
            case 13831: {
                this.aab((ezo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(ewl ewl2) {
        ebf ebf2 = new ebf(ewl2);
        ebf2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ebf2);
        ebf2.eck();
    }

    private void aaa(fbn fbn2) {
        ebg ebg2 = new ebg(fbn2);
        ebg2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ebg2);
        ebg2.eck();
    }

    private void aaa(fdg fdg2) {
        ebl ebl2 = new ebl(fdg2);
        ebl2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ebl2);
        ebl2.kjd();
    }

    private void aab(fcr fcr2) {
        ebj ebj2 = this.aac(fcr2);
        if (ebj2 == null) {
            return;
        }
        ebj2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ebj2);
        ebj2.eck();
    }

    private void aab(ezo ezo2) {
        ebo ebo2 = new ebo(ezo2);
        ebo2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ebo2);
        ebo2.eck();
    }

    private ebj aac(fcr fcr2) {
        SFWarpGateClanManager$ClanRequestType sFWarpGateClanManager$ClanRequestType = SFWarpGateClanManager$ClanRequestType.getType(fcr2.getRequestType());
        switch (sFWarpGateClanManager$ClanRequestType.ordinal()) {
            case 1: {
                return new ebe(fcr2);
            }
            case 2: {
                return new ebk(fcr2);
            }
            case 3: {
                return new ebd(fcr2);
            }
            case 5: {
                return new ebi(fcr2);
            }
        }
        return null;
    }
}

