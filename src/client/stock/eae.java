// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.stats.resources.SFStatsDBOResources;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class eae
extends cgf {
    private dzo aarx = null;

    public eae(dzo dzo2) {
        this.aarx = dzo2;
    }

    public boolean aao(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3595: 
            case 3596: 
            case 3597: 
            case 3598: {
                return true;
            }
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3595: {
                this.aaa((gtk)sFMessageBase);
                break;
            }
            case 3596: {
                this.aaa((gtm)sFMessageBase);
                break;
            }
            case 3597: {
                this.aaa((gtx)sFMessageBase);
                break;
            }
            case 3598: {
                this.aaa((gty)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled Message Received!!!... Message = " + String.valueOf(sFMessageBase));
                super.receiveMessage(sFMessageBase);
                assert (false);
                return;
            }
        }
    }

    private void aaa(gtk gtk2) {
        String string;
        if (gtk2.ajvl == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsCraftingMessage() : Received message contained no item information!!!.. Message = " + String.valueOf(gtk2));
            assert (false);
            return;
        }
        if (SFGamelogicInfo.sbz().adz(gtk2.ajvm, SFSkillConstants.wdf)) {
            string = SFStatsDBOResources.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtk2.dbz.getObjectSpaceGUID(), gtk2.mvz, gtk2.ajvl.getResourceName(), gtk2.ajvl.gjm, SFGamelogicInfo.sbz().dww(gtk2.ajvm));
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsCraftingMessage() : Failed to generate an SQL statement to update the harvesting overview tables!!!... Message = " + String.valueOf(gtk2));
                assert (false);
                return;
            }
        } else {
            string = SFStatsDBOResources.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtk2.dbz.getObjectSpaceGUID(), gtk2.mvz, gtk2.ajvl.getResourceName(), gtk2.ajvl.gjm, SFGamelogicInfo.sbz().dww(gtk2.ajvm), dzn.afn(gtk2.ajvl.ResourceType, gtk2.ajvm));
            if (string == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "handleStatsCraftingMessage() : Failed to generate an SQL statement to update the crafting overview tables!!!... Message = " + String.valueOf(gtk2));
                assert (false);
                return;
            }
        }
        if (string.equals("")) {
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gtm gtm2) {
        if (gtm2.ajvs == null || gtm2.ajvs.aoj() == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsEnchantingMessage() : Enchanting attributes and/or ingredients are null!!!... Message = " + String.valueOf(gtm2));
            assert (false);
            return;
        }
        String string = SFStatsDBOResources.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtm2.dbz.getObjectSpaceGUID(), gtm2.mvz, gtm2.ajmz, gtm2.ajvq ? gtm2.ajvs.getEnchantmentName() : "Transmutation", gtm2.ajvr, gtm2.ajvs.aoc(), gtm2.ajvs.aog(), dzn.aaa(gtm2.ajvs.aoj(), gtm2.hgz));
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsEnchantingMessage() : Failed to generate an SQL statement to update the enchanting tables!!!... Message = " + String.valueOf(gtm2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gtx gtx2) {
        String string = SFStatsDBOResources.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gtx2.dbz.getObjectSpaceGUID(), gtx2.mvz, SFGamelogicInfo.sby().dww(gtx2.npq), true);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsSpawningMessage() : Failed to generate an SQL statement to insert a spawning object entry into the resource summoning log!!!... Message = " + String.valueOf(gtx2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }

    private void aaa(gty gty2) {
        String string = SFStatsDBOResources.aaa(new Timestamp(this.MessageDelegator.kbz().getTimeInMillis()), gty2.dbz.getObjectSpaceGUID(), gty2.mvz, SFGamelogicInfo.sby().dww(gty2.ResourceType), false);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleStatsUnspawningMessage() : Failed to generate an SQL statement to insert an unspawning object entry into the resource summoning log!!!... Message = " + String.valueOf(gty2));
            assert (false);
            return;
        }
        this.aarx.aaa(new dzx(string));
    }
}

