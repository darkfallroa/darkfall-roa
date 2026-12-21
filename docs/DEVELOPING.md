# Developing Java changes

Start with the [project guide](AGENT-GUIDE.md), [compiler results](DECOMPILE-STATUS.md), [dependencies](THIRD-PARTY.md) and [build prerequisites](BUILDING.md). This source kit targets the RC16c installations. Keep pristine copies for comparisons.

## First change

Use Windows, Git, Python 3.13, and complete JDKs. Set JAVA8_HOME and JAVA21_HOME to JDK roots. Copy both installed application folders to separate writable directories outside the checkout. Use disposable state and close both applications before changing files. Do not use a live world or a release staging directory.

~~~powershell
$client = (Resolve-Path '../Dev Client').Path
$server = (Resolve-Path '../Dev Server').Path
New-Item -ItemType File "$client/.dev-install","$server/.dev-install"
./tools/dev/build-java.ps1 -Client -Install $client -Classes bbm,bqj,ckx
./tools/dev/install-java.ps1 -Client -Install $client
./tools/dev/build-java.ps1 -Server -Install $server -Classes DfBoatControls,DfEditorPortalRules,DfFigurineReturn
./tools/dev/install-java.ps1 -Server -Install $server
~~~

After testing, close the client and stop the world cleanly. Undo one installation at a time.

~~~powershell
./tools/dev/install-java.ps1 -Client -Install $client -Rollback
./tools/dev/install-java.ps1 -Server -Install $server -Rollback
~~~

The scripts keep the stage and backup stack under local/dev-java by role and install path. Keep that folder until rollback. Installation backs up overwritten files and files.json, adds uppercase SHA256 entries with forward-slash keys, and extends the client loader. A rollback restores the previous manifest and removes newly installed classes. Avoid other updates between install and rollback. A build clears the previous stage. There is no second Java preparation manifest in this distribution.

## Selecting source

Use src/client or src/server. The stock directory mirrors the game jar. Patched sources take priority for dotted names. Original source groups such as ui, client-review, server6, server8, server21 and frontend retain their build conventions. The overrides, overlay and classes groups contain remaining reconstructed patches. Check the header and compiler report. Compiling stock over an active patch can remove required fixes. Some sources are standalone patch generators, not runtime entry points.

Pass an exact repository-relative Java file to disambiguate. Server overlay wins over server-classes, then test1048.jar. A stock-only or new server class goes into overlay. Selecting a patched/classes path explicitly edits the lower layer, so check for shadowing. Client order is ui-overrides, client, client-api.jar. No game jar is rewritten. A new helper should live under patched in a matching package. Compile mutually dependent files in one invocation with the same target and layer. Install dependencies first across target groups.

~~~powershell
./tools/dev/build-java.ps1 -Client -Install $client -Classes all-changed
./tools/dev/build-java.ps1 -Server -Install $server -Classes src/server/patched/classes/DfBoatControls.java
~~~

Use all-changed on a clean checkout with your edits. It takes unstaged, staged and untracked Java sources against HEAD. Deleted files are ignored. Choose explicit files during an initial import. The compiler uses an empty source directory, no annotation processors and no implicit source compilation. Client builds target release 21. Server JDK 8 reads the actual class major, 50 for Java 6 and 52 for Java 8, defaulting to 52 for new types. These are development builds. The release comparison scripts can use different flags for binary reproduction.

LocalUiClassLoader uses a fixed OVERRIDES set and reads dotted names from the roa.localUiOverride directory. ExtendLoader adds every emitted binary name to that set in the dev copy, including nested classes. It also lets explicitly selected lobby-only classes reach that check outside the lobby. Platform types still delegate. The native loader itself is bootstrap code outside the ordinary override route. Restart the process after installing. If a type fails to load, check the first linkage exception and the isolated override log, then verify the class file and its dependencies.

Build the enclosing source for anonymous classes such as Outer$1. Quote names containing dollar signs in PowerShell. Lambdas normally use invokedynamic and produce no separate class file. Roll back the previous installation before renumbering or removing nested classes to avoid stale outputs.

## Running and diagnosing

Start Darkfall Roa.exe in the server copy. Follow [hosting](HOSTING.md), keep remote access closed, create a test account and start the world. Run Darkfall Roa.exe in the client copy and connect to localhost at the configured host port as described in [playing](PLAYING.md). Server profile settings can be shared across installations under one Windows user. Use an isolated test profile.

Check client/logs/native_1.log and adjacent Java logs for loader messages and exceptions. The host log selector reads runtime/logs. Each service has a matching .log file, in startup order dbgate, stats102, gl300, gld101, ai400 and frontend. Inspect runtime/logs/gld101.saveall.done for the last save acknowledgment, runtime/state/frontend_status.properties for readiness and runtime/run for probe results, parts.json and working-set.txt. Keep accounts, identity files and runtime state private.

World.Start in src/launcher/World.cs constructs each process. Its Set helper prefixes properties with -Ddfhost. Inspect df64host, mode, nodeId, serverNodeId, bindAddress, listenPort, peers, home, configDir, dataRoot, dataOverlay, proxy.catalogDir, log, tickHz, saveAllSeconds and frontend clientPort, statusFile and stopFile. The ticket pipe uses -Droa.pipe. Preserve trustClientCharacter=false and allowEmptyPassword=false. The host sets default accessLevel to 0. Use Accounts to grant test privileges. GmCommand permits !gm online and !gm kick 50001 at levels 15 and 16, subject to target checks. Levels 0 through 14 cannot use those commands.

The running manager treats child exit as a world failure. It has no supported single-service restart button. Use Save and Stop then start the world again for integrated tests. For isolated service startup, run only the desired node with the probe from the server root, for example the following checks dbgate startup and then stops it. This does not verify peer integration.

~~~powershell
$env:ROA_PORT_BASE = '49430'
Start-Process './Darkfall Roa.exe' -ArgumentList '--probe runtime runtime/server-classes runtime/data-view dbgate' -Wait -PassThru
~~~

## Regression checks

From a fresh checkout run build.ps1 with both installed roots and JDK variables set. Omit -Setup for development. The script imports installed dependencies once into local/dev, compares authored sources, builds the simulator, runs permissions and instance tests, verifies UI linkage and runs the launcher account proof. Use a new checkout for another full import. See build.ps1 for each tests command. For a quick client check after a staged install, run from the repository root.

~~~powershell
$c = "$client/client"
$cp = "$c/ui-overrides;$c;$c/client-api.jar"
& "$env:JAVA21_HOME/bin/java" -Xverify:all -cp $cp tests/StockProof.java $c
& "$env:JAVA21_HOME/bin/java" -Xverify:all -cp $cp tests/BarsProof.java
& "$env:JAVA21_HOME/bin/java" -Xverify:all -cp $cp tests/LegacyProof.java
~~~

LoaderProof uses tests/NativeClassLoader.java as a stand-in for native delegation. Keep it out of the install. For a two-player test after building the simulator, use a stopped scratch server. Wait for the save cycle and check the exit code.

~~~powershell
$env:ROA_SIMULATOR_CLASSES = (Resolve-Path local/simulator).Path
$env:ROA_PORT_BASE = '49430'
$env:ROA_SCHOOL_TEST = '1'
$argsList = '--probe runtime runtime/server-classes runtime/data-view dbgate stats102 gl300 gld101 ai400 frontend --enter-proof'
(Start-Process "$server/Darkfall Roa.exe" -WorkingDirectory $server -ArgumentList $argsList -Wait -PassThru).ExitCode
~~~
