package net.meh.xenon.block;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public final class ModBlockFamilies {

    private ModBlockFamilies() {}

    // ── StoneFamily ──────────────────────────────────────────────────────────
    // Replaced the old 50+ positional-parameter record with a builder.
    // All getter names are identical to the old record accessors so that
    // ModRecipeProvider, ModLootTableProvider, and ModBlockTagProvider
    // continue to compile unchanged.

    public static final class StoneFamily {

        private Block base, stonecutInput;
        private Block stairs, slab, wall, pillar;

        private Block polished, polishedStairs, polishedSlab, polishedWall;
        private Block bricks, bricksStairs, bricksSlab, bricksWall;
        private Block tiles, tilesStairs, tilesSlab, tilesWall;

        private Block chiseled, possessedChiseled;

        private Block crackedBricks, crackedBricksStairs, crackedBricksSlab, crackedBricksWall;
        private Block mossyBricks, mossyBricksStairs, mossyBricksSlab, mossyBricksWall;
        private Block sandyBricks, sandyBricksStairs, sandyBricksSlab, sandyBricksWall;
        private Block mossy, mossyStairs, mossySlab, mossyWall;

        private Block porous;

        private Block molten, chiseledMolten;
        private Block moltenBricks, moltenBricksStairs, moltenBricksSlab, moltenBricksWall;

        private Block cut, cutStairs, cutSlab, cutWall;

        private Block brick;

        private Block cobbled, cobbledStairs, cobbledSlab, cobbledWall;

        private StoneFamily() {}

        // ── Getters (same names as the old record) ───────────────────────

        public Block base()                 { return base; }
        public Block stonecutInput()        { return stonecutInput; }
        public Block stairs()               { return stairs; }
        public Block slab()                 { return slab; }
        public Block wall()                 { return wall; }
        public Block pillar()               { return pillar; }
        public Block polished()             { return polished; }
        public Block polishedStairs()       { return polishedStairs; }
        public Block polishedSlab()         { return polishedSlab; }
        public Block polishedWall()         { return polishedWall; }
        public Block bricks()               { return bricks; }
        public Block bricksStairs()         { return bricksStairs; }
        public Block bricksSlab()           { return bricksSlab; }
        public Block bricksWall()           { return bricksWall; }
        public Block tiles()                { return tiles; }
        public Block tilesStairs()          { return tilesStairs; }
        public Block tilesSlab()            { return tilesSlab; }
        public Block tilesWall()            { return tilesWall; }
        public Block chiseled()             { return chiseled; }
        public Block possessedChiseled()    { return possessedChiseled; }
        public Block crackedBricks()        { return crackedBricks; }
        public Block crackedBricksStairs()  { return crackedBricksStairs; }
        public Block crackedBricksSlab()    { return crackedBricksSlab; }
        public Block crackedBricksWall()    { return crackedBricksWall; }
        public Block mossyBricks()          { return mossyBricks; }
        public Block mossyBricksStairs()    { return mossyBricksStairs; }
        public Block mossyBricksSlab()      { return mossyBricksSlab; }
        public Block mossyBricksWall()      { return mossyBricksWall; }
        public Block sandyBricks()          { return sandyBricks; }
        public Block sandyBricksStairs()    { return sandyBricksStairs; }
        public Block sandyBricksSlab()      { return sandyBricksSlab; }
        public Block sandyBricksWall()      { return sandyBricksWall; }
        public Block mossy()                { return mossy; }
        public Block mossyStairs()          { return mossyStairs; }
        public Block mossySlab()            { return mossySlab; }
        public Block mossyWall()            { return mossyWall; }
        public Block porous()               { return porous; }
        public Block molten()               { return molten; }
        public Block chiseledMolten()       { return chiseledMolten; }
        public Block moltenBricks()         { return moltenBricks; }
        public Block moltenBricksStairs()   { return moltenBricksStairs; }
        public Block moltenBricksSlab()     { return moltenBricksSlab; }
        public Block moltenBricksWall()     { return moltenBricksWall; }
        public Block cut()                  { return cut; }
        public Block cutStairs()            { return cutStairs; }
        public Block cutSlab()              { return cutSlab; }
        public Block cutWall()              { return cutWall; }
        public Block brick()                { return brick; }
        public Block cobbled()              { return cobbled; }
        public Block cobbledStairs()        { return cobbledStairs; }
        public Block cobbledSlab()          { return cobbledSlab; }
        public Block cobbledWall()          { return cobbledWall; }

        /** Returns every non-null block in this family. */
        public Iterable<Block> all() {
            return Stream.of(
                    base, stonecutInput,
                    stairs, slab, wall, pillar,
                    polished, polishedStairs, polishedSlab, polishedWall,
                    bricks, bricksStairs, bricksSlab, bricksWall,
                    tiles, tilesStairs, tilesSlab, tilesWall,
                    chiseled, possessedChiseled,
                    crackedBricks, crackedBricksStairs, crackedBricksSlab, crackedBricksWall,
                    mossyBricks, mossyBricksStairs, mossyBricksSlab, mossyBricksWall,
                    sandyBricks, sandyBricksStairs, sandyBricksSlab, sandyBricksWall,
                    mossy, mossyStairs, mossySlab, mossyWall,
                    porous,
                    molten, chiseledMolten,
                    moltenBricks, moltenBricksStairs, moltenBricksSlab, moltenBricksWall,
                    cut, cutStairs, cutSlab, cutWall,
                    brick,
                    cobbled, cobbledStairs, cobbledSlab, cobbledWall
            ).filter(Objects::nonNull).toList();
        }

        // ── Builder ──────────────────────────────────────────────────────

        public static Builder builder() {
            return new Builder();
        }

        public static final class Builder {
            private final StoneFamily f = new StoneFamily();

            private Builder() {}

            // -- Core identity --

            public Builder base(Block base, Block stairs, Block slab, Block wall) {
                f.base = base;
                f.stairs = stairs;
                f.slab = slab;
                f.wall = wall;
                return this;
            }

            public Builder base(Block base) {
                f.base = base;
                return this;
            }

            public Builder stonecutInput(Block block) {
                f.stonecutInput = block;
                return this;
            }

            public Builder pillar(Block block) {
                f.pillar = block;
                return this;
            }

            // -- Polished tier --

            public Builder polished(Block base, Block stairs, Block slab, Block wall) {
                f.polished = base;
                f.polishedStairs = stairs;
                f.polishedSlab = slab;
                f.polishedWall = wall;
                return this;
            }

            public Builder polished(Block base) {
                f.polished = base;
                return this;
            }

            // -- Bricks tier --

            public Builder bricks(Block base, Block stairs, Block slab, Block wall) {
                f.bricks = base;
                f.bricksStairs = stairs;
                f.bricksSlab = slab;
                f.bricksWall = wall;
                return this;
            }

            // -- Tiles tier --

            public Builder tiles(Block base, Block stairs, Block slab, Block wall) {
                f.tiles = base;
                f.tilesStairs = stairs;
                f.tilesSlab = slab;
                f.tilesWall = wall;
                return this;
            }

            // -- Chiseled --

            public Builder chiseled(Block block) {
                f.chiseled = block;
                return this;
            }

            public Builder possessedChiseled(Block block) {
                f.possessedChiseled = block;
                return this;
            }

            // -- Cracked tier --

            public Builder cracked(Block base, Block stairs, Block slab, Block wall) {
                f.crackedBricks = base;
                f.crackedBricksStairs = stairs;
                f.crackedBricksSlab = slab;
                f.crackedBricksWall = wall;
                return this;
            }

            public Builder cracked(Block base) {
                f.crackedBricks = base;
                return this;
            }

            // -- Mossy bricks tier --

            public Builder mossyBricks(Block base, Block stairs, Block slab, Block wall) {
                f.mossyBricks = base;
                f.mossyBricksStairs = stairs;
                f.mossyBricksSlab = slab;
                f.mossyBricksWall = wall;
                return this;
            }

            // -- Sandy bricks tier --

            public Builder sandyBricks(Block base, Block stairs, Block slab, Block wall) {
                f.sandyBricks = base;
                f.sandyBricksStairs = stairs;
                f.sandyBricksSlab = slab;
                f.sandyBricksWall = wall;
                return this;
            }

            // -- Mossy (base) tier --

            public Builder mossy(Block base, Block stairs, Block slab, Block wall) {
                f.mossy = base;
                f.mossyStairs = stairs;
                f.mossySlab = slab;
                f.mossyWall = wall;
                return this;
            }

            // -- Porous --

            public Builder porous(Block block) {
                f.porous = block;
                return this;
            }

            // -- Molten tier --

            public Builder molten(Block base, Block chiseledMolten) {
                f.molten = base;
                f.chiseledMolten = chiseledMolten;
                return this;
            }

            public Builder moltenBricks(Block base, Block stairs, Block slab, Block wall) {
                f.moltenBricks = base;
                f.moltenBricksStairs = stairs;
                f.moltenBricksSlab = slab;
                f.moltenBricksWall = wall;
                return this;
            }

            // -- Cut tier --

            public Builder cut(Block base, Block stairs, Block slab, Block wall) {
                f.cut = base;
                f.cutStairs = stairs;
                f.cutSlab = slab;
                f.cutWall = wall;
                return this;
            }

            // -- Brick (single) --

            public Builder brick(Block block) {
                f.brick = block;
                return this;
            }

            // -- Cobbled tier --

            public Builder cobbled(Block base, Block stairs, Block slab, Block wall) {
                f.cobbled = base;
                f.cobbledStairs = stairs;
                f.cobbledSlab = slab;
                f.cobbledWall = wall;
                return this;
            }

            public StoneFamily build() {
                return f;
            }
        }
    }

    // ── Family definitions ───────────────────────────────────────────────────

    public static final List<StoneFamily> STONES = List.of(

            StoneFamily.builder()
                    .base(ModBlocks.LIMESTONE, ModBlocks.LIMESTONE_STAIRS, ModBlocks.LIMESTONE_SLAB, ModBlocks.LIMESTONE_WALL)
                    .stonecutInput(ModBlocks.LIMESTONE)
                    .polished(ModBlocks.POLISHED_LIMESTONE, ModBlocks.POLISHED_LIMESTONE_STAIRS, ModBlocks.POLISHED_LIMESTONE_SLAB, ModBlocks.POLISHED_LIMESTONE_WALL)
                    .bricks(ModBlocks.LIMESTONE_BRICKS, ModBlocks.LIMESTONE_BRICKS_STAIRS, ModBlocks.LIMESTONE_BRICKS_SLAB, ModBlocks.LIMESTONE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_LIMESTONE)
                    .sandyBricks(ModBlocks.SANDY_LIMESTONE_BRICKS, ModBlocks.SANDY_LIMESTONE_BRICKS_STAIRS, ModBlocks.SANDY_LIMESTONE_BRICKS_SLAB, ModBlocks.SANDY_LIMESTONE_BRICKS_WALL)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.RHYOLITE, ModBlocks.RHYOLITE_STAIRS, ModBlocks.RHYOLITE_SLAB, ModBlocks.RHYOLITE_WALL)
                    .stonecutInput(ModBlocks.RHYOLITE)
                    .pillar(ModBlocks.RHYOLITE_PILLAR)
                    .bricks(ModBlocks.RHYOLITE_BRICKS, ModBlocks.RHYOLITE_BRICKS_STAIRS, ModBlocks.RHYOLITE_BRICKS_SLAB, ModBlocks.RHYOLITE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_RHYOLITE)
                    .cracked(ModBlocks.CRACKED_RHYOLITE_BRICKS, ModBlocks.CRACKED_RHYOLITE_BRICKS_STAIRS, ModBlocks.CRACKED_RHYOLITE_BRICKS_SLAB, ModBlocks.CRACKED_RHYOLITE_BRICKS_WALL)
                    .mossyBricks(ModBlocks.MOSSY_RHYOLITE_BRICKS, ModBlocks.MOSSY_RHYOLITE_BRICKS_STAIRS, ModBlocks.MOSSY_RHYOLITE_BRICKS_SLAB, ModBlocks.MOSSY_RHYOLITE_BRICKS_WALL)
                    .mossy(ModBlocks.MOSSY_RHYOLITE, ModBlocks.MOSSY_RHYOLITE_STAIRS, ModBlocks.MOSSY_RHYOLITE_SLAB, ModBlocks.MOSSY_RHYOLITE_WALL)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.KYANITE, ModBlocks.KYANITE_STAIRS, ModBlocks.KYANITE_SLAB, ModBlocks.KYANITE_WALL)
                    .stonecutInput(ModBlocks.KYANITE)
                    .polished(ModBlocks.POLISHED_KYANITE, ModBlocks.POLISHED_KYANITE_STAIRS, ModBlocks.POLISHED_KYANITE_SLAB, ModBlocks.POLISHED_KYANITE_WALL)
                    .bricks(ModBlocks.KYANITE_BRICKS, ModBlocks.KYANITE_BRICKS_STAIRS, ModBlocks.KYANITE_BRICKS_SLAB, ModBlocks.KYANITE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_KYANITE)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.GRIMROCK, ModBlocks.GRIMROCK_STAIRS, ModBlocks.GRIMROCK_SLAB, ModBlocks.GRIMROCK_WALL)
                    .stonecutInput(ModBlocks.GRIMROCK)
                    .polished(ModBlocks.POLISHED_GRIMROCK, ModBlocks.POLISHED_GRIMROCK_STAIRS, ModBlocks.POLISHED_GRIMROCK_SLAB, ModBlocks.POLISHED_GRIMROCK_WALL)
                    .bricks(ModBlocks.GRIMROCK_BRICKS, ModBlocks.GRIMROCK_BRICKS_STAIRS, ModBlocks.GRIMROCK_BRICKS_SLAB, ModBlocks.GRIMROCK_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_GRIMROCK)
                    .cracked(ModBlocks.CRACKED_GRIMROCK_BRICKS, ModBlocks.CRACKED_GRIMROCK_BRICKS_STAIRS, ModBlocks.CRACKED_GRIMROCK_BRICKS_SLAB, ModBlocks.CRACKED_GRIMROCK_BRICKS_WALL)
                    .mossyBricks(ModBlocks.MOSSY_GRIMROCK_BRICKS, ModBlocks.MOSSY_GRIMROCK_BRICKS_STAIRS, ModBlocks.MOSSY_GRIMROCK_BRICKS_SLAB, ModBlocks.MOSSY_GRIMROCK_BRICKS_WALL)
                    .cobbled(ModBlocks.COBBLED_GRIMROCK, ModBlocks.COBBLED_GRIMROCK_STAIRS, ModBlocks.COBBLED_GRIMROCK_SLAB, ModBlocks.COBBLED_GRIMROCK_WALL)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.PACKED_LOAM, ModBlocks.PACKED_LOAM_STAIRS, ModBlocks.PACKED_LOAM_SLAB, ModBlocks.PACKED_LOAM_WALL)
                    .stonecutInput(ModBlocks.PACKED_LOAM)
                    .bricks(ModBlocks.PACKED_LOAM_BRICKS, ModBlocks.PACKED_LOAM_BRICKS_STAIRS, ModBlocks.PACKED_LOAM_BRICKS_SLAB, ModBlocks.PACKED_LOAM_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_PACKED_LOAM)
                    .mossyBricks(ModBlocks.MOSSY_PACKED_LOAM_BRICKS, ModBlocks.MOSSY_PACKED_LOAM_BRICKS_STAIRS, ModBlocks.MOSSY_PACKED_LOAM_BRICKS_SLAB, ModBlocks.MOSSY_PACKED_LOAM_BRICKS_WALL)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.DRIED_SILT, ModBlocks.DRIED_SILT_STAIRS, ModBlocks.DRIED_SILT_SLAB, ModBlocks.DRIED_SILT_WALL)
                    .stonecutInput(ModBlocks.DRIED_SILT)
                    .polished(ModBlocks.POLISHED_SILT, ModBlocks.POLISHED_SILT_STAIRS, ModBlocks.POLISHED_SILT_SLAB, ModBlocks.POLISHED_SILT_WALL)
                    .bricks(ModBlocks.SILT_BRICKS, ModBlocks.SILT_BRICKS_STAIRS, ModBlocks.SILT_BRICKS_SLAB, ModBlocks.SILT_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_SILT_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.SLATE, ModBlocks.SLATE_STAIRS, ModBlocks.SLATE_SLAB, ModBlocks.SLATE_WALL)
                    .stonecutInput(ModBlocks.SLATE)
                    .polished(ModBlocks.POLISHED_SLATE, ModBlocks.POLISHED_SLATE_STAIRS, ModBlocks.POLISHED_SLATE_SLAB, ModBlocks.POLISHED_SLATE_WALL)
                    .bricks(ModBlocks.SLATE_BRICKS, ModBlocks.SLATE_BRICKS_STAIRS, ModBlocks.SLATE_BRICKS_SLAB, ModBlocks.SLATE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_SLATE)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.STRATA, ModBlocks.STRATA_STAIRS, ModBlocks.STRATA_SLAB, ModBlocks.STRATA_WALL)
                    .stonecutInput(ModBlocks.STRATA)
                    .polished(ModBlocks.POLISHED_STRATA, ModBlocks.POLISHED_STRATA_STAIRS, ModBlocks.POLISHED_STRATA_SLAB, ModBlocks.POLISHED_STRATA_WALL)
                    .bricks(ModBlocks.STRATA_BRICKS, ModBlocks.STRATA_BRICKS_STAIRS, ModBlocks.STRATA_BRICKS_SLAB, ModBlocks.STRATA_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_STRATA)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.DOLOMITE, ModBlocks.DOLOMITE_STAIRS, ModBlocks.DOLOMITE_SLAB, ModBlocks.DOLOMITE_WALL)
                    .stonecutInput(ModBlocks.DOLOMITE)
                    .pillar(ModBlocks.DOLOMITE_PILLAR)
                    .polished(ModBlocks.POLISHED_DOLOMITE, ModBlocks.POLISHED_DOLOMITE_STAIRS, ModBlocks.POLISHED_DOLOMITE_SLAB, ModBlocks.POLISHED_DOLOMITE_WALL)
                    .bricks(ModBlocks.DOLOMITE_BRICKS, ModBlocks.DOLOMITE_BRICKS_STAIRS, ModBlocks.DOLOMITE_BRICKS_SLAB, ModBlocks.DOLOMITE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_DOLOMITE)
                    .porous(ModBlocks.POROUS_DOLOMITE)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.GRAVESTONE, ModBlocks.GRAVESTONE_STAIRS, ModBlocks.GRAVESTONE_SLAB, ModBlocks.GRAVESTONE_WALL)
                    .stonecutInput(ModBlocks.GRAVESTONE)
                    .polished(ModBlocks.POLISHED_GRAVESTONE, ModBlocks.POLISHED_GRAVESTONE_STAIRS, ModBlocks.POLISHED_GRAVESTONE_SLAB, ModBlocks.POLISHED_GRAVESTONE_WALL)
                    .bricks(ModBlocks.GRAVESTONE_BRICKS, ModBlocks.GRAVESTONE_BRICKS_STAIRS, ModBlocks.GRAVESTONE_BRICKS_SLAB, ModBlocks.GRAVESTONE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_GRAVESTONE)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.SCORIA)
                    .stonecutInput(ModBlocks.SCORIA)
                    .bricks(ModBlocks.SCORIA_BRICKS, ModBlocks.SCORIA_BRICKS_STAIRS, ModBlocks.SCORIA_BRICKS_SLAB, ModBlocks.SCORIA_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_SCORIA)
                    .molten(ModBlocks.MOLTEN_SCORIA, ModBlocks.CHISELED_MOLTEN_SCORIA)
                    .moltenBricks(ModBlocks.MOLTEN_SCORIA_BRICKS, ModBlocks.MOLTEN_SCORIA_BRICKS_STAIRS, ModBlocks.MOLTEN_SCORIA_BRICKS_SLAB, ModBlocks.MOLTEN_SCORIA_BRICKS_WALL)
                    .build(),

            StoneFamily.builder()
                    .stonecutInput(Blocks.DRIPSTONE_BLOCK)
                    .polished(ModBlocks.POLISHED_DRIPSTONE, ModBlocks.POLISHED_DRIPSTONE_STAIRS, ModBlocks.POLISHED_DRIPSTONE_SLAB, ModBlocks.POLISHED_DRIPSTONE_WALL)
                    .bricks(ModBlocks.DRIPSTONE_BRICKS, ModBlocks.DRIPSTONE_BRICKS_STAIRS, ModBlocks.DRIPSTONE_BRICKS_SLAB, ModBlocks.DRIPSTONE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_DRIPSTONE)
                    .build(),

            StoneFamily.builder()
                    .stonecutInput(Blocks.POLISHED_BASALT)
                    .bricks(ModBlocks.POLISHED_BASALT_BRICKS, ModBlocks.POLISHED_BASALT_BRICKS_STAIRS, ModBlocks.POLISHED_BASALT_BRICKS_SLAB, ModBlocks.POLISHED_BASALT_BRICKS_WALL)
                    .tiles(ModBlocks.POLISHED_BASALT_TILES, ModBlocks.POLISHED_BASALT_TILES_STAIRS, ModBlocks.POLISHED_BASALT_TILES_SLAB, ModBlocks.POLISHED_BASALT_TILES_WALL)
                    .chiseled(ModBlocks.CHISELED_POLISHED_BASALT)
                    .cut(ModBlocks.CUT_POLISHED_BASALT, ModBlocks.CUT_POLISHED_BASALT_STAIRS, ModBlocks.CUT_POLISHED_BASALT_SLAB, ModBlocks.CUT_POLISHED_BASALT_WALL)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.BLUE_NETHER_BRICKS, ModBlocks.BLUE_NETHER_BRICKS_STAIRS, ModBlocks.BLUE_NETHER_BRICKS_SLAB, ModBlocks.BLUE_NETHER_BRICKS_WALL)
                    .stonecutInput(ModBlocks.BLUE_NETHER_BRICKS)
                    .polished(ModBlocks.POLISHED_BLUE_NETHER_BRICKS)
                    .chiseled(ModBlocks.CHISELED_BLUE_NETHER_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .stonecutInput(Blocks.RED_NETHER_BRICKS)
                    .pillar(ModBlocks.POLISHED_RED_NETHER_BRICKS)
                    .chiseled(ModBlocks.CHISELED_RED_NETHER_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.TAINTED_NETHER_BRICKS, ModBlocks.TAINTED_NETHER_BRICKS_STAIRS, ModBlocks.TAINTED_NETHER_BRICKS_SLAB, ModBlocks.TAINTED_NETHER_BRICKS_WALL)
                    .stonecutInput(ModBlocks.TAINTED_NETHER_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .polished(ModBlocks.POLISHED_SOULSAND, ModBlocks.POLISHED_SOULSAND_STAIRS, ModBlocks.POLISHED_SOULSAND_SLAB, ModBlocks.POLISHED_SOULSAND_WALL)
                    .stonecutInput(Blocks.SOUL_SAND)
                    .bricks(ModBlocks.SOUL_BRICKS, ModBlocks.SOUL_BRICKS_STAIRS, ModBlocks.SOUL_BRICKS_SLAB, ModBlocks.SOUL_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_SOUL_BRICKS)
                    .possessedChiseled(ModBlocks.POSSESSED_CHISELED_SOUL_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .base(ModBlocks.PACKED_SNOW, ModBlocks.PACKED_SNOW_STAIRS, ModBlocks.PACKED_SNOW_SLAB, ModBlocks.PACKED_SNOW_WALL)
                    .stonecutInput(ModBlocks.PACKED_SNOW)
                    .bricks(ModBlocks.SNOW_BRICKS, ModBlocks.SNOW_BRICKS_STAIRS, ModBlocks.SNOW_BRICKS_SLAB, ModBlocks.SNOW_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_SNOW_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .stonecutInput(Blocks.PACKED_ICE)
                    .polished(ModBlocks.POLISHED_PACKED_ICE, ModBlocks.POLISHED_PACKED_ICE_STAIRS, ModBlocks.POLISHED_PACKED_ICE_SLAB, ModBlocks.POLISHED_PACKED_ICE_WALL)
                    .bricks(ModBlocks.PACKED_ICE_BRICKS, ModBlocks.PACKED_ICE_BRICKS_STAIRS, ModBlocks.PACKED_ICE_BRICKS_SLAB, ModBlocks.PACKED_ICE_BRICKS_WALL)
                    .chiseled(ModBlocks.CHISELED_PACKED_ICE_BRICKS)
                    .build(),

            StoneFamily.builder()
                    .stonecutInput(Blocks.PRISMARINE)
                    .pillar(ModBlocks.PRISMARINE_PILLAR)
                    .polished(ModBlocks.POLISHED_PRISMARINE, ModBlocks.POLISHED_PRISMARINE_STAIRS, ModBlocks.POLISHED_PRISMARINE_SLAB, ModBlocks.POLISHED_PRISMARINE_WALL)
                    .tiles(ModBlocks.PRISMARINE_TILES, ModBlocks.PRISMARINE_TILES_STAIRS, ModBlocks.PRISMARINE_TILES_SLAB, ModBlocks.PRISMARINE_TILES_WALL)
                    .chiseled(ModBlocks.CHISELED_PRISMARINE)
                    .build()
    );
}