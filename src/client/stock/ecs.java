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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ecs
extends ecb {
    private static final int abqb = 0;
    private static final int abqc = 1;
    protected Map aayl = ner.rzk();
    private Map oyk = ner.rzk();
    private Map aaym = ner.rzk();
    private int aayq = 0;

    public ecs(ecf ecf2) {
        super(ecf2);
    }

    public ecs(fcr fcr2) {
        super(null);
    }

    @Override
    public void eck() {
        Object object;
        Object object2 = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object2 = " AND ClanName LIKE '%" + this.aayr + "%'";
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = " Order By " + (String)object + " " + this.lfs;
        }
        object = " LIMIT " + this.lfq + ",20";
        String string = this.klx().abny == null ? "" : " AND ClanGUID Not In(" + this.klx().abny.getGUID() + ")";
        String string2 = "SELECT ClanGUID,(SELECT COUNT(*) FROM clan_info WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + string + " AND ScheduledForRemoval=0 AND Counter>0" + (String)object2 + ") AS `ROWS` FROM clan_info WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + string + " AND ScheduledForRemoval=0 AND Counter>0" + (String)object2 + (String)object3 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray == null) {
            return;
        }
        this.lfu = nopArray.length;
        ArrayList arrayList = ner.rzj();
        block7: for (int i = 0; i < nopArray.length; ++i) {
            Object object = nopArray[i].sqn();
            assert (nohArray.length == ((noj[])object).length);
            for (int j = 0; j < ((noj[])object).length; ++j) {
                try {
                    switch (j) {
                        case 0: {
                            String string = object[j].toString();
                            if (string == null) break;
                            SFGUID sFGUID = SFGUID.fromLong(Long.parseLong(string));
                            arrayList.add(sFGUID);
                            break;
                        }
                        case 1: {
                            this.lfv = Integer.parseInt(object[j].toString());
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
                fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), (SFGUID)object);
                fag2.acom = true;
                fag2.nhn = this.aayq;
                this.MessageDelegator.abd(fag2);
                this.aaym.put(this.aayq, object);
                ++this.aayq;
            }
            arrayList.clear();
        }
    }

    private void aab(fah fah2) {
        int n = fah2.hqo();
        SFGUID sFGUID = (SFGUID)this.aaym.remove(n);
        if (sFGUID == null) {
            assert (false);
            return;
        }
        this.oyk.put(fah2.ees(), fah2);
        if (this.aaym.isEmpty()) {
            this.kiz();
        }
    }

    private void kiz() {
        for (Map.Entry entry : this.oyk.entrySet()) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), (SFGUID)entry.getKey());
            ery2.avf(true);
            this.MessageDelegator.abd(ery2);
        }
    }

    private void aaa(erz erz2) {
        fah fah2 = (fah)this.oyk.remove(erz2.aej());
        if (fah2 == null) {
            assert (false);
            return;
        }
        this.aayl.put(erz2, fah2);
        if (this.oyk.size() == 0) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.BrowseClansHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.BrowseClansHarvester.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), null, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Clans", false);
        for (erz erz2 : this.aayl.keySet()) {
            fah fah2 = (fah)this.aayl.get(erz2);
            Element element2 = this.kka().aal("Clan", false);
            element.appendChild(element2);
            element2.appendChild(this.kka().abj(fah2.auz(), false));
            element2.appendChild(this.kka().aac(fah2.awc(), "ClanName", false));
            element2.appendChild(this.kka().aac(String.valueOf(fah2.kus()), "MembersNumber", false));
            String[] stringArray = fah2.eel();
            StringBuffer stringBuffer = new StringBuffer();
            for (String string : stringArray) {
                if (stringBuffer.length() == 0) {
                    stringBuffer.append(string);
                    continue;
                }
                stringBuffer.append("," + string);
            }
            String object = erz2.avw();
            String string = erz2.avy();
            element2.appendChild(this.kka().aac(stringBuffer.toString(), "Races", false));
            element2.appendChild(this.kka().aac(object + " " + string, "FullName", false));
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aak((gxy)sFMessageBase);
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                lzy lzy2 = (lzy)sFMiddlewareMessage;
                this.aab(lzy2);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aab(lzy lzy2) {
        if (lzy2.bium instanceof fag) {
            fag fag2 = (fag)lzy2.bium;
            int n = fag2.hqo();
            SFGUID sFGUID = (SFGUID)this.aaym.remove(n);
            if (sFGUID == null) {
                nhv.aav(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() There is no entry for " + n);
                assert (false);
                return;
            }
            nhv.aav(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() Clan " + String.valueOf(sFGUID) + " is not active anymore, remove it from db");
            --this.lfu;
            if (this.aaym.isEmpty()) {
                if (!this.oyk.isEmpty()) {
                    this.kiz();
                } else {
                    nhv.aav(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() There is no active clans in page");
                    this.kls();
                    this.kjz();
                }
            }
            return;
        }
        if (lzy2.bium instanceof ery) {
            ery ery2 = (ery)lzy2.bium;
            SFGUID sFGUID = ery2.ess();
            fah fah2 = (fah)this.oyk.remove(sFGUID);
            if (fah2 == null) {
                nhv.aav(5, this.getClass().getName(), "handleMiddlewareDeliveryErrorMessage() There is no entry for " + String.valueOf(sFGUID));
                assert (false);
                return;
            }
            nhv.aav(5, this.getClass().getName(), "PSO " + String.valueOf(sFGUID) + " is unreachable");
            --this.lfu;
            if (this.oyk.size() == 0) {
                this.kls();
                this.kjz();
            }
        }
    }

    private void aak(gxy gxy2) {
        int n = gxy2.lpb();
        int n2 = gxy2.lpc();
        if (n == 13825) {
            SFGUID sFGUID = (SFGUID)this.aaym.remove(n2);
            if (sFGUID == null) {
                nhv.aav(5, this.getClass().getName(), "handleSystemDeliveryErrorMessage There is no entry for " + n2);
                assert (false);
                return;
            }
            --this.lfu;
            if (this.aaym.isEmpty()) {
                if (!this.oyk.isEmpty()) {
                    this.kiz();
                } else {
                    nhv.aav(5, this.getClass().getName(), "handleSystemDeliveryErrorMessage There is no active clans in page");
                    this.kls();
                    this.kjz();
                }
            }
            return;
        }
        if (n == 12812) {
            SFGUID sFGUID = gxy2.lpe();
            fah fah2 = (fah)this.oyk.remove(sFGUID);
            if (fah2 == null) {
                nhv.aav(5, this.getClass().getName(), "handleSystemDeliveryErrorMessage There is no entry for " + String.valueOf(sFGUID));
                assert (false);
                return;
            }
            --this.lfu;
            if (this.oyk.size() == 0) {
                this.kls();
                this.kjz();
            }
        }
    }

    @Override
    protected void kiy() {
        this.oyk = null;
        this.aaym = null;
        this.aayl = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

