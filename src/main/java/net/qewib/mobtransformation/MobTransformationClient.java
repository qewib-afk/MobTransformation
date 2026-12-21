package net.qewib.mobtransformation;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

/** Client entry point intentionally has no controls: all chaos is automatic and server-driven. */
@Mod(value = MobTransformation.MOD_ID, dist = Dist.CLIENT)
public final class MobTransformationClient {
    public MobTransformationClient() {}
}
