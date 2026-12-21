// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class hgx
extends mh {
    private static final int uW = 0;
    private static final int frX = 1;
    protected Map hXl = kvs.cgz();
    private Map hXm = kvs.cgz();
    private Map hXn = kvs.cgz();
    private int hXo = 0;

    public hgx(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        String string;
        String string2 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string2 = " AND ClanName LIKE '%" + this.tM + "%'";
        }
        String string3 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string3 = " Order By " + string + " " + this.tN;
        }
        string = " LIMIT " + this.tK + "," + 20;
        String string4 = this.bMN().eKK == null ? "" : " AND ClanGUID Not In(" + this.bMN().eKK.getGUID() + ")";
        String string5 = "SELECT ClanGUID,(SELECT COUNT(*) FROM clan_info WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + string4 + " AND ScheduledForRemoval=" + 0 + " AND Counter>0" + string2 + ")" + " AS ROWS FROM " + "clan_info" + " WHERE GameID=" + hip.bba + " AND WorldID=" + hip.bbb + string4 + " AND ScheduledForRemoval=" + 0 + " AND Counter>0" + string2 + string3 + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string5);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null) {
            this.d();
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        ArrayList arrayList = kvs.cgy();
        block7: for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object object = hiuArray[i2].bqM();
            assert (lpsArray.length == ((czn[])object).length);
            for (int i3 = 0; i3 < ((czn[])object).length; ++i3) {
                try {
                    switch (i3) {
                        case 0: {
                            String string = object[i3].toString();
                            if (string == null) break;
                            SFGUID sFGUID = SFGUID.fromLong(Long.parseLong(string));
                            arrayList.add(sFGUID);
                            break;
                        }
                        case 1: {
                            this.tQ = Integer.parseInt(object[i3].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    continue block7;
                }
                catch (NullPointerException nullPointerException) {
                    continue block7;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            for (Object object : arrayList) {
                aul aul2 = (aul)this.MessageDelegator.a(13825, this.getGUID(), (SFGUID)object);
                aul2.jse = true;
                aul2.bu = this.hXo;
                this.MessageDelegator.w(aul2);
                this.hXn.put(this.hXo, object);
                ++this.hXo;
            }
            arrayList.clear();
        } else {
            this.d();
            this.Dt();
        }
    }

    private void a(iiy iiy2) {
        int n2 = iiy2.ac();
        SFGUID sFGUID = (SFGUID)this.hXn.remove(n2);
        if (sFGUID == null) {
            assert (false);
            return;
        }
        this.hXm.put(iiy2.CV(), iiy2);
        if (this.hXn.isEmpty()) {
            this.bpL();
        }
    }

    private void bpL() {
        for (Map.Entry entry : this.hXm.entrySet()) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), (SFGUID)entry.getKey());
            gmi2.mP(true);
            this.MessageDelegator.w(gmi2);
        }
    }

    private void a(aem aem2) {
        iiy iiy2 = (iiy)this.hXm.remove(aem2.cC());
        if (iiy2 == null) {
            assert (false);
            return;
        }
        this.hXl.put(aem2, iiy2);
        if (this.hXm.size() == 0) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.BrowseClansHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.BrowseClansHarvester.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Clans", false);
        for (aem aem2 : this.hXl.keySet()) {
            iiy iiy2 = (iiy)this.hXl.get(aem2);
            Element element2 = this.Dv().b("Clan", false);
            element.appendChild(element2);
            element2.appendChild(this.Dv().b(iiy2.nu(), false));
            element2.appendChild(this.Dv().b(iiy2.oP(), "ClanName", false));
            element2.appendChild(this.Dv().b(String.valueOf(iiy2.bEY()), "MembersNumber", false));
            String[] stringArray = iiy2.CQ();
            StringBuffer stringBuffer = new StringBuffer();
            for (String string : stringArray) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(string);
                    continue;
                }
                stringBuffer.append(',' + string);
            }
            String object = aem2.us();
            String string = aem2.ut();
            element2.appendChild(this.Dv().b(stringBuffer.toString(), "Races", false));
            element2.appendChild(this.Dv().b(object + " " + string, "FullName", false));
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.j((lpv)sFMessageBase);
                break;
            }
            case 13826: {
                this.a((iiy)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            case 270: {
                dky dky2 = (dky)sFMiddlewareMessage;
                this.a(dky2);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(dky dky2) {
        if (dky2.euf instanceof aul) {
            aul aul2 = (aul)dky2.euf;
            int n2 = aul2.ac();
            SFGUID sFGUID = (SFGUID)this.hXn.remove(n2);
            if (sFGUID == null) {
                dkh.c(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() There is no entry for " + n2);
                assert (false);
                return;
            }
            dkh.c(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() Clan " + sFGUID + " is not active anymore, remove it from db");
            --this.tP;
            if (this.hXn.isEmpty()) {
                if (!this.hXm.isEmpty()) {
                    this.bpL();
                } else {
                    dkh.c(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() There is no active clans in page");
                    this.d();
                    this.Dt();
                }
            }
            return;
        }
        if (dky2.euf instanceof gmi) {
            gmi gmi2 = (gmi)dky2.euf;
            SFGUID sFGUID = gmi2.alC();
            iiy iiy2 = (iiy)this.hXm.remove(sFGUID);
            if (iiy2 == null) {
                dkh.c(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() There is no entry for " + sFGUID);
                assert (false);
                return;
            }
            dkh.c(5, this.getClass().getName(), "PSO " + sFGUID + " is unreachable");
            --this.tP;
            if (this.hXm.size() == 0) {
                this.d();
                this.Dt();
            }
        }
    }

    private void j(lpv lpv2) {
        int n2 = lpv2.cpa();
        int n3 = lpv2.cpb();
        if (n2 == 13825) {
            SFGUID sFGUID = (SFGUID)this.hXn.remove(n3);
            if (sFGUID == null) {
                dkh.c(5, this.getClass().getName(), "handleSystemDeliveryErrorMessage There is no entry for " + n3);
                assert (false);
                return;
            }
            --this.tP;
            if (this.hXn.isEmpty()) {
                if (!this.hXm.isEmpty()) {
                    this.bpL();
                } else {
                    dkh.c(5, this.getClass().getName(), "handleSystemDeliveryErrorMessage There is no active clans in page");
                    this.d();
                    this.Dt();
                }
            }
            return;
        }
        if (n2 == 12811) {
            SFGUID sFGUID = lpv2.cpd();
            iiy iiy2 = (iiy)this.hXm.remove(sFGUID);
            if (iiy2 == null) {
                dkh.c(5, this.getClass().getName(), "handleSystemDeliveryErrorMessage There is no entry for " + sFGUID);
                assert (false);
                return;
            }
            --this.tP;
            if (this.hXm.size() == 0) {
                this.d();
                this.Dt();
            }
        }
    }

    @Override
    protected void e() {
        this.hXm = null;
        this.hXn = null;
        this.hXl = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

