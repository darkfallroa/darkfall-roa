import java.nio.file.*;
import jdk.internal.org.objectweb.asm.*;

class ExtendLoader extends ClassVisitor {
    private static final String OWNER = "com/bigpicturegames/loader/LocalUiClassLoader";
    private final String[] names;
    private boolean extended;

    ExtendLoader(ClassWriter writer, String[] args) {
        super(Opcodes.ASM8, writer);
        names = args;
    }

    public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] exceptions) {
        MethodVisitor method = super.visitMethod(access, name, desc, sig, exceptions);
        // Explicitly selected lobby classes must also reach the override check in world mode.
        if (name.equals("loadClass")) {
            return new MethodVisitor(Opcodes.ASM8, method) {
                public void visitLdcInsn(Object value) {
                    for (int i = 2; i < names.length; i++) {
                        if (names[i].equals(value) && (value.equals("hij") || value.equals("dxx")
                                || value.equals("spenefett.gui.darkfall.SFGuiController")
                                || value.equals("spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorManager"))) {
                            super.visitLdcInsn("");
                            return;
                        }
                    }
                    super.visitLdcInsn(value);
                }
            };
        }
        if (!name.equals("<clinit>")) return method;
        return new MethodVisitor(Opcodes.ASM8, method) {
            public void visitInsn(int op) {
                if (op == Opcodes.RETURN) {
                    extended = true;
                    for (int i = 2; i < names.length; i++) {
                        visitFieldInsn(Opcodes.GETSTATIC, OWNER, "OVERRIDES", "Ljava/util/Set;");
                        visitLdcInsn(names[i]);
                        visitMethodInsn(Opcodes.INVOKEINTERFACE, "java/util/Set", "add", "(Ljava/lang/Object;)Z", true);
                        super.visitInsn(Opcodes.POP);
                    }
                }
                super.visitInsn(op);
            }
        };
    }

    public static void main(String[] args) throws Exception {
        ClassReader reader = new ClassReader(Files.readAllBytes(Path.of(args[0])));
        ClassWriter writer = new ClassWriter(reader, ClassWriter.COMPUTE_MAXS);
        ExtendLoader visitor = new ExtendLoader(writer, args);
        reader.accept(visitor, 0);
        if (!visitor.extended) throw new IllegalStateException("Unexpected loader");
        Files.write(Path.of(args[1]), writer.toByteArray());
    }
}
