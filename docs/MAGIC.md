# RC16 · Magic schools

The stock reference is the official RoA client skill tree and training rules. Both match the input snapshot from before consolidation byte for byte. The reference hashes are SHA-256.

- gamelogicinfo/skilltree.xml b55750355d9526107d19452f9eb0d6ac23e8936a7fc9f91d12100597ac126cbb
- gamelogicinfo/skilltrainingrules.xml dcfaee5ad4eee23af3acf9623725dff5c2071b183d95e7924f7c85e84a0b9978

The comparison follows visible spell branches in archive order. It excludes hidden branches, passives, the school skills themselves and two placeholder icons (Shield of Protection and Cake and Fine Wine). The same selection appears in the last standalone trainer list. Teleport Anchor remains under Magic.

| School | Stock | Roa | Difference |
| --- | ---: | ---: | --- |
| Air Magic | 14 | 14 | None |
| Arcane Magic | 11 | 11 | None |
| Earth Magic | 14 | 14 | None |
| Fire Magic | 14 | 14 | None |
| Greater Magic | 15 | 15 | None |
| Lesser Magic | 12 | 12 | None |
| Necromancy | 14 | 14 | None |
| Spell Chanting | 6 | 6 | None |
| Water Magic | 14 | 14 | None |
| Witchcraft | 12 | 12 | None |

## Spell order

### Air Magic

Arrow Shield, Arrow Ward, Ball Lightning, Come Hither, Exploding Charge, Guiding Wind, Lightning Bolt, Lightning Shield, Lightning Strike, Lightning Ward, Lightning Weakness, Stormblast, Thunderstorm, Tornado

### Arcane Magic

Flames of Vengeance, Hasten Spells, Holy Shield, Holy Ward, Holy Weakness, Lend Mana, Reflect Spell, Sacred Missile, Spell Immunity, Virtuous Wrath, Wall of Force

### Earth Magic

Acid Arrow, Acid Rain, Acid Shield, Acid Ward, Corrosive Blast, Disintegrate, Impale, Ironskin, Meteor Strike, Proc Meteor Strike, Pungent Mist, Stamina Leech, Stoneskin, Tarnish

### Fire Magic

Dragonbreath, Explosion, Fire Shield, Fire Ward, Fireball, Firebolt, Haste, Inferno, Magma Storm, Rapid Shot, Smoke Signal, Volcano, Wall of Fire, Weakening Blaze

### Greater Magic

Beacon, Begone, Confusion, Disabling Bolt, Flesh Curse, Greater Bolt, Heal Other, Infliction Shield, Infliction Ward, Missile Fury, Rend, Impulse, Telekinesis, Unburden, Venom

### Lesser Magic

Burden, Eldritch Sphere, Heal Mount, Heal Self, Health to Mana, Launch, Lay on Hands, Light, Mana Drain, Mana Missile, Mana to Stamina, Stamina to Health

### Necromancy

Bludgeoning Weakness, Cursed Bolt, Death Fog, Desecration, Eye Rot, Infernal Shield, Infernal Ward, Piercing Weakness, Slashing Weakness, Undeath, Unholy Caress, Unholy Flames, Proc Unholy Flames, Vampiric Touch

### Spell Chanting

Adept, Bless Other, Chant Bolt, Healing Chant, Mana Blast, Sacrifice

### Water Magic

Blizzard, Proc Blizzard, Cold Shield, Cold Ward, Delayed Shot, Frostbite, Gills, Ice Storm, Icicle, Shards, Slow, Toxic Rain, Water Breathing, Weakening Chill

### Witchcraft

Disease, Exhaust, Insect Swarm, Mana Leech, Needles, Ominous Drain, Palsy, Pestilence, Sluggish, Stupidity, Witch Bolt, Witches Brew
## What changed

- The client archive has the original spell and school subtrees, native layout entries and training rules. Both trainer catalogs carry the same UTF-8 bytes. Weapon and crafting aliases are independent of magic and remain intact.
- LocalProgressionUI reads the schools in stock order. The ten school tabs keep spells in tree order even when only some are trained. Magic holds general magic skills. Combat keeps its own controls. The native ability picker keeps the original parent. No loader entries were added.
- The server loads the trainer from the world seed. World.Seed upgrades only the exact previous catalog by digest. Back up the world before upgrading. Manually edited catalogs require a manual merge.
- ProgressionLedger expands saved version-two school ranks once. Air supplies Arcane, Earth, Fire and Water. Lesser supplies Greater and Spell Chanting. Witchcraft supplies Necromancy. Higher ranks, individual spells and spent points are preserved. A shared rank cannot establish which spell earned each point.
- DfExperience reads the restored trainer, including the native skill requirements. The native skill index in arc already resolves the ten individual names. The starter grants in DfRoa64StarterTransfers still refer to the three Lesser Magic transfers and Capital Recall by ID. Neither quest content nor the preset and action bar classes contained the grouped school labels. No new attunement system was added. The resource Elemental Magic Essence is unchanged.
- Witches Brew now passes experience to Witchcraft. The runtime aliases an obsolete Shrapnel rule to Impulse, so the server keeps only the stock Impulse rule.

## Reconstructed server skills

The available server predates seven stock client skills. tools/school_server.py supplies their native registry subtrees, skill names, timing, costs and reagent constraints. Chant Bolt uses Sacred Missile, Greater Bolt and Witch Bolt use Cursed Bolt with Arcane and Bleeding damage, and Disabling Bolt adds a parry effect. The three Proc abilities use the corresponding Blizzard, Meteor Strike and Unholy Flames server implementations. Projectile visuals, numerical balance, automatic triggers and secondary effects are approximations. The table measures catalog membership only.

## Reproduction

The installed packages already contain the restored XML. The normal build compiles the UI and ledger and runs SchoolsProof without private assets. To audit, run python tests/check_schools.py with the installed client and server directories and optionally a stock xml-files directory. For a new conversion of an older staging copy, run tools/schools.py with the stage root, original xml-files directory, pre-grouping trainer and original skilllayouttree.xml. Then run tools/school_server.py with the staged server runtime and original xml-files directory.

The test spells in school order are Ball Lightning, Sacred Missile, Acid Arrow, Firebolt, Rend, Mana Missile, Cursed Bolt, Chant Bolt, Icicle and Needles. It checks each release for a mana deduction and a matching impact effect from the server. Chant Bolt uses the Sacred Missile effect in its own release window. The test does not measure damage to another character.

The simulator uses ROA_SCHOOL_TEST=1 only in a disposable two-player test world. It requests ten native spell objects and a staff using the GM account, finds the paperdoll in the inventory updates and records the replies. It does not run the native renderer. An actual player must check the trainer layout and spell picker, prerequisite prompts, saved spell bars, and a relog with a pre-upgrade character.
## RC10 collision review

| Candidates | Resolution |
|---|---|
| Shrapnel and Impulse | Impulse 332895358 and its child 482468349 own the stock registry entries. Shrapnel has no stock entry. The older trainer rule remains removed. DfSkillAliases translates old lookups. ProgressionLedger also transfers named saved ranks, keeping the higher rank and deleting the obsolete key even after the school migration has run. |
| Disabling Bolt and Disabling Shot | Keep the stock Bolt 382737180 with both children. Shot 382737179 is a separate stock attack. The older server lacked Bolt, so its adapter uses the Cursed Bolt implementation with separate effects. Cursed Bolt remains a distinct spell. |
| Witches Brew under its old XP parent and Witchcraft | Keep one spell and the stock Witchcraft XP parent. No ID change. |
| Chant Bolt and Sacred Missile, Greater Bolt and Witch Bolt versus Cursed Bolt | The model spells supply implementation templates only. All have separate stock names and IDs. |
| Proc Blizzard, Proc Meteor Strike and Proc Unholy Flames versus their base spells | Each Proc keeps its own stock registry entry alongside its base. No learned base spell is replaced. |

The client tree and the two server trees were checked for duplicate IDs and names for Impulse, Disabling Bolt, their children and Disabling Shot. All ten school lists match the official extract. No stock spell had to be discarded.

Outside magic the server calls 433802568 Artillery Construction, 354477449 Warhulk Construction and 933804758 Elfsight. The client resolves these numeric saves as Engineering, Engineering Mastery and Mirdain Sight respectively. DfExperience.nativeCraftName translates the first two for server lookup. Do not rename every named construction save, since stock Artillery Construction and Warhulk Construction also exist independently at 433802569 and 433802570. Those two distinct construction IDs lack corresponding server tree entries. Independent training for those two and nonnumeric legacy craft saves remain unverified.
