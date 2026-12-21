// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Collection;
import java.util.Locale;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.clientcontrol.SFSkillMeditationInfo;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class ejp
extends ehj {
    private static final String acle = "You can buy more meditation points only if you login in game.";
    private static final String aclf = "Bank access only in game";
    private static final String aclg = "Trial accounts can not ise this feature";
    private final String aclh = "#0.00";
    private final DecimalFormat acli = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.US));
    private int[] pil = null;
    private float[] pim = null;
    private boolean[] pin = null;
    private long[] pio = null;
    private long pip = -1L;
    private long piq = -1L;
    private boolean pir = false;
    private boolean pis = false;
    private boolean pit = false;
    private long[] piu = null;
    private boolean Enabled = false;

    public ejp(ehn ehn2) {
        super(ehn2);
        this.acli.setRoundingMode(RoundingMode.DOWN);
        this.acli.setMaximumFractionDigits(2);
    }

    @Override
    public void eck() {
        gjt gjt2 = (gjt)this.MessageDelegator.aap(27393, this.getGUID(), this.knu().abob.kle());
        this.MessageDelegator.abd(gjt2);
    }

    private void aab(gju gju2) {
        this.pil = gju2.pil;
        this.pim = gju2.pim;
        this.pin = gju2.pin;
        this.pip = gju2.pip;
        this.piq = gju2.piq;
        this.pir = gju2.pir;
        this.pis = gju2.pis;
        this.pit = gju2.pit;
        this.piu = gju2.piu;
        this.Enabled = gju2.Enabled;
        this.pio = gju2.pio;
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Element element;
        Element element2;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.MeditationHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.MeditationHarvester.getName();
            return;
        }
        String string = this.knu().abob.kld().bft(this.knu().abob.kle());
        Collection collection = this.knu().abob.kld().bfw(this.knu().abob.kle());
        ebx ebx2 = this.knu().abob.kld().aty(string);
        boolean bl = this.knu().abob.klb();
        boolean bl2 = collection != null && !collection.isEmpty();
        boolean bl3 = true;
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element3 = this.kka().aac(String.valueOf(this.pip), "MeditationPoints", false);
        node.appendChild(element3);
        String string2 = !bl3 ? aclg : (bl ? "" : acle);
        Element element4 = this.kka().aac(string2, "MeditationPointStatus", false);
        node.appendChild(element4);
        if (this.pis) {
            element2 = this.kka().aal("CurrentAutoMeditation", false);
            element2.appendChild(this.kka().aac(this.pis ? String.valueOf(1) : String.valueOf(0), "CurrentAutoMeditationIndex", false));
            node.appendChild(element2);
        }
        element2 = this.kka().aal("AutoMeditation", false);
        element2.appendChild(this.kka().aac(String.valueOf(1), "Index", false));
        element2.appendChild(this.kka().aac(String.valueOf(1), "Check", false));
        node.appendChild(element2);
        if (this.pir) {
            element = this.kka().aal("CurrentEnableMeditation", false);
            element.appendChild(this.kka().aac(this.pir ? String.valueOf(1) : String.valueOf(0), "CurrentEnableMeditationIndex", false));
            node.appendChild(element);
        }
        element = this.kka().aal("EnableMeditation", false);
        element.appendChild(this.kka().aac(String.valueOf(1), "Index", false));
        element.appendChild(this.kka().aac(String.valueOf(1), "Check", false));
        node.appendChild(element);
        String string3 = bl ? String.valueOf(this.piq) : aclf;
        Element element5 = this.kka().aac(string3, "BankGold", false);
        node.appendChild(element5);
        Element element6 = this.kka().aac(String.valueOf(2), "MeditationCurrency", false);
        node.appendChild(element6);
        Element element7 = this.kka().aac(String.valueOf(500000), "MaxMeditationPoints", false);
        node.appendChild(element7);
        Element element8 = this.kka().aal("PostData", false);
        element8.appendChild(this.kka().aac(String.valueOf(SFWebGateJournalRequest.MeditationActionHandler.ordinal()), "PostSave", false));
        element8.appendChild(this.kka().aac(String.valueOf(3), "PostBuy", false));
        element8.appendChild(this.kka().aac(String.valueOf(1), "PostRemove", false));
        element8.appendChild(this.kka().aac(String.valueOf(2), "PostAdd", false));
        node.appendChild(element8);
        boolean bl4 = false;
        if (this.pil != null && this.pil.length > 0 && this.pim != null && this.pin != null && this.pim.length == this.pil.length && this.pin.length == this.pil.length) {
            Element element9 = this.kka().aal("MeditationSkills", false);
            node.appendChild(element9);
            for (int i = 0; i < this.pil.length; ++i) {
                Element element10;
                String string4;
                int n = this.pil[i];
                float f = this.pim[i];
                boolean bl5 = this.pin[i];
                long l = this.pio[i];
                String string5 = SFGamelogicInfo.sbz().dww(n);
                if (string5 == null) {
                    assert (false) : "SkillName :" + string5;
                    continue;
                }
                object = (njq)SFGamelogicInfo.sbz().brf(string5);
                SFSkillMeditationInfo sFSkillMeditationInfo = (SFSkillMeditationInfo)SFGamelogicInfo.sen().get(string5);
                if (sFSkillMeditationInfo == null) {
                    assert (false) : " SkillName :" + string5;
                    continue;
                }
                String string6 = string4 = ((njq)object).fja() != null && ((njq)object).fja().btxv != null ? ((njq)object).fja().btxv : "ErrorIcon";
                if (string4 != null && string4.length() > 0) {
                    int n2 = ((njq)object).fja().btxv.lastIndexOf("/");
                    if (n2 != -1 && n2 + 1 < string4.length()) {
                        string4 = string4.substring(n2 + 1);
                    }
                    string4 = string4.replace(".dds", "");
                }
                String string7 = SFSkillConstants.bwo(n);
                if (bl5) {
                    element10 = this.kka().aal("Meditation", false);
                    element10.appendChild(this.kka().aac(string7, "Name", false));
                    element10.appendChild(this.kka().aac(this.acli.format(f), "ProgressBar", false));
                    element10.appendChild(this.kka().aac(this.acli.format(f) + "/100", "ProgressStatus", false));
                    element10.appendChild(this.kka().aac(String.valueOf(n), "Index", false));
                    element10.appendChild(this.kka().aac("Default", "Label", false));
                    element10.appendChild(this.kka().aac(string4, "IconFileName", false));
                    element10.appendChild(this.kka().aac(String.valueOf(l), "MaxPoints", false));
                    node.appendChild(element10);
                    bl4 = true;
                    continue;
                }
                element10 = this.kka().aal("MeditationSkill", false);
                element10.appendChild(this.kka().aac(string7, "Name", false));
                element10.appendChild(this.kka().aac("New", "Label", false));
                element10.appendChild(this.kka().aac(this.acli.format(f), "Level", false));
                element10.appendChild(this.kka().aac(String.valueOf(n), "Index", false));
                element10.appendChild(this.kka().aac(string4, "IconFileName", false));
                element10.appendChild(this.kka().aac(String.valueOf(l), "MaxPoints", false));
                element9.appendChild(element10);
            }
        }
        if (bl4 && bl3) {
            if (!this.pir || !this.Enabled) {
                node.appendChild(this.kka().aac(Boolean.TRUE.toString(), "TimeFreeze", true));
            }
            if (this.piu != null && this.piu.length == 4) {
                long l = this.piu[0];
                long l2 = this.piu[1];
                long l3 = this.piu[2];
                long l4 = this.piu[3];
                if (l > 0L) {
                    object = this.kka().aac(String.valueOf(l), "TimeData25", false);
                    node.appendChild((Node)object);
                }
                if (l2 > 0L) {
                    object = this.kka().aac(String.valueOf(l2), "TimeData50", false);
                    node.appendChild((Node)object);
                }
                if (l3 > 0L) {
                    object = this.kka().aac(String.valueOf(l3), "TimeData75", false);
                    node.appendChild((Node)object);
                }
                if (l4 > 0L) {
                    object = this.kka().aac(String.valueOf(l4), "TimeData100", false);
                    node.appendChild((Node)object);
                }
            }
        }
        if (bl && bl3) {
            node.appendChild(this.kka().aac("TriggerBuy", "PluginCase", false));
        }
        if (bl4 && bl3) {
            node.appendChild(this.kka().aac("RemoveMeditation", "TriggerRemove", false));
        }
        node.appendChild(this.kka().aac("TriggerAdd", "PluginCase", false));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 27394: {
                this.aab((gju)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.pil = null;
        this.pim = null;
        this.pin = null;
        this.piu = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

