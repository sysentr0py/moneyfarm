package com.moneyfarm.ds.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectionModeKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.Image;
import coil3.ImageLoader;
import coil3.Image_androidKt;
import coil3.compose.AsyncImagePainter;
import coil3.compose.AsyncImagePreviewHandler;
import coil3.compose.ImagePainter_androidKt;
import coil3.compose.LocalAsyncImagePreviewHandlerKt;
import coil3.request.ImageRequest;
import coil3.request.SuccessResult;
import com.moneyfarm.designSystem.R;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CoilAsyncImagePreview.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a4\u0010\u0000\u001a\u00020\u00012\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\t\u001a*\u0010\n\u001a\u00020\u00012\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"CoilAsyncImagePreview", "", "drawable", "", "loading", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(IZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "CoilAsyncLoadingImagePreview", "(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CoilAsyncImagePreviewKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoilAsyncImagePreview$lambda$2(int i, boolean z, Function2 function2, int i2, int i3, Composer composer, int i4) {
        CoilAsyncImagePreview(i, z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CoilAsyncLoadingImagePreview$lambda$3(int i, Function2 function2, int i2, int i3, Composer composer, int i4) {
        CoilAsyncLoadingImagePreview(i, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final void CoilAsyncImagePreview(final int i, boolean z, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3) {
        int i4;
        AsyncImagePreviewHandler asyncImagePreviewHandler;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-734483929);
        ComposerKt.sourceInformation(startRestartGroup, "C(CoilAsyncImagePreview)N(drawable,loading,content)19@845L7,34@1301L111:CoilAsyncImagePreview.kt#vva8t3");
        if ((i2 & 6) == 0) {
            i4 = (((i3 & 1) == 0 && startRestartGroup.changed(i)) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if (startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            startRestartGroup.startDefaults();
            if ((i2 & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i3 & 1) != 0) {
                    i = R.drawable.ic_markdown_list_item_biscotto;
                    i4 &= -15;
                }
                if (i5 != 0) {
                    z = false;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i3 & 1) != 0) {
                    i4 &= -15;
                }
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-734483929, i4, -1, "com.moneyfarm.ds.utils.CoilAsyncImagePreview (CoilAsyncImagePreview.kt:18)");
            }
            ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localInspectionMode);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (((Boolean) consume).booleanValue()) {
                startRestartGroup.startReplaceGroup(1847954903);
                ComposerKt.sourceInformation(startRestartGroup, "20@891L7");
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume2 = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final Context context = (Context) consume2;
                if (!z) {
                    startRestartGroup.startReplaceGroup(1848013121);
                    startRestartGroup.endReplaceGroup();
                    asyncImagePreviewHandler = new AsyncImagePreviewHandler() { // from class: com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt$CoilAsyncImagePreview$$inlined$AsyncImagePreviewHandlerNotNull$1
                        @Override // coil3.compose.AsyncImagePreviewHandler
                        public final Object handle(ImageLoader imageLoader, ImageRequest imageRequest, Continuation<? super AsyncImagePainter.State> continuation) {
                            Drawable drawable = context.getDrawable(i);
                            Intrinsics.checkNotNull(drawable);
                            Image asImage = Image_androidKt.asImage(drawable);
                            return new AsyncImagePainter.State.Success(ImagePainter_androidKt.m9922asPainter55t9rM$default(asImage, imageRequest.getContext(), 0, 2, null), new SuccessResult(asImage, imageRequest, null, null, null, false, false, 124, null));
                        }
                    };
                } else {
                    startRestartGroup.startReplaceGroup(1848142112);
                    ComposerKt.sourceInformation(startRestartGroup, "26@1063L163");
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1464402742, "CC(remember):CoilAsyncImagePreview.kt#9igjgp");
                    CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1 rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = CoilAsyncImagePreviewKt$CoilAsyncImagePreview$value$2$1.INSTANCE;
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    asyncImagePreviewHandler = (AsyncImagePreviewHandler) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endReplaceGroup();
                }
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(1848335211);
                startRestartGroup.endReplaceGroup();
                asyncImagePreviewHandler = AsyncImagePreviewHandler.Default;
            }
            CompositionLocalKt.CompositionLocalProvider(LocalAsyncImagePreviewHandlerKt.getLocalAsyncImagePreviewHandler().provides(asyncImagePreviewHandler), content, startRestartGroup, ((i4 >> 3) & b.p) | ProvidedValue.$stable);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        final int i6 = i;
        final boolean z2 = z;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CoilAsyncImagePreview$lambda$2;
                    CoilAsyncImagePreview$lambda$2 = CoilAsyncImagePreviewKt.CoilAsyncImagePreview$lambda$2(i6, z2, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    return CoilAsyncImagePreview$lambda$2;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if ((r8 & 1) != 0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CoilAsyncLoadingImagePreview(final int i, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3) {
        int i4;
        AsyncImagePreviewHandler asyncImagePreviewHandler;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1954467319);
        ComposerKt.sourceInformation(startRestartGroup, "C(CoilAsyncLoadingImagePreview)N(drawable,content)44@1689L7,50@1848L111:CoilAsyncImagePreview.kt#vva8t3");
        if ((i2 & 48) == 0) {
            i4 = (startRestartGroup.changedInstance(content) ? 32 : 16) | i2;
        } else {
            i4 = i2;
        }
        if (startRestartGroup.shouldExecute((i4 & 17) != 16, i4 & 1)) {
            startRestartGroup.startDefaults();
            if ((i2 & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i3 & 1) != 0) {
                    i = R.drawable.ic_markdown_list_item_biscotto;
                    i4 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1954467319, i4, -1, "com.moneyfarm.ds.utils.CoilAsyncLoadingImagePreview (CoilAsyncImagePreview.kt:43)");
                }
                ProvidableCompositionLocal<Boolean> localInspectionMode = InspectionModeKt.getLocalInspectionMode();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localInspectionMode);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (((Boolean) consume).booleanValue()) {
                    startRestartGroup.startReplaceGroup(1336014110);
                    ComposerKt.sourceInformation(startRestartGroup, "45@1735L7");
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume2 = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    asyncImagePreviewHandler = AsyncImagePreviewHandler.Default;
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(1336109001);
                    startRestartGroup.endReplaceGroup();
                    asyncImagePreviewHandler = AsyncImagePreviewHandler.Default;
                }
                CompositionLocalKt.CompositionLocalProvider(LocalAsyncImagePreviewHandlerKt.getLocalAsyncImagePreviewHandler().provides(asyncImagePreviewHandler), content, startRestartGroup, (i4 & b.p) | ProvidedValue.$stable);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CoilAsyncLoadingImagePreview$lambda$3;
                    CoilAsyncLoadingImagePreview$lambda$3 = CoilAsyncImagePreviewKt.CoilAsyncLoadingImagePreview$lambda$3(i, content, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    return CoilAsyncLoadingImagePreview$lambda$3;
                }
            });
        }
    }
}
