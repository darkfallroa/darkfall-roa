// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class bsv
extends cgf
implements cgj {
    private int mux = 1;
    private nkt muy = new nkt();
    private Map muz = ner.rzt();
    private Map mva = ner.rzt();
    private double mvb;
    private static bsx[] mvc = new bsx[0];

    private int eyo() {
        return this.mux++;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void aaj(String string, int n) {
        if (n < 50000) {
            return;
        }
        if (n >= 0x100000) {
            return;
        }
        bsw bsw2 = new bsw(string, n);
        bsw2.mvl = this.eyo();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.dmf(bsw2.mvl);
        mam2.blg("Darkfall_Read");
        mam2.blh("SELECT Resources from login_onetimeresource where GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND AccountName='" + string + "'");
        this.MessageDelegator.aab(mam2);
        this.mva.put(bsw2.mvl, bsw2);
    }

    public void aaa(man man2) {
        bsw bsw2 = (bsw)this.mva.remove(man2.qqw());
        if (bsw2 == null) {
            return;
        }
        if (man2.qqw() == bsw2.mvl) {
            bsw2.mvj = 0;
            boolean bl = bsw2.mvh = man2.qrc().sql() != null && man2.qrc().sql().length > 0;
            if (bsw2.mvh) {
                if (man2.qrc().sql().length != 1) {
                    return;
                }
                bsw2.mvj = ((nom)man2.qrc().sql()[0].sqn()[0]).getValue();
            }
            for (int i = 0; i < mvc.length; ++i) {
                int n = 1 << i;
                if ((bsw2.mvj & n) != 0) continue;
                bsw2.mvk |= n;
            }
            if (bsw2.mvk == 0) {
                return;
            }
            bsw2.mvl = 0;
            bsw2.mvi = this.mvb + 300.0;
            this.muy.aaa(this.mvb + 10.0, bsw2);
        } else if (man2.qqw() == bsw2.mvm) {
            SFGUID sFGUID = net.dwn(bsw2.mvf);
            for (int i = 0; i < mvc.length; ++i) {
                int n = 1 << i;
                if ((bsw2.mvk & n) == 0) continue;
                fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), sFGUID);
                int[] nArray = new int[1];
                int[] nArray2 = new int[1];
                nArray[0] = SFGamelogicInfo.sby().arm(bsv.mvc[i].mvn);
                nArray2[0] = bsv.mvc[i].mvo;
                fww2.ahtg = nArray2;
                fww2.ResourceTypes = nArray;
                fww2.acom = true;
                this.MessageDelegator.abd(fww2);
            }
            bsw2.mvm = 0;
        } else assert (false);
    }

    private void aab(gdw gdw2) {
        bsw bsw2 = (bsw)this.muz.remove(gdw2.aej());
        if (bsw2 == null) {
            return;
        }
        if (gdw2.dho != null) {
            bsw2.mvg = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                return;
            }
            case 7956: {
                return;
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 260) {
            this.aaa((man)sFMiddlewareMessage);
        } else {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.mvb = sFGameTime.TotalTime;
        bsw bsw2 = (bsw)this.muy.aiy(this.mvb);
        if (bsw2 == null) {
            return;
        }
        if (!bsw2.mvg) {
            if (this.mvb > bsw2.mvi) {
                return;
            }
            gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), net.dwn(bsw2.mvf));
            gdv2.aiwq = 2;
            this.MessageDelegator.abc(gdv2);
            this.muz.put(gdv2.ess(), bsw2);
            this.muy.aaa(this.mvb + 10.0, bsw2);
            return;
        }
        bsw2.mvj |= bsw2.mvk;
        String string = !bsw2.mvh ? "INSERT INTO login_onetimeresource(GameID, WorldID, AccountName, Resources) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + ",'" + bsw2.mve + "'," + bsw2.mvj + ")" : "UPDATE login_onetimeresource SET Resources=" + bsw2.mvj + " WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND AccountName='" + bsw2.mve + "'";
        bsw2.mvm = this.eyo();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), net.bovo);
        mam2.dmf(bsw2.mvm);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        this.mva.put(bsw2.mvm, bsw2);
    }
}

