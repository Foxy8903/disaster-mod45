package nl.naturaldisasters;

import com.mojang.brigadier.CommandDispatcher;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;

import static net.minecraft.server.command.CommandManager.literal;

public class NaturalDisasters implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                registerCommands(dispatcher));
    }

    private static void registerCommands(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(literal("disaster")
                .then(literal("help").executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal(
                            "Natural Disasters: /disaster tornado|storm|hail|lightning|earthquake|meteor|flood|blizzard|wildfire|status"),
                            false);
                    return 1;
                }))
                .then(literal("status").executes(ctx -> {
                    ctx.getSource().sendFeedback(() -> Text.literal(
                            "Natural Disasters prototype is loaded. Events are triggered manually with /disaster <type>."),
                            false);
                    return 1;
                }))
                .then(literal("tornado").executes(ctx -> event(ctx.getSource(), "Tornado", ParticleTypes.CLOUD, 90, 4.0, 3.0, 4.0)))
                .then(literal("storm").executes(ctx -> event(ctx.getSource(), "Supercell storm", ParticleTypes.CLOUD, 120, 7.0, 2.0, 7.0)))
                .then(literal("hail").executes(ctx -> event(ctx.getSource(), "Hailstorm", ParticleTypes.SNOWFLAKE, 100, 5.0, 4.0, 5.0)))
                .then(literal("lightning").executes(ctx -> event(ctx.getSource(), "Lightning storm", ParticleTypes.ELECTRIC_SPARK, 80, 6.0, 3.0, 6.0)))
                .then(literal("earthquake").executes(ctx -> event(ctx.getSource(), "Earthquake", ParticleTypes.CRIT, 100, 5.0, 0.8, 5.0)))
                .then(literal("meteor").executes(ctx -> event(ctx.getSource(), "Meteor shower", ParticleTypes.FLAME, 80, 7.0, 5.0, 7.0)))
                .then(literal("flood").executes(ctx -> event(ctx.getSource(), "Flood warning", ParticleTypes.BUBBLE, 100, 6.0, 1.0, 6.0)))
                .then(literal("blizzard").executes(ctx -> event(ctx.getSource(), "Blizzard", ParticleTypes.SNOWFLAKE, 160, 8.0, 4.0, 8.0)))
                .then(literal("wildfire").executes(ctx -> event(ctx.getSource(), "Wildfire warning", ParticleTypes.FLAME, 70, 5.0, 1.0, 5.0)))
        );
    }

    private static int event(ServerCommandSource source, String name,
                             net.minecraft.particle.ParticleEffect particle, int count,
                             double xSpread, double ySpread, double zSpread) throws com.mojang.brigadier.exceptions.CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayerOrThrow();
        ServerWorld world = player.getServerWorld();
        world.spawnParticles(particle, player.getX(), player.getY() + 1.0, player.getZ(),
                count, xSpread, ySpread, zSpread, 0.08);
        source.sendFeedback(() -> Text.literal(name + " event effect displayed near you. Prototype build: visual effects only."), false);
        return 1;
    }
}
