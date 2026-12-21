# Contributor instructions

You are working on Darkfall Roa, a self-hosted Rise of Agon: a native Windows client with a Java game layer, six Java server services, a C# launcher and host app, and content in encrypted archives.

Before changing anything, read:

1. [docs/AGENT-GUIDE.md](docs/AGENT-GUIDE.md): how the game is built, and the traps that break changes in play even when builds and tests pass.
2. [docs/DEVELOPING.md](docs/DEVELOPING.md): build, install, run and test commands.
3. [docs/ARCHIVES.md](docs/ARCHIVES.md): the game data format, the keys, and the archive tool.

Ground rules:

- Find the cause in code or logs before you change anything. Report what you checked in game and what you did not.
- Compile Java against the installed classes with an empty `-sourcepath`, and never lose members an installed class has (AGENT-GUIDE §3).
- Keep it stock Rise of Agon unless the task is a bug fix or agreed new content.
- Never commit personal data, accounts, logs, saves, certificates, private keys or machine paths.


[Command reference](docs/ADMIN.md) · [Compilation results](docs/DECOMPILE-STATUS.md)
