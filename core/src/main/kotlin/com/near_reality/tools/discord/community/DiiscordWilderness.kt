package com.near_reality.tools.discord.community

import com.near_reality.game.world.entity.player.killingBlowHit
import com.near_reality.tools.discord.congratulate
import com.near_reality.tools.discord.itemInventoryImageUrl
import com.near_reality.tools.discord.pity
import com.zenyte.game.item.Item
import com.zenyte.game.item.ItemId
import com.zenyte.game.util.Utils
import com.zenyte.game.world.entity.player.Player
import com.zenyte.game.world.entity.player.action.combat.SpecialAttack
import com.zenyte.game.world.entity.player.privilege.GameMode
import com.zenyte.game.world.region.GlobalAreaManager
import com.zenyte.game.world.region.area.wilderness.WildernessArea
import dev.kord.common.Color
import dev.kord.core.behavior.channel.createEmbed
import kotlinx.coroutines.launch

fun DiscordCommunityBot.onKill(attacker: Player, victim: Player) {

    val attackerName = "**${attacker.name}**"
    val victimName = "**${victim.name}**"
    val lastHit = victim.killingBlowHit
    val killedWeapon = lastHit?.weapon as? Item
    val area = GlobalAreaManager.getArea(victim)
    scope.launch {

        broadcastChannel.run {
            createEmbed {
                title = "$attackerName killed $victimName"
                color = Color(136, 8, 8)
                author {
                    name = "Death"
                    icon = "http://127.0.0.1/discord/death.png"
                }
                if (killedWeapon != null)
                    thumbnail { url = itemInventoryImageUrl(killedWeapon.id) }
                description = buildString {
                    if (lastHit != null) {
                        append(attackerName)
                        append(" hit a ${lastHit.damage} with ")
                        if (killedWeapon != null) {
                            val name = killedWeapon.name
                            append("${Utils.getAOrAn(name)} $name")
                            if (lastHit.isSpecial) {
                                val specialAttack = SpecialAttack.SPECIAL_ATTACKS[killedWeapon.id]
                                if (specialAttack != null) {
                                    append(" using its special attack **${specialAttack.specialAttackName}**")
                                }
                            }
                        }
                        append("!")
                    } else
                        append("Did you just die without getting hit $victimName?")
                    append(congratulate(attacker))
                    append(pity(victim))
                }
                val areaName = area?.name()
                if (areaName != null) {
                    footer {
                        if (area is WildernessArea)
                            icon = "http://127.0.0.1/discord/wilderness.png"
                        text = areaName
                    }
                }
            }
        }
    }
}
