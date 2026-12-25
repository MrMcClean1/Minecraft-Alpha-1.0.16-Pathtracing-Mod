package com.mrmcclean.betapt.mixin;

import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.io.File;

@Mixin(World.class)
public interface WorldAccessor {
    @Accessor("saveDir")
    File betapt$saveDir();
}
