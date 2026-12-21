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
import spenefett.util.SFCursor;
import spenefett.util.SFCursor$TYPE;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class aad {
    public static final nhw abk = new nhw("Worldbuilder");
    private static final aap[] abl = new aap[]{new aap(1, 27), new aap(59, 112), new aap(60, 113), new aap(61, 114), new aap(62, 115), new aap(63, 116), new aap(64, 117), new aap(65, 118), new aap(66, 119), new aap(67, 120), new aap(68, 121), new aap(87, 122), new aap(88, 123), new aap(100, 61440), new aap(101, 61441), new aap(102, 61442), new aap(183, 154), new aap(70, 145), new aap(197, 19), new aap(41, 192), new aap(2, 49), new aap(3, 50), new aap(4, 51), new aap(5, 52), new aap(6, 53), new aap(7, 54), new aap(8, 55), new aap(9, 56), new aap(10, 57), new aap(11, 48), new aap(12, 523), new aap(13, 61), new aap(12, 45), new aap(14, 8), new aap(15, 9), new aap(16, 81), new aap(17, 87), new aap(18, 69), new aap(19, 82), new aap(20, 84), new aap(21, 89), new aap(22, 85), new aap(23, 73), new aap(24, 79), new aap(25, 80), new aap(26, 91), new aap(27, 93), new aap(43, 92), new aap(58, 20), new aap(30, 65), new aap(31, 83), new aap(32, 68), new aap(33, 70), new aap(34, 71), new aap(35, 72), new aap(36, 74), new aap(37, 75), new aap(38, 76), new aap(39, 59), new aap(40, 222), new aap(28, 10), new aap(42, 16, 2), new aap(44, 90), new aap(45, 88), new aap(46, 67), new aap(47, 86), new aap(48, 66), new aap(49, 78), new aap(50, 77), new aap(51, 44), new aap(52, 46), new aap(53, 47), new aap(54, 16, 3), new aap(29, 17, 2), new aap(219, 524, 2), new aap(56, 18, 2), new aap(57, 32), new aap(184, 18, 3), new aap(220, 524, 3), new aap(157, 17, 3), new aap(210, 155), new aap(211, 127), new aap(199, 36), new aap(207, 35), new aap(201, 33), new aap(209, 34), new aap(200, 38), new aap(208, 40), new aap(203, 37), new aap(205, 39), new aap(69, 144, 4), new aap(181, 111, 4), new aap(55, 106, 4), new aap(74, 109, 4), new aap(71, 36, 4), new aap(72, 38, 4), new aap(73, 33, 4), new aap(78, 107, 4), new aap(75, 37, 4), new aap(76, 12, 4), new aap(77, 39, 4), new aap(79, 35, 4), new aap(80, 40, 4), new aap(81, 34, 4), new aap(156, 10, 4), new aap(82, 155, 4), new aap(83, 127, 4), new aap(82, 96, 4), new aap(79, 97, 4), new aap(80, 98, 4), new aap(81, 99, 4), new aap(75, 100, 4), new aap(76, 101, 4), new aap(77, 102, 4), new aap(71, 103, 4), new aap(72, 104, 4), new aap(73, 105, 4), new aap(83, 110, 4), new aap(121, 28), new aap(123, 29), new aap(112, 21), new aap(148, 25)};
    static final Map abm = new HashMap();
    private final nfo abn = new nfo();
    final nfo abo = new nfo();
    private final nfo abp = new nfo();
    private final nfo abq = new nfo();
    final nfo abr = new nfo();
    final JFrame abs = new JFrame();
    private final SFRectangle abt = new SFRectangle();
    int ddt = -1;
    int dxm = -1;
    private final Cursor abu;
    private final Robot abv;
    private final MouseListener abw = new aae(this);
    private final MouseWheelListener abx = new aaf(this);
    private final KeyListener aby = new aag(this);
    private final MouseMotionListener abz = new aah(this);
    private final WindowListener aca = new aai(this);
    private final ComponentListener acb = new aaj(this);
    private Cursor acc;
    private boolean acd;
    private aaq ace;
    private SFPoint acf = SFPoint.ZERO;
    aan acg = null;
    aam ach = null;

    public aad() {
        Robot robot;
        this.abu = Toolkit.getDefaultToolkit().createCustomCursor(new ImageIcon("nonexistent.jpg").getImage(), new Point(1, 1), "Custom");
        try {
            robot = new Robot();
        }
        catch (AWTException aWTException) {
            robot = null;
        }
        this.abv = robot;
        Serializable serializable = new nva();
        this.abs.getContentPane().setLayout(new FlowLayout(0, 5, 5));
        serializable.setBounds(0, 0, 0, 0);
        this.abs.getContentPane().add((Component)serializable);
        this.abs.addNotify();
        Insets insets = this.abs.getInsets();
        int n = 0;
        int n2 = 0;
        if (SFWorldbuilderGlobals.PositionRenderWindow != null) {
            n = SFWorldbuilderGlobals.PositionRenderWindow.x;
            n2 = SFWorldbuilderGlobals.PositionRenderWindow.y;
        }
        this.abs.setBounds(n, n2, SFDarkfallConfig.bpja + insets.left + insets.right, SFDarkfallConfig.bpjb + insets.top + insets.bottom);
        this.abs.setVisible(true);
        this.abs.setIgnoreRepaint(true);
        serializable.setIgnoreRepaint(true);
        this.abs.addComponentListener(this.acb);
        this.abs.addWindowListener(this.aca);
        this.abs.addMouseMotionListener(this.abz);
        this.abs.addMouseListener(this.abw);
        this.abs.addKeyListener(this.aby);
        this.abs.addMouseWheelListener(this.abx);
        this.aar();
        serializable = this.abs.getInsets();
        int n3 = SFDarkfallConfig.bpja + ((Insets)serializable).left + ((Insets)serializable).right;
        n = SFDarkfallConfig.bpjb + ((Insets)serializable).top + ((Insets)serializable).bottom;
        n2 = 0;
        int n4 = 0;
        if (SFWorldbuilderGlobals.PositionRenderWindow != null) {
            Point point = SFWorldbuilderGlobals.PositionRenderWindow;
            n2 = point.x;
            n4 = point.y;
        } else {
            SFWorldbuilderGlobals.PositionRenderWindow = new Point(this.abs.getLocation());
        }
        this.abs.setBounds(n2, n4, n3, n);
        this.abs.setResizable(true);
        this.abs.setBackground(Color.red);
        this.abs.setMinimumSize(new Dimension(128 + ((Insets)serializable).left + ((Insets)serializable).right, 128 + ((Insets)serializable).bottom + ((Insets)serializable).top));
        this.abs.setDropTarget(new DropTarget(this.abs, new aak(this)));
    }

    public void aaa(Point point) {
        this.abs.setLocation(point);
    }

    public void aaf() {
        String string = ".\\dfdata\\worldbuilder\\WB_splash2.gif";
        MediaTracker mediaTracker = new MediaTracker(this.abs);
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
            System.out.println("Exception while loading image: " + String.valueOf(interruptedException));
        }
        abi abi2 = new abi(this.abs, image);
        try {
            Thread.sleep(3000L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        abi2.dispose();
    }

    public void aag() {
        Insets insets = this.abs.getInsets();
        int n = SFDarkfallConfig.bpja + insets.left + insets.right;
        int n2 = SFDarkfallConfig.bpjb + insets.top + insets.bottom;
        this.abs.setSize(n, n2);
    }

    public boolean aah() {
        return this.abs.getState() == 1;
    }

    public void aag(String string) {
        this.abs.setTitle(string);
    }

    public void aaa(SFCursor sFCursor) {
        this.acc = sFCursor == null ? null : this.aab(sFCursor);
        Cursor cursor = this.acc == null ? this.abu : this.acc;
        this.abs.setCursor(cursor);
    }

    public SFPoint aai() {
        return this.acf;
    }

    public void aaa(SFPoint sFPoint) {
        this.acd = true;
        if (this.abv != null) {
            this.abv.mouseMove(this.abt.X + sFPoint.X, this.abt.Y + sFPoint.Y);
        }
        this.acd = false;
    }

    public aaq aaj() {
        return this.ace;
    }

    public SFRectangle aak() {
        return new SFRectangle(SFPoint.ZERO, this.abt.getSize());
    }

    public ndi aal() {
        return this.abn;
    }

    public ndi aam() {
        return this.abq;
    }

    public ndi aan() {
        return this.abo;
    }

    public ndi aao() {
        return this.abp;
    }

    public ndi aap() {
        return this.abr;
    }

    public void aaq() {
        this.abs.requestFocus();
    }

    void aar() {
        Insets insets = this.abs.getInsets();
        if (SFDarkfallConfig.bpkw) {
            this.abt.X = 0;
            this.abt.Y = 0;
            this.abt.W = SFDarkfallConfig.bpja;
            this.abt.H = SFDarkfallConfig.bpjb;
        } else {
            this.abt.X = this.abs.getX() + insets.left;
            this.abt.Y = this.abs.getY() + insets.top;
            this.abt.W = this.abs.getWidth() - (insets.left + insets.right);
            this.abt.H = this.abs.getHeight() - (insets.top + insets.bottom);
        }
        this.abp.say();
    }

    void aab(SFPoint sFPoint) {
        if (sFPoint.equals(this.acf)) {
            return;
        }
        this.acf = sFPoint;
        if (!this.acd) {
            this.abn.say();
        }
    }

    void aaa(KeyEvent keyEvent, boolean bl) {
        int n = this.aaa(keyEvent.getKeyCode(), keyEvent.getKeyLocation());
        if (n == 0) {
            return;
        }
        boolean bl2 = (keyEvent.getModifiers() & 0x80) != 0;
        boolean bl3 = (keyEvent.getModifiers() & 0x40) != 0;
        boolean bl4 = (keyEvent.getModifiers() & 0x200) != 0;
        this.aaa(bl, n, bl2, bl3, bl4);
    }

    private int aaa(int n, int n2) {
        aao aao2 = new aao(n, n2);
        aap aap2 = (aap)abm.get(aao2);
        if (aap2 == null) {
            return 0;
        }
        return aap2.ada;
    }

    private int aab(int n) {
        switch (n) {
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

    void aaa(MouseEvent mouseEvent, boolean bl) {
        int n = this.aab(mouseEvent.getButton());
        if (n == 0) {
            assert (false) : mouseEvent.getButton();
            return;
        }
        boolean bl2 = (mouseEvent.getModifiers() & 0x80) != 0;
        boolean bl3 = (mouseEvent.getModifiers() & 0x40) != 0;
        boolean bl4 = (mouseEvent.getModifiers() & 0x200) != 0;
        this.aaa(bl, n, bl2, bl3, bl4);
    }

    private final Cursor aab(SFCursor sFCursor) {
        return new Cursor(switch (sFCursor.bphp) {
            case SFCursor$TYPE.APPSTARTING -> 3;
            case SFCursor$TYPE.ARROW -> 0;
            case SFCursor$TYPE.CROSS -> 1;
            case SFCursor$TYPE.HAND -> 12;
            case SFCursor$TYPE.HELP -> 0;
            case SFCursor$TYPE.IBEAM -> 2;
            case SFCursor$TYPE.NO -> 0;
            case SFCursor$TYPE.SIZEALL -> 0;
            case SFCursor$TYPE.SIZENESW -> 0;
            case SFCursor$TYPE.SIZENS -> 0;
            case SFCursor$TYPE.SIZENWSE -> 0;
            case SFCursor$TYPE.SIZEWE -> 0;
            case SFCursor$TYPE.UPARROW -> 0;
            case SFCursor$TYPE.WAIT -> 3;
            default -> {
                if (!aci) {
                    throw new AssertionError();
                }
                yield 0;
            }
        });
    }

    void aaa(boolean bl, int n, boolean bl2, boolean bl3, boolean bl4) {
        this.ace = new aaq(bl, n, bl2, bl3, bl4);
        this.abq.say();
        this.ace = null;
    }

    public void aaa(aan aan2) {
        this.acg = aan2;
    }

    public void aaa(aam aam2) {
        this.ach = aam2;
    }

    static {
        for (int i = 0; i < abl.length; ++i) {
            aap aap2 = abl[i];
            aao aao2 = new aao(aap2.acy, aap2.acz);
            assert (!abm.containsKey(aao2));
            abm.put(aao2, aap2);
        }
    }
}

