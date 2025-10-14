package com.mojang.blaze3d.platform;

// TODO: MC 1.21.5 Migration stub
// This class was relocated/changed in MC 1.21.5
// Temporary stub for compilation - needs proper implementation

public class GlStateManager {
    public static class BlendState {
        public BlendState() {}
    }

    public static class ColorMask {
        public ColorMask(boolean red, boolean green, boolean blue, boolean alpha) {}
    }

    public static class DepthTest {
        public DepthTest() {}
    }

    public static class SourceFactor {
        public SourceFactor() {}
    }

    public static class DestFactor {
        public DestFactor() {}
    }

    public static void _disableBlend() {}
    public static void _enableBlend() {}
    public static void _blendFunc(int srcFactor, int dstFactor) {}
    public static void _blendFuncSeparate(int srcFactorRGB, int dstFactorRGB, int srcFactorAlpha, int dstFactorAlpha) {}
    public static void _depthMask(boolean flag) {}
    public static void _colorMask(boolean red, boolean green, boolean blue, boolean alpha) {}
}
