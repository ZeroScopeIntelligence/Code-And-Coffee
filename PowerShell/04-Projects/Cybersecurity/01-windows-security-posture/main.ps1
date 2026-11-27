Write-Output "Windows Security Posture Snapshot"
Write-Output "Computer: $env:COMPUTERNAME"
Write-Output "Date: $(Get-Date)"
Write-Output "PowerShell: $($PSVersionTable.PSVersion)"
Write-Output ""

# TODO: Check whether Get-MpComputerStatus is available.
# TODO: If available, query selected Defender status properties.
# TODO: Check whether Get-NetFirewallProfile is available.
# TODO: If available, list each firewall profile and its Enabled state.
# TODO: Handle errors and unavailable cmdlets without changing system settings.

Write-Output "This starter performs no configuration changes."
