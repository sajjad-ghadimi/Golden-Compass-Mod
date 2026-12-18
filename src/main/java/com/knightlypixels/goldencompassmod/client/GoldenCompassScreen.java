package com.knightlypixels.goldencompassmod.client;

import com.knightlypixels.goldencompassmod.components.GoldenCompassComponent;
import com.knightlypixels.goldencompassmod.components.ModDataComponents;
import com.knightlypixels.goldencompassmod.waypoint.Waypoint;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import com.knightlypixels.goldencompassmod.waypoint.WaypointManager;

import java.util.ArrayList;
import java.util.List;

public class GoldenCompassScreen extends Screen {

    private final ItemStack compassStack;

    Minecraft minecraft = Minecraft.getInstance();
    Player player = minecraft.player;

    private int selectedTab = 0;

    private boolean showingWaypointInput = false;

    private EditBox waypointNameInput;

    private String inputError = "";

    public GoldenCompassScreen(ItemStack compassStack) {
        super(Component.literal("Golden Compass"));
        this.compassStack = compassStack;
    }

    @Override
    protected void init() {

        int centerX = this.width / 2;


        this.addRenderableWidget(
                Button.builder(Component.literal("Overworld"), button -> {
                    selectedTab = 0;
                    showingWaypointInput = false;
                    refreshContent();
                }).bounds(centerX - 150, 40, 100, 20).build()
        );


        this.addRenderableWidget(
                Button.builder(Component.literal("Nether"), button -> {
                    selectedTab = 1;
                    showingWaypointInput = false;
                    refreshContent();
                }).bounds(centerX - 50, 40, 100, 20).build()
        );


        this.addRenderableWidget(
                Button.builder(Component.literal("End"), button -> {
                    selectedTab = 2;
                    showingWaypointInput = false;
                    refreshContent();
                }).bounds(centerX + 50, 40, 100, 20).build()
        );

        if (showingWaypointInput) {
            addWaypointInput();
        } else {
            addContentButtons();
        }
    }

    private void refreshContent() {
        clearWidgets();
        init();
    }

    private void addContentButtons() {

        GoldenCompassComponent data = compassStack.getOrDefault(
                ModDataComponents.GOLDEN_COMPASS_DATA.get(),
                GoldenCompassComponent.EMPTY
        );

        int centerX = this.width / 2;

        this.addRenderableWidget(
                Button.builder(Component.literal("Add Waypoint"), button -> {
                    openWaypointInput();
                }).bounds(centerX - 50, 100, 100, 20).build()
        );

        if(selectedTab == 0){

                    int size = data.getOverworldList().size();
                    for(int i = 0; i < size; i++){
                        Waypoint waypoint = data.getOverworldList().get(i);
                        String distance;
                        if (waypoint.position().dimension().equals(player.level().dimension())) {
                            BlockPos playerPos = player.blockPosition();
                            int x = playerPos.getX();
                            int y = playerPos.getY();
                            int z = playerPos.getZ();
                            BlockPos waypointPos = waypoint.position().pos();
                            int xpos = waypointPos.getX();
                            int ypos = waypointPos.getY();
                            int zpos = waypointPos.getZ();
                            distance = String.valueOf((int) Math.ceil(Math.sqrt(Math.pow(x - xpos, 2) + Math.pow(y - ypos, 2) + Math.pow(z - zpos, 2))));
                        }else{
                            distance = "N/A";
                        }
                        this.addRenderableWidget(
                                new WaypointButton(centerX - 50, 125 + i * 25, 100, 20, data.getOverworldList().get(i).name(), waypoint, distance, null));
                    }

        }else if(selectedTab == 1){

            int size = data.getNetherList().size();
            for(int i = 0; i < size; i++){
                Waypoint waypoint = data.getNetherList().get(i);
                String distance;
                if (waypoint.position().dimension().equals(player.level().dimension())) {
                    BlockPos playerPos = player.blockPosition();
                    int x = playerPos.getX();
                    int y = playerPos.getY();
                    int z = playerPos.getZ();
                    BlockPos waypointPos = waypoint.position().pos();
                    int xpos = waypointPos.getX();
                    int ypos = waypointPos.getY();
                    int zpos = waypointPos.getZ();
                    distance = String.valueOf((int) Math.ceil(Math.sqrt(Math.pow(x - xpos, 2) + Math.pow(y - ypos, 2) + Math.pow(z - zpos, 2))));
                }else{
                    distance = "N/A";
                }
                this.addRenderableWidget(
                        new WaypointButton(centerX - 50, 125 + i * 25, 100, 20, data.getNetherList().get(i).name(), waypoint, distance, null));
            }

        }else if(selectedTab == 2){

            int size = data.getEndList().size();
            for(int i = 0; i < size; i++){
                Waypoint waypoint = data.getEndList().get(i);
                String distance;
                if (waypoint.position().dimension().equals(player.level().dimension())) {
                    BlockPos playerPos = player.blockPosition();
                    int x = playerPos.getX();
                    int y = playerPos.getY();
                    int z = playerPos.getZ();
                    BlockPos waypointPos = waypoint.position().pos();
                    int xpos = waypointPos.getX();
                    int ypos = waypointPos.getY();
                    int zpos = waypointPos.getZ();
                    distance = String.valueOf((int) Math.ceil(Math.sqrt(Math.pow(x - xpos, 2) + Math.pow(y - ypos, 2) + Math.pow(z - zpos, 2))));
                }else{
                    distance = "N/A";
                }
                this.addRenderableWidget(
                        new WaypointButton(centerX - 50, 125 + i * 25, 100, 20, data.getEndList().get(i).name(), waypoint, distance, null));
            }

        }

    }

    private void openWaypointInput() {

        showingWaypointInput = true;
        inputError = "";

        refreshContent();
    }

    private void addWaypointInput() {

        int centerX = this.width / 2;

        waypointNameInput = new EditBox(
                this.font,
                centerX - 100,
                100,
                200,
                20,
                Component.literal("Waypoint Name")
        );

        waypointNameInput.setMaxLength(32);

        this.addRenderableWidget(waypointNameInput);

        this.addRenderableWidget(
                Button.builder(Component.literal("Save"), button -> {

                    String name = waypointNameInput.getValue().trim();

                    if (name.isEmpty()) {
                        inputError = "Name cannot be empty!";
                        return;
                    }

                    saveWaypoint(name);

                    showingWaypointInput = false;
                    inputError = "";

                    refreshContent();

                }).bounds(centerX - 100, 130, 95, 20).build()
        );

        // Cancel Button
        this.addRenderableWidget(
                Button.builder(Component.literal("Cancel"), button -> {

                    showingWaypointInput = false;
                    inputError = "";

                    refreshContent();

                }).bounds(centerX + 5, 130, 95, 20).build()
        );
    }

    private void saveWaypoint(String name) {

        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        BlockPos position = player.blockPosition();
        ResourceKey<Level> dimension = player.level().dimension();

        Waypoint waypoint = new Waypoint(
                name,
                GlobalPos.of(dimension, position)
        );

        GoldenCompassComponent data = compassStack.getOrDefault(ModDataComponents.GOLDEN_COMPASS_DATA.get(), GoldenCompassComponent.EMPTY);

        List<Waypoint> overworld = new ArrayList<>(data.overworldWaypoints());
        List<Waypoint> nether = new ArrayList<>(data.netherWaypoints());
        List<Waypoint> end = new ArrayList<>(data.endWaypoints());

        if (dimension.equals(Level.OVERWORLD)) {
            overworld.add(waypoint);
        } else if (dimension.equals(Level.NETHER)) {
            nether.add(waypoint);
        } else if (dimension.equals(Level.END)) {
            end.add(waypoint);
        }

        GoldenCompassComponent updatedData = new GoldenCompassComponent(
                overworld,
                nether,
                end
        );

        compassStack.set(
                ModDataComponents.GOLDEN_COMPASS_DATA.get(),
                updatedData
        );
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        renderBackground(guiGraphics, mouseX, mouseY, partialTick);

        super.render(guiGraphics, mouseX, mouseY, partialTick);

        guiGraphics.drawCenteredString(
                this.font,
                "Golden Compass",
                this.width / 2,
                15,
                0xFFFFFF
        );

        if (!inputError.isEmpty()) {
            guiGraphics.drawCenteredString(
                    this.font,
                    inputError,
                    this.width / 2,
                    160,
                    0xFF5555
            );
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}