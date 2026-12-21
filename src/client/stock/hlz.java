// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hlz
extends kpb {
    private final hog alul;
    private final lfb alum;
    private final lfb alun;
    private final lfb aluo;
    private final len alup;
    private final lfb aluq;
    private final lfb alur;
    private final lfb alus;
    private final ndk alut = new hma(this);
    private boolean Initialized;

    public hlz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, hog hog2) {
        this(sFGuiDarkfall, string, sFPoint, n, sFGuiDarkfall.axau, hog2);
    }

    private hlz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, kpe kpe2, hog hog2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, new SFSize(n, 1000), kpe2);
        this.alul = hog2;
        int n2 = kpe2.aznh.X;
        int n3 = kpe2.aznh.Y;
        int n4 = 22;
        int n5 = 10;
        int n6 = 140;
        int n7 = this.ovt() - (kpe2.aznh.X * 2 + n6 + kpe2.azni.X);
        this.alum = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4), sFGuiDarkfall.awys, hog2.mco(), "Catch Exceptions");
        this.aal(this.alum);
        this.alun = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3 += this.alum.ovu() + n5), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4), sFGuiDarkfall.awys, hog2.mcp(), "Full Gui Debug");
        this.aal(this.alun);
        this.aluo = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3 += this.alun.ovu() + n5), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4), sFGuiDarkfall.awys, hog2.mcq(), "Yield Enabled");
        this.aal(this.aluo);
        this.alup = new len(this.axfv, null, new SFPoint(n2 + n6 / 2, n3 += this.aluo.ovu() + n5), new SFSize(n6 / 2, n4), sFGuiDarkfall.axbz, hog2.mcs(), 0, 1.0);
        this.aal(this.alup);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2 += n6 + kpe2.azni.X, n3), new SFSize(n7, n4), sFGuiDarkfall.awvu, "Yield Milliseconds");
        this.aal(sFComponentText);
        n2 = kpe2.aznh.X;
        this.aluq = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3 += this.alup.ovu() + n5), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4), sFGuiDarkfall.awys, hog2.mct(), "Dump 2D Requests");
        this.aal(this.aluq);
        n2 = kpe2.aznh.X;
        this.alur = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3 += this.aluq.ovu() + n5), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4), sFGuiDarkfall.awys, hog2.mcu(), "Precreate Browsers");
        this.aal(this.alur);
        n2 = kpe2.aznh.X;
        this.alus = new lfb(this.axfv, null, new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3 += this.alur.ovu() + n5), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4), sFGuiDarkfall.awys, hog2.mcr(), "Display Bandwidth");
        this.aal(this.alus);
        n2 = kpe2.aznh.X;
        let let2 = new let(this.axfv, "test", new SFPoint(kpe2.aznh.X + n6 - sFGuiDarkfall.awys.bbse.btyc.W, n3 += this.alus.ovu() + n5), new SFSize(sFGuiDarkfall.awys.bbse.btyc.W + sFGuiDarkfall.awys.bbsf + n7, n4 * 4), sFGuiDarkfall.axah, 1000);
        this.aal(let2);
        n2 = kpe2.aznh.X;
        let2.pvj().bao("When the ancient Greeks had questions or problems that were worrying them, they would often turn to one of their gods for answers by consulting an oracle.\r\n\r\nThe word \"oracle\" has several meanings. It can refer to the god's answer, to the shrine the worshippers went to when seeking advice, or to a person through whom the god communicated, usually in the form of cryptic verse. (The words \"oracular\" and \"oracle\" trace back to the Latin verb \"orare,\" which means \"to speak.\")\r\nToday, \"oracle\" can simply mean an authoritative pronouncement or a person who makes such pronouncements (\"a designer who is an oracle of fashion\"). The related adjective \"oracular\" is used in similar contexts (\"a designer who is the oracular voice of fashion\").");
        this.ahm(n, n3 += let2.ovu() + n5);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.map();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.map();
    }

    private void map() {
        boolean bl = this.alul.mcq().sse();
        this.alup.bga(!bl);
    }

    private void bal(boolean bl) {
        this.alul.sqw().aaa(bl, this.alut);
    }
}

