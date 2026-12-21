param([switch]$Client,[switch]$Server,[Parameter(Mandatory)][string]$Install,[switch]$Rollback)
if ($Client -eq $Server) { throw "Choose -Client or -Server" }
$side = if ($Client) {"client"} else {"server"}
$op = if ($Rollback) {"rollback"} else {"install"}
python "$PSScriptRoot/dev.py" $op $side (Resolve-Path -LiteralPath $Install).Path
if ($LASTEXITCODE) { throw "Java $op failed" }
