// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hzx
extends kay {
    private SFManagerForCharacter aofz;
    private SFGamelogicInfo$TileRating aphj;
    private kvo aoyk;
    private SFComponentText aphk;
    private SFComponentText aphl;
    private SFComponentText aphm;
    private SFComponentText aphn;
    private SFComponentText apho;
    private SFComponentText aphp;
    private SFComponentText aphq;
    private SFComponentText aphr;
    private SFComponentText aphs;
    private SFComponentText apht;
    private SFComponentText aphu;
    private SFComponentText aphv;
    private SFComponentText aphw;
    private SFComponentText aphx;
    private SFComponentText aphy;
    private SFComponentText aphz;
    private SFComponentText apia;

    public hzx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFManagerForCharacter sFManagerForCharacter) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aofz = sFManagerForCharacter;
        this.aphj = this.aofz.oen();
        SFColorRGBA sFColorRGBA = jze.awls;
        if (this.aofz.oen().ordinal() < SFGamelogicInfo$TileRating.CAPITAL.ordinal()) {
            sFColorRGBA = jze.awlv;
        }
        if (this.aofz.oen().equals((Object)SFGamelogicInfo$TileRating.MIDDLE)) {
            sFColorRGBA = jze.awlw;
        } else if (this.aofz.oen().ordinal() < SFGamelogicInfo$TileRating.MIDDLE.ordinal()) {
            sFColorRGBA = jze.awly;
        }
        kxa kxa2 = new kxa(sFGuiDarkfall.awtk.awin, sFColorRGBA, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        kxa kxa3 = new kxa(sFGuiDarkfall.awtk.awin, jze.awly, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        kwz kwz2 = new kwz(sFGuiDarkfall.awtk.awit, jze.awls, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        kwz kwz3 = new kwz(sFGuiDarkfall.awtk.awin, jze.awlr, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        nkh nkh2 = new nkh(SFPoint.ZERO, new SFSize(200, 300), "gui/background/background.dds");
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, this.ovl(), nkh2);
        this.aal(this.aoyk);
        this.aphk = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kxa2, this.aphj.getName());
        this.aal(this.aphk);
        this.aphl = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "Alignment");
        this.aal(this.aphl);
        this.aphm = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "Your alignment: " + sFManagerForCharacter.oce());
        this.aal(this.aphm);
        this.aphn = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.aphn);
        this.apho = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kxa3, "Rules of Engagement");
        this.aal(this.apho);
        this.aphp = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "Blues:");
        this.aal(this.aphp);
        this.aphq = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.aphq);
        this.aphr = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "Purples:");
        this.aal(this.aphr);
        this.aphs = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.aphs);
        this.apht = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "Reds:");
        this.aal(this.apht);
        this.aphu = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.aphu);
        this.aphv = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "Yellows:");
        this.aal(this.aphv);
        this.aphw = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.aphw);
        this.aphx = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz2, "You:");
        this.aal(this.aphx);
        this.aphy = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.aphy);
        this.aphz = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, kwz2, "Note:");
        this.aal(this.aphz);
        this.apia = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, kwz3, "");
        this.aal(this.apia);
        this.mrg();
    }

    @Override
    public void lzw() {
        this.mrg();
        super.lzw();
    }

    private void mrg() {
        boolean bl;
        this.ddw(400);
        int n = this.ovt() - 35;
        this.aoyk.aak(this.ovl());
        int n2 = 10;
        int n3 = 10;
        this.aphk.ahm(n, 30);
        this.aphk.ahl(n2, n3);
        n3 += this.aphk.ovu() + 5;
        if (this.aphj.ordinal() >= SFGamelogicInfo$TileRating.MIDDLE.ordinal()) {
            this.aphl.ahm(this.ovt(), 14);
        }
        this.aphl.ahl(n2, n3);
        this.aphm.ahm(this.ovt(), 14);
        this.aphm.ahl(n2, n3 += this.aphl.ovu());
        n3 += this.aphm.ovu();
        if (this.aphj.equals((Object)SFGamelogicInfo$TileRating.CAPITAL) || this.aphj.equals((Object)SFGamelogicInfo$TileRating.LAWFUL)) {
            this.aphn.bdx("Guard tower minimum: 0");
        } else if (this.aphj.equals((Object)SFGamelogicInfo$TileRating.MIDDLE)) {
            this.aphn.bdx("Guard tower minimum: -200");
        } else {
            this.aphn.bdx("There are no guard towers to protect you here!");
        }
        this.aphn.ahm(n, 14);
        this.aphn.ahl(n2, n3);
        this.apho.ahm(n, 14);
        this.apho.ahl(n2, n3 += this.aphn.ovu() + 7);
        this.aphp.ahm(n, 14);
        this.aphp.ahl(n2, n3 += this.apho.ovu() + 5);
        this.aphq.ahm(n, 50);
        this.aphq.ahl(n2, n3 += this.aphp.ovu());
        this.aphr.ahm(n, 14);
        this.aphr.ahl(n2, n3 += this.aphq.ovu());
        this.aphs.ahm(n, 50);
        this.aphs.ahl(n2, n3 += this.aphr.ovu());
        this.apht.ahm(n, 14);
        this.apht.ahl(n2, n3 += this.aphs.ovu());
        this.aphu.ahm(n, 50);
        this.aphu.ahl(n2, n3 += this.apht.ovu());
        this.aphv.ahm(n, 14);
        this.aphv.ahl(n2, n3 += this.aphu.ovu());
        this.aphw.ahm(n, 50);
        this.aphw.ahl(n2, n3 += this.aphv.ovu());
        this.aphx.ahm(n, 14);
        this.aphx.ahl(n2, n3 += this.aphw.ovu());
        this.aphy.ahm(n, 50);
        this.aphy.ahl(n2, n3 += this.aphx.ovu());
        n3 += this.aphy.ovu();
        this.aphq.bdx("Cannot be attacked without causing rogue.\nCannot be killed without losing alignment.");
        this.aphs.bdx("Can be freely attacked in this area.\nCan be freely killed in this area.");
        this.aphu.bdx("Can be freely attacked in this area.\nCan be freely killed in this area.");
        this.aphw.bdx("War targets can be freely attacked and killed anywhere without penalty except within guard tower range.\nKeep an open eye because they can attack you too!");
        int n4 = this.aofz.oce();
        boolean bl2 = n4 >= -200 && n4 < 0;
        boolean bl3 = n4 >= 0;
        boolean bl4 = bl = n4 < -200;
        if (bl3) {
            this.aphy.bdx("Attacks against you will result in rogue. If you are killed, the engaging players will lose alignment.");
        }
        if (bl || bl2) {
            this.aphy.bdx("You can be attacked and killed anywhere without penalty.");
        }
        if (this.aphj.equals((Object)SFGamelogicInfo$TileRating.MIDDLE)) {
            this.aphs.bdx("Can be freely killed, but will still cause rogue.\nBe careful within range of guard towers!");
            if (bl2) {
                this.aphy.bdx("You can be attacked and killed anywhere without penalty.\nHowever you can enter NPC cities inside this neutral area for guard tower protection.");
            }
        }
        if (this.aphj.ordinal() < SFGamelogicInfo$TileRating.MIDDLE.ordinal()) {
            this.aphp.bew(true);
            this.aphq.bdx("This area has yet to be touched by law. Venture into these areas if you dare, as no one will hear your screams.");
            this.aphr.bew(true);
            this.aphs.bew(true);
            this.apht.bew(true);
            this.aphu.bew(true);
            this.aphv.bew(true);
            this.aphw.bew(true);
            this.aphx.bew(true);
            this.aphy.bew(true);
            return;
        }
        this.aphz.ahm(n, 14);
        this.aphz.ahl(n2, n3);
        this.apia.bdx("Healing, buffing and resurrecting a red or rogue player will flag you as rogue.\nStealing another players mount while they still have ownership will flag you as rogue. Check for a name and timer when you target the mount. If it does not have a name or a timer, it is free for the taking.");
        this.apia.ahm(n, 100);
        this.apia.ahl(n2, n3 += this.aphz.ovu());
        n3 += this.apia.ovu();
    }
}

