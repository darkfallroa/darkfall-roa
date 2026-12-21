# RC16 · Cutoff audit

The baseline is the 09:28 manifest on 21 November 2026. The last accepted receipt is player-melee-clock-v4 at 16:22. The audit reads local filesystem modification times and assumes the original stage layout and timestamps.

The 09:26 client-contact-direct-test receipt bridges LocalRayContact.class. Its rollback matches the base and its payload matches the arrow visual rollback. This exception applies only to the client. All 13 client transitions matched both rollback and payload hashes. The resulting 1,816 entries are a candidate inventory.

Server evidence remains incomplete. The audit considers top-level Test receipts only. Recorded means the last receipt agrees with the next rollback hash or current bytes. A missing before hash cannot establish absence. A timestamp alone cannot establish unchanged content. The owner accepted the reconstructed eight class versions and 223 substitute data files as documented below.

## Second pass

The baseline and subsequent payloads produced 1,816 staged files totalling 20,950,102,763 bytes. All destination SHA-256 values matched. A second plan has 1,791 entries, all shared hashes agree. The difference includes launcher tools, overlays and web resources.

An independent reconstruction supplied 1,192 server files. Seven QuestGraph classes and TerrainTile remain uncertain. The Java development frontend changes are separate from this set.

The candidate world data restored 609 files by SHA-256. Another 1,757 introduced paths were excluded. The following 223 archive substitutes lack exact cutoff evidence. Screening for references to introduced file names and selected later content markers found no matches. This is incomplete evidence for binary references.

~~~text
server/config/worldbuilder-levels/g13.lvl
server/config/worldbuilder-levels/r14.lvl
server/config/worldbuilder-levels/w19.lvl
server/data-overlay/collision/partial/imported_model_0635db42ad64_solid.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/imported_model_0b9b9ee3e37e_body.sfc
server/data-overlay/collision/partial/imported_model_0d2ffc6d04eb_body.sfc
server/data-overlay/collision/partial/imported_model_1757c6046c94.sfm.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/imported_model_32aa48f7985d_body.sfc
server/data-overlay/collision/partial/imported_model_48889921172d_body.sfc
server/data-overlay/collision/partial/imported_model_49a99a0ad809_body.sfc
server/data-overlay/collision/partial/imported_model_631b24b7df19.sfm.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/imported_model_709027a5c560_solid.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/imported_model_7f84f21d24af_body.sfc
server/data-overlay/collision/partial/imported_model_b29d18582f08_body.sfc
server/data-overlay/collision/partial/imported_model_bd33ec11347b_body.sfc
server/data-overlay/collision/partial/imported_model_c0da46e89a3c_body.sfc
server/data-overlay/collision/partial/imported_model_ce8d135c4e6d_body.sfc
server/data-overlay/collision/partial/imported_model_ddb856475a16_solid.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/terrain_g13.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/terrain_r14.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/collision/partial/terrain_w19.static.sfaabbtreecollisionscheme.sfc
server/data-overlay/mesh/terrain_g13.ter
server/data-overlay/mesh/terrain_r14.ter
server/data-overlay/mesh/terrain_w19.ter
server/data-overlay/pathgraphs/nm_w19_spawns_03
server/data-overlay/pathgraphs/nm_w19_spawns_06
Internal path SHA256 2510f36102b255de82b1c6aa38aee4505a1baada981add03984ce05868a1c7c1
Internal path SHA256 4aeac4c7ba0029f1b99b9baa162a1fac9abaf7ea4faff853e5547d0c8f1dbf4f
Internal path SHA256 bdb13ad98c5372043bc06a58cf306abd13781697bdf393bd624622411fb25830
Internal path SHA256 1047879dbb09db7a01eb02caef862b9e858fcb8586b4d78d2cd063271a220377
server/data-overlay/xml-files/object/animation/imported_model_0635db42ad64.xml
server/data-overlay/xml-files/object/animation/imported_model_0b9b9ee3e37e.xml
server/data-overlay/xml-files/object/animation/imported_model_0d2ffc6d04eb.xml
server/data-overlay/xml-files/object/animation/imported_model_32aa48f7985d.xml
server/data-overlay/xml-files/object/animation/imported_model_49a99a0ad809.xml
server/data-overlay/xml-files/object/animation/imported_model_709027a5c560.xml
server/data-overlay/xml-files/object/animation/imported_model_7f84f21d24af.xml
server/data-overlay/xml-files/object/animation/imported_model_c0da46e89a3c.xml
server/data-overlay/xml-files/object/animation/imported_model_ce8d135c4e6d.xml
server/data-overlay/xml-files/object/animation/imported_model_ddb856475a16.xml
Internal path SHA256 01f9611d8b879ce9bca02355c6a71715545d468e5463cfc1092b52ef1c265daa
Internal path SHA256 f98c94a557ac1a717de8f203c6437148f4a85e0f3bbfe550690396828fedbe8c
Internal path SHA256 7d9c3f2dee46092b9413ef2ecf04e107906c73919eb67f24229d4a6277eb2fb0
Internal path SHA256 45230f39be363c0be56bf6a7620920523e10c2f60555cb14844c81b880fad0d2
server/data-overlay/xml-files/object/animation/states/imported_model_0635db42ad64_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_0b9b9ee3e37e_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_0d2ffc6d04eb_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_32aa48f7985d_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_49a99a0ad809_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_709027a5c560_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_7f84f21d24af_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_c0da46e89a3c_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_ce8d135c4e6d_states.xml
server/data-overlay/xml-files/object/animation/states/imported_model_ddb856475a16_states.xml
server/data-overlay/xml-files/server/resource/r_quest monster mob_612c0a47eaab453e.xml
server/data-overlay/xml-files/server/resource/r_quest monster mob_a46c510b64d54e61.xml
server/data-overlay/xml-files/server/resource/r_quest monster mob_cc7784cafd324591.xml
server/data-overlay/xml-files/server/resource/r_quest monster mob_df1ed110e550442b.xml
server/data-overlay/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_612c0a47eaab453e.xml
server/data-overlay/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_a46c510b64d54e61.xml
server/data-overlay/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_cc7784cafd324591.xml
server/data-overlay/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_df1ed110e550442b.xml
server/data-overlay/xml-files/server/specialeffect/specialeffects.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_04ab98582057c8fea156.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_06eaac96906fa000903e.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_0e3460336553f9606bab.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_1744ea02a4d74c05093f.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_181bc099c882c5341d5c.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_378a74332f00f957b407.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_391fd59d586bf9ed2456.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_41d6188801992679ee09.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_4441ffb1b3cfef4fcade.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_4b96bcd94073842ce13a.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_4c1e5ca182b3889fd122.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_6343ca96ae8299be1cfd.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_6551549582aed11b4e81.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_708ca5b6bd874b044d01.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_77bde50aa84b4ad08e20.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_994e25626f4fcb6b24e5.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_9deca353eacb3a2ebc6b.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_9e21deb819f03af1e8b8.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_9e306afeebe775b429da.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_ac700421a1ab23a277ce.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_b1ad43fbb1a634d4ab38.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_b40a164f083129280051.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_c989e859598578cf3886.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_cd15878b26d84a8bfa15.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_d17fa784408155b063b9.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_ea621e26a15a3f16fc3a.xml
server/data-overlay/xml-files/server/vendor/vendors/wb_vendor_eca034ef36753773a87e.xml
server/data-overlay/xml-files/zones/dynamic_objects_bindstones.xml
server/data-overlay/xml-files/zones/dynamic_objects_effects.xml
server/data-overlay/xml-files/zones/dynamic_objects_guardtowers.xml
server/data-overlay/xml-files/zones/dynamic_objects_spawnpoints.xml
server/data-overlay/xml-files/zones/dynamic_objects_vendors.xml
Internal path SHA256 7c3cb06d2bdcc04e461293010c117577d67fb2c87f4150b233896001ff4de27c
Internal path SHA256 4afeaf126707cef77fb8bd2a9479286b46769f7d0116c381af1c648c5ea08f97
Internal path SHA256 05bdcac07762ada287221df2cb132f85549eccedfebe90e8f558c9b6fb8a272e
Internal path SHA256 1742dda2704f550c1144c686bd72d81b98b8cc084e61433f2d9f0e93aa78a46c
server/data-overlay/xml/imported/imported_model_0635db42ad64.xml
server/data-overlay/xml/imported/imported_model_0b9b9ee3e37e.xml
server/data-overlay/xml/imported/imported_model_0d2ffc6d04eb.xml
server/data-overlay/xml/imported/imported_model_32aa48f7985d.xml
server/data-overlay/xml/imported/imported_model_49a99a0ad809.xml
server/data-overlay/xml/imported/imported_model_709027a5c560.xml
server/data-overlay/xml/imported/imported_model_7f84f21d24af.xml
server/data-overlay/xml/imported/imported_model_c0da46e89a3c.xml
server/data-overlay/xml/imported/imported_model_ce8d135c4e6d.xml
server/data-overlay/xml/imported/imported_model_ddb856475a16.xml
server/data-overlay/xml/imported_model_0635db42ad64.xml
server/data-overlay/xml/imported_model_0b9b9ee3e37e.xml
server/data-overlay/xml/imported_model_0d2ffc6d04eb.xml
server/data-overlay/xml/imported_model_32aa48f7985d.xml
server/data-overlay/xml/imported_model_49a99a0ad809.xml
server/data-overlay/xml/imported_model_709027a5c560.xml
server/data-overlay/xml/imported_model_7f84f21d24af.xml
server/data-overlay/xml/imported_model_c0da46e89a3c.xml
server/data-overlay/xml/imported_model_ce8d135c4e6d.xml
server/data-overlay/xml/imported_model_ddb856475a16.xml
server/data-overlay/xml/prop/imported/imported_model_0635db42ad64_solid.xml
server/data-overlay/xml/prop/imported/imported_model_1757c6046c94.xml
server/data-overlay/xml/prop/imported/imported_model_631b24b7df19.xml
server/data-overlay/xml/prop/imported/imported_model_709027a5c560_solid.xml
server/data-overlay/xml/prop/imported/imported_model_ddb856475a16_solid.xml
server/data-overlay/xml/terrain/terrain_g13.xml
server/data-overlay/xml/terrain/terrain_r14.xml
server/data-overlay/xml/terrain/terrain_w19.xml
server/data-view/dfdata/level/g13.lvl
server/data-view/dfdata/level/r14.lvl
server/data-view/dfdata/level/w19.lvl
Internal path SHA256 a8ced5a321866f9497fe640937040bb6e0b21e58e545e8b426027dd7a0b5a3e0
Internal path SHA256 5a821f650551faf462f3f15e9b488b802fbffee0f4b9c02770c1a85be0dc38fa
Internal path SHA256 94ca751a21eab9a312bc886254393aae46bd583bfaba603e51c15a869ffca2c1
Internal path SHA256 8401877f29fcc9e0cf52fcf342dc5a42a9a815385893e2cf28475b52e34e4b24
server/data-view/dfdata/xml-files/object/animation/imported_model_0635db42ad64.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_0b9b9ee3e37e.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_0d2ffc6d04eb.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_32aa48f7985d.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_49a99a0ad809.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_709027a5c560.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_7f84f21d24af.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_c0da46e89a3c.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_ce8d135c4e6d.xml
server/data-view/dfdata/xml-files/object/animation/imported_model_ddb856475a16.xml
Internal path SHA256 7ef0e9f9d9d3137a73dd671c86ad007e1036e6a09503983fcc1f27514db7492f
Internal path SHA256 40977f49092b6ea7497da19a36491a832392c8481b7582437894d3ec2eaa3f4e
Internal path SHA256 529c304c2c9ed52d58ab233caa81d1d2ed18028a95663bbeb9ec4e67d670db8c
Internal path SHA256 d10ebe97b769b34b7865e66f273ff0d74d0c123d3085cfb9810fa27fd3ae76bb
server/data-view/dfdata/xml-files/object/animation/states/imported_model_0635db42ad64_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_0b9b9ee3e37e_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_0d2ffc6d04eb_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_32aa48f7985d_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_49a99a0ad809_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_709027a5c560_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_7f84f21d24af_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_c0da46e89a3c_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_ce8d135c4e6d_states.xml
server/data-view/dfdata/xml-files/object/animation/states/imported_model_ddb856475a16_states.xml
server/data-view/dfdata/xml-files/server/resource/r_quest monster mob_612c0a47eaab453e.xml
server/data-view/dfdata/xml-files/server/resource/r_quest monster mob_a46c510b64d54e61.xml
server/data-view/dfdata/xml-files/server/resource/r_quest monster mob_cc7784cafd324591.xml
server/data-view/dfdata/xml-files/server/resource/r_quest monster mob_df1ed110e550442b.xml
server/data-view/dfdata/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_612c0a47eaab453e.xml
server/data-view/dfdata/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_a46c510b64d54e61.xml
server/data-view/dfdata/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_cc7784cafd324591.xml
server/data-view/dfdata/xml-files/server/resourcecontainers/monster inventory/inv_quest monster mob_df1ed110e550442b.xml
server/data-view/dfdata/xml-files/server/specialeffect/specialeffects.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_04ab98582057c8fea156.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_06eaac96906fa000903e.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_0e3460336553f9606bab.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_1744ea02a4d74c05093f.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_181bc099c882c5341d5c.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_378a74332f00f957b407.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_391fd59d586bf9ed2456.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_41d6188801992679ee09.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_4441ffb1b3cfef4fcade.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_4b96bcd94073842ce13a.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_4c1e5ca182b3889fd122.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_6343ca96ae8299be1cfd.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_6551549582aed11b4e81.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_708ca5b6bd874b044d01.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_77bde50aa84b4ad08e20.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_994e25626f4fcb6b24e5.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_9deca353eacb3a2ebc6b.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_9e21deb819f03af1e8b8.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_9e306afeebe775b429da.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_ac700421a1ab23a277ce.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_b1ad43fbb1a634d4ab38.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_b40a164f083129280051.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_c989e859598578cf3886.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_cd15878b26d84a8bfa15.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_d17fa784408155b063b9.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_ea621e26a15a3f16fc3a.xml
server/data-view/dfdata/xml-files/server/vendor/vendors/wb_vendor_eca034ef36753773a87e.xml
server/data-view/dfdata/xml-files/zones/dynamic_objects_bindstones.xml
server/data-view/dfdata/xml-files/zones/dynamic_objects_effects.xml
server/data-view/dfdata/xml-files/zones/dynamic_objects_guardtowers.xml
server/data-view/dfdata/xml-files/zones/dynamic_objects_spawnpoints.xml
server/data-view/dfdata/xml-files/zones/dynamic_objects_vendors.xml
Internal path SHA256 029de634985c565ff15ab26d53e9cf920dd7eda609cca10eebb3357eb357ffa9
Internal path SHA256 6ba499a39780be42c601899aaa99cd294edaf746f1b60b5622ba2bca6b6e77a8
Internal path SHA256 1d51015811991499113e981d6c69e3d09c6fa1dd34e7b89e80d5f8cdb9118ffb
Internal path SHA256 279fe420a081c90ca52b725eec20e15e76deaf6fbe08fd183e5ab455e18a2ca3
server/data-view/dfdata/xml/imported/imported_model_0635db42ad64.xml
server/data-view/dfdata/xml/imported/imported_model_0b9b9ee3e37e.xml
server/data-view/dfdata/xml/imported/imported_model_0d2ffc6d04eb.xml
server/data-view/dfdata/xml/imported/imported_model_32aa48f7985d.xml
server/data-view/dfdata/xml/imported/imported_model_49a99a0ad809.xml
server/data-view/dfdata/xml/imported/imported_model_709027a5c560.xml
server/data-view/dfdata/xml/imported/imported_model_7f84f21d24af.xml
server/data-view/dfdata/xml/imported/imported_model_c0da46e89a3c.xml
server/data-view/dfdata/xml/imported/imported_model_ce8d135c4e6d.xml
server/data-view/dfdata/xml/imported/imported_model_ddb856475a16.xml
server/data-view/dfdata/xml/imported_model_0635db42ad64.xml
server/data-view/dfdata/xml/imported_model_0b9b9ee3e37e.xml
server/data-view/dfdata/xml/imported_model_0d2ffc6d04eb.xml
server/data-view/dfdata/xml/imported_model_32aa48f7985d.xml
server/data-view/dfdata/xml/imported_model_49a99a0ad809.xml
server/data-view/dfdata/xml/imported_model_709027a5c560.xml
server/data-view/dfdata/xml/imported_model_7f84f21d24af.xml
server/data-view/dfdata/xml/imported_model_c0da46e89a3c.xml
server/data-view/dfdata/xml/imported_model_ce8d135c4e6d.xml
server/data-view/dfdata/xml/imported_model_ddb856475a16.xml
~~~

## Intentional changes under review

The standalone launcher replaces the historical bootstrap scripts and the privileged guard. The previous splash and GIF overlay programs are excluded. The replacement title artwork changes only the dedicated Agon loading volume. Its original SHA-256 is 1b3a4a31ccc1241c8fae2d029f2db8dd5b1c63aff5ea9c98639e3374565073e6. The first replacement render produced a36472a4a870faa61cd3bb6bcee36ac9fe18fe6becf274d9293a804b69e3f9b0.

The frontend overlay changes login, character ownership, access levels and the playback instance check. RC5 enables chat commands. In installed tests at 0, 300 and 600 ms added RTT, the frontend accepted !gm online from level 15 and denied it at level zero. The kick guard has a separate authorization test. No live kick was attempted. Exact cutoff parity is unproven.

## Runtime comparison

The host uses the private server profile. The two reference scripts contain 24 and 89 distinct literal JVM property names respectively. All 24 wrapper names are present. The following are the material differences and outstanding checks from the name comparison. Conditional argument values still require review.

* Collision and navmesh overlays are off, consistent with the wrapper. The actor collision table and data overlay are local. The runtime/dungeon-geometry directory holds 15,053 files (2,122,552,430 bytes) for worldEdit.dungeonGeometry. The original private directory is never linked.
* Normal ocean only. The ocean override file, pirate state and tester tools are omitted to exclude later content and local operator state. World clock, parry, city rights, recall and terrain revision use local state. No terrain patch authentication manifest has been shipped.
* Knockdown lasts 300 seconds with release after three seconds. The frontend uses client clock timing. Receiver normalization and no ping during authentication are enabled. Combat and AI overrides apply across nodes. ArrowReplay and CastMotion require the renamed instance identifier. The compiler checks the complete class against the original with that one constant replaced.
* Account access uses SQLite and the pipe. No password file, native account screen, tester tokens or ledger, GM spawn key, web browser endpoint or privileged client patch root. The launcher checks the installed manifest. The host regenerates an empty allow file and an enforced 35-entry deny file in run/config.
* No voice binding, voice port, voice state, sample collection, console trace, disc diagnostics or historical stack identifier. The host writes its own runtime logs.
* Chat commands are enabled. The frontend checks GM authorization before accepting privileged requests. Creation timeout is zero. Map sharing, extensions and city rights use local state files map_sharing.properties, skill_extensions.properties and clan_build_ranks.properties. The unclaimed territory and Ubelenfau options are enabled. Startup checks do not exercise every in-world rule.

### Player contact and display changes

The frontend, RayContact and LocalRayContact must be installed together. The client uses a Java string concatenation recipe, and the server uses a string literal. The compiler comparison replaces the pinned old prefix with the new prefix and checks all other bytes. Rebuilding only one side would disconnect contact reports from their handler. Two client classes and five server overlay classes also have display strings replaced by tools/labels.py. No encrypted content is modified by this tool.


## Instance selection

World.cs sets dfhost.df64instance to roa. Run tests/InstanceProof.java with the installed overlay first, followed by server-classes and test1048.jar on the classpath. Pass an empty writable directory as the first argument. The test initializes classes with the private profile, game node and playback properties used by the host.

| Class | Selector | Required result |
| --- | --- | --- |
| dfhost.services.ArrowReplay | roa | ENABLED true |
| dfhost.cluster.RayContact | roa | ENABLED true |
| dfhost.services.CastMotion | roa | MOB_SMOOTH true |
| dfhost.frontend.FrontendHost | roa | PLAYER_PLAYBACK, MOB_SMOOTH and MOB_PLAYBACK true |
| DfPlinko | roa and game node | registered true |
| DfDiscordChat | removed | inert, no relay fields |

The final class has no gameplay switch. Its external relay is intentionally disabled. The chat interface omits GIF search and uses local text only. The radio remains opt-in.

## RC6 native startup investigation

The cutoff client and RC6 use identical darkfall.exe (SHA-256 4d570475d7d7349ed71c74740743df546518c6441272d41c6f2282dc1a46e673) and sfmiddleware.dll (SHA-256 4f85d6cfc5d5f8554040f81ee18f685b2248f49a854994ede247edd223df433a). The latter already contains FrameWatchdog, CrashReport, Shader cache warmer and Preloading effects. The executable uses PE subsystem 3. The launcher now sets CreateNoWindow and pipes standard output and error to client/logs/game.log.

No literal Send Report label was found in the middleware's ASCII or UTF-16 strings. The crash dialog has not been triggered in RC6. No change was made to the native crash UI. A string check alone cannot establish whether a localized or dynamically assembled action is present.
