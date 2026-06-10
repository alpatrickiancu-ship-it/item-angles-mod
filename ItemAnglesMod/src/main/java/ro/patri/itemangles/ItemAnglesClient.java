package ro.patri.itemangles;

import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.text.Text;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

public final class ItemAnglesClient implements ClientModInitializer {
    private static ItemAnglesConfig config;

    @Override
    public void onInitializeClient() {
        config = ItemAnglesConfig.load();
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> dispatcher.register(
                literal("itemangles")
                        .then(literal("rotate")
                                .then(argument("hand", StringArgumentType.word())
                                        .then(argument("axis", StringArgumentType.word())
                                                .then(argument("degrees", FloatArgumentType.floatArg(-360.0f, 360.0f))
                                                        .executes(context -> setRotation(
                                                                context.getSource(),
                                                                StringArgumentType.getString(context, "hand"),
                                                                StringArgumentType.getString(context, "axis"),
                                                                FloatArgumentType.getFloat(context, "degrees")
                                                        ))))))
                        .then(literal("move")
                                .then(argument("hand", StringArgumentType.word())
                                        .then(argument("axis", StringArgumentType.word())
                                                .then(argument("amount", FloatArgumentType.floatArg(-5.0f, 5.0f))
                                                        .executes(context -> setTranslation(
                                                                context.getSource(),
                                                                StringArgumentType.getString(context, "hand"),
                                                                StringArgumentType.getString(context, "axis"),
                                                                FloatArgumentType.getFloat(context, "amount")
                                                        ))))))
                        .then(literal("scale")
                                .then(argument("hand", StringArgumentType.word())
                                        .then(argument("amount", FloatArgumentType.floatArg(0.1f, 5.0f))
                                                .executes(context -> setScale(
                                                        context.getSource(),
                                                        StringArgumentType.getString(context, "hand"),
                                                        FloatArgumentType.getFloat(context, "amount")
                                                )))))
                        .then(literal("reset")
                                .then(argument("hand", StringArgumentType.word())
                                        .executes(context -> resetHand(
                                                context.getSource(),
                                                StringArgumentType.getString(context, "hand")
                                        ))))
                        .then(literal("show").executes(context -> show(context.getSource())))
        ));
    }

    public static TransformSettings settingsForOffHand(boolean offHand) {
        if (config == null) {
            config = ItemAnglesConfig.load();
        }
        return config.hand(offHand);
    }

    private static int setRotation(FabricClientCommandSource source, String handName, String axis, float degrees) {
        TransformSettings settings = config.hand(isOffHand(handName));
        switch (axis.toLowerCase()) {
            case "x" -> settings.rotateX = degrees;
            case "y" -> settings.rotateY = degrees;
            case "z" -> settings.rotateZ = degrees;
            default -> {
                source.sendError(Text.literal("Axa trebuie sa fie x, y sau z."));
                return 0;
            }
        }
        config.save();
        source.sendFeedback(Text.literal("Rotatie salvata pentru " + handLabel(handName) + ": " + axis + " = " + degrees));
        return 1;
    }

    private static int setTranslation(FabricClientCommandSource source, String handName, String axis, float amount) {
        TransformSettings settings = config.hand(isOffHand(handName));
        switch (axis.toLowerCase()) {
            case "x" -> settings.translateX = amount;
            case "y" -> settings.translateY = amount;
            case "z" -> settings.translateZ = amount;
            default -> {
                source.sendError(Text.literal("Axa trebuie sa fie x, y sau z."));
                return 0;
            }
        }
        config.save();
        source.sendFeedback(Text.literal("Pozitie salvata pentru " + handLabel(handName) + ": " + axis + " = " + amount));
        return 1;
    }

    private static int setScale(FabricClientCommandSource source, String handName, float amount) {
        config.hand(isOffHand(handName)).scale = amount;
        config.save();
        source.sendFeedback(Text.literal("Scale salvat pentru " + handLabel(handName) + ": " + amount));
        return 1;
    }

    private static int resetHand(FabricClientCommandSource source, String handName) {
        config.hand(isOffHand(handName)).reset();
        config.save();
        source.sendFeedback(Text.literal("Setarile au fost resetate pentru " + handLabel(handName) + "."));
        return 1;
    }

    private static int show(FabricClientCommandSource source) {
        source.sendFeedback(Text.literal(format("main", config.mainHand)));
        source.sendFeedback(Text.literal(format("offhand", config.offHand)));
        return 1;
    }

    private static boolean isOffHand(String handName) {
        return handName.equalsIgnoreCase("offhand") || handName.equalsIgnoreCase("off") || handName.equalsIgnoreCase("left");
    }

    private static String handLabel(String handName) {
        return isOffHand(handName) ? "offhand" : "main hand";
    }

    private static String format(String label, TransformSettings settings) {
        return label + " rot=(" + settings.rotateX + ", " + settings.rotateY + ", " + settings.rotateZ + ")"
                + " move=(" + settings.translateX + ", " + settings.translateY + ", " + settings.translateZ + ")"
                + " scale=" + settings.scale;
    }
}
