package fuzs.enchantinginfuser.common.data.tags;

import fuzs.enchantinginfuser.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;

public class BuiltInEnchantmentTagsProvider extends AbstractTagsProvider<Enchantment> {

    public BuiltInEnchantmentTagsProvider(DataProviderContext context) {
        super(Registries.ENCHANTMENT, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.Enchantments.IN_ENCHANTING_INFUSER_ENCHANTMENT_TAG)
                .addTag(EnchantmentTags.IN_ENCHANTING_TABLE, EnchantmentTags.TREASURE)
                .removeTag(EnchantmentTags.CURSE);
        this.tag(ModTags.Enchantments.IN_ADVANCED_ENCHANTING_INFUSER_ENCHANTMENT_TAG)
                .addTag(EnchantmentTags.IN_ENCHANTING_TABLE, EnchantmentTags.TREASURE)
                .removeTag(EnchantmentTags.CURSE);
    }
}
