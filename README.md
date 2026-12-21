<div align="center">

<img src="assets/banner.png" alt="Darkfall Roa — For the Community, By the Community" width="100%">

# Darkfall Roa

**A self-hosted Darkfall: Rise of Agon — client, server, launcher and host app in one open project.**

Run your own world on your own PC, invite friends over the internet, and play the original Rise of Agon experience with modern fixes.

[Download](#download) · [Play](#play) · [Host a server](#host-a-server) · [Build from source](#build-from-source) · [Docs](docs/)

<img src="assets/screenshots/launcher.png" width="49%" alt="Darkfall Roa launcher"> <img src="assets/screenshots/server-host.png" width="49%" alt="Darkfall Roa server host app">

</div>

---

## What it is

Darkfall Roa is Rise of Agon as it was, packaged so anyone can run it:

- **Launcher** — add servers, create an account, sign in, pick a character and press Play.
- **Server host app** — set up a world in a short wizard, start and stop it with one button, manage accounts, take backups, and let friends join.
- **Accounts and security** — accounts live in the server's own database; the launcher talks to the server over TLS and shows the server's certificate fingerprint so players can check they reached the right host.
- **Play over the internet** — forward one TCP port and friends connect from anywhere.

### What is kept on top of stock Rise of Agon

| Kept | Why |
|---|---|
| Movement controller improvements | Smoother, more responsive movement in PvE |
| Netcode and latency handling | Playable at 300–600 ms round trip |
| Creature AI and pathing | Monsters chase, path and fight properly |
| The two sea fortresses | — |
| Original RoA magic schools | Where spells clash, Rise of Agon's version wins |
| Legacy hotbar by default | The original vertical bars; the newer action bars are optional in game options |
| Bug fixes | Mounts, creature spawns, item lists, packet handling and more — see [docs/STOCK-REVERT.md](docs/STOCK-REVERT.md) |

Everything else is stock Rise of Agon: graphics, water, sky, UI, crafting (including Shadecraft and Bloodcraft), quests and content.

## Download

Get the latest release from the [**Releases** page](https://github.com/darkfallroa/darkfall-roa/releases). There are two separate installers:

| You want to… | Download | Size |
|---|---|---|
| Play on someone's server | `DarkfallRoa-Client-Setup.exe` | ~24 GB |
| Host your own world | `DarkfallRoa-Server-Setup.exe` | ~11 GB |

Download only the setup executable for your role. It fetches the manifest and parts automatically and verifies each part by SHA-256. For an offline install, keep the matching JSON and numbered parts beside setup.

**Requirements:** Windows 10 or 11, 64-bit. Hosting needs at least 12 GB of RAM (16 GB or more recommended, more if you also play on the same PC).

## Play

1. Run `DarkfallRoa-Client-Setup.exe` and choose an install folder.
2. Open **Darkfall Roa** from the Start menu.
3. **Servers → Add server**: enter the address and port your host gave you (default port `49570`).
4. Check the certificate fingerprint with your host, then **Create account** (if the host allows registration) or **Sign in**.
5. Pick a character and press **Play**.

The first start compiles graphics effects and can sit at 100% loading for a few minutes. Later starts are fast. More in [docs/PLAYING.md](docs/PLAYING.md).

## Host a server

1. Run `DarkfallRoa-Server-Setup.exe` (a separate folder from the client).
2. Open **Darkfall Roa Server**. The wizard asks for a world name, the port (`49570`), an optional player limit (leave empty for unlimited), who can connect, and creates your administrator account.
3. **Overview → Start**. Wait until all six services show **Running** (about a minute).
4. To play on your own server, add `localhost` port `49570` in the launcher.

**Letting friends join:** turn on *Allow connections from other computers* in Settings, restart the world, forward TCP `49570` on your router to the host PC, and give friends your public address. Only that one port needs forwarding. Full guide: [docs/HOSTING.md](docs/HOSTING.md).

Always use **Stop** before closing the host app so the world saves.

## Build from source

The source covers the launcher and host app (C# / .NET 8), the server and client Java code, the installers, tools and tests. The game archives and native runtime are binary inputs taken from the release packages.

See [docs/BUILDING.md](docs/BUILDING.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) and [docs/BINARY-PARTS.md](docs/BINARY-PARTS.md).

```
src/
  launcher/   Launcher and server host app (C#, WPF)
  server/     Server services (Java)
  client/     Client-side Java overrides
installer/    Client and server installers
tools/        Build and packaging scripts
tests/        Automated tests
docs/         Guides and reference
assets/       Logo and screenshots
```

## Work on it

[Contributor instructions](AGENTS.md) · [Project guide](docs/AGENT-GUIDE.md) · [Java development](docs/DEVELOPING.md) · [Administration](docs/ADMIN.md) · [Compiler results](docs/DECOMPILE-STATUS.md) · [Dependencies](docs/THIRD-PARTY.md)

Darkfall Roa is open source so the community can keep improving both the client and the server.

- **All game data:** every XML, translation, shader source and level is in [data/](data/); textures, models, animations, sounds, terrain and collision are zipped by type on each release. See [docs/ASSETS.md](docs/ASSETS.md).
- **Source code:** decompiled Java for the whole client and server in [src/](src/), with build and install tools: [docs/DEVELOPING.md](docs/DEVELOPING.md), [docs/AGENT-GUIDE.md](docs/AGENT-GUIDE.md).
- **Game files:** the archive format, the encryption keys and a tool to list, extract and replace files are in [docs/ARCHIVES.md](docs/ARCHIVES.md) and [tools/archive](tools/archive/).
- **Ready-made prompts** for fixing bugs, adding creatures and items, balance changes, launcher features and reviews: [docs/COMMUNITY-PROMPTS.md](docs/COMMUNITY-PROMPTS.md).
- **Set up a dev environment:** [docs/BUILDING.md](docs/BUILDING.md).

Bug reports and pull requests are welcome at [github.com/darkfallroa/darkfall-roa](https://github.com/darkfallroa/darkfall-roa). Please read [CONTRIBUTING.md](CONTRIBUTING.md) first, and report security problems as described in [SECURITY.md](SECURITY.md).

## Credits

Darkfall Roa builds on the work of the **Darkfall Infinite** project: [github.com/DFInfiniteOfficial/DFInfinite](https://github.com/DFInfiniteOfficial/DFInfinite). Thank you to everyone who worked on it.


## License

Darkfall Roa's own code (launcher, host app, installers, tools and patches) is licensed under the [GNU General Public License v3.0](LICENSE). The original game's files and assets belong to their owners and are not covered by this license.


[Archives](docs/ARCHIVES.md) · [Community prompts](docs/COMMUNITY-PROMPTS.md) · [Releasing](docs/RELEASING.md)
