param([Parameter(Mandatory)][string]$Packages,[Parameter(Mandatory)][ValidatePattern('^v[0-9A-Za-z.-]+$')][string]$Tag)
$ErrorActionPreference='Stop'
$repo='darkfallroa/darkfall-roa'
$files=@()
$lines=@()
foreach($role in 'Client','Server'){
    $folder=Join-Path $Packages "RC16c $role"
    $manifest=Get-Content -Raw -LiteralPath "$folder/$role.json"|ConvertFrom-Json
    if($manifest.role -ne $role -or $manifest.url -ne "https://github.com/$repo/releases/download/$Tag/"){throw 'Release mismatch'}
    $names=@("DarkfallRoa-$role-Setup.exe","$role.json")
    foreach($part in $manifest.parts){
        if($part.name -notmatch "^DarkfallRoa-$role-RC16\.part[0-9]+\.bin$"){throw 'Unexpected part'}
        $names+=$part.name
    }
    $sums=Get-Content -LiteralPath "$folder/SHA256SUMS.txt"
    foreach($name in $names){
        $file=Get-Item -LiteralPath "$folder/$name"
        if($file.Length -ge 2GB){throw 'Oversized asset'}
        $hash=(Get-FileHash -LiteralPath $file.FullName).Hash.ToLowerInvariant()
        if("$hash  $name" -notin $sums){throw "Check $name"}
        $files+=$file.FullName
        $lines+="$hash  $name"
    }
}
$sum=Join-Path $Packages 'SHA256SUMS.txt'
$lines|Set-Content -LiteralPath $sum -Encoding ascii
gh release create $Tag --repo $repo --verify-tag --draft --title "Darkfall Roa $Tag" --generate-notes @files $sum
if($LASTEXITCODE){throw 'Draft upload failed'}
