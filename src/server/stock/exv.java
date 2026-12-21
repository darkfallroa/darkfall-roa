// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.GregorianCalendar;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public interface exv {
    public SFGUID getGUID();

    public void w(SFMessageBase var1);

    public void d(SFMessageBase var1);

    public boolean x(SFMessageBase var1);

    public void y(SFMessageBase var1);

    public void b(SFMiddlewareMessage var1);

    public void a(jad var1);

    public void a(egv var1);

    public void a(ayp var1);

    public jad ef(int var1);

    public ayp eg(int var1);

    public egv eh(int var1);

    public fue ei(int var1);

    public SFMessageBase a(int var1, SFGUID var2, SFGUID var3);

    public SFMiddlewareMessage b(int var1, SFGUID var2, SFGUID var3);

    public void a(kof var1);

    public kof ee(int var1);

    public int bv(SFGUID var1);

    public kof br(SFGUID var1);

    public SFGUID DT();

    public SFGUID aKl();

    public SFGUID bk(SFGUID var1);

    public void gA(SFGUID var1);

    public guv aKm();

    public SFObject$States aKn();

    public SFGameTime yx();

    public GregorianCalendar aKo();

    public void a(SFMessageBase var1, SFMessageBase var2);

    public void a(fue var1);
}

