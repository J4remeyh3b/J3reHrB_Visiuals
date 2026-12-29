package dev.j3rehrb.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.List;

public final class VisualsScreen extends Screen {
    private static final int BG = 0xE9100D20;
    private static final int PANEL = 0xE91A1730;
    private static final int CARD = 0xE9272340;
    private static final int BORDER = 0xFF7042B8;
    private static final int PINK = 0xFFFF4DA6;
    private static final int TEXT = 0xFFF4EEFF;
    private static final int MUTED = 0xFFB8A9D6;

    private String page = "All modules";
    private String selected = "Obsidian";
    private int scroll = 0;

    private static final List<String> TEXTURES = List.of(
        "Obsidian", "Crystals", "Respawn Anchor", "Glowstone",
        "Elytra", "Golden Apples", "Cobwebs", "Pearls",
        "XP Bottles", "Totems", "Ancient Debris", "Inventory",
        "Netherite Armor", "Diamond Armor", "Crosshair", "Fire"
    );
    private static final List<String> EXTRAS = List.of(
        "Glint", "Crystal Glow", "Skies", "Armor Trim", "Item Scale",
        "Spotify", "Background", "Visibility", "HUD"
    );
    private static final List<String> PVP = List.of(
        "Low Shield", "Hitboxes", "Clean PvP", "Kits",
        "Shield Status", "Hit Color", "Particles", "Kill Effects"
    );

    public VisualsScreen() {
        super(Text.literal(J3reHrBVisuals.TITLE));
    }

    @Override
    public boolean shouldPause() { return false; }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        this.renderBackground(ctx, mouseX, mouseY, delta);
        int w = Math.min(width - 28, 1120);
        int h = Math.min(height - 28, 680);
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        ctx.fill(x, y, x + w, y + h, BG);
        outline(ctx, x, y, w, h, BORDER);
        ctx.drawText(textRenderer, Text.literal(J3reHrBVisuals.TITLE)
            .formatted(Formatting.LIGHT_PURPLE, Formatting.BOLD), x + 18, y + 13, 0xFFE56BFF, true);

        drawButton(ctx, x + 230, y + 8, 92, 26, "Cosmetics", false);
        drawButton(ctx, x + 328, y + 8, 72, 26, "Discord", true);
        drawButton(ctx, x + w - 160, y + 8, 140, 26, "Search ...", false);

        String[] tabs = {"All modules", "Import", "Textures", "Extras", "PvP", "Hitboxes", "Invsee"};
        int tx = x + 18;
        int tabY = y + 48;
        for (String tab : tabs) {
            int tw = textRenderer.getWidth(tab) + 22;
            drawButton(ctx, tx, tabY, tw, 25, tab, page.equals(tab));
            tx += tw + 5;
        }

        int contentY = y + 83;
        int contentH = h - 112;
        int leftW = (int)(w * 0.60);
        int midW = (int)(w * 0.20);
        int gap = 10;
        drawPanel(ctx, x + 10, contentY, leftW, contentH, "Textures", "Customize blocks and items", "16");
        drawPanel(ctx, x + 20 + leftW, contentY, midW, contentH, "Extras", "Effects and menu style", "9");
        int rightX = x + 30 + leftW + midW;
        int rightW = w - (rightX - x) - 10;
        drawPanel(ctx, rightX, contentY, rightW, contentH, "PvP", "Visibility and loadouts", "8");

        drawCards(ctx, x + 18, contentY + 62, leftW - 16, contentH - 72, TEXTURES, 2, mouseX, mouseY);
        drawCards(ctx, x + 28 + leftW, contentY + 62, midW - 16, contentH - 72, EXTRAS, 1, mouseX, mouseY);
        drawCards(ctx, rightX + 8, contentY + 62, rightW - 16, contentH - 72, PVP, 1, mouseX, mouseY);

        ctx.drawCenteredTextWithShadow(textRenderer, "ESC to save and close", width / 2, y + h - 20, 0xFFCDA8FF);
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawPanel(DrawContext c, int x, int y, int w, int h, String title, String subtitle, String count) {
        c.fill(x, y, x + w, y + h, PANEL);
        outline(c, x, y, w, h, BORDER);
        c.fill(x + 12, y + 13, x + 15, y + 30, PINK);
        c.drawText(textRenderer, title, x + 22, y + 12, TEXT, true);
        c.drawText(textRenderer, subtitle, x + 12, y + 35, MUTED, false);
        c.fill(x + w - 42, y + 12, x + w - 12, y + 31, 0xFF68104C);
        c.drawCenteredTextWithShadow(textRenderer, count, x + w - 27, y + 17, 0xFFFFA6D7);
    }

    private void drawCards(DrawContext c, int x, int y, int w, int h, List<String> entries, int columns, int mx, int my) {
        int gap = 7;
        int rows = (int)Math.ceil(entries.size() / (double)columns);
        int cardH = Math.min(58, Math.max(43, (h - (rows - 1) * gap) / rows));
        int cardW = (w - (columns - 1) * gap) / columns;
        for (int i = 0; i < entries.size(); i++) {
            int col = i % columns;
            int row = i / columns;
            int cx = x + col * (cardW + gap);
            int cy = y + row * (cardH + gap);
            boolean hover = mx >= cx && mx <= cx + cardW && my >= cy && my <= cy + cardH;
            c.fill(cx, cy, cx + cardW, cy + cardH, hover ? 0xFF35264C : CARD);
            outline(c, cx, cy, cardW, cardH, entries.get(i).equals(selected) ? PINK : 0xFF51416D);
            c.fill(cx + 9, cy + 10, cx + 39, cy + 40, 0xFF171426);
            drawItemIcon(c, entries.get(i), cx + 12, cy + 13);
            c.drawText(textRenderer, entries.get(i), cx + 48, cy + 10, TEXT, true);
            c.drawText(textRenderer, "Open settings", cx + 48, cy + 29, MUTED, false);
        }
    }

    private void drawItemIcon(DrawContext c, String name, int x, int y) {
        ItemStack stack = switch (name) {
            case "Obsidian" -> new ItemStack(Items.OBSIDIAN);
            case "Crystals" -> new ItemStack(Items.END_CRYSTAL);
            case "Respawn Anchor" -> new ItemStack(Items.RESPAWN_ANCHOR);
            case "Glowstone" -> new ItemStack(Items.GLOWSTONE);
            case "Elytra" -> new ItemStack(Items.ELYTRA);
            case "Golden Apples" -> new ItemStack(Items.GOLDEN_APPLE);
            case "Cobwebs" -> new ItemStack(Items.COBWEB);
            case "Pearls" -> new ItemStack(Items.ENDER_PEARL);
            case "XP Bottles" -> new ItemStack(Items.EXPERIENCE_BOTTLE);
            case "Totems" -> new ItemStack(Items.TOTEM_OF_UNDYING);
            case "Ancient Debris" -> new ItemStack(Items.ANCIENT_DEBRIS);
            case "Inventory" -> new ItemStack(Items.CHEST);
            case "Netherite Armor" -> new ItemStack(Items.NETHERITE_CHESTPLATE);
            case "Diamond Armor" -> new ItemStack(Items.DIAMOND_CHESTPLATE);
            case "Fire" -> new ItemStack(Items.FIRE_CHARGE);
            default -> ItemStack.EMPTY;
        };
        if (!stack.isEmpty()) {
            c.drawItem(stack, x, y);
        } else {
            c.drawCenteredTextWithShadow(textRenderer, "✦", x + 12, y + 8, 0xFFE5A6FF);
        }
    }

    private void drawButton(DrawContext c, int x, int y, int w, int h, String label, boolean active) {
        c.fill(x, y, x + w, y + h, active ? 0xFF7C1A68 : 0xFF211B35);
        outline(c, x, y, w, h, active ? PINK : 0xFF594477);
        c.drawCenteredTextWithShadow(textRenderer, label, x + w / 2, y + 8, TEXT);
    }

    private static void outline(DrawContext c, int x, int y, int w, int h, int color) {
        c.fill(x, y, x + w, y + 1, color);
        c.fill(x, y + h - 1, x + w, y + h, color);
        c.fill(x, y, x + 1, y + h, color);
        c.fill(x + w - 1, y, x + w, y + h, color);
    }

}
