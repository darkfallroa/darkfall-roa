# Prompts for contributors

Starting points for working on Darkfall Roa, alone or with an AI coding assistant. Copy a prompt, fill in the parts in `<angle brackets>`, and give the assistant this repository plus your installed client and server folders.

Every prompt assumes the facts in **Shared context** below. Paste that block first if your assistant does not read the repo docs on its own.

---

## Shared context

```
Project: Darkfall Roa, a self-hosted Rise of Agon (Windows, 64-bit).
- Launcher and server host app: C# / .NET 8 WPF in src/launcher (one exe; client and server installs).
- Server: six Java services (database, stats, game, guilds, creatures/AI, frontend) in src/server.
- Client: native darkfall.exe and middleware (binary) plus Java code; our Java overrides are in src/client.
- Game data: dfdata.sfai + dfdata_NNNN.sfad archives. Format, keys and the archive tool are in
  docs/ARCHIVES.md and tools/archive/sfarchive.py. The client also loads loose files from
  client/Data/Dev/dfdata/<path>; the server reads runtime/data-view/dfdata/<path>.
- Logs: client/logs/native_1.log and game.log; server runtime/logs/*.log.
- Build and test: docs/BUILDING.md; tests in tests/.
Rules:
- Keep it stock Rise of Agon unless the change is a bug fix or the task says otherwise.
- The client and server resource trees must agree on item/creature numbers.
- Textures must be DXT-compressed DDS. Archive volumes must stay under 2 GiB.
- Never commit personal data, accounts.db, logs, keys of your own, or machine paths.
- Prove a change in game: name what you checked and what the logs showed.
```

---

## 1. Fix a bug from a log

```
Here is a bug in Darkfall Roa: <what happened, where, steps to reproduce>.
Logs: <paste the relevant lines from native_1.log / game.log / runtime/logs/*.log>.
Find the root cause before changing anything. Tell me which file or archive entry is wrong and why.
Then make the smallest fix, add a test if the code has tests nearby, and list exactly
how to verify it in game.
```

## 2. Add or repair a creature

```
I want <creature> to <spawn / animate correctly / use a new model> in Darkfall Roa.
Follow the creature chain in docs/ARCHIVES.md (resource tree -> object/animation XML -> animations XML ->
mesh/sfas/collision -> state template -> effects). Use tools/archive/sfarchive.py to read the current files.
Report every missing or mismatched link. Then supply the files as loose files under client/Data/Dev/dfdata
(and the server's data-view if the server needs them). Check that the client and server numbers in the
resource tree match. Done = the creature spawns, animates and fights in game with no
"Could not find" or "is invalid" lines in native_1.log.
```

## 3. Add an item, recipe or vendor entry

```
Add <item> to Darkfall Roa: <stats, which crafting school or vendor, recipe ingredients>.
Look at how a similar stock item is defined (resource tree entry, resource XML, crafting recipes,
shop inventory). Mirror its structure. Give the new entry a number unused by both client and server trees,
and add it to both. List each file you changed and how to test crafting or buying it in game.
```

## 4. Balance change

```
Change <spell / weapon / creature / skill> in Darkfall Roa so that <goal>, for example
"Fireball does 10% less damage" or "wolves respawn every 5 minutes".
Find where the server reads this value. Change only that value. Explain the before and after,
and any other thing that reads the same value. Do not touch client files unless the client shows the number.
```

## 5. Launcher or host-app feature

```
Add <feature> to the Darkfall Roa launcher / server host app (src/launcher, C# WPF, .NET 8).
Match the existing look (StyleBook.cs) and page structure (Pages.cs). Keep secrets out of logs and settings
files. Add or extend a test in the existing proof/test style. Build with the command in docs/BUILDING.md
and describe what to click to see the feature.
```

## 6. Hosting or connection problem

```
Players cannot <connect / log in / see the server> on my Darkfall Roa server.
Setup: <same PC / LAN / internet>, port <49570>, "Allow connections from other computers" is <on/off>,
router forward <yes/no>. Server app status: <paste the Overview list>. Launcher message: <text>.
Walk me through checking each hop: server services, Windows firewall, router forward, public address,
the launcher entry and the certificate fingerprint. Find the first hop that fails.
```

## 7. Translation or text fix

```
Fix or add <language> text in Darkfall Roa: <the wrong text and where it shows>.
Find the string in translations/*.properties inside the archive (tools/archive/sfarchive.py list translations).
Change only the value, keep the key and the escapes (\uXXXX, \ before spaces in keys) intact,
and supply the file as a loose override. Say how to see the new text in game.
```

## 8. Review a pull request

```
Review this Darkfall Roa pull request: <link or diff>.
Check: is it stock RoA plus a fix, or new content (say which)? Does it keep client and server numbers in step?
Could it break saves, accounts or the 300-600 ms netcode? Does it include anything personal
(paths, IPs, names, keys) or generated junk (logs, bin/obj)? List concrete problems with file and line,
most serious first.
```
