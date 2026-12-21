# RC16 · Hosting

Install on a local disk in a folder your Windows account can write to. Start the host, name the world, choose the TCP port and player limit (blank or zero means unlimited, a positive value sets a cap), choose who can connect, then create the administrator and select memory. Registration and access from other computers are separate choices. Leave registration closed to create accounts yourself. Use Accounts to select a player before changing access or resetting a password. Give ordinary players level zero.

## Memory

Small caps the six Java heaps at 8.5 GiB combined. Medium allows 12.75 GiB and Large allows 17 GiB. Native allocations and Windows need additional memory. Start with at least 12 GiB for a dedicated small host. Prefer 16 GiB or more and allow additional memory for a client on the same computer. These are planning estimates. A 2 GiB AI heap exhausted memory during shutdown in testing. Small uses 5 GiB for AI. Recheck after a full save before increasing the player limit.

## Invite friends

Enable connections from other computers and restart the world. Open Friends can join. Give local players the LAN address and port. For internet access, forward only that TCP port to the host computer and share the router's public address or a DNS name with friends. Do not forward any internal ports. A local connection check cannot verify router forwarding, carrier NAT or an internet path. Confirm access from another network before relying on it.

The default join port is 49570. Internal services use loopback ports in the range from ROA_PORT_BASE + 1 through + 23 (base 49500 by default). Keep these separate from the join port.

## Save and restore

Stop from Overview. Allow time for player logout and world save, including the 90-second wait. Check Log for errors before closing. Create backups while stopped. Protect backups like account data. Test a restore in a separate installation before relying on backups. Keep private data and certificates out of shared folders.

## Small profile measurements

RC5 ran two simulated players on a fresh install. The table reports peak Java working sets in MiB sampled every half second from readiness through shutdown. Part peaks occur at different times. The final column is the maximum simultaneous total.

| Added RTT (ms) | Database | Stats | Game | Coordinator | AI | Frontend | Combined |
| --- | --- | --- | --- | --- | --- | --- | --- |
| 0 | 121 | 398 | 879 | 426 | 4881 | 210 | 6764 |
| 300 | 118 | 456 | 887 | 430 | 4892 | 198 | 6737 |
| 600 | 119 | 465 | 892 | 448 | 4524 | 205 | 6459 |

The smallest tested profile needed up to 6.61 GiB of resident Java memory in these runs. That observed peak excludes Windows, the desktop app, file cache and other programs. It does not establish a minimum physical RAM configuration. The tests ran on a larger PC. Existing hosts retain saved limits. The gateway test reserves 80 slots without a cap. This does not measure the number of active players a machine can support.

## Removing a server

Stop the world and close the manager. Run DarkfallRoa-Server-Setup.exe, choose the installed server folder and click Uninstall. Keep the world to retain accounts, settings and backups. Choosing No permanently deletes world state and the current Windows user's shared server profile, including backups used by other installations. Copy anything you need to a separate location first. The uninstaller removes runtime logs and transient files in both modes. Modified package files may remain.
