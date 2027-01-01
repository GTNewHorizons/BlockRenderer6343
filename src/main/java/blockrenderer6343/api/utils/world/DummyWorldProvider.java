package blockrenderer6343.api.utils.world;

import net.minecraft.world.WorldProviderSurface;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;

/**
 * Provide client-side safe biome access away from the world generation.
 *
 * @see <a href="https://github.com/GTNewHorizons/GT-New-Horizons-Modpack/issues/28148">Issue 28148</a>
 */
public class DummyWorldProvider extends WorldProviderSurface {

    @Override
    protected void registerWorldChunkManager() {
        this.worldChunkMgr = new WorldChunkManagerHell(BiomeGenBase.plains, BiomeGenBase.plains.rainfall);
    }
}
