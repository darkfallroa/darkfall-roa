param([switch]$Client,[switch]$Server,[Parameter(Mandatory)][string]$Install,
      [Parameter(Mandatory)][string[]]$Classes)
if ($Client -eq $Server) { throw "Choose -Client or -Server" }
$side = if ($Client) {"client"} else {"server"}
python "$PSScriptRoot/dev.py" build $side (Resolve-Path -LiteralPath $Install).Path @Classes
if ($LASTEXITCODE) { throw "Java build failed" }
