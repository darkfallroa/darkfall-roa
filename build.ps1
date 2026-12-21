param(
    [string]$Jdk8=$env:JAVA8_HOME,
    [string]$Jdk21=$env:JAVA21_HOME,
    [string]$Client,
    [string]$Server,
    [string]$ReleaseTag='v1.0.0-rc17',
    [switch]$Setup
)
$ErrorActionPreference='Stop'
$env:DOTNET_CLI_TELEMETRY_OPTOUT='1'
Push-Location $PSScriptRoot
try {
    function Confirm-BuildStep([string]$name) {
        if ($LASTEXITCODE -ne 0) { throw "$name failed with exit $LASTEXITCODE" }
    }
    if($Server){
        if(!$Client -or !$Jdk8 -or !$Jdk21){throw 'Specify both installed folders and both JDKs'}
        $runtime=Join-Path $Server runtime
        if(Test-Path -LiteralPath "$Client/client/client-api.jar"){$Client=Join-Path $Client client}
        New-Item -Type Directory local/dev -Force | Out-Null
        if(Test-Path local/dev/cutoff){throw 'Use a fresh source folder to import package dependencies'}
        Copy-Item -LiteralPath "$runtime/server-classes" -Destination local/dev/cutoff -Recurse
        Copy-Item -LiteralPath "$runtime/test1048.jar","$Client/client-api.jar","$Client/filekeys.xml" -Destination local/dev
        if((Get-FileHash local/dev/filekeys.xml).Hash -ne (Get-FileHash "$runtime/filekeys.xml").Hash){throw 'Incompatible game data'}
    }
    if($Jdk8){
        if($Jdk21){
            python tools/server_sources.py $Jdk8 local/dev local/dev/cutoff local/dev/overlay $Jdk21
        }else{
            python tools/server_sources.py $Jdk8 local/dev local/dev/cutoff local/dev/overlay
        }
        Confirm-BuildStep "Server class verification"
        python tools/review_sources.py $Jdk8
        Confirm-BuildStep 'Review class signatures'
        python tools/frontend.py $Jdk8 local/dev local/dev/cutoff
        Confirm-BuildStep 'Frontend compilation'
        New-Item -Type Directory -Force local/simulator | Out-Null
        & "$Jdk8/bin/javac.exe" -g:none -proc:none -cp 'local/dev/cutoff;local/dev/test1048.jar' -d local/simulator tests/SimulationTransport.java tests/Simulator.java tests/LoginProof.java tests/WorldProof.java
        Confirm-BuildStep 'Protocol test compilation'
        New-Item -ItemType Directory -Force local/permissions | Out-Null
        & "$Jdk8/bin/javac.exe" -proc:none -cp local/dev/overlay -d local/permissions tests/PermissionsProof.java
        Confirm-BuildStep 'GM command compilation'
        & "$Jdk8/bin/java.exe" -cp 'local/dev/overlay;local/permissions' dfhost.frontend.PermissionsProof
        Confirm-BuildStep 'GM command authorization'
        & "$Jdk8/bin/javac.exe" -proc:none -cp 'local/dev/overlay;local/dev/cutoff;local/dev/test1048.jar' -d local/permissions tests/InstanceProof.java
        Confirm-BuildStep 'Instance test compilation'
        & "$Jdk8/bin/java.exe" -cp 'local/permissions;local/dev/overlay;local/dev/cutoff;local/dev/test1048.jar' InstanceProof local/permissions
        Confirm-BuildStep 'Instance flags' 
    }
    if($Client){
        if(!$Jdk21){throw 'Set JAVA21_HOME or pass -Jdk21'}
        python tools/client_compare.py $Jdk21 src/client/patched/ui local/dev/client-api.jar $Client local/recheck-ui
        Confirm-BuildStep 'Client comparison'
        & "$Jdk21/bin/java.exe" src/server/patched/patch/BarsPatch.java "$Client/ui-overrides/LocalActionBars.class" local/recheck-ui/LocalActionBars.class
        Confirm-BuildStep 'Hotbar patch'
        & "$Jdk21/bin/java.exe" -Xverify:all -cp "local/recheck-ui;$Client/ui-overrides;$Client;local/dev/client-api.jar" tests/BarsProof.java
        Confirm-BuildStep 'Hotbar verification'
        & "$Jdk21/bin/java.exe" -Xverify:all -cp "local/recheck-ui;$Client/ui-overrides;$Client;local/dev/client-api.jar;local/dev/cutoff" tests/SchoolsProof.java "$Client/ui-overrides"
        Confirm-BuildStep 'School catalog and character migration'
        python tests/check_archive.py "$Client/data"
        Confirm-BuildStep 'Native archive bounds and textures'
        python tests/check_repairs.py $runtime
        Confirm-BuildStep 'Historical repair references'
        python tests/check_shared.py "$Client/data" $runtime --release
        Confirm-BuildStep 'Shared data parity'
        python tools/stock_ui.py $Client
        Confirm-BuildStep 'Stock UI entries'
        & "$Jdk21/bin/java.exe" -Xverify:all -cp "$Client/ui-overrides;$Client;local/dev/client-api.jar" tests/StockProof.java $Client
        Confirm-BuildStep 'Stock UI linkage'
        & "$Jdk21/bin/java.exe" --add-exports=java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED -cp "$Client/ui-overrides;$Client;local/dev/client-api.jar" tests/Edges.java "$Client/ui-overrides"
        Confirm-BuildStep 'Override method references'
 
        python tools/legacy_hotbar.py $Client
        Confirm-BuildStep 'Stock hotbar bytes'
        & "$Jdk21/bin/java.exe" -Xverify:all -cp "$Client/ui-overrides;$Client;local/dev/client-api.jar" tests/LegacyProof.java
        Confirm-BuildStep 'Legacy classes'
        & "$Jdk21/bin/javac.exe" -proc:none -d local/loader-test tests/NativeClassLoader.java
        Confirm-BuildStep 'Test delegation'
        & "$Jdk21/bin/java.exe" -Xverify:all -cp "local/loader-test;$Client;local/dev/client-api.jar" tests/LoaderProof.java "$Client/ui-overrides"
        Confirm-BuildStep 'Isolated stock overrides'
        python tools/client_review.py $Jdk21 $Client
        Confirm-BuildStep 'Client review signatures'
        python tools/chat.py $Jdk21 $Client local/chat
        Confirm-BuildStep 'Offline chat compilation'
    }
    dotnet publish src/launcher/Roa.csproj -c Release --configfile NuGet.Config -o "local/Account proof" -p:UseSharedCompilation=false
    Confirm-BuildStep 'Desktop publication'
    $proof=Start-Process -FilePath 'local/Account proof/Darkfall Roa.exe' -ArgumentList '--test' -WindowStyle Hidden -Wait -PassThru
    if($proof.ExitCode -ne 0){throw 'Account proof failed'}
    if($Setup){
        foreach($role in 'Client','Server'){
            dotnet publish installer/Setup.csproj --configfile NuGet.Config -c Release -p:Role=$role -p:ReleaseTag=$ReleaseTag -o "local/Setup $role"
            Confirm-BuildStep "$role installer"
        }
    }
}finally{Pop-Location}
