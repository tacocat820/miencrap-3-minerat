package gro.weirdshit.miencrap3minerat;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;

import gro.weirdshit.miencrap3minerat.etc.EventStackMixinInterface;
import gro.weirdshit.miencrap3minerat.etc.PlayerEventStack;
import gro.weirdshit.miencrap3minerat.etc.PlayerStartTransition;
import gro.weirdshit.miencrap3minerat.etc.SynchedEventIDMixinInterface;
import gro.weirdshit.miencrap3minerat.etc.ThirstMixinInterface;
import gro.weirdshit.miencrap3minerat.etc.markov_chains.TestChain;
import gro.weirdshit.miencrap3minerat.menu.classes.CTableMenu.CraftDisplay;
import gro.weirdshit.miencrap3minerat.menu.classes.CTableMenu.CraftDisplayCollection;
import gro.weirdshit.miencrap3minerat.net.classes.CT2RecipesPayload;
import gro.weirdshit.miencrap3minerat.net.classes.FlashPayload;
import gro.weirdshit.miencrap3minerat.net.classes.ScreenshakePayload;
import gro.weirdshit.miencrap3minerat.saved_data.WtfLevel;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.commands.Commands;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.server.players.PlayerList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;

public class ModCommands {
    public static void generate() {

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("gex").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal("gex"), false);
                return 1;
            }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("getwtf")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        WtfLevel wtf = WtfLevel.getSavedBlockData(ctx.getSource().getServer());
                        ctx.getSource().sendSuccess(() -> Component.literal(
                            String.valueOf(wtf.getWtf(ctx.getSource().getLevel()))
                        ), false);
                        return 1;
                    }));
        });


        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("flash")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        

                        FlashPayload payload = new FlashPayload(3);
						if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
							ServerPlayNetworking.send(player, payload);
                        }
                        return 1;
                    }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("welcom")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        if (ctx.getSource().getEntityOrException() instanceof Player player) {
                            MIENCRAP3MINERAT.LOGGER.info("asd");
                            ((ThirstMixinInterface)(Object)player).setThirst(0);
                        }
                        return 1;
                    }));
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("unwelcom")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        if (ctx.getSource().getEntityOrException() instanceof Player player) {
                            MIENCRAP3MINERAT.LOGGER.info("asd");
                            ((ThirstMixinInterface)(Object)player).setThirst(10000);
                        }
                        return 1;
                    }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("transitionTest")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        if (ctx.getSource().getEntityOrException() instanceof Player player) {
                            PlayerStartTransition.run(player, Level.NETHER, new Vec3(0, 0, 0), "vertical_close", 20);
                        }

                        return 1;
                    }));
        });
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("transitionTest2")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
                                        
                            ResourceKey<Level> META_DIMENSION = ResourceKey.create(Registries.DIMENSION, Identifier.fromNamespaceAndPath(MIENCRAP3MINERAT.MOD_ID, "meta"));

                            PlayerEventStack.push(player, "miencrap4minerat");
                            PlayerStartTransition.run(player, META_DIMENSION, new Vec3(-1013, 41, -1055), "white_fade", 40);

                        }

                        return 1;
                    }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("sendCT2DisplaysTest")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {

                        ArrayList<CraftDisplay> displayedItems = new ArrayList<>();
                        ModRegistry.RECIPES_2.values().forEach(v -> {
                            v.forEach(craftRecipe -> {

                                
                                displayedItems.add(
                                    craftRecipe.toDisplay()
                                );

                            });
                        });
                        
                        CraftDisplayCollection craftDisplayCollection = new CraftDisplayCollection(displayedItems.toArray(new CraftDisplay[displayedItems.size()]));
                        CT2RecipesPayload payload = new CT2RecipesPayload(craftDisplayCollection);
						if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
							ServerPlayNetworking.send(player, payload);
                        }

                        return 1;
                    }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("eventIdPush")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .then(Commands.argument("val", StringArgumentType.string())
                            .executes(ctx -> {
                                      
                                String val = StringArgumentType.getString(ctx, "val");
                                
                                if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
                                    ((EventStackMixinInterface)(Object)player).push(val);
                                }

                                return 1;
                            })));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("eventIdPop")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
                            ((EventStackMixinInterface)(Object)player).popAndTransition("vertical_close", 20);
                        }

                        return 1;
                    }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("shake")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        

                        ScreenshakePayload payload = new ScreenshakePayload(1.0f);
						if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
							ServerPlayNetworking.send(player, payload);
                        }
                        return 1;
                    }));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("setwtf")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .then(Commands.argument("val", IntegerArgumentType.integer())
                            .executes(ctx -> {
                                        
                                WtfLevel wtf = WtfLevel.getSavedBlockData(ctx.getSource().getServer());


                                int val = IntegerArgumentType.getInteger(ctx, "val");
                                
                                wtf.setWtf(val);
                                return 1;
                            })));
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("setpn")
                .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        WtfLevel wtf = WtfLevel.getSavedBlockData(ctx.getSource().getServer());
                        
                        wtf.setPostNether();
                        return 1;
                    }));        
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("unsetpn")
                .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        WtfLevel wtf = WtfLevel.getSavedBlockData(ctx.getSource().getServer());
                        
                        wtf.unsetPostNether();
                        return 1;
                    }));        
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("unsetMuskGone")
                .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        WtfLevel wtf = WtfLevel.getSavedBlockData(ctx.getSource().getServer());
                        
                        wtf.unsetMuskGone();
                        return 1;
                    }));        
        });


        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("hungary")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .then(Commands.argument("val", IntegerArgumentType.integer())
                            .executes(ctx -> {
                                        
                                int val = IntegerArgumentType.getInteger(ctx, "val");
                                if (ctx.getSource().getEntityOrException() instanceof ServerPlayer player) {
                                    player.getFoodData().setFoodLevel(val);
                                }
                                return 1;
                            })));
        });


        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("savemarkov")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        MIENCRAP3MINERAT.LOGGER.info(ctx.getSource().getServer().getWorldPath(LevelResource.ROOT).toString());
                        Path path = ctx.getSource().getServer().getWorldPath(LevelResource.ROOT).resolve("data").resolve("testchain.model");
                        
                        TestChain.save(path);
                        return 1;
                    }));
        });


        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("loadmarkov")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        MIENCRAP3MINERAT.LOGGER.info(ctx.getSource().getServer().getWorldPath(LevelResource.ROOT).toString());
                        Path path = ctx.getSource().getServer().getWorldPath(LevelResource.ROOT).resolve("data").resolve("testchain.model");
                        
                        TestChain.load(path);
                        return 1;
                    }));
        });


        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("trainmarkov")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ctx -> {
                        
                        MIENCRAP3MINERAT.LOGGER.info(ctx.getSource().getServer().getWorldPath(LevelResource.ROOT).toString());
                        Path path = ctx.getSource().getServer().getWorldPath(LevelResource.ROOT).resolve("train.txt");
                        
                        try {
                            try (
                                Stream<String> stream = Files.lines(path)
                            ) {
                                stream.forEach(l -> {
                                    if (l.trim() != "") {
                                        ctx.getSource().sendSystemMessage(Component.literal(l));                    
                                        TestChain.model.train(TestChain.model.encode(l));
                                    }
                                });
                            }
                        } catch(Exception e) {
		
                            PlayerList playerList = ctx.getSource().getServer().getPlayerList();
                            playerList.broadcastSystemMessage(Component.literal(e.toString()), false);

                        }

                        return 1;
                    }));
        });

    }
}
