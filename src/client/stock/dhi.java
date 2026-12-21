// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dhi
extends cgf {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4633: {
                this.aaa((grm)sFMessageBase);
                break;
            }
            case 4635: {
                this.aaa((gro)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(grm grm2) {
        int n;
        float[] fArray = new float[grm2.lmn().length];
        for (n = 0; n < fArray.length; ++n) {
            fArray[n] = SFSkillConstants.aaa(grm2.lmn()[n]);
        }
        if (grm2.lmp()) {
            for (n = 0; n < grm2.lmn().length; ++n) {
                nhv.aav(2, this.getClass().getSimpleName(), "SFSkillXPGainModifierPrintRequestMessage() : Skill Modifier '" + String.valueOf((Object)grm2.lmn()[n]) + "' is " + Float.toString(fArray[n]));
            }
        }
        if (grm2.lmo()) {
            grn grn2 = (grn)this.MessageDelegator.aap(4634, this.GUID, grm2.aej());
            this.MessageDelegator.aab(grm2, grn2);
            grn2.aaa(grm2.lmn(), fArray);
            this.MessageDelegator.abd(grn2);
        }
    }

    private void aaa(gro gro2) {
        if (!gro2.aej().equals(net.aagg)) {
            if (gro2.lms()) {
                float[] fArray = new float[gro2.lmn().length];
                for (int i = 0; i < fArray.length; ++i) {
                    fArray[i] = SFSkillConstants.aaa(gro2.lmn()[i]);
                }
                int[] nArray = new int[fArray.length];
                int[] nArray2 = new int[fArray.length];
                for (int i = 0; i < fArray.length; ++i) {
                    nArray[i] = 1;
                    nArray2[i] = 0;
                }
                grp grp2 = (grp)this.MessageDelegator.aap(4636, this.GUID, gro2.aej());
                this.MessageDelegator.aab(gro2, grp2);
                grp2.aaa(gro2.lmn(), fArray, fArray, nArray2, nArray);
                grp2.awd("Skill XP-Gain Set Requests MUST Originate from the Game-Logic Distributor!!!");
                this.MessageDelegator.abd(grp2);
            }
            return;
        }
        float[] fArray = new float[gro2.lmn().length];
        for (int i = 0; i < fArray.length; ++i) {
            fArray[i] = SFSkillConstants.aaa(gro2.lmn()[i]);
        }
        int[] nArray = new int[gro2.lmn().length];
        int[] nArray3 = new int[gro2.lmn().length];
        String string = null;
        for (int i = 0; i < gro2.lmn().length; ++i) {
            if (SFSkillConstants.aaa(gro2.lmn()[i], gro2.lmr()[i])) {
                nArray[i] = 1;
                nArray3[i] = 0;
                continue;
            }
            nArray[i] = 0;
            nArray3[i] = 1;
            string = string + "! SFSkillConstants Failed Request to Set XP-Gain Modifier '" + String.valueOf((Object)gro2.lmn()[i]) + "' to " + gro2.lmr()[i] + " !";
        }
        if (gro2.lms()) {
            float[] fArray2 = new float[gro2.lmn().length];
            for (int i = 0; i < fArray2.length; ++i) {
                fArray2[i] = SFSkillConstants.aaa(gro2.lmn()[i]);
            }
            grp grp3 = (grp)this.MessageDelegator.aap(4636, this.GUID, gro2.aej());
            this.MessageDelegator.aab(gro2, grp3);
            grp3.aaa(gro2.lmn(), fArray, fArray2, nArray, nArray3);
            grp3.awd(string);
            this.MessageDelegator.abd(grp3);
        }
    }
}

