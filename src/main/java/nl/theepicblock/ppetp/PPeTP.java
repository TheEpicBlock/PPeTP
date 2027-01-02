package nl.theepicblock.ppetp;

import eu.pb4.polymer.core.api.other.PolymerGameRule;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.gamerule.v1.GameRuleBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.gamerules.GameRule;
import net.minecraft.world.level.gamerules.GameRuleCategory;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PPeTP implements ModInitializer {
	public static final String MOD_ID = "proper-pet-tp";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final GameRule<@NotNull Boolean> SHOULD_TP_CROSS_DIMENSIONAL = GameRuleBuilder
            .forBoolean(false)
            .category(GameRuleCategory.MOBS)
            .buildAndRegister(Identifier.fromNamespaceAndPath(MOD_ID, "pet_teleport_cross_dimension"));

	@Override
	public void onInitialize() {
		try {
			PolymerGameRule.registerOverlay(SHOULD_TP_CROSS_DIMENSIONAL);
		} catch (LinkageError ignored) {
			// Polymer is not installed, but that's fine
		}
	}
}
