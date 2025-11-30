package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SliceModifier.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001ac\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\b26\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00180\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001cH\u0002\u001a\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020 H\u0002\u001a\u001b\u0010!\u001a\u00020\"*\u00020\"2\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"sliceBackground", "Landroidx/compose/ui/Modifier;", "isTop", "", "isBottom", "strokeSize", "Landroidx/compose/ui/unit/Dp;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "borderColor", "borderCornerSize", "Landroidx/compose/foundation/shape/CornerBasedShape;", "sliceBackground-83Szm6w", "(Landroidx/compose/ui/Modifier;ZZFJJLandroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "drawBorder", "shape", TypedValues.Custom.S_COLOR, "exclusionPath", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Size;", "Lkotlin/ParameterName;", "name", RRWebVideoEvent.JsonKeys.SIZE, "", "Landroidx/compose/ui/graphics/Path;", "drawBorder-qhTmNto", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/shape/CornerBasedShape;FJLkotlin/jvm/functions/Function2;)Landroidx/compose/ui/Modifier;", "createInsetRect", "Landroidx/compose/ui/geometry/Rect;", "widthPx", "roundedRect", "createInsetRoundedRect", "Landroidx/compose/ui/geometry/RoundRect;", "shrink", "Landroidx/compose/ui/geometry/CornerRadius;", "value", "shrink-Kibmq7A", "(JF)J", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class SliceModifierKt {
    /* renamed from: sliceBackground-83Szm6w, reason: not valid java name */
    public static final Modifier m12157sliceBackground83Szm6w(Modifier sliceBackground, final boolean z, final boolean z2, float f, long j, long j2, CornerBasedShape cornerBasedShape, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(sliceBackground, "$this$sliceBackground");
        ComposerKt.sourceInformationMarkerStart(composer, -2044185560, "C(sliceBackground)N(isTop,isBottom,strokeSize:c#ui.unit.Dp,backgroundColor:c#ui.graphics.Color,borderColor:c#ui.graphics.Color,borderCornerSize)29@1094L6,30@1166L6,31@1259L6,42@1762L387:SliceModifier.kt#o4hur0");
        float m8848constructorimpl = (i2 & 4) != 0 ? Dp.m8848constructorimpl(1) : f;
        long m12634getRegular0d7_KjU = (i2 & 8) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSecondary().m12634getRegular0d7_KjU() : j;
        long m12586getLightest0d7_KjU = (i2 & 16) != 0 ? MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU() : j2;
        CornerBasedShape medium = (i2 & 32) != 0 ? MoneyfarmTheme.INSTANCE.getShapes(composer, 6).getMedium() : cornerBasedShape;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2044185560, i, -1, "com.moneyfarm.ds.composables.sliceBackground (SliceModifier.kt:32)");
        }
        CornerBasedShape copy = medium.copy(z ? medium.getTopStart() : CornerSizeKt.getZeroCornerSize(), z ? medium.getTopEnd() : CornerSizeKt.getZeroCornerSize(), z2 ? medium.getBottomEnd() : CornerSizeKt.getZeroCornerSize(), z2 ? medium.getBottomStart() : CornerSizeKt.getZeroCornerSize());
        Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(sliceBackground, copy), m12634getRegular0d7_KjU, null, 2, null);
        ComposerKt.sourceInformationMarkerStart(composer, -1662242133, "CC(remember):SliceModifier.kt#9igjgp");
        boolean z3 = ((((i & 896) ^ 384) > 256 && composer.changed(z2)) || (i & 384) == 256) | ((((i & b.p) ^ 48) > 32 && composer.changed(z)) || (i & 48) == 32);
        Object rememberedValue = composer.rememberedValue();
        if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function2() { // from class: com.moneyfarm.ds.composables.SliceModifierKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Path sliceBackground_83Szm6w$lambda$2$lambda$1;
                    sliceBackground_83Szm6w$lambda$2$lambda$1 = SliceModifierKt.sliceBackground_83Szm6w$lambda$2$lambda$1(z2, z, (Size) obj, ((Float) obj2).floatValue());
                    return sliceBackground_83Szm6w$lambda$2$lambda$1;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier m12155drawBorderqhTmNto = m12155drawBorderqhTmNto(m646backgroundbw27NRU$default, copy, m8848constructorimpl, m12586getLightest0d7_KjU, (Function2) rememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return m12155drawBorderqhTmNto;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path sliceBackground_83Szm6w$lambda$2$lambda$1(boolean z, boolean z2, Size size, float f) {
        Path Path = AndroidPath_androidKt.Path();
        if (!z) {
            float intBitsToFloat = Float.intBitsToFloat((int) (size.m5908unboximpl() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) - f;
            Path.addRect$default(Path, RectKt.m5874Recttz77jQw(Offset.m5826constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Size.m5894constructorimpl((Float.floatToRawIntBits(Float.intBitsToFloat((int) (size.m5908unboximpl() >> 32)) - (2 * f)) << 32) | (Float.floatToRawIntBits(f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR))), null, 2, null);
        }
        if (!z2) {
            Path.addRect$default(Path, RectKt.m5874Recttz77jQw(Offset.m5826constructorimpl((Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Size.m5894constructorimpl((Float.floatToRawIntBits(f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (size.m5908unboximpl() >> 32)) - (2 * f)) << 32))), null, 2, null);
        }
        return Path;
    }

    /* renamed from: drawBorder-qhTmNto, reason: not valid java name */
    private static final Modifier m12155drawBorderqhTmNto(Modifier modifier, final CornerBasedShape cornerBasedShape, final float f, final long j, final Function2<? super Size, ? super Float, ? extends Path> function2) {
        return DrawModifierKt.drawWithContent(modifier, new Function1() { // from class: com.moneyfarm.ds.composables.SliceModifierKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit drawBorder_qhTmNto$lambda$3;
                drawBorder_qhTmNto$lambda$3 = SliceModifierKt.drawBorder_qhTmNto$lambda$3(f, cornerBasedShape, function2, j, (ContentDrawScope) obj);
                return drawBorder_qhTmNto$lambda$3;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit drawBorder_qhTmNto$lambda$3(float f, CornerBasedShape cornerBasedShape, Function2 function2, long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        Density Density = DensityKt.Density(drawWithContent.getDensity(), drawWithContent.getFontScale());
        float f2 = drawWithContent.mo808toPx0680j_4(f);
        Outline mo710createOutlinePq9zytI = cornerBasedShape.mo710createOutlinePq9zytI(drawWithContent.mo6683getSizeNHjbRc(), drawWithContent.getLayoutDirection(), Density);
        Path Path = AndroidPath_androidKt.Path();
        Path Path2 = AndroidPath_androidKt.Path();
        if (mo710createOutlinePq9zytI instanceof Outline.Generic) {
            return Unit.INSTANCE;
        }
        if (mo710createOutlinePq9zytI instanceof Outline.Rectangle) {
            Outline.Rectangle rectangle = (Outline.Rectangle) mo710createOutlinePq9zytI;
            Path.addRect$default(Path, rectangle.getRect(), null, 2, null);
            Path.addRect$default(Path2, createInsetRect(f2, rectangle.getRect()), null, 2, null);
        } else {
            if (!(mo710createOutlinePq9zytI instanceof Outline.Rounded)) {
                throw new NoWhenBranchMatchedException();
            }
            Outline.Rounded rounded = (Outline.Rounded) mo710createOutlinePq9zytI;
            Path.addRoundRect$default(Path, rounded.getRoundRect(), null, 2, null);
            Path.addRoundRect$default(Path2, createInsetRoundedRect(f2, rounded.getRoundRect()), null, 2, null);
        }
        Path.mo5968opN5in7k0(Path, Path2, PathOperation.INSTANCE.m6408getDifferenceb3I0S0c());
        Path.mo5968opN5in7k0(Path, (Path) function2.invoke(Size.m5891boximpl(drawWithContent.mo6683getSizeNHjbRc()), Float.valueOf(f2)), PathOperation.INSTANCE.m6408getDifferenceb3I0S0c());
        DrawScope.m6673drawPathLG529CI$default(drawWithContent, Path, j, 0.0f, null, null, 0, 60, null);
        return Unit.INSTANCE;
    }

    private static final Rect createInsetRect(float f, Rect rect) {
        return new Rect(f, f, (rect.getRight() - rect.getLeft()) - f, (rect.getBottom() - rect.getTop()) - f);
    }

    private static final RoundRect createInsetRoundedRect(float f, RoundRect roundRect) {
        return new RoundRect(f, f, roundRect.getWidth() - f, roundRect.getHeight() - f, m12156shrinkKibmq7A(roundRect.m5884getTopLeftCornerRadiuskKHJgLs(), f), m12156shrinkKibmq7A(roundRect.m5885getTopRightCornerRadiuskKHJgLs(), f), m12156shrinkKibmq7A(roundRect.m5883getBottomRightCornerRadiuskKHJgLs(), f), m12156shrinkKibmq7A(roundRect.m5882getBottomLeftCornerRadiuskKHJgLs(), f), null);
    }

    /* renamed from: shrink-Kibmq7A, reason: not valid java name */
    private static final long m12156shrinkKibmq7A(long j, float f) {
        float max = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f);
        float max2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) - f);
        return CornerRadius.m5788constructorimpl((Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
    }
}
