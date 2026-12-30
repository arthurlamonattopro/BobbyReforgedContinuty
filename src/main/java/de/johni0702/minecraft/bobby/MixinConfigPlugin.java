package de.johni0702.minecraft.bobby;

import org.objectweb.asm.tree.ClassNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.util.List;
import java.util.Set;

public class MixinConfigPlugin implements IMixinConfigPlugin {
    private static final Logger LOGGER = LoggerFactory.getLogger("Bobby/Mixin");

    private Boolean hasSodium06;
    private Boolean hasStarlight;

    // Mixin config plugins run before NeoForge's ModList has been populated, so mod presence
    // has to be detected through class availability instead.
    private boolean hasSodium06() {
        if (hasSodium06 == null) {
            boolean hasSodium = hasClass("net.caffeinemc.mods.sodium.client.SodiumClientMod");
            hasSodium06 = hasClass("net.caffeinemc.mods.sodium.client.render.chunk.map.ChunkTrackerHolder");
            if (hasSodium && !hasSodium06) {
                LOGGER.error("Sodium version does not appear to be compatible");
            }
        }
        return hasSodium06;
    }

    private boolean hasStarlight() {
        if (hasStarlight == null) {
            hasStarlight = hasClass("ca.spottedleaf.starlight.common.light.StarLightInterface");
        }
        return hasStarlight;
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (!hasStarlight() && targetClassName.startsWith("ca.spottedleaf.starlight.")) {
            return false;
        }
        if (mixinClassName.contains(".sodium06.")) {
            return hasSodium06();
        }
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    private static boolean hasClass(String name) {
        try {
            MixinService.getService().getBytecodeProvider().getClassNode(name);
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        } catch (Exception e) {
            LOGGER.error("Unexpected exception checking whether class exists:", e);
            return false;
        }
    }
}
