// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.AWTException;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.MediaTracker;
import java.awt.Point;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.dnd.DropTarget;
import java.awt.event.ComponentListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelListener;
import java.awt.event.WindowListener;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class uo {
    public static final aej aP = new aej("Worldbuilder");
    private static final jtc[] St = new jtc[]{new jtc(1, 27), new jtc(59, 112), new jtc(60, 113), new jtc(61, 114), new jtc(62, 115), new jtc(63, 116), new jtc(64, 117), new jtc(65, 118), new jtc(66, 119), new jtc(67, 120), new jtc(68, 121), new jtc(87, 122), new jtc(88, 123), new jtc(100, 61440), new jtc(101, 61441), new jtc(102, 61442), new jtc(183, 154), new jtc(70, 145), new jtc(197, 19), new jtc(41, 192), new jtc(2, 49), new jtc(3, 50), new jtc(4, 51), new jtc(5, 52), new jtc(6, 53), new jtc(7, 54), new jtc(8, 55), new jtc(9, 56), new jtc(10, 57), new jtc(11, 48), new jtc(12, 523), new jtc(13, 61), new jtc(12, 45), new jtc(14, 8), new jtc(15, 9), new jtc(16, 81), new jtc(17, 87), new jtc(18, 69), new jtc(19, 82), new jtc(20, 84), new jtc(21, 89), new jtc(22, 85), new jtc(23, 73), new jtc(24, 79), new jtc(25, 80), new jtc(26, 91), new jtc(27, 93), new jtc(43, 92), new jtc(58, 20), new jtc(30, 65), new jtc(31, 83), new jtc(32, 68), new jtc(33, 70), new jtc(34, 71), new jtc(35, 72), new jtc(36, 74), new jtc(37, 75), new jtc(38, 76), new jtc(39, 59), new jtc(40, 222), new jtc(28, 10), new jtc(42, 16, 2), new jtc(44, 90), new jtc(45, 88), new jtc(46, 67), new jtc(47, 86), new jtc(48, 66), new jtc(49, 78), new jtc(50, 77), new jtc(51, 44), new jtc(52, 46), new jtc(53, 47), new jtc(54, 16, 3), new jtc(29, 17, 2), new jtc(219, 524, 2), new jtc(56, 18, 2), new jtc(57, 32), new jtc(184, 18, 3), new jtc(220, 524, 3), new jtc(157, 17, 3), new jtc(210, 155), new jtc(211, 127), new jtc(199, 36), new jtc(207, 35), new jtc(201, 33), new jtc(209, 34), new jtc(200, 38), new jtc(208, 40), new jtc(203, 37), new jtc(205, 39), new jtc(69, 144, 4), new jtc(181, 111, 4), new jtc(55, 106, 4), new jtc(74, 109, 4), new jtc(71, 36, 4), new jtc(72, 38, 4), new jtc(73, 33, 4), new jtc(78, 107, 4), new jtc(75, 37, 4), new jtc(76, 12, 4), new jtc(77, 39, 4), new jtc(79, 35, 4), new jtc(80, 40, 4), new jtc(81, 34, 4), new jtc(156, 10, 4), new jtc(82, 155, 4), new jtc(83, 127, 4), new jtc(82, 96, 4), new jtc(79, 97, 4), new jtc(80, 98, 4), new jtc(81, 99, 4), new jtc(75, 100, 4), new jtc(76, 101, 4), new jtc(77, 102, 4), new jtc(71, 103, 4), new jtc(72, 104, 4), new jtc(73, 105, 4), new jtc(83, 110, 4), new jtc(121, 28), new jtc(123, 29), new jtc(112, 21), new jtc(148, 25)};
    static final Map Su = new HashMap();
    private final eys Sv = new eys();
    private final eys Sw = new eys();
    private final eys Sx = new eys();
    private final eys Sy = new eys();
    private final eys Sz = new eys();
    private final JFrame SA = new JFrame();
    private final SFRectangle SB = new SFRectangle();
    private final Cursor SC;
    private final Robot SD;
    private final MouseListener SF = new fex(this);
    private final MouseWheelListener SG = new few(this);
    private final KeyListener SH = new feu(this);
    private final MouseMotionListener SI = new fet(this);
    private final WindowListener SJ = new fer(this);
    private final ComponentListener SK = new feq(this);
    private Cursor SL;
    private boolean SM;
    private abb SN;
    private SFPoint SO = SFPoint.ZERO;
    private dsn SP = null;
    private kwn SQ = null;

    public uo() {
        Robot robot;
        this.SC = Toolkit.getDefaultToolkit().createCustomCursor(new ImageIcon("nonexistent.jpg").getImage(), new Point(1, 1), "Custom");
        try {
            robot = new Robot();
        }
        catch (AWTException aWTException) {
            robot = null;
        }
        this.SD = robot;
        Serializable serializable = new grr();
        this.SA.getContentPane().setLayout(new FlowLayout(0, 5, 5));
        serializable.setBounds(0, 0, 0, 0);
        this.SA.getContentPane().add((Component)serializable);
        this.SA.setBounds(0, 0, hip.idk, hip.idl);
        this.SA.setVisible(true);
        this.SA.setIgnoreRepaint(true);
        serializable.setIgnoreRepaint(true);
        this.SA.addComponentListener(this.SK);
        this.SA.addWindowListener(this.SJ);
        this.SA.addMouseMotionListener(this.SI);
        this.SA.addMouseListener(this.SF);
        this.SA.addKeyListener(this.SH);
        this.SA.addMouseWheelListener(this.SG);
        this.ol();
        serializable = this.SA.getInsets();
        int n2 = hip.idk + ((Insets)serializable).left + ((Insets)serializable).right - 2;
        int n3 = hip.idl + ((Insets)serializable).top + ((Insets)serializable).bottom - 2;
        int n4 = 0;
        int n5 = 0;
        if (act.PositionRenderWindow != null) {
            Point point = act.PositionRenderWindow;
            n4 = point.x;
            n5 = point.y;
        } else {
            act.PositionRenderWindow = new Point(this.SA.getLocation());
        }
        this.SA.setBounds(n4, n5, n2, n3);
        this.SA.setResizable(true);
        this.SA.setBackground(Color.red);
        this.SA.setMinimumSize(new Dimension(128 + ((Insets)serializable).left + ((Insets)serializable).right, 128 + ((Insets)serializable).bottom + ((Insets)serializable).top));
        this.SA.setDropTarget(new DropTarget(this.SA, new fep(this)));
    }

    public void setLocation(Point point) {
        this.SA.setLocation(point);
    }

    public void nZ() {
        String string = ".\\dfdata\\worldbuilder\\WB_splash2.gif";
        MediaTracker mediaTracker = new MediaTracker(this.SA);
        Image image = Toolkit.getDefaultToolkit().getImage(string);
        if (image == null) {
            System.out.println("ERROR Loading Image [" + string + "]. Image returned was null!");
            return;
        }
        mediaTracker.addImage(image, 1);
        try {
            mediaTracker.waitForID(1);
        }
        catch (InterruptedException interruptedException) {
            System.out.println("Exception while loading image: " + interruptedException);
        }
        y y2 = new y(this.SA, image);
        try {
            Thread.sleep(3000L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        y2.dispose();
    }

    public void oa() {
        Insets insets = this.SA.getInsets();
        int n2 = hip.idk + insets.left + insets.right - 2;
        int n3 = hip.idl + insets.top + insets.bottom - 2;
        this.SA.setSize(n2, n3);
    }

    public boolean ob() {
        return this.SA.getState() == 1;
    }

    public void bb(String string) {
        this.SA.setTitle(string);
    }

    public void a(gdn gdn2) {
        this.SL = gdn2 == null ? null : this.b(gdn2);
        Cursor cursor = this.SL == null ? this.SC : this.SL;
        this.SA.setCursor(cursor);
    }

    public SFPoint oc() {
        return this.SO;
    }

    public void a(SFPoint sFPoint) {
        this.SM = true;
        if (this.SD != null) {
            this.SD.mouseMove(this.SB.X + sFPoint.X, this.SB.Y + sFPoint.Y);
        }
        this.SM = false;
    }

    public abb od() {
        return this.SN;
    }

    public SFRectangle oe() {
        return new SFRectangle(SFPoint.ZERO, this.SB.getSize());
    }

    public gve of() {
        return this.Sv;
    }

    public gve og() {
        return this.Sy;
    }

    public gve oh() {
        return this.Sw;
    }

    public gve oi() {
        return this.Sx;
    }

    public gve oj() {
        return this.Sz;
    }

    public void ok() {
        this.SA.requestFocus();
    }

    private void ol() {
        Insets insets = this.SA.getInsets();
        if (hip.ied) {
            this.SB.X = 0;
            this.SB.Y = 0;
            this.SB.W = hip.idk;
            this.SB.H = hip.idl;
        } else {
            this.SB.X = this.SA.getX() + insets.left;
            this.SB.Y = this.SA.getY() + insets.top;
            this.SB.W = this.SA.getWidth() - (insets.left + insets.right);
            this.SB.H = this.SA.getHeight() - (insets.top + insets.bottom);
        }
        this.Sx.aKM();
    }

    private void b(SFPoint sFPoint) {
        if (sFPoint.equals(this.SO)) {
            return;
        }
        this.SO = sFPoint;
        if (!this.SM) {
            this.Sv.aKM();
        }
    }

    private void a(KeyEvent keyEvent, boolean bl2) {
        int n2 = this.o(keyEvent.getKeyCode(), keyEvent.getKeyLocation());
        if (n2 == 0) {
            return;
        }
        boolean bl3 = (keyEvent.getModifiers() & 0x80) != 0;
        boolean bl4 = (keyEvent.getModifiers() & 0x40) != 0;
        boolean bl5 = (keyEvent.getModifiers() & 0x200) != 0;
        this.a(bl2, n2, bl3, bl4, bl5);
    }

    private int o(int n2, int n3) {
        hcu hcu2 = new hcu(n2, n3);
        jtc jtc2 = (jtc)Su.get(hcu2);
        if (jtc2 == null) {
            return 0;
        }
        return jtc2.lb;
    }

    private int cf(int n2) {
        switch (n2) {
            case 1: {
                return 240;
            }
            case 2: {
                return 241;
            }
            case 3: {
                return 242;
            }
        }
        return 0;
    }

    private void a(MouseEvent mouseEvent, boolean bl2) {
        int n2 = this.cf(mouseEvent.getButton());
        if (n2 == 0) {
            assert (false) : mouseEvent.getButton();
            return;
        }
        boolean bl3 = (mouseEvent.getModifiers() & 0x80) != 0;
        boolean bl4 = (mouseEvent.getModifiers() & 0x40) != 0;
        boolean bl5 = (mouseEvent.getModifiers() & 0x200) != 0;
        this.a(bl2, n2, bl3, bl4, bl5);
    }

    private final Cursor b(gdn gdn2) {
        int n2;
        switch (gdn2.hfH) {
            case APPSTARTING: {
                n2 = 3;
                break;
            }
            case ARROW: {
                n2 = 0;
                break;
            }
            case CROSS: {
                n2 = 1;
                break;
            }
            case HAND: {
                n2 = 12;
                break;
            }
            case HELP: {
                n2 = 0;
                break;
            }
            case IBEAM: {
                n2 = 2;
                break;
            }
            case NO: {
                n2 = 0;
                break;
            }
            case SIZEALL: {
                n2 = 0;
                break;
            }
            case SIZENESW: {
                n2 = 0;
                break;
            }
            case SIZENS: {
                n2 = 0;
                break;
            }
            case SIZENWSE: {
                n2 = 0;
                break;
            }
            case SIZEWE: {
                n2 = 0;
                break;
            }
            case UPARROW: {
                n2 = 0;
                break;
            }
            case WAIT: {
                n2 = 3;
                break;
            }
            default: {
                assert (false);
                n2 = 0;
            }
        }
        return new Cursor(n2);
    }

    private void a(boolean bl2, int n2, boolean bl3, boolean bl4, boolean bl5) {
        this.SN = new abb(bl2, n2, bl3, bl4, bl5);
        this.Sy.aKM();
        this.SN = null;
    }

    public void a(dsn dsn2) {
        this.SP = dsn2;
    }

    public void a(kwn kwn2) {
        this.SQ = kwn2;
    }

    static /* synthetic */ void a(uo uo2, MouseEvent mouseEvent, boolean bl2) {
        uo2.a(mouseEvent, bl2);
    }

    static /* synthetic */ void a(uo uo2, boolean bl2, int n2, boolean bl3, boolean bl4, boolean bl5) {
        uo2.a(bl2, n2, bl3, bl4, bl5);
    }

    static /* synthetic */ void a(uo uo2, KeyEvent keyEvent, boolean bl2) {
        uo2.a(keyEvent, bl2);
    }

    static /* synthetic */ JFrame a(uo uo2) {
        return uo2.SA;
    }

    static /* synthetic */ void a(uo uo2, SFPoint sFPoint) {
        uo2.b(sFPoint);
    }

    static /* synthetic */ eys b(uo uo2) {
        return uo2.Sz;
    }

    static /* synthetic */ eys c(uo uo2) {
        return uo2.Sw;
    }

    static /* synthetic */ dsn d(uo uo2) {
        return uo2.SP;
    }

    static /* synthetic */ void e(uo uo2) {
        uo2.ol();
    }

    static /* synthetic */ kwn f(uo uo2) {
        return uo2.SQ;
    }

    static {
        for (int i2 = 0; i2 < St.length; ++i2) {
            jtc jtc2 = St[i2];
            hcu hcu2 = new hcu(jtc2.jQb, jtc2.jQc);
            assert (!Su.containsKey(hcu2));
            Su.put(hcu2, jtc2);
        }
    }
}

