package net.minecraft.util;

// TODO: MC 1.21.5 Migration stub
// This class was introduced/changed in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public class FastColor {
    public static class ARGB32 {
        public static int alpha(int color) {
            return (color >> 24) & 0xFF;
        }

        public static int red(int color) {
            return (color >> 16) & 0xFF;
        }

        public static int green(int color) {
            return (color >> 8) & 0xFF;
        }

        public static int blue(int color) {
            return color & 0xFF;
        }

        public static int color(int alpha, int red, int green, int blue) {
            return (alpha << 24) | (red << 16) | (green << 8) | blue;
        }

        public static int color(int red, int green, int blue) {
            return color(255, red, green, blue);
        }
    }
}
