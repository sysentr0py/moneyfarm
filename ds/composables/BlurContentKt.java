package com.moneyfarm.ds.composables;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.BlurKt;
import androidx.compose.ui.draw.BlurredEdgeTreatment;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.GraphicsLayerScopeKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: BlurContent.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0019\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\f\u0010\b\u001a\u00020\t*\u00020\tH\u0002\u001a\u001c\u0010\n\u001a\u00020\t*\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002\u001a\u001b\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0005\"\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"blurContent", "Landroidx/compose/ui/Modifier;", "radius", "Landroidx/compose/ui/unit/Dp;", "blurContent-3ABfNKs", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "renderEffectBlur", "renderEffectBlur-3ABfNKs", "ensureARGB8888", "Landroid/graphics/Bitmap;", "scaleAndPad", "factor", "", "padding", "RENDER_SCRIPT_BLUR_ADJUSTMENT_FACTOR", "renderScriptBlur", "renderScriptBlur-3ABfNKs", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BlurContentKt {
    private static final float RENDER_SCRIPT_BLUR_ADJUSTMENT_FACTOR = 1.375f;

    /* renamed from: blurContent-3ABfNKs, reason: not valid java name */
    public static final Modifier m11359blurContent3ABfNKs(Modifier blurContent, float f) {
        Intrinsics.checkNotNullParameter(blurContent, "$this$blurContent");
        if (Build.VERSION.SDK_INT < 31) {
            return m11361renderScriptBlur3ABfNKs(blurContent, f);
        }
        return m11360renderEffectBlur3ABfNKs(blurContent, f);
    }

    /* renamed from: renderEffectBlur-3ABfNKs, reason: not valid java name */
    public static final Modifier m11360renderEffectBlur3ABfNKs(Modifier renderEffectBlur, float f) {
        Intrinsics.checkNotNullParameter(renderEffectBlur, "$this$renderEffectBlur");
        return BlurKt.m5605blurF8QBwvs(renderEffectBlur, f, BlurredEdgeTreatment.INSTANCE.m5615getUnboundedGoahg());
    }

    private static final Bitmap ensureARGB8888(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return bitmap;
        }
        Bitmap copy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        Intrinsics.checkNotNull(copy);
        return copy;
    }

    private static final Bitmap scaleAndPad(Bitmap bitmap, float f, float f2) {
        float f3 = 2 * f2;
        Bitmap createBitmap = Bitmap.createBitmap(MathKt.roundToInt((bitmap.getWidth() * f) + f3), MathKt.roundToInt((bitmap.getHeight() * f) + f3), Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(ensureARGB8888(bitmap), (Rect) null, new RectF(f2, f2, createBitmap.getWidth() - f2, createBitmap.getHeight() - f2), (Paint) null);
        return createBitmap;
    }

    /* renamed from: renderScriptBlur-3ABfNKs, reason: not valid java name */
    public static final Modifier m11361renderScriptBlur3ABfNKs(Modifier renderScriptBlur, final float f) {
        Intrinsics.checkNotNullParameter(renderScriptBlur, "$this$renderScriptBlur");
        return ComposedModifierKt.composed$default(renderScriptBlur, null, new Function3() { // from class: com.moneyfarm.ds.composables.BlurContentKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier renderScriptBlur_3ABfNKs$lambda$7;
                renderScriptBlur_3ABfNKs$lambda$7 = BlurContentKt.renderScriptBlur_3ABfNKs$lambda$7(f, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return renderScriptBlur_3ABfNKs$lambda$7;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier renderScriptBlur_3ABfNKs$lambda$7(float f, Modifier composed, Composer composer, int i) {
        final float f2;
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1956442510);
        ComposerKt.sourceInformation(composer, "C142@4664L23,143@4719L7,144@4752L53,145@4843L7,160@5333L50,160@5300L83,164@5405L1167:BlurContent.kt#o4hur0");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1956442510, i, -1, "com.moneyfarm.ds.composables.renderScriptBlur.<anonymous> (BlurContent.kt:142)");
        }
        final GraphicsLayer rememberGraphicsLayer = GraphicsLayerScopeKt.rememberGraphicsLayer(composer, 0);
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) consume;
        ComposerKt.sourceInformationMarkerStart(composer, -1054419837, "CC(remember):BlurContent.kt#9igjgp");
        boolean changed = composer.changed(context);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new RenderScriptBlurEngine(context);
            composer.updateRememberedValue(rememberedValue);
        }
        final RenderScriptBlurEngine renderScriptBlurEngine = (RenderScriptBlurEngine) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume2 = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final float mo808toPx0680j_4 = ((Density) consume2).mo808toPx0680j_4(Dp.m8848constructorimpl(f * RENDER_SCRIPT_BLUR_ADJUSTMENT_FACTOR));
        if (mo808toPx0680j_4 > 25.0f) {
            f2 = 25.0f / mo808toPx0680j_4;
            mo808toPx0680j_4 = 25.0f;
        } else {
            f2 = 1.0f;
        }
        ComposerKt.sourceInformationMarkerStart(composer, -1054401248, "CC(remember):BlurContent.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(renderScriptBlurEngine);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new Function1() { // from class: com.moneyfarm.ds.composables.BlurContentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    DisposableEffectResult renderScriptBlur_3ABfNKs$lambda$7$lambda$3$lambda$2;
                    renderScriptBlur_3ABfNKs$lambda$7$lambda$3$lambda$2 = BlurContentKt.renderScriptBlur_3ABfNKs$lambda$7$lambda$3$lambda$2(RenderScriptBlurEngine.this, (DisposableEffectScope) obj);
                    return renderScriptBlur_3ABfNKs$lambda$7$lambda$3$lambda$2;
                }
            };
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(renderScriptBlurEngine, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) rememberedValue2, composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1054397827, "CC(remember):BlurContent.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(rememberGraphicsLayer) | composer.changed(f2) | composer.changed(mo808toPx0680j_4) | composer.changedInstance(renderScriptBlurEngine);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.moneyfarm.ds.composables.BlurContentKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5;
                    renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5 = BlurContentKt.renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5(GraphicsLayer.this, f2, mo808toPx0680j_4, renderScriptBlurEngine, (ContentDrawScope) obj);
                    return renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(composed, (Function1) rememberedValue3);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return drawWithContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5(GraphicsLayer graphicsLayer, float f, float f2, RenderScriptBlurEngine renderScriptBlurEngine, final ContentDrawScope drawWithContent) {
        Object runBlocking$default;
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        ContentDrawScope contentDrawScope = drawWithContent;
        DrawScope.m6681recordJVtK1S4$default(contentDrawScope, graphicsLayer, 0L, new Function1() { // from class: com.moneyfarm.ds.composables.BlurContentKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5$lambda$4;
                renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5$lambda$4 = BlurContentKt.renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5$lambda$4(ContentDrawScope.this, (DrawScope) obj);
                return renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5$lambda$4;
            }
        }, 1, null);
        runBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new BlurContentKt$renderScriptBlur$1$2$1$bitmap$1(graphicsLayer, null), 1, null);
        float f3 = 2;
        DrawScope.m6666drawImageAZ2fEMs$default(contentDrawScope, AndroidImageBitmap_androidKt.asImageBitmap(renderScriptBlurEngine.blur(scaleAndPad(AndroidImageBitmap_androidKt.asAndroidBitmap((ImageBitmap) runBlocking$default), f, f2), f2)), 0L, 0L, IntOffset.m8970constructorimpl((MathKt.roundToInt((Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() >> 32)) - ((int) (r12 >> 32))) / f3) << 32) | (MathKt.roundToInt((Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) - ((int) (r12 & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR))) / f3) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), IntSize.m9014constructorimpl((MathKt.roundToInt(r5.getWidth() / f) << 32) | (MathKt.roundToInt(r5.getHeight() / f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), 0.0f, null, null, 0, 0, DescriptorProtos.Edition.EDITION_PROTO2_VALUE, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit renderScriptBlur_3ABfNKs$lambda$7$lambda$6$lambda$5$lambda$4(ContentDrawScope contentDrawScope, DrawScope record) {
        Intrinsics.checkNotNullParameter(record, "$this$record");
        contentDrawScope.drawContent();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult renderScriptBlur_3ABfNKs$lambda$7$lambda$3$lambda$2(final RenderScriptBlurEngine renderScriptBlurEngine, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.moneyfarm.ds.composables.BlurContentKt$renderScriptBlur_3ABfNKs$lambda$7$lambda$3$lambda$2$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                RenderScriptBlurEngine.this.dispose();
            }
        };
    }
}
