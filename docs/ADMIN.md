# Server commands

Start the account server, open Accounts, select the account and set its level to 15 for GM. Apply the level change and reconnect. Use 0 for players, 1 for support and 16 only for administrators. In the host app use the Level action after selecting the player. The launcher account database controls access. Editing the runtime mirror is not a supported way to grant access.

## Frontend chat

| Command | Minimum | Effect |
|---|---:|---|
| `!gm online` | 15 | Report online players |
| `!gm kick 50001` | 15 | Disconnect the matching lower-level player by character ID (50000 through 1048575). Self-kicks are rejected. |

## Game chat

Use /gmhelp to check the staff commands enabled for your account. Module registrations depend on profile and installed services. Legacy rows document removed commands. Their old syntax is included for identifying obsolete macros.

| Command and arguments | Minimum | Effect | Module |
|---|---:|---|---|
| `/gmhelp [command]` | 1 | lists the staff chat commands you may use | DfChatCommands |
| `/attributes [<value\|max\|min> [First Last]] \| show [First Last]` | 15 | sets or shows ALL seven attributes in one go (GM) | DfChatCommands |
| `/give <item[:qty]> <First Last> [--all]` | 15 | create an item in another player's backpack | DfChatCommands |
| `/gmunstuck <First Last>` | 1 | unstick another player (a player's own is /unstuck) | DfChatCommands |
| `/gmcitybuild rank <rank> clan <Clan Name>` | 15 | staff tool: set ANOTHER clan's city building rule (clan players use /citybuild) | DfChatCommands |
| `/partykick <First Last>` | 0 | remove a member from your party (party leader) | DfChatCommands |
| `/partyleader [First Last]` | 0 | show the party leader / make another member the leader (party leader) | DfChatCommands |
| `/spawninfo [metres] [all]` | 15 | spawnpoints near you: state and why nothing spawns (GM) | DfChatCommands |
| `/testertoken [First Last]` | 15 | give a Tester's Token to an online player / show the token state (GM) | DfChatCommands |
| `/citybuild [rank <rank> [clan <Clan Name>]]` | 0 | clan leaders: who in the clan may build in the city (players) | DfChatCommands |
| `/unstuck` | 0 | get out of a below-the-world or stuck spot (players; /stuck is the game's own) | DfChatCommands |
| `/enhance open \| select ITEM \| roll TOKEN STEPS` | 0 | Enhance a carried Bluetail figurine | DfEnhancement |
| `/experience [state\|inspect\|buy\|unlock] [target] [points]` | 0 | Character progression | DfExperience |
| `/loot preview ITEM_GUID \| roll TOKEN` | 0 | native case opener | DfLootBoxes |
| `/mountability 1 \| 2 \| 3` | 0 | Activate an unlocked mount ability | DfMountAbilities (removed) |
| `/ocean [hello \| clearships [radius] \| weather calm\|rain\|storm\|auto\|0..1\|file]` | 0 | this server's ocean (normal = flat, modern = real waves); GM: !ocean clearships, !ocean weather | DfOcean |
| `/pirates [status \| spawn [here] \| disable \| hull <percent> \| killcrew \| killcaptain \| board \| timeout \| sink \| clear \| reload]` | 15 | pirate ships: status and GM test controls | DfPirateShips |
| `/plinko play \| blackjack \| roulette \| hotfire \| dice \| poker \| close` | 0 | open Herbert's gaming tables | DfPlinko (removed) |
| `/pokerui native table messages` | 0 | Herbert's Hold'em table transport | DfPlinko (removed) |
| `/wallet balance \| deposit ITEM \| withdraw AMOUNT` | 0 | personal global gold wallet | DfRoa64Wallet |
| `/shipwright apply TOKEN CATEGORY FINISH SEQUENCE` | 0 | dockside ship finishes | DfShipwright (removed) |
| `/slayer_mastery_buy MASTERY` | 0 | learn a mastery at Aero | DfSlayer |
| `/mastery_swap MASTERY` | 0 | activate a learned mastery | DfSlayer |
| `/mastery_rank PATH SLOT RANK` | 0 | choose an unlocked mastery rank | DfSlayer |
| `/slayer_guide_start` | 0 | start the Slayer introduction | DfSlayer |
| `/slayer_guide_path PATH` | 0 | choose a Slayer guide path | DfSlayer |
| `/slayer_guide_lesson` | 0 | finish the Slayer introduction | DfSlayer |
| `/town [list\|accept\|claim\|track\|abandon] [task]` | 0 | Sanguine town projects | DfTownProjects |
| `/worldclock sync` | 0 | Synchronize the world clock | DfWorldClockSync |
| `/world help \| mark NAME \| portal NAME FROM TO \| spawn NAME SECONDS RESOURCE \| list \| delete KIND NAME` | 15 | admin-only persistent portal and land/flying-monster editing | DfWorldEditor |
| `/destroybatch TOKEN CONTAINER INVENTORY TYPE COUNT HASH` | 0 | confirmed matching-item destruction | DfBatchDestroy |
| `/movebatch TOKEN SOURCE INVENTORY TARGET INVENTORY TYPE COUNT HASH` | 0 | matching-item storage transfer | DfBatchMove |
| `/instrument note ID NOTE \| anim STATE` | 0 | play an equipped instrument | DfInstruments |
| `/workbench summon` | 0 | summon your equipped portable workbench | DfPortableWorkbench |
| `/scratch reveal TOKEN \| buy TOKEN TIER SEQUENCE` | 0 | native Agon Scratch-Off | DfScratchTickets |
| `/ext [list \| set <skill> <extension> \| clear <skill>]` | 0 | skill extensions: your picks (the Skill Extensions window, key K) | DfSkillExt |
| `/smite` | 15 | Kill the monster under your crosshair. | DfSmite |
| `/smite_all` | 15 | Kill monsters within 20 metres. | DfSmite |
| `/heal` | 15 | Restore your health, stamina and mana to full. | DfSmite |
| `/guitar_01` through `/guitar_04` | 0 | Play the selected guitar animation | DfGuitarEmote (removed) |

## Stock command registrations

These are internal command IDs. Some originate in the client UI or a protocol message and may have no typed alias. Stock levels come from SFPlayerAccessLevelType. Policy shows the DfCommandLevels default where defined. Support is 1, GM is 15 and Admin is 16. DfAccessGate checks the operation code, using GM for unmapped GM operations and Admin for non-revive administrative actions. A command_levels.txt override or additional runtime checks can change access. The last column identifies the registration in src/server/stock.

| ID | Stock | Policy | Parameters | Description | Source |
|---|---:|---|---|---|---|
| `msg` | 0 |  | firstname, surname, text | echoes a message to a specific player | akg L76 |
| `say` | 0 |  | text | echoes a message to other players in the vicinity | akg L77 |
| `say_gm` | 2 |  | text | echoes a message to all online GMs | akg L78 |
| `say_mgm` | 15 |  | text | echoes a message to all online Master GMs | akg L79 |
| `say_admin` | 16 |  | text | echoes a message to all online Admins | akg L80 |
| `say_clan` | 0 |  | text | echoes a message to other players in the players clan | akg L81 |
| `say_clan_officers` | 0 |  | text | echoes a message to officers in the players clan | akg L82 |
| `say_party` | 0 |  | text | echoes a message to other players in the players party | akg L83 |
| `say_global` | 6 |  | text | echoes a message to all other players | akg L84 |
| `say_node` | 16 |  | node, text | echoes a message to all other players on a specific server node | akg L85 |
| `gm_help` | 0 |  | text | sends a help request to all online GMs | akg L86 |
| `gm_report` | 0 |  | text | sends an abuse or bug report to all online GMs | akg L87 |
| `ignore` | 0 |  | nick, reason, [type] | adds a nick to your ignore list | akg L88 |
| `unignore` | 0 |  | nick | removes a nick from your ignore list | akg L89 |
| `ignorelist` | 0 |  |  | displays your ignore list | akg L90 |
| `annotation_add` | 0 |  | text | adds an annotation at your current position | akg L91 |
| `annotation_remove` | 0 |  | id | removes an annotation | akg L92 |
| `annotation_list` | 0 |  |  | lists your annotations | akg L93 |
| `team` | 16 |  | teamcommandtype, [param_value1], [param_value2] | performs a specified operation in the teammanager on the server | akg L94 |
| `say_race` | 0 |  | text | echoes a message to all other members of your race | akg L95 |
| `say_alliance` | 0 |  | text | echoes a message to all other members of your racial alliance | akg L96 |
| `say_clan_alliance` | 0 |  | text | echoes a message to all the members of all clans where both your clan and the other clan considers each other allies. | akg L97 |
| `say_trade` | 0 |  | text | echoes a trade message to all other members of your racial alliance | akg L98 |
| `tell` | 0 |  | firstname, surname, text | echoes a message to a specific player | akg L99 |
| `clan` | 0 |  | text | echoes a message to other players in the players clan | akg L100 |
| `officers` | 0 |  | text | echoes a message to officers in the players clan | akg L101 |
| `party` | 0 |  | text | echoes a message to other players in the players party | akg L102 |
| `race` | 0 |  | text | echoes a message to all other members of your race | akg L103 |
| `alliance` | 0 |  | text | echoes a message to all other members of your racial alliance | akg L104 |
| `calliance` | 0 |  | text | echoes a message to all the members of all clans where both your clan and the other clan considers each other allies. | akg L105 |
| `trade` | 0 |  | text | echoes a trade message to all other members of your racial alliance | akg L106 |
| `roll` | 0 |  | [d_number] | performs a simple dice roll and displays the results | akg L107 |
| `roll_clan` | 0 |  | [d_number] | performs a dice roll and displays the results to all clan members | akg L108 |
| `roll_party` | 0 |  | [d_number] | performs a dice roll and displays the results to all party members | akg L109 |
| `spamchat` | 16 |  | message | spamchat | akg L110 |
| `say_chaos` | 0 |  | text | echoes a message to the reds chaos chat channel | akg L112 |
| `attribute_set` | 2 |  | attribute_name, attribute_value | sets the value of the specified attribute | cnr L136 |
| `attribute_set_for_player` | 15 |  | attribute_name, attribute_value, player_name | sets the value of the specified attribute for a player | cnr L137 |
| `attribute_add` | 16 |  | attribute_name, attribute_value, [send_to_self] | adds the specified attribute | cnr L138 |
| `attribute_add_full_blocking` | 16 |  | attribute_name, [send_to_self] | adds an attributeblockingmodifier with full blocking to the specified attribute | cnr L139 |
| `attribute_print_effective_value` | 16 |  | attribute_name | prints the effective value of the specified attribute | cnr L140 |
| `attribute_print_value` | 16 |  | attribute_name, [send_to_self] | prints the value of the specified attribute | cnr L141 |
| `attribute_remove_full_blocking` | 16 |  | attribute_name, [send_to_self] | removes the attributeblockingmodifier with full blocking from the specified attribute | cnr L142 |
| `attribute_set_max` | 16 |  | attribute_name, [send_to_self] | sets the value of the specified attribute to its max value | cnr L143 |
| `attribute_set_min` | 16 |  | attribute_name, [send_to_self] | sets the value of the specified attribute to its min value | cnr L144 |
| `attribute_set_vitalstats` | 16 | GM | attribute_value, [send_to_self] | sets the value of all the vitalstats attributes | cnr L145 |
| `attribute_set_vitalstats_max` | 16 | GM | [send_to_self] | sets the value of all the vitalstats attributes to their max value | cnr L146 |
| `item_attribute_print_value` | 16 |  | item_guid, attribute_name | prints the value of the specified attribute for a specified item | cnr L147 |
| `item_attribute_set` | 16 |  | item_guid, attribute_name, attribute_value | sets the value of the specified attribute for a specified item | cnr L148 |
| `modifier_add_fixed` | 16 |  | attribute_name, duration, [send_to_self] | adds a fixed modifier to the specified attribute | cnr L149 |
| `modifier_add_fixed_and_permanent` | 16 |  | attribute_name, duration, [send_to_self] | adds a fixed modifier to the specified attribute which is converted into a permanent modification on timeout | cnr L150 |
| `modifier_add_tickable` | 16 |  | attribute_name, duration, [send_to_self] | adds a tickable modifier to the specified attribute | cnr L151 |
| `modifier_add_tickable_and_permanent` | 16 |  | attribute_name, duration, [send_to_self] | adds a tickable modifier to the specified attribute which is converted into a permanent modification on timeout | cnr L152 |
| `subscription_dump_state` | 16 |  |  | dumps all subscription state to server logs | dhh L89 |
| `subscription_print_ignored_update_propertyids` | 16 |  | [subscriber_nodeid] | prints the propertyname of all the ignored properties for all the subscriptions for a specified subscriber | dhh L90 |
| `subscription_print_stateobject` | 16 |  | object_guid | prints the content of the stateobject for a specified object | dhh L91 |
| `subscription_print_subscriber` | 16 |  | [subscriber_nodeid] | prints the content of a specified subscriber | dhh L92 |
| `subscription_print_subscription` | 16 |  | object_guid, [subscriber_nodeid] | prints the content of a subscription object for a subscriber | dhh L93 |
| `subscription_print_subscriptions_not_yet_created` | 16 |  | [subscriber_nodeid] | prints the content of all the subscriptions for a subscriber where the state is not CREATED | dhh L94 |
| `subscription_print_suppressed_update_propertyids` | 16 |  |  | prints the propertyname of all the properties where its updates are being suppressed for all the stateobjects | dhh L95 |
| `create_crafting_enchanting_ingredients` | 16 |  | skill_name, resource_name | creates the crafting ingredients for a specified resource using a specified craftingenchanting skill | dra L168 |
| `create_crafting_ingredients` | 16 |  | resource_name | creates the crafting ingredients for a specified resource | dra L169 |
| `create_teleport_rune_at_position` | 16 |  | position | creates a teleport rune with a specified position | dra L170 |
| `create_teleport_rune_for_tile` | 16 |  | tile_name | creates a teleport rune with the predefined position for a specified tile | dra L171 |
| `create_thaumaturgy_ingredients` | 16 |  | recipe_name | creates the ingredients needed to test a specified thaumaturgy recipe | dra L172 |
| `equip` | 2 |  | equipment_list | creates a specified set of equipment for a player | dra L173 |
| `equip_bank` | 15 |  | equipment_list | creates a specified set of equipment for a bank | dra L174 |
| `equip_bank_container` | 15 |  | equipment_list | creates a specified set of equipment put in a container for a bank | dra L175 |
| `equip_clanvault` | 16 |  | equipment_list | creates a specified set of equipment for a clan | dra L176 |
| `equip_clanvault_container` | 16 |  | equipment_list | creates a specified set of equipment put in a container for a clan | dra L177 |
| `equip_container` | 15 |  | equipment_list | creates a specified set of equipment put in a container for a player | dra L178 |
| `equip_remote` | 16 |  | equipment_list | creates a specified set of equipment for a player where the equipment exists in a remote objectspace | dra L179 |
| `equip_remote_container` | 16 |  | equipment_list | creates a specified set of equipment put in a container for a player where the equipment exists in a remote objectspace | dra L180 |
| `feature_add` | 16 |  | resource_name | adds a specified feature to your player | dra L181 |
| `feature_remove` | 16 |  | resource_name | removes a specified feature from your player | dra L182 |
| `feature_set_haircolor` | 16 |  | hair_color | sets the haircolor of your player | dra L183 |
| `feature_set_skincolor` | 16 |  | skin_color | sets the skincolor of your player | dra L184 |
| `inventory_backpack_clear` | 10 |  |  | removes all the items from the backpack | dra L185 |
| `inventory_clear` | 10 |  |  | removes all the items from the inventory | dra L186 |
| `inventory_dump_client_content` | 16 |  |  | prints the content of the client inventory | dra L187 |
| `inventory_dump_server_content` | 16 |  |  | prints the content of the server inventory | dra L188 |
| `inventory_print_max_weight` | 16 |  |  | prints the max weight of an inventory | dra L189 |
| `inventory_set_item_durability` | 16 |  | resource_name, durability | sets the durability of all items in the backpack that are descendants of the specified resource | dra L190 |
| `inventory_set_max_weight` | 16 |  | max_weight | set the max weight of an inventory | dra L191 |
| `inventory_validate_client_items` | 16 |  |  | validates all the items in a client inventory | dra L192 |
| `paperdoll_container_clear` | 16 |  |  | detaches all the items in the paperdoll container | dra L193 |
| `bindstone_recall` | 0 |  |  | teleports to the bindstone position | hba L561 |
| `house_recall` | 0 |  |  | teleports to the house position | hba L562 |
| `stuck` | 0 |  |  | makes the player unstuck | hba L563 |
| `camera_toggle_unarmed_view` | 6 |  |  | saves the current camera position and rotation | hba L564 |
| `action_commit_suicide` | 16 |  | [send_to_self] | makes either your player or the targeted object commit suicide | hba L565 |
| `action_create_pickup_spawner` | 16 |  |  | creates a pickup spawner | hba L566 |
| `action_dump_engine_data` | 16 |  | [send_to_self] | prints the content of the engine | hba L567 |
| `action_dump_player_session_manager` | 16 |  | [send_to_self] | prints the content of a playersessionmanager on the server | hba L568 |
| `action_gank` | 16 |  | [send_to_self] | ganks either your player or the targeted object | hba L569 |
| `action_kill_external_object` | 16 |  | [send_to_self] | kills either your mount or the targeted object's mount | hba L570 |
| `action_perform_effect` | 16 |  | effect_name, duration, [magnitude], [send_to_self] | performs a specified effect with a specified duration on either your player or the targeted object | hba L571 |
| `action_perform_invulnerability_effect` | 16 |  | [send_to_self] | makes either your player or the targeted object invulnerable for period of time | hba L572 |
| `action_perform_slashing_damage` | 16 |  | [send_to_self] | performs a slashing effect on either your player or the targeted object | hba L573 |
| `action_perform_slashing_effect` | 16 |  | [send_to_self] | make either your player or the targeted object receive a slashing effect | hba L574 |
| `action_revive` | 16 | Support | [send_to_self] | revives either your player or the targeted object | hba L575 |
| `adm_make_game_master` | 16 |  | player_name | sets the access level of a specified player to game master | hba L576 |
| `adm_set_player_access_level` | 16 |  | player_name, access_level_name | sets the access level of a specified player to a specified level | hba L577 |
| `camera_position_restore` | 16 |  |  | sets the current camera position and rotation to the stored position and rotation | hba L578 |
| `camera_position_save` | 16 |  |  | toggles whether or not unarmed weapon mode should use the first or third person camera view. | hba L579 |
| `camera_speed_enable_progressive_update` | 2 |  | config_value | sets whether or not progressive update of the camera speed is enabled | hba L580 |
| `camera_speed_set_fast` | 2 |  | fast_speed | sets the new fast camera speed | hba L581 |
| `camera_speed_set_max` | 2 |  | max_speed | sets the new maximum camera speed | hba L582 |
| `camera_speed_set_normal` | 2 |  | normal_speed | sets the new normal camera speed | hba L583 |
| `camera_speed_set_slow` | 2 |  | slow_speed | sets the new slow camera speed | hba L584 |
| `camera_speed_set_update_delta` | 2 |  | update_delta | sets the new update delta value to use when either increasing or decreasing the camera speed | hba L585 |
| `config_auto_parry` | 16 |  | config_value | sets whether or not to automatically parry all effects that can be parried | hba L586 |
| `config_autostack_new_items` | 16 |  | config_value | sets whether or not to autostack new items created by the equip chatcommands | hba L587 |
| `config_do_decapitate` | 16 |  | config_value | sets whether or not you will be decapitated the next time you are killed | hba L588 |
| `config_do_headbash` | 16 |  | config_value | sets whether or not you will be headbashed the next time you are killed | hba L589 |
| `config_enable_admin_commands_in_standalone` | 16 |  | config_value | sets whether or not admin commands can be used in standalone | hba L590 |
| `config_enable_any_regeneration` | 16 |  | config_value, [send_to_self] | sets whether or not regeneration of any attribute is enabled for an object | hba L591 |
| `config_enable_global_regeneration` | 16 |  | config_value | sets whether or not global regeneration is enabled | hba L592 |
| `config_enable_health_regeneration` | 16 |  | config_value, [send_to_self] | sets whether or not regeneration of health is enabled for an object | hba L593 |
| `config_enable_monsters_enter_gankmode` | 16 |  | config_value | sets whether or not monsters can enter gankmode when they die | hba L594 |
| `config_enable_self_damage_affecting_alignment_suspicious` | 16 |  | config_value | sets whether or not self damage will affect your alignment_suspicious | hba L595 |
| `config_enter_death` | 16 |  | config_value | sets whether or not you will always die and never enter gankmode when you are killed | hba L596 |
| `config_enter_gankmode` | 16 |  | config_value | sets whether or not you will always enter gankmode when you are killed | hba L597 |
| `config_override_charging_timers` | 16 |  | config_value | sets whether or not the performing timer for the enchantment skill should be overrided in order to reduce its length | hba L598 |
| `config_override_enchantment_timer` | 16 |  | config_value | sets whether or not the performing timer for the enchantment skill should be overrided in order to reduce its length | hba L599 |
| `config_override_recall_timers` | 16 |  | config_value | sets whether or not all recall timers for skills should be overrided in order to reduce their length | hba L600 |
| `config_override_restart_blocking_timers` | 16 |  | config_value | sets whether or not all restart blocking timers for skills should be overrided in order to reduce their length | hba L601 |
| `config_override_teleport_timers` | 16 |  | config_value | sets whether or not the performing timers for the teleport skills should be overrided in order to reduce their length | hba L602 |
| `config_perform_effect_convert_to_permanent_modification` | 16 |  | config_value | sets whether or not the value of modifiers created by the action_perform_effect chatcommand should be permanently added to the attribute when the modifiers are removed | hba L603 |
| `config_perform_effect_tick_to_change_value` | 16 |  | config_value | sets whether or not to tick modifiers created by the action_perform_effect chatcommand | hba L604 |
| `config_perform_effect_use_layer_stackable` | 16 |  | config_value | sets whether to put modifiers created by the action_perform_effect chatcommand in layer_stackable or layer_magical_negative/layer_magical_positive | hba L605 |
| `config_skip_invulnerability_after_spawning` | 16 |  | config_value | sets whether or not we should skip making a player invulnerable after spawning | hba L606 |
| `config_print_values` | 16 |  |  | prints the values of all the gamelogic config options | hba L607 |
| `config_target_self` | 16 |  | config_value | sets whether or not you will be the predefined target of skills | hba L608 |
| `config_use_common_weapon_property_values` | 16 |  | config_value | sets whether or not common weapon property values should be used for all melee weapons | hba L609 |
| `config_use_short_corpse_timer` | 16 |  | config_value | sets whether or not a corpse should use the short and not the long timer | hba L610 |
| `config_use_short_gankmode_timer` | 16 |  | config_value | sets whether or not a creature should use the short and not the long gankmode timer | hba L611 |
| `config_visualize_target_harvesting` | 16 |  | config_value | sets whether or not target harvesting should be visualized | hba L612 |
| `change_global_loot_time_interval` | 16 |  | interval | sets the interval time for dropping phat l00t | hba L613 |
| `gm_ban` | 6 | Admin | player_name, duration, message | kicks and bans a specified player | hba L614 |
| `gm_force_recall_of_player` | 8 |  | player_name | forces a recall of a specified player to the current position of the game master | hba L615 |
| `gm_godmode` | 2 | GM | godmode, [player_name] | sets the godmode of either the game master or another specified player | hba L616 |
| `gm_invisibility` | 2 | GM | invisible | sets the invisibility of the game master | hba L617 |
| `gm_trial_account` | 16 |  | player_name, [trial] | queries or sets the trial-account status of a specific player | hba L618 |
| `gm_kick` | 4 |  | player_name, message | kicks a specified player | hba L619 |
| `gm_recall_of_player` | 4 |  | player_name | requests a recall of a specified player to the current position of the game master | hba L620 |
| `gm_reset_camp_flag` | 10 |  | player_name | resets the camp flag for a player so that he respawns at his bindstone | hba L621 |
| `gm_teleport_to_player` | 4 | Support | player_name | teleports the game master to the current position of a specified player | hba L622 |
| `gm_teleport_to_position` | 4 | Support | position | teleports the game master to a specified position | hba L623 |
| `gm_teleport_to_coord` | 4 | Support | coordinate | teleports the game master to a specified coordinate | hba L624 |
| `gm_teleport_to_tile` | 4 | Support | tile_name | teleports the game master to a specified tile | hba L625 |
| `gm_teleport_to_city` | 4 | Support | city_name | teleports the game master to a specified player city | hba L626 |
| `gm_quick_teleport_to_player` | 6 | Support | player_name | teleports the game master to the current position of a specified player | hba L627 |
| `gm_area_message` | 16 | GM | position, radius, message | Sends a system message to all players in an area | hba L628 |
| `gm_quick_teleport_to_position` | 6 | Support | position | teleports the game master to a specified position | hba L629 |
| `gm_quick_teleport_to_coord` | 6 | Support | coordinate | teleports the game master to a specified coordinate | hba L630 |
| `gm_quick_teleport_to_tile` | 6 | Support | tile_name | teleports the game master to a specified tile | hba L631 |
| `gm_quick_teleport_to_city` | 6 | Support | city_name | teleports the game master to a specified player city | hba L632 |
| `gm_jump` | 6 | Support | jump_distance | jumps the game master a specified distance in the looked at direction (Max 1000) | hba L633 |
| `gm_monitor_enable` | 6 |  | monitor_types, character_name | enables anticheat monitoring of a player | hba L634 |
| `gm_monitor_disable` | 6 |  | monitor_types, character_name | disables anticheat monitoring of a player | hba L635 |
| `gm_monitor_list` | 6 |  | [character_name] | list anticheat monitors | hba L636 |
| `gm_player_monitor` | 6 |  | character_name | toggle manual monitoring of a player | hba L637 |
| `gm_player_item_list` | 10 | Support | character_name | show all items belonging to a character | hba L638 |
| `gm_popup_tell` | 2 |  | character_first_name, character_last_name, message | send a popup tell to a player | hba L639 |
| `gm_attach` | 6 |  | character_first_name, character_last_name | attach to a player | hba L640 |
| `gm_player_change_name` | 15 |  | character_first_name, character_last_name | change the name of a player | hba L641 |
| `gm_detach` | 6 |  |  | detach from player | hba L642 |
| `gm_clearitems` | 15 |  | character_first_name, character_last_name | delete all items from a player | hba L643 |
| `gm_set_newbie_protection` | 15 |  | time, character_name | set the remaining newbie protection time for a character | hba L644 |
| `gm_enable_newbie_protection` | 15 |  | character_name | enable newbie protection for a character | hba L645 |
| `gm_disable_newbie_protection` | 15 |  | character_name | disable newbie protection for a character | hba L646 |
| `gm_list_players` | 2 | Support | character_name_substring | list the 10 first player names containing a string | hba L647 |
| `gm_play_monster` | GAME_MASTER_01 |  | resource_name | lets the player control a specified monster | hba L648 |
| `gm_play_monster_no_more` | GAME_MASTER_01 |  |  | stops the playing of the current monster | hba L649 |
| `gm_notify_enable` | 6 |  | player_name | enables notification of on/off-line status for an account/character | hba L650 |
| `gm_notify_disable` | 6 |  | player_name | enables notification of on/off-line status for an account/character | hba L651 |
| `gm_clan_info` | 4 | Support | clan_name | retrieves an overview of a specific clan | hba L652 |
| `gm_clan_members` | 4 | Support | clan_name, [list_size], [start_index] | retrieves information about memebers of a specific clan | hba L653 |
| `gm_clan_relations` | 4 | Support | clan_name | retrieves information about the relationships of a specific clan | hba L654 |
| `gm_clan_holdings` | 4 | Support | clan_name | retrieves information about the holdings of a specific clan | hba L655 |
| `gm_clancity_owner` | 4 | Support | city_name | displays the current owner of a specified clan city/cities | hba L656 |
| `gm_clancity_history` | 4 | Support | city_name | displays a list of all ownership changes for a specified city | hba L657 |
| `gm_clancity_bindstone` | 4 | Support | city_name, [list_size], [start_index] | displays a list of all players currently bound to a clan city's bindstone | hba L658 |
| `gm_player_bindstone` | 4 | Support | player_name | displays the name of the bindstone that a specified player is currently bound to | hba L659 |
| `gm_inventory_query_player` | 4 | Support | player_name, resource_name | determines if a specified resource is currently in a specified player's inventory | hba L660 |
| `gm_inventory_list_player` | 6 | Support | player_name, [inventory_source] | lists the entire contents of a specified player's inventory | hba L661 |
| `gm_inventory_query_clan` | 4 | Support | clan_name, resource_name | determines if a specified resource is currently in a specified clan's vault | hba L662 |
| `gm_inventory_list_clan` | 6 | Support | clan_name | lists the entire contents of a specified clan's vault | hba L663 |
| `gm_seafortress_info` | 4 | Support |  | lists the current clan owners and remaining invulnerability times of all sea-fortresses | hba L664 |
| `set_camp` | 16 |  |  | sets camp for the player | hba L665 |
| `set_player_name` | 16 |  | first_name, last_name | sets the player's first and last name | hba L666 |
| `spawn_corpse` | 16 | GM | resource_name, [equipment_list] | spawns a corpse for a specified creature | hba L667 |
| `spawn_monster` | 16 | GM | resource_name | spawns a specified monster | hba L668 |
| `spawn_monsters` | 16 | GM | resource_name | spawns all monsters under the specified node in the resourcetree | hba L669 |
| `spawn_resource` | 16 | GM | resource_name | spawns a specified resource | hba L670 |
| `spawn_resource_mesh` | 16 | GM | resource_name | spawns the meshobject for a specified resource | hba L671 |
| `spawn_wildlife` | 16 | GM | resource_name | spawns a specified wildlife | hba L672 |
| `specialeffect_dump_all` | 16 |  |  | logs all active specialeffects | hba L673 |
| `specialeffect_set_enable_creation` | 16 |  | config_value | sets whether or not specialeffects should be started on a node | hba L674 |
| `specialeffect_show_access_level_sfx_for_all` | 16 |  | boolean_value | sets whether or not to show the access level specialeffect for all players | hba L675 |
| `specialeffect_start` | 16 |  | specialeffectname | starts a specified specialeffect | hba L676 |
| `specialeffect_start_main` | 16 |  | specialeffectname | starts a specified main specialeffect | hba L677 |
| `specialeffect_toggle_access_level_sfx` | 16 |  |  | toggles the access level specialeffect | hba L678 |
| `transaction_trigger_default_failure` | 16 |  | config_value | sets in what way transactions should be triggered to fail. | hba L679 |
| `transaction_trigger_failure` | 16 |  | config_value | sets whether or not to trigger transactions to fail | hba L680 |
| `xml_attribute_info_harvester` | 16 |  | [write_to_file] | starts the attributeinfoharvester tool | hba L681 |
| `xml_reload_missile_info_list` | 16 |  |  | reloads the missileinfolist.xml | hba L682 |
| `xml_verify_resource` | 16 |  | resource_name | verifies the resourcefiles of all descendants of a specified resource | hba L683 |
| `skill_add_to_player` | 15 |  | skill_name, player_name | adds the specified skill to a player | hlg L161 |
| `skill_set_level_for_player` | 15 |  | skill_name, skill_level, player_name | sets the level of the specified skill | hlg L162 |
| `skill_add` | 2 |  | skill_name, [skill_level] | adds the specified skill | hlg L163 |
| `skill_add_all` | 16 | GM | [skill_level] | adds all the skills the player does not have | hlg L164 |
| `skill_always_fail` | 16 |  | skill_name | configures the specified skill to always fail | hlg L165 |
| `skill_always_fail_all` | 16 |  |  | configures all the skills to always fail | hlg L166 |
| `skill_always_succeed` | 16 |  | skill_name | configures the specified skill to always succeed | hlg L167 |
| `skill_always_succeed_all` | 16 |  |  | configures all the skills to always succeed | hlg L168 |
| `skill_extension_add` | 16 |  | skill_name, skill_extension_name | add the specified skillextension to the specified skill | hlg L169 |
| `skill_extension_print` | 16 |  | skill_name | prints all the skillextensions for the specified skill | hlg L170 |
| `skill_extension_print_available` | 16 |  | skill_name | prints all the available skillextensions for the specified skill | hlg L171 |
| `skill_extension_remove` | 16 |  | skill_name, skill_extension_name | removes the specified skillextension from the specified skill | hlg L172 |
| `skill_print_level` | 16 |  | skill_name | prints the level of the specified skill | hlg L173 |
| `skill_remove_cooldown_timers` | 16 |  |  | removes all the cooldown timers created for the specified skill | hlg L174 |
| `skill_remove_skill_check_rules` | 16 |  |  | removes all the rules set making skills either fail or succeed | hlg L175 |
| `skill_set_level` | 2 |  | skill_name, skill_level | sets the level of the specified skill | hlg L176 |
| `skill_set_level_for_all` | 16 | GM | skill_level | sets the level of all the skills | hlg L177 |
| `skill_set_max_level` | 16 |  | skill_name | sets the level of the specified skill to its max level | hlg L178 |
| `skill_set_min_level` | 16 |  | skill_name | sets the level of the specified skill to its min level | hlg L179 |
| `skill_set_power_group_for_all` | 16 |  | power group | sets the power group and then indirectly the level for all the skills | hlg L180 |
| `skill_set_synchronized_state_change_value` | 16 |  | skill_name, state_change_value | sets the synchronized state change value for a specified skill | hlg L181 |
| `skill_stop_all` | 16 |  |  | stops all the skills currently running | hlg L182 |
| `alignment_print` | 16 |  | [player_name] | prints the value of a player's alignment | kq L155 |
| `alignment_set` | 16 |  | alignment_value, [player_name] | sets the value of a player's alignment | kq L156 |
| `alignment_suspicious_print` | 16 |  | [player_name] | prints a player's alignment_suspicious status | kq L157 |
| `alignment_suspicious_set` | 16 |  | alignment_suspicious_status, [player_name] | sets a player's alignment_suspicious status | kq L158 |
| `alignment_suspicious_permanent_print` | 16 |  | [player_name] | prints a player's alignment_suspicious_permanent status | kq L159 |
| `alignment_suspicious_permanent_set` | 16 |  | alignment_suspicious_permanent_status, [player_name] | sets a player's alignment_suspicious_permanent status | kq L160 |
| `alignment_suspicious_initial_timer_length_print` | 16 |  |  | prints the server-global value alignment_suspicious_initial_timer_length | kq L161 |
| `alignment_suspicious_initial_timer_length_set` | 16 |  | alignment_suspicious_initial_timer_length | sets the server-global value alignment_suspicious_initial_timer_length | kq L162 |
| `alignment_suspicious_timer_length_print` | 16 |  |  | prints the server-global value alignment_suspicious_timer_length | kq L163 |
| `alignment_suspicious_timer_length_set` | 16 |  | alignment_suspicious_timer_length | sets the server-global value alignment_suspicious_timer_length | kq L164 |
| `alignment_suspicious_out_of_area_timer_length_print` | 16 |  |  | prints the server-global value alignment_suspicious_out_of_area_timer_length | kq L165 |
| `alignment_suspicious_out_of_area_timer_length_set` | 16 |  | alignment_suspicious_out_of_area_timer_length | sets the server-global value alignment_suspicious_out_of_area_timer_length | kq L166 |
| `alignment_damage_info_expiration_timer_length_print` | 16 |  |  | prints the server-global value damage_info_expiration_timer_length | kq L167 |
| `alignment_damage_info_expiration_timer_length_set` | 16 |  | damage_info_expiration_timer_length | sets the server-global value damage_info_expiration_timer_length | kq L168 |
| `alignment_in_lawless_area_grace_period_length_print` | 16 |  |  | prints the server-global value in_area_grace_period_timer_length | kq L169 |
| `alignment_in_lawless_area_grace_period_length_set` | 16 |  | in_area_grace_period_timer_length | sets the server-global value in_area_grace_period_timer_length | kq L170 |
| `alignment_action_to_response_delay_timer_length_print` | 16 |  |  | prints the server-global value action_to_response_delay_timer_length | kq L171 |
| `alignment_action_to_response_delay_timer_length_set` | 16 |  | action_to_response_delay_timer_length | sets the server-global value action_to_response_delay_timer_length | kq L172 |
| `alignment_maximum_damage_before_rogue_threshold_print` | 16 |  |  | prints the server-global value maximum_damage_before_rogue_threshold | kq L173 |
| `alignment_maximum_damage_before_rogue_threshold_set` | 16 |  | maximum_damage_before_rogue_threshold | sets the server-global value maximum_damage_before_rogue_threshold | kq L174 |
| `alignment_game_master_rogue_exemption_print` | 16 |  |  | prints the server-global value game_master_rogue_exemption | kq L175 |
| `alignment_game_master_rogue_exemption_set` | 16 |  | game_master_rogue_exemption_status | sets the server-global value game_master_rogue_exemption | kq L176 |
| `alignment_lawless_tile_state_print` | 16 |  | tiles | prints the lawless state of a set of tiles | kq L177 |
| `alignment_lawless_tile_state_set` | 16 |  | tiles, lawless_state | setst the lawless state of a set of tiles | kq L178 |
| `partycreate` | 0 |  |  | create a new party | lod L109 |
| `invite` | 0 |  | first_name, last_name | invites a member specified by his psoguid to the party | lod L110 |
| `party_invite_player_by_psoguid` | 16 |  | target_player_psoguid | invites a member specified by his name to the party | lod L112 |
| `partyleave` | 0 |  |  | leaves the party | lod L114 |
| `partyofferall` | 0 |  |  | Offer all your quests to party members | lod L115 |
| `partyoffer` | 0 |  | quest_name | Offer a quest to the party | lod L116 |
| `waypointremove` | 0 |  |  | removes the party waypoint | lod L117 |
| `waypoint` | 0 |  |  | sets the party waypoint | lod L118 |
| `party_toggle_display` | 0 |  |  | toggle display of party symbols in the world. | lod L119 |
| `setloglevel` | 16 |  |  | sets the minimum log level to process entries for | qc L41 |
| `setproxydebuglevel` | 16 |  |  | sets the proxy debug level | qc L42 |
| `setproxyasserts` | 16 |  |  | toggles proxy assert on error | qc L43 |
| `setloginrequirement` | 16 |  |  | sets the required access level for game log in | qc L44 |
| `disconnectclients` | 16 |  |  | disconnects all non-admin clients | qc L45 |
| `showopenfiles` | 16 |  |  | Lists all open files to log | qc L46 |
| `memorystats` | 16 |  |  | Write memory statistics to log | qc L47 |
| `settimesource` | 16 |  |  | Set time source | qc L48 |
| `settimedriftrate` | 16 |  |  | Set time drift rate | qc L49 |
| `setfilethreadprio` | 16 |  |  | Set file loader thread priority | qc L50 |
| `setmainthreadprio` | 16 |  |  | Set main thread priority | qc L51 |
| `startutils` | 16 |  |  | Start Utils | qc L52 |
| `stoputils` | 16 |  |  | Stop Utils | qc L53 |
