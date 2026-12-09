$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
git clone https://github.com/riyadmondol2006/WakeNudge.git upstream
if ($LASTEXITCODE -ne 0) { throw "Clone failed" }
git -C upstream rev-parse HEAD
