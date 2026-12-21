// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class ejq
extends ehj {
    private static final String aclk = "You can buy more meditation points only if you login in game.";
    private static final String acll = "Bank access only in game";
    private static final String aclm = "Trial accounts can not ise this feature";
    private final String acln = "#0.00";
    private final DecimalFormat aclo = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.US));
    private int[] ResourceTypes = null;
    private float[] aclp = null;
    private boolean[] aclq = null;
    private long[] pio = null;
    private long pip = -1L;
    private long piq = -1L;
    private boolean pir = false;
    private boolean pis = false;
    private boolean pit = false;
    private long[] piu = null;
    private boolean Enabled = false;

    public ejq(ehn ehn2) {
        super(ehn2);
        this.aclo.setRoundingMode(RoundingMode.DOWN);
        this.aclo.setMaximumFractionDigits(2);
    }

    @Override
    public void eck() {
        gjt gjt2 = (gjt)this.MessageDelegator.aap(27393, this.getGUID(), this.knu().abob.kle());
        this.MessageDelegator.abd(gjt2);
    }

    private void aab(gju gju2) {
        this.ResourceTypes = gju2.pil;
        this.aclp = gju2.pim;
        this.aclq = gju2.pin;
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

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void kls() {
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
        ebx ebx2 = this.knu().abob.kld().aty(string);
        boolean bl = this.knu().abob.klb();
        boolean bl2 = true;
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        Element element3 = this.kka().aac(String.valueOf(this.pip), "MeditationPoints", false);
        node.appendChild(element3);
        String string2 = !bl2 ? aclm : (bl ? "" : aclk);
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
        String string3 = bl ? String.valueOf(this.piq) : acll;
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
        Element element9 = this.kka().aal("MeditationFilters", false);
        Element element10 = this.kka().aal("MeditationFilter", false);
        element10.appendChild(this.kka().aac("Attributes", "Name", false));
        element10.appendChild(this.kka().aac("0", "Index", false));
        element10.appendChild(this.kka().aac(String.valueOf(Boolean.TRUE), "Selected", false));
        Element element11 = this.kka().aal("MeditationFilter", false);
        element11.appendChild(this.kka().aac("Weapons", "Name", false));
        element11.appendChild(this.kka().aac("1", "Index", false));
        Element element12 = this.kka().aal("MeditationFilter", false);
        element12.appendChild(this.kka().aac("Primary", "Name", false));
        element12.appendChild(this.kka().aac("2", "Index", false));
        Element element13 = this.kka().aal("MeditationFilter", false);
        element13.appendChild(this.kka().aac("Elemental", "Name", false));
        element13.appendChild(this.kka().aac("3", "Index", false));
        Element element14 = this.kka().aal("MeditationFilter", false);
        element14.appendChild(this.kka().aac("Specialty", "Name", false));
        element14.appendChild(this.kka().aac("4", "Index", false));
        element9.appendChild(element10);
        element9.appendChild(element11);
        element9.appendChild(element12);
        element9.appendChild(element13);
        element9.appendChild(element14);
        node.appendChild(element9);
        boolean bl3 = false;
        if (this.ResourceTypes != null && this.ResourceTypes.length > 0 && this.aclp != null && this.aclq != null && this.aclp.length == this.ResourceTypes.length && this.aclq.length == this.ResourceTypes.length) {
            Object object;
            int n;
            Element element15 = this.kka().aal("MeditationSkills", false);
            node.appendChild(element15);
            ArrayList<Object> arrayList = new ArrayList<Object>();
            block4: for (n = 0; n < this.ResourceTypes.length; ++n) {
                object = new ejr(this);
                ((ejr)object).ResourceType = this.ResourceTypes[n];
                ((ejr)object).acls = this.aclp[n];
                ((ejr)object).aclt = this.aclq[n];
                ((ejr)object).aclu = this.pio[n];
                String string4 = SFGamelogicInfo.sbz().dww(((ejr)object).ResourceType);
                ((ejr)object).Type = 0;
                if (string4 == null) {
                    string4 = SFAttributeTypes.adx(((ejr)object).ResourceType);
                    ((ejr)object).Type = 1;
                }
                if (string4 == null) {
                    assert (false) : "Unhandled meditation type :" + ((ejr)object).Type;
                    continue;
                }
                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)SFGamelogicInfo.seo().get(string4);
                if (sFMeditationInfo == null) {
                    assert (false) : "There is not meditation entry with MeditationName :" + string4;
                    continue;
                }
                ((ejr)object).aclv = "";
                ((ejr)object).aclw = "erroricon";
                switch (((ejr)object).Type) {
                    case 0: {
                        njq njq2 = (njq)SFGamelogicInfo.sbz().brf(string4);
                        if (njq2 == null) {
                            assert (false) : "There is skill item with ResourceType :" + ((ejr)object).ResourceType;
                            continue block4;
                        }
                        String string5 = ((ejr)object).aclw = njq2.fja() != null && njq2.fja().btxv != null ? njq2.fja().btxv : ((ejr)object).aclw;
                        if (((ejr)object).aclw != null && ((ejr)object).aclw.length() > 0) {
                            int n2 = njq2.fja().btxv.lastIndexOf("/");
                            if (n2 != -1 && n2 + 1 < ((ejr)object).aclw.length()) {
                                ((ejr)object).aclw = ((ejr)object).aclw.substring(n2 + 1);
                            }
                            ((ejr)object).aclw = ((ejr)object).aclw.replace(".dds", "");
                        }
                        ((ejr)object).aclv = SFSkillConstants.bwo(((ejr)object).ResourceType);
                        break;
                    }
                    case 1: {
                        ((ejr)object).aclw = string4;
                        ((ejr)object).aclv = string4;
                    }
                }
                arrayList.add(object);
            }
            this.aaa(0, arrayList.size() - 1, arrayList);
            for (n = 0; n < arrayList.size(); ++n) {
                if (((ejr)arrayList.get((int)n)).aclt) {
                    object = this.kka().aal("Meditation", false);
                    object.appendChild(this.kka().aac(String.valueOf(((ejr)arrayList.get((int)n)).Type), "Type", false));
                    object.appendChild(this.kka().aac(((ejr)arrayList.get((int)n)).aclv, "Name", false));
                    object.appendChild(this.kka().aac(this.aclo.format(((ejr)arrayList.get((int)n)).acls), "ProgressBar", false));
                    object.appendChild(this.kka().aac(this.aclo.format(((ejr)arrayList.get((int)n)).acls) + "/100", "ProgressStatus", false));
                    object.appendChild(this.kka().aac(String.valueOf(((ejr)arrayList.get((int)n)).ResourceType), "Index", false));
                    object.appendChild(this.kka().aac("Default", "Label", false));
                    object.appendChild(this.kka().aac(((ejr)arrayList.get((int)n)).aclw, "IconFileName", false));
                    object.appendChild(this.kka().aac(String.valueOf(((ejr)arrayList.get((int)n)).aclu), "MaxPoints", false));
                    object.appendChild(this.kka().aac(String.valueOf(((ejr)arrayList.get((int)n)).Type), "Type", false));
                    node.appendChild((Node)object);
                    bl3 = true;
                    continue;
                }
                object = this.kka().aal("MeditationSkill", false);
                object.appendChild(this.kka().aac(this.aaa((ejr)arrayList.get(n)), "Type", false));
                object.appendChild(this.kka().aac(((ejr)arrayList.get((int)n)).aclv, "Name", false));
                object.appendChild(this.kka().aac("New", "Label", false));
                object.appendChild(this.kka().aac(this.aclo.format(((ejr)arrayList.get((int)n)).acls), "Level", false));
                object.appendChild(this.kka().aac(String.valueOf(((ejr)arrayList.get((int)n)).ResourceType), "Index", false));
                object.appendChild(this.kka().aac(((ejr)arrayList.get((int)n)).aclw, "IconFileName", false));
                object.appendChild(this.kka().aac(String.valueOf(((ejr)arrayList.get((int)n)).aclu), "MaxPoints", false));
                element15.appendChild((Node)object);
            }
        }
        if (bl3 && bl2) {
            if (!this.pir || !this.Enabled) {
                node.appendChild(this.kka().aac(Boolean.TRUE.toString(), "TimeFreeze", true));
            }
            if (this.piu != null && this.piu.length == 4) {
                Element element16;
                long l = this.piu[0];
                long l2 = this.piu[1];
                long l3 = this.piu[2];
                long l4 = this.piu[3];
                if (l > 0L) {
                    element16 = this.kka().aac(String.valueOf(l), "TimeData25", false);
                    node.appendChild(element16);
                }
                if (l2 > 0L) {
                    element16 = this.kka().aac(String.valueOf(l2), "TimeData50", false);
                    node.appendChild(element16);
                }
                if (l3 > 0L) {
                    element16 = this.kka().aac(String.valueOf(l3), "TimeData75", false);
                    node.appendChild(element16);
                }
                if (l4 > 0L) {
                    element16 = this.kka().aac(String.valueOf(l4), "TimeData100", false);
                    node.appendChild(element16);
                }
            }
        }
        if (bl && bl2) {
            node.appendChild(this.kka().aac("TriggerBuy", "PluginCase", false));
        }
        if (bl3 && bl2) {
            node.appendChild(this.kka().aac("RemoveMeditation", "TriggerRemove", false));
        }
        node.appendChild(this.kka().aac("TriggerAdd", "PluginCase", false));
    }

    private void aaa(int n, int n2, ArrayList arrayList) {
        int n3 = n;
        int n4 = n2;
        String string = ((ejr)arrayList.get((int)((n + n2) / 2))).aclv;
        while (n3 <= n4) {
            while (((ejr)arrayList.get((int)n3)).aclv.compareTo(string) < 0) {
                ++n3;
            }
            while (((ejr)arrayList.get((int)n4)).aclv.compareTo(string) > 0) {
                --n4;
            }
            if (n3 > n4) continue;
            ejr ejr2 = (ejr)arrayList.get(n3);
            arrayList.set(n3, (ejr)arrayList.get(n4));
            arrayList.set(n4, ejr2);
            ++n3;
            --n4;
        }
        if (n < n4) {
            this.aaa(n, n4, arrayList);
        }
        if (n3 < n2) {
            this.aaa(n3, n2, arrayList);
        }
    }

    private String aaa(ejr ejr2) {
        if (ejr2.Type == 1) {
            return "0";
        }
        if (ejr2.ResourceType == SFSkillConstants.wbg || ejr2.ResourceType == SFSkillConstants.wbf || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbn) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbo)) {
            return "2";
        }
        if (ejr2.ResourceType == SFSkillConstants.wba || ejr2.ResourceType == SFSkillConstants.wbd || ejr2.ResourceType == SFSkillConstants.wbe || ejr2.ResourceType == SFSkillConstants.wbk || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbv) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbt) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbu) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbw)) {
            return "3";
        }
        if (ejr2.ResourceType == SFSkillConstants.wbj || ejr2.ResourceType == SFSkillConstants.wbm || ejr2.ResourceType == SFSkillConstants.wbh || ejr2.ResourceType == SFSkillConstants.wbb || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbp) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbq) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbr) || SFGamelogicInfo.sbz().adz(ejr2.ResourceType, SFSkillConstants.wbs)) {
            return "4";
        }
        return "1";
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
        this.ResourceTypes = null;
        this.aclp = null;
        this.aclq = null;
        this.piu = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

