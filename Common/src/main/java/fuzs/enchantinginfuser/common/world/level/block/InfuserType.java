package fuzs.enchantinginfuser.common.world.level.block;

import com.mojang.serialization.Codec;
import fuzs.enchantinginfuser.common.EnchantingInfuser;
import fuzs.enchantinginfuser.common.config.ServerConfig;
import fuzs.enchantinginfuser.common.init.ModTags;
import fuzs.puzzleslib.common.api.network.v4.codec.ExtraStreamCodecs;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.enchantment.Enchantment;

import java.util.Locale;

public enum InfuserType implements StringRepresentable {
    NORMAL {
        @Override
        public TagKey<Enchantment> getAvailableEnchantments() {
            return ModTags.Enchantments.IN_ENCHANTING_INFUSER_ENCHANTMENT_TAG;
        }

        @Override
        public ServerConfig.InfuserConfig getConfig() {
            return EnchantingInfuser.CONFIG.get(ServerConfig.class).normalInfuser;
        }
    },
    ADVANCED {
        @Override
        public TagKey<Enchantment> getAvailableEnchantments() {
            return ModTags.Enchantments.IN_ADVANCED_ENCHANTING_INFUSER_ENCHANTMENT_TAG;
        }

        @Override
        public ServerConfig.InfuserConfig getConfig() {
            return EnchantingInfuser.CONFIG.get(ServerConfig.class).advancedInfuser;
        }
    };

    public static final Codec<InfuserType> CODEC = StringRepresentable.fromEnum(InfuserType::values);
    public static final StreamCodec<ByteBuf, InfuserType> STREAM_CODEC = ExtraStreamCodecs.fromEnum(InfuserType.class);

    public abstract TagKey<Enchantment> getAvailableEnchantments();

    public abstract ServerConfig.InfuserConfig getConfig();

    @Override
    public String getSerializedName() {
        return this.name().toLowerCase(Locale.ROOT);
    }
}
