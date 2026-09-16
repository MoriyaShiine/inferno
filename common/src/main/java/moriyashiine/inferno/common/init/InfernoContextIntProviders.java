package moriyashiine.inferno.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import static moriyashiine.strawberrylib.api.module.SLibRegistries.key;

public class InfernoContextIntProviders {
	public static final ResourceKey<ContextIntProvider> COOKING_TIME_CHARRED_LOG = key(Registries.CONTEXT_INT_PROVIDER, "cooking/time_charred_log");

	public static void bootstrap(BootstrapContext<ContextIntProvider> context) {
		HolderGetter<ContextIntProvider> providers = context.lookup(Registries.CONTEXT_INT_PROVIDER);
		HolderGetter<LootItemCondition> predicates = context.lookup(Registries.PREDICATE);
		Holder.Reference<ContextIntProvider> normalBurnTime = providers.getOrThrow(ContextIntProviders.COOKING_NORMAL_BURN_TIME_REDUCTION_FACTOR);
		Holder.Reference<ContextIntProvider> fastBurnTime = providers.getOrThrow(ContextIntProviders.COOKING_FAST_BURN_TIME_REDUCTION_FACTOR);

		context.register(COOKING_TIME_CHARRED_LOG, ContextIntProviders.cooking(predicates, normalBurnTime, fastBurnTime, 8000));
	}
}
