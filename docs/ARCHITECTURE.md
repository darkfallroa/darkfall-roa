# RC16 · Architecture

The Windows desktop host runs a TLS account endpoint and supervises six Java child processes. Each child receives an explicit working directory and loopback peers. The host requests frontend shutdown, waits for logout and requires a matching save acknowledgement from the world coordinator before stopping remaining processes.

SQLite holds account names, PBKDF2-SHA256 verifiers with random salts, bans, GM levels and ticket hashes. The account service has an in-memory per-address rate limit. Tickets expire in 45 seconds. The frontend requests one pending ticket for an account over a current-user named pipe. The Java bridge derives the native handshake input. The frontend loads character IDs from SQLite and projects them into the game account file. New character links must be accepted by SQLite before they are saved locally. Gameplay state remains in the game database. The cross-store update and recovery path still needs integration testing.

The launcher prompts for the certificate fingerprint and pins it per endpoint. The server stores session hashes for 24 hours. A remembered session is protected by Windows for the current user. Password changes and bans revoke sessions. Authenticated Play requests use the same TLS connection as a bidirectional tunnel to a fixed loopback frontend. The native client reads a 272-byte memory mapping and connects to the launcher locally. Synthetic transport tests do not establish native client compatibility.

The supervisor checks child exit state. A running process does not establish gameplay readiness. Native game, persistence with real characters and public connectivity require further testing.

## RC5 validation

The simulator connects to the TLS gateway on loopback. Each player has a separate test relay. For latency trials each direction delays traffic by half the requested round trip. Each simulator must identify the opposite account's character ID from inbound game records. The test accepts decoded player meshes, matching destination GUIDs or a GUID recovered by searching an unsupported update in either byte order. The last method can misidentify a byte sequence. Undecoded counts are saved alongside results. No visual rendering is established. One account is allowed to query the GM online count and the second must be denied. The LAN transport check is separate. Neither exercise starts the native game.

The classpath gives the overlay priority. The review-only MovementClock and DiscService sources are compiled separately. Their signatures and nested disassemblies are checked by tools/review_sources.py. Only the installed reference versions of those two services run in the world.


## RC6 evidence

Fresh installed server runs at 0, 300 and 600 ms added RTT passed the peer-ID, GM authorization and save checks. One update per player in each run was not decoded by the simulator. The maximum sampled combined Java working set was 6.67 GiB. The world stored two enabled character rows with first and last names. The gateway only returns names for IDs owned by the authenticated account. The native character picker and game exit behavior still need a manual pass.
