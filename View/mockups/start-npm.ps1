# Start script to install deps and run the static server for the mockups
# Usage: .\start-npm.ps1 (run in PowerShell)

Set-Location -Path $PSScriptRoot
if (-Not (Test-Path node_modules)) {
  Write-Host "Installing npm dependencies (http-server)..."
  npm install
}
Write-Host "Starting http-server on http://localhost:8081"
npm start
