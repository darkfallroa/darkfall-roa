// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.gamelogic.message.SFMessageBase;

public class fhi
extends afz {
    private static final String jpv = "You can buy more meditation points only if you login in game.";
    private static final String jpw = "Bank access only in game";
    private static final String jpx = "Trial accounts can not ise this feature";
    private final String fJa = "#0.00";
    private final DecimalFormat fJb = new DecimalFormat("#0.00", new DecimalFormatSymbols(Locale.US));
    private int[] ResourceTypes = null;
    private float[] gHs = null;
    private boolean[] gHt = null;
    private long[] aPN = null;
    private long aPO = -1L;
    private long aPP = -1L;
    private boolean aPQ = false;
    private boolean aPR = false;
    private boolean aPS = false;
    private long[] jBL = null;
    private boolean Enabled = false;

    public fhi(iwb iwb2) {
        super(iwb2);
        this.fJb.setRoundingMode(RoundingMode.DOWN);
        this.fJb.setMaximumFractionDigits(2);
    }

    @Override
    public void b() {
        gqm gqm2 = (gqm)this.MessageDelegator.a(27393, this.getGUID(), this.bId().eNN.EC());
        this.MessageDelegator.w(gqm2);
    }

    private void a(aqt aqt2) {
        this.ResourceTypes = aqt2.aPJ;
        this.gHs = aqt2.aPK;
        this.gHt = aqt2.aPL;
        this.aPO = aqt2.aPO;
        this.aPP = aqt2.aPP;
        this.aPQ = aqt2.aPQ;
        this.aPR = aqt2.aPR;
        this.aPS = aqt2.aPS;
        this.jBL = aqt2.jBL;
        this.Enabled = aqt2.Enabled;
        this.aPN = aqt2.aPN;
        this.d();
        this.Dt();
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    protected void d() {
        Element element;
        Element element2;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.MeditationHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateJournalRequest.MeditationHarvester.getName();
            return;
        }
        String string = this.bId().eNN.bpi().kw(this.bId().eNN.EC());
        hee hee2 = this.bId().eNN.bpi().ph(string);
        boolean bl2 = this.bId().eNN.bpg();
        boolean bl3 = true;
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element3 = this.Dv().b(String.valueOf(this.aPO), "MeditationPoints", false);
        node.appendChild(element3);
        String string2 = !bl3 ? jpx : (bl2 ? "" : jpv);
        Element element4 = this.Dv().b(string2, "MeditationPointStatus", false);
        node.appendChild(element4);
        if (this.aPR) {
            element2 = this.Dv().b("CurrentAutoMeditation", false);
            element2.appendChild(this.Dv().b(this.aPR ? String.valueOf(1) : String.valueOf(0), "CurrentAutoMeditationIndex", false));
            node.appendChild(element2);
        }
        element2 = this.Dv().b("AutoMeditation", false);
        element2.appendChild(this.Dv().b(String.valueOf(1), "Index", false));
        element2.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
        node.appendChild(element2);
        if (this.aPQ) {
            element = this.Dv().b("CurrentEnableMeditation", false);
            element.appendChild(this.Dv().b(this.aPQ ? String.valueOf(1) : String.valueOf(0), "CurrentEnableMeditationIndex", false));
            node.appendChild(element);
        }
        element = this.Dv().b("EnableMeditation", false);
        element.appendChild(this.Dv().b(String.valueOf(1), "Index", false));
        element.appendChild(this.Dv().b(String.valueOf(1), "Check", false));
        node.appendChild(element);
        String string3 = bl2 ? String.valueOf(this.aPP) : jpw;
        Element element5 = this.Dv().b(string3, "BankGold", false);
        node.appendChild(element5);
        Element element6 = this.Dv().b(String.valueOf(1), "MeditationCurrency", false);
        node.appendChild(element6);
        Element element7 = this.Dv().b(String.valueOf(100000), "MaxMeditationPoints", false);
        node.appendChild(element7);
        Element element8 = this.Dv().b("PostData", false);
        element8.appendChild(this.Dv().b(String.valueOf(SFWebGateJournalRequest.MeditationActionHandler.ordinal()), "PostSave", false));
        element8.appendChild(this.Dv().b(String.valueOf(3), "PostBuy", false));
        element8.appendChild(this.Dv().b(String.valueOf(1), "PostRemove", false));
        element8.appendChild(this.Dv().b(String.valueOf(2), "PostAdd", false));
        node.appendChild(element8);
        Element element9 = this.Dv().b("MeditationFilters", false);
        Element element10 = this.Dv().b("MeditationFilter", false);
        element10.appendChild(this.Dv().b("Skills", "Name", false));
        element10.appendChild(this.Dv().b(String.valueOf(0), "Index", false));
        element10.appendChild(this.Dv().b(String.valueOf(Boolean.TRUE), "Selected", false));
        Element element11 = this.Dv().b("MeditationFilter", false);
        element11.appendChild(this.Dv().b("Attributes", "Name", false));
        element11.appendChild(this.Dv().b(String.valueOf(1), "Index", false));
        element9.appendChild(element10);
        element9.appendChild(element11);
        node.appendChild(element9);
        boolean bl4 = false;
        if (this.ResourceTypes != null && this.ResourceTypes.length > 0 && this.gHs != null && this.gHt != null && this.gHs.length == this.ResourceTypes.length && this.gHt.length == this.ResourceTypes.length) {
            Element element12 = this.Dv().b("MeditationSkills", false);
            node.appendChild(element12);
            block4: for (int i2 = 0; i2 < this.ResourceTypes.length; ++i2) {
                Object object;
                int n2 = this.ResourceTypes[i2];
                float f2 = this.gHs[i2];
                boolean bl5 = this.gHt[i2];
                long l2 = this.aPN[i2];
                String string4 = hsj.bvK().getName(n2);
                int n3 = 0;
                if (string4 == null) {
                    string4 = nc.bg(n2);
                    n3 = 1;
                }
                if (string4 == null) {
                    assert (false) : "Unhandled meditation type :" + n3;
                    continue;
                }
                SFMeditationInfo sFMeditationInfo = (SFMeditationInfo)hsj.cwo().get(string4);
                if (sFMeditationInfo == null) {
                    assert (false) : "There is not meditation entry with MeditationName :" + string4;
                    continue;
                }
                String string5 = "";
                String string6 = "erroricon";
                switch (n3) {
                    case 0: {
                        object = (big)hsj.bvK().hv(string4);
                        if (object == null) {
                            assert (false) : "There is skill item with ResourceType :" + n2;
                            continue block4;
                        }
                        String string7 = string6 = ((big)object).kS() != null && ((big)object).kS().Name != null ? ((big)object).kS().Name : string6;
                        if (string6 != null && string6.length() > 0) {
                            int n4 = ((big)object).kS().Name.lastIndexOf("/");
                            if (n4 != -1 && n4 + 1 < string6.length()) {
                                string6 = string6.substring(n4 + 1);
                            }
                            string6 = string6.replace(".dds", "");
                        }
                        string5 = arc.eY(n2);
                        break;
                    }
                    case 1: {
                        string6 = string4;
                        string5 = string4;
                    }
                }
                if (bl5) {
                    object = this.Dv().b("Meditation", false);
                    object.appendChild(this.Dv().b(String.valueOf(n3), "Type", false));
                    object.appendChild(this.Dv().b(string5, "Name", false));
                    object.appendChild(this.Dv().b(this.fJb.format(f2), "ProgressBar", false));
                    object.appendChild(this.Dv().b(this.fJb.format(f2) + "/100", "ProgressStatus", false));
                    object.appendChild(this.Dv().b(String.valueOf(n2), "Index", false));
                    object.appendChild(this.Dv().b("Default", "Label", false));
                    object.appendChild(this.Dv().b(string6, "IconFileName", false));
                    object.appendChild(this.Dv().b(String.valueOf(l2), "MaxPoints", false));
                    object.appendChild(this.Dv().b(String.valueOf(n3), "Type", false));
                    node.appendChild((Node)object);
                    bl4 = true;
                    continue;
                }
                object = this.Dv().b("MeditationSkill", false);
                object.appendChild(this.Dv().b(String.valueOf(n3), "Type", false));
                object.appendChild(this.Dv().b(string5, "Name", false));
                object.appendChild(this.Dv().b("New", "Label", false));
                object.appendChild(this.Dv().b(this.fJb.format(f2), "Level", false));
                object.appendChild(this.Dv().b(String.valueOf(n2), "Index", false));
                object.appendChild(this.Dv().b(string6, "IconFileName", false));
                object.appendChild(this.Dv().b(String.valueOf(l2), "MaxPoints", false));
                element12.appendChild((Node)object);
            }
        }
        if (bl4 && bl3) {
            if (bl2 || hee2 != null || !this.aPQ || !this.Enabled) {
                node.appendChild(this.Dv().b(Boolean.TRUE.toString(), "TimeFreeze", true));
            }
            if (this.jBL != null && this.jBL.length == 4) {
                long l3 = this.jBL[0];
                long l4 = this.jBL[1];
                long l5 = this.jBL[2];
                long l6 = this.jBL[3];
                if (l3 > 0L) {
                    Element element13 = this.Dv().b(String.valueOf(l3), "TimeData25", false);
                    node.appendChild(element13);
                }
                if (l4 > 0L) {
                    Element element14 = this.Dv().b(String.valueOf(l4), "TimeData50", false);
                    node.appendChild(element14);
                }
                if (l5 > 0L) {
                    Element element15 = this.Dv().b(String.valueOf(l5), "TimeData75", false);
                    node.appendChild(element15);
                }
                if (l6 > 0L) {
                    Element element16 = this.Dv().b(String.valueOf(l6), "TimeData100", false);
                    node.appendChild(element16);
                }
            }
        }
        if (bl2 && bl3) {
            node.appendChild(this.Dv().b("TriggerBuy", "PluginCase", false));
        }
        if (bl4 && bl3) {
            node.appendChild(this.Dv().b("RemoveMeditation", "TriggerRemove", false));
        }
        node.appendChild(this.Dv().b("TriggerAdd", "PluginCase", false));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 27394: {
                this.a((aqt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.ResourceTypes = null;
        this.gHs = null;
        this.gHt = null;
        this.jBL = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

