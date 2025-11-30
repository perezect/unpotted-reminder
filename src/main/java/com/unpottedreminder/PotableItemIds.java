/*
 * Copyright (c) 2022, Adam <Adam@sigterm.info>
 * Copyright (c) 2022, Ankou <https://github.com/AnkouOSRS>
 * Copyright (c) 2025, perezect <https://github.com/perezect>
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 * 1. Redistributions of source code must retain the above copyright notice, this
 *    list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright notice,
 *    this list of conditions and the following disclaimer in the documentation
 *    and/or other materials provided with the distribution.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS" AND
 * ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED
 * WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE
 * DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR
 * ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES
 * (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES;
 * LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND
 * ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package com.unpottedreminder;

import com.google.common.collect.ImmutableSet;

import java.util.Hashtable;
import java.util.Map;
import java.util.Set;

import net.runelite.api.gameval.VarbitID;
import net.runelite.api.gameval.ItemID;
import net.runelite.client.plugins.itemstats.RangeStatBoost;

public class PotableItemIds
{
    // TODO: Add support for other overloads?
    public static final Set<Integer> HYBRID_POTIONS = ImmutableSet.of(
        ItemID.TOA_SUPPLY_STATS_2, ItemID.TOA_SUPPLY_STATS_1,
        ItemID.RAIDS_VIAL_OVERLOAD_STRONG_4, ItemID.RAIDS_VIAL_OVERLOAD_STRONG_3, ItemID.RAIDS_VIAL_OVERLOAD_STRONG_2, ItemID.RAIDS_VIAL_OVERLOAD_STRONG_1,
        ItemID.NZONE4DOSEOVERLOADPOTION, ItemID.NZONE3DOSEOVERLOADPOTION, ItemID.NZONE2DOSEOVERLOADPOTION, ItemID.NZONE1DOSEOVERLOADPOTION
    );

    public static final Set<Integer> ATTACK_POTIONS = ImmutableSet.of(
        ItemID._4DOSECOMBAT, ItemID._3DOSECOMBAT,ItemID._2DOSECOMBAT,ItemID._1DOSECOMBAT,
        ItemID._4DOSE2COMBAT, ItemID._3DOSE2COMBAT, ItemID._2DOSE2COMBAT, ItemID._1DOSE2COMBAT,
        ItemID._4DOSEDIVINECOMBAT, ItemID._3DOSEDIVINECOMBAT, ItemID._2DOSEDIVINECOMBAT, ItemID._1DOSEDIVINECOMBAT,
        ItemID._4DOSE1ATTACK, ItemID._3DOSE1ATTACK,ItemID._2DOSE1ATTACK,ItemID._1DOSE1ATTACK,
        ItemID._4DOSE2ATTACK, ItemID._3DOSE2ATTACK,ItemID._2DOSE2ATTACK,ItemID._1DOSE2ATTACK,
        ItemID._4DOSEDIVINEATTACK, ItemID._3DOSEDIVINEATTACK, ItemID._2DOSEDIVINEATTACK, ItemID._1DOSEDIVINEATTACK,
        ItemID._4DOSEMOONLIGHTPOTION, ItemID._3DOSEMOONLIGHTPOTION, ItemID._2DOSEMOONLIGHTPOTION, ItemID._1DOSEMOONLIGHTPOTION
    );

    public static final Set<Integer> STRENGTH_POTIONS = ImmutableSet.of(
        ItemID._4DOSECOMBAT, ItemID._3DOSECOMBAT,ItemID._2DOSECOMBAT,ItemID._1DOSECOMBAT,
        ItemID._4DOSE2COMBAT, ItemID._3DOSE2COMBAT, ItemID._2DOSE2COMBAT, ItemID._1DOSE2COMBAT,
        ItemID._4DOSEDIVINECOMBAT, ItemID._3DOSEDIVINECOMBAT, ItemID._2DOSEDIVINECOMBAT, ItemID._1DOSEDIVINECOMBAT,
        ItemID.STRENGTH4, ItemID._3DOSE1STRENGTH,ItemID._2DOSE1STRENGTH,ItemID._1DOSE1STRENGTH,
        ItemID._4DOSE2STRENGTH, ItemID._3DOSE2STRENGTH, ItemID._2DOSE2STRENGTH, ItemID._1DOSE2STRENGTH,
        ItemID._4DOSEDIVINESTRENGTH, ItemID._3DOSEDIVINESTRENGTH, ItemID._2DOSEDIVINESTRENGTH, ItemID._1DOSEDIVINESTRENGTH,
        ItemID._4DOSEMOONLIGHTPOTION, ItemID._3DOSEMOONLIGHTPOTION, ItemID._2DOSEMOONLIGHTPOTION, ItemID._1DOSEMOONLIGHTPOTION
    );

    public static final Set<Integer> MELEE_POTIONS = ImmutableSet.<Integer>builder()
        .addAll(ATTACK_POTIONS)
        .addAll(STRENGTH_POTIONS)
        .build();

    public static final Set<Integer> MAGIC_POTIONS = ImmutableSet.of(
        ItemID._4DOSE1MAGIC, ItemID._3DOSE1MAGIC, ItemID._2DOSE1MAGIC, ItemID._1DOSE1MAGIC,
        ItemID._4DOSEBATTLEMAGE, ItemID._3DOSEBATTLEMAGE, ItemID._2DOSEBATTLEMAGE, ItemID._1DOSEBATTLEMAGE,
        ItemID._4DOSEDIVINEMAGIC, ItemID._3DOSEDIVINEMAGIC, ItemID._2DOSEDIVINEMAGIC, ItemID._1DOSEDIVINEMAGIC,
        ItemID._4DOSEDIVINEBATTLEMAGE, ItemID._3DOSEDIVINEBATTLEMAGE, ItemID._2DOSEDIVINEBATTLEMAGE, ItemID._1DOSEDIVINEBATTLEMAGE,
        ItemID._4DOSEANCIENTBREW, ItemID._3DOSEANCIENTBREW, ItemID._2DOSEANCIENTBREW, ItemID._1DOSEANCIENTBREW,
        ItemID._4DOSEFORGOTTENBREW, ItemID._3DOSEFORGOTTENBREW, ItemID._2DOSEFORGOTTENBREW, ItemID._1DOSEFORGOTTENBREW
    );

    public static final Set<Integer> RANGED_POTIONS = ImmutableSet.of(
        ItemID._4DOSERANGERSPOTION, ItemID._3DOSERANGERSPOTION, ItemID._2DOSERANGERSPOTION, ItemID._1DOSERANGERSPOTION,
        ItemID._4DOSEDIVINERANGE, ItemID._3DOSEDIVINERANGE, ItemID._2DOSEDIVINERANGE, ItemID._1DOSEDIVINERANGE,
        ItemID._4DOSEBASTION, ItemID._3DOSEBASTION, ItemID._2DOSEBASTION, ItemID._1DOSEBASTION,
        ItemID._4DOSEDIVINEBASTION, ItemID._3DOSEDIVINEBASTION, ItemID._2DOSEDIVINEBASTION, ItemID._1DOSEDIVINEBASTION,
        ItemID._4DOSEARMADYLBREW, ItemID._3DOSEARMADYLBREW, ItemID._2DOSEARMADYLBREW, ItemID._1DOSEARMADYLBREW
    );

    // Check against the current divine potion
    public static final Map<Integer, Set<Integer>> DIVINE_LOOKUP = Map.of(
        VarbitID.DIVINEATTACK_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINEATTACK, ItemID._3DOSEDIVINEATTACK, ItemID._2DOSEDIVINEATTACK, ItemID._1DOSEDIVINEATTACK
        ),
        VarbitID.DIVINESTRENGTH_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINESTRENGTH, ItemID._3DOSEDIVINESTRENGTH, ItemID._2DOSEDIVINESTRENGTH, ItemID._1DOSEDIVINESTRENGTH
        ),
        VarbitID.DIVINECOMBAT_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINECOMBAT, ItemID._3DOSEDIVINECOMBAT, ItemID._2DOSEDIVINECOMBAT, ItemID._1DOSEDIVINECOMBAT
        ),
        VarbitID.DIVINERANGE_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINERANGE, ItemID._3DOSEDIVINERANGE, ItemID._2DOSEDIVINERANGE, ItemID._1DOSEDIVINERANGE
        ),
        VarbitID.DIVINEBASTION_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINEBASTION, ItemID._3DOSEDIVINEBASTION, ItemID._2DOSEDIVINEBASTION, ItemID._1DOSEDIVINEBASTION
        ),
        VarbitID.DIVINEMAGIC_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINEMAGIC, ItemID._3DOSEDIVINEMAGIC, ItemID._2DOSEDIVINEMAGIC, ItemID._1DOSEDIVINEMAGIC
        ),
        VarbitID.DIVINEBATTLEMAGE_POTION_TIME, ImmutableSet.of(
            ItemID._4DOSEDIVINEBASTION, ItemID._3DOSEDIVINEBASTION, ItemID._2DOSEDIVINEBASTION, ItemID._1DOSEDIVINEBASTION
        )
    );


    // Include hybrid potions to check against when hybrid mode is disabled
    public static final Set<Integer> ATTACK_POTIONS_WITH_HYBRIDS = ImmutableSet.<Integer>builder()
        .addAll(ATTACK_POTIONS)
        .addAll(HYBRID_POTIONS)
        .build();

    public static final Set<Integer> STRENGTH_POTIONS_WITH_HYBRIDS = ImmutableSet.<Integer>builder()
        .addAll(STRENGTH_POTIONS)
        .addAll(HYBRID_POTIONS)
        .build();

    public static final Set<Integer> MELEE_POTIONS_WITH_HYBRIDS = ImmutableSet.<Integer>builder()
        .addAll(MELEE_POTIONS)
        .addAll(HYBRID_POTIONS)
        .build();

    public static final Set<Integer> MAGIC_POTIONS_WITH_HYBRIDS = ImmutableSet.<Integer>builder()
        .addAll(MAGIC_POTIONS)
        .addAll(HYBRID_POTIONS)
        .build();

    public static final Set<Integer> RANGED_POTIONS_WITH_HYBRIDS = ImmutableSet.<Integer>builder()
        .addAll(RANGED_POTIONS)
        .addAll(HYBRID_POTIONS)
        .build();
}