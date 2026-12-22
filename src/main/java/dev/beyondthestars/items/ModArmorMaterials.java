package dev.beyondthestars.items;

import dev.beyondthestars.BeyondTheStarsMod;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvents;

import java.util.Map;

public final class ModArmorMaterials {
    public static final RegistryKey<EquipmentAsset> SPACE_SUIT_ASSET =
            RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, BeyondTheStarsMod.id("space_suit"));

    public static final ArmorMaterial SPACE_SUIT = new ArmorMaterial(
            28,
            Map.of(
                    EquipmentType.BOOTS, 3,
                    EquipmentType.LEGGINGS, 6,
                    EquipmentType.CHESTPLATE, 7,
                    EquipmentType.HELMET, 3,
                    EquipmentType.BODY, 6
            ),
            12,
            SoundEvents.ITEM_ARMOR_EQUIP_IRON,
            2.0f,
            0.05f,
            ItemTags.REPAIRS_IRON_ARMOR,
            SPACE_SUIT_ASSET
    );
}
