// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class byc
extends bvy {
    private fog nrt;
    private cux nru;
    private SFGUID nrv;

    public byc() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.RESEARCH;
    }

    @Override
    public void aaa(int n, foo foo2) {
        boolean bl;
        float f;
        int n2;
        cdi cdi2;
        Object object;
        if (foo2 == null) {
            nhv.aav(5, "SFResearchFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9253) {
            nhv.aav(5, "SFResearchFO", "doFunction() invalid message received. " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nrt = (fog)foo2;
        if (this.nrt.ahwd == null) {
            nhv.aav(5, "SFResearchFO", "doFunction() research item guid is null.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.fdb();
            return;
        }
        if (this.nrt.wxh <= 0) {
            nhv.aav(5, "SFResearchFO", "doFunction() researched skillToLevel is invalid.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.fdb();
            return;
        }
        this.nru = (cux)this.MessageDelegator.aad(this.nrt.TargetObjectGUID);
        if (this.nru == null) {
            nhv.aav(5, "SFResearchFO", "doFunction() Player Object Server is null.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.fdb();
            return;
        }
        this.nrv = net.acu(net.bpdb, this.nru.hbg().axt());
        dhf dhf2 = this.nru.had().bzj(this.nrt.wxh);
        if (dhf2 == null) {
            nhv.aav(5, "SFResearchFO", "doFunction() skillToLevel is null.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You cannot train a skill you do not have: '" + SFSkillConstants.bwo(this.nrt.wxh) + "'"));
            this.fdb();
            return;
        }
        if (dhf2.cce() >= 100.0f) {
            object = dhf2.ioq();
            if (dhc.aqp(dhf2.getSkillName())) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("You're mastery skill is already maxed!"));
                this.fdb();
                return;
            }
            int n3 = dhc.bwg(dhf2.aod());
            if (n3 <= 0) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly((String)object + " is max level and cannot be trained further!"));
                this.fdb();
                return;
            }
            dhf2 = this.nru.had().bzj(n3);
            if (dhf2 == null) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly((String)object + " is max level. Purchase " + (String)object + " Mastery to continue training!"));
                this.fdb();
                return;
            }
        }
        if ((cdi2 = ((cec)(object = (cec)this.nru.hag().fgb())).ase(this.nrt.ahwd)) == null) {
            nhv.aav(5, "SFResearchFO", "doFunction() Item is null.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Error: Could not find item to research!"));
            this.fdb();
            return;
        }
        int n4 = cdi2.getResourceType();
        if (cdi2.fnx() && cdi2.fqo() != null && cdi2.fqo().frx()) {
            this.abe(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_BAG_NOT_EMPTY, SFResourceConstants.brs(n4));
            return;
        }
        boolean bl2 = rnn.fdv(n4);
        if (bl2) {
            n2 = cdi2.adj(11296);
            f = cdi2.adf(11312);
        } else {
            if (ddt.txy && cdi2.acx(12592) == null) {
                this.abe(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_CRAFTED, SFResourceConstants.brs(n4));
                return;
            }
            if (cdi2.fnz()) {
                this.abe(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_AVAILABLE, SFResourceConstants.brs(n4));
                return;
            }
            aft aft2 = (aft)cdi2.acx(1440);
            String string = aft2 != null && aft2.getEnchantmentInfo() != null ? aft2.getEnchantmentInfo().Name : null;
            n2 = rnn.aaa(this.nrt.wxh, n4, string, cdi2.adl(12544));
            if (n2 <= 0) {
                this.abe(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_ITEM_NOT_AVAILABLE, SFResourceConstants.brs(n4));
                return;
            }
            f = dhc.fdt(n4);
        }
        if (f <= 0.0f || f > 1.0f) {
            f = 1.0f;
        }
        if (n2 <= 0) {
            nhv.aav(5, "SFResearchFO", "doFunction() could not find crafting level.");
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Could not research item, the item does not appear to be crafted!"));
            this.fdb();
            return;
        }
        boolean bl3 = dhc.eqs(dhf2.aod());
        int n5 = SFSkillConstants.aad(dhf2.cce(), bl3);
        if (n2 < n5) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Cannot research an item of lower tier than your current training skill."));
            this.fdb();
            return;
        }
        if (dhf2.iox()) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_AT_CEILING, SFSkillConstants.bwp(dhf2.aod()), new nls((int)dhf2.iop()));
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.fdb();
            return;
        }
        if (this.nru.bes().axm().isn() >= SFSkillConstants.wir) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Cannot add schematic! Cannot exceed 100 schematics in queue."));
            this.fdb();
            return;
        }
        double d = 300.0;
        double d2 = SFSkillConstants.bxn(this.nru.bes().bas());
        if (this.nru.bes().axm().iso() + d > d2) {
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Cannot add schematic! Cannot exceed " + SFGameTime.getFormatedTimeRemaining(d2) + " of training time in queue."));
            this.fdb();
            return;
        }
        dio dio2 = this.nru.bes().axm();
        if (!bl2) {
            // empty if block
        }
        if (!(bl = ((cec)object).atc(this.nrt.ahwd))) {
            nhv.aav(5, "SFResearchFO", "doFunction() item was not removed.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Error: Item could not be removed!"));
            this.fdb();
            return;
        }
        if (!this.nru.hbg().aaa(n4, 5.0f, dhf2.aod(), n2, f)) {
            nhv.aav(5, "SFResearchFO", "doFunction() Could not register training.");
            if (this.nrt.lbw()) {
                this.aaa(this.nrt, false);
            }
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly("Error: Could not register training!"));
            this.fdb();
            return;
        }
        if (!bl2) {
            // empty if block
        }
        if (this.nrt.lbw()) {
            this.aaa(this.nrt, true);
        }
        this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_RESEARCH_QUEUED, SFSkillConstants.bwp(dhf2.aod()));
        this.fdb();
    }

    private void abe(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (this.nrt.lbw()) {
            this.aaa(this.nrt, false);
        }
        this.aaa(sFChatConstants$ChatNotificationType, nlgArray);
        this.fdb();
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (this.nrv == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, this.nrv);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }
}

