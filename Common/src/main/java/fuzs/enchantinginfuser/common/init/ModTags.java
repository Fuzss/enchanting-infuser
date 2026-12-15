package fuzs.enchantinginfuser.common.init;

import fuzs.enchantinginfuser.common.EnchantingInfuser;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModTags {
    public static class Enchantments {
        public static final TagKey<Enchantment> IN_ENCHANTING_INFUSER_ENCHANTMENT_TAG = register(
                "in_enchanting_infuser");
        public static final TagKey<Enchantment> IN_ADVANCED_ENCHANTING_INFUSER_ENCHANTMENT_TAG = register(
                "in_advanced_enchanting_infuser");

        private static TagKey<Enchantment> register(String name) {
            return TagKey.create(Registries.ENCHANTMENT, EnchantingInfuser.id(name));
        }
    }
}
