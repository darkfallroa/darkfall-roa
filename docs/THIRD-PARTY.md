# Java dependencies

Compile against the installed RC16c jars. Shaded libraries may differ from public builds. These third-party sources are excluded. Unknown versions have no reliable version metadata in the inspected jars.

| Component | Installed location | Version |
|---|---|---|
| fastutil (it.unimi) | client-api.jar | Unknown |
| XStream (com.thoughtworks) | client-api.jar | Unknown |
| Java Chromium Embedded Framework (org.cef) | client-api.jar | Unknown |
| XStream | test1048.jar | 1.2.2 from Maven properties |
| Apache Commons Collections | test1048.jar | Unknown |
| org.json | excluded namespace | No separate version identified |
| cz.matfyz evaluator | runtime/server-classes | Unknown, four class files |
| CFR | source reconstruction only | 0.152 |
| ASM | bundled with the development JDK | JDK 21 internal API |

The independent compilation checks used JDK 8u472 and JDK 21.0.3. No additional library downloads are required for the Java edit loop.
