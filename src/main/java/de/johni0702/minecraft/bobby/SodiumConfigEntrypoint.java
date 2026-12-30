package de.johni0702.minecraft.bobby;

import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.ConfigEntryPointForge;
import net.caffeinemc.mods.sodium.api.config.ConfigState;
import net.caffeinemc.mods.sodium.api.config.option.Range;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;
import net.neoforged.fml.ModList;
import net.minecraft.resources.Identifier;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;

@ConfigEntryPointForge(Bobby.MOD_ID)
public class SodiumConfigEntrypoint implements ConfigEntryPoint {
    private static final Identifier SODIUM_RENDER_DISTANCE = Identifier.parse("sodium:general.render_distance");

    @Override
    public void registerConfigLate(ConfigBuilder configBuilder) {
        // Workaround for https://github.com/IrisShaders/Iris/issues/2935
        var iris = ModList.get().getModContainerById("iris");
        if (iris.isPresent() && iris.get().getModInfo().getVersion().compareTo(new DefaultArtifactVersion("1.10.0")) <= 0) {
            return;
        }

        configBuilder.registerOwnModOptions()
                .registerOptionOverlay(SODIUM_RENDER_DISTANCE, configBuilder
                        .createIntegerOption(SODIUM_RENDER_DISTANCE)
                        .setRangeProvider(state -> {
                            int overwrite = Bobby.getInstance().getConfig().getMaxRenderDistance();
                            return new Range(2, Math.max(3, overwrite), 1);
                        }, ConfigState.UPDATE_ON_REBUILD)
                );
    }
}
