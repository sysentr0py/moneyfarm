package com.moneyfarm.ds.composables;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.compose.AsyncImagePainter;
import coil3.compose.SingletonSubcomposeAsyncImageKt;
import coil3.compose.SubcomposeAsyncImageScope;
import coil3.request.ImageRequest;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.ds.utils.CoilAsyncImagePreviewKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteImage.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a7\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0002\u0010\f\u001a\u0011\u0010\r\u001a\u00020\u0001*\u00020\u000eH\u0003¢\u0006\u0002\u0010\u000f\u001a\u0019\u0010\u0010\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u0012\u001a2\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010\u001a\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\u001a\r\u0010 \u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c\u001a\r\u0010\"\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\u001c¨\u0006#"}, d2 = {"RemoteImage", "", "url", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "modifier", "Landroidx/compose/ui/Modifier;", "placeholder", "Lcom/moneyfarm/ds/components/models/Illustration;", "(Ljava/lang/String;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/components/models/Illustration;Landroidx/compose/runtime/Composer;II)V", "RemoteImageImpl", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lcom/moneyfarm/ds/components/models/Illustration;Landroidx/compose/runtime/Composer;II)V", "RemoteLoadingPlaceHolder", "Landroidx/compose/foundation/layout/BoxScope;", "(Landroidx/compose/foundation/layout/BoxScope;Landroidx/compose/runtime/Composer;I)V", "RemoteErrorPlaceHolder", "placeHolder", "(Landroidx/compose/foundation/layout/BoxScope;Lcom/moneyfarm/ds/components/models/Illustration;Landroidx/compose/runtime/Composer;I)V", "Preview", "mockImage", "", "loading", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "RemoteImageWithShapePreview", "(Landroidx/compose/runtime/Composer;I)V", "RemoteImageWithoutShapePreview", "RemoteImageWithShapeLoadingPreview", "RemoteImageWithoutShapeLoadingPreview", "RemoteImagePlaceholderWithShapePreview", "RemoteImagePlaceholderHugeIconWithShapePreview", "RemoteImageNoPlaceholderPreview", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class RemoteImageKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$11(boolean z, boolean z2, Function2 function2, int i, int i2, Composer composer, int i3) {
        Preview(z, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteErrorPlaceHolder$lambda$7(BoxScope boxScope, Illustration illustration, int i, Composer composer, int i2) {
        RemoteErrorPlaceHolder(boxScope, illustration, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImage$lambda$1(String str, Shape shape, Modifier modifier, Illustration illustration, int i, int i2, Composer composer, int i3) {
        RemoteImage(str, shape, modifier, illustration, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageImpl$lambda$4(String str, Modifier modifier, Illustration illustration, int i, int i2, Composer composer, int i3) {
        RemoteImageImpl(str, modifier, illustration, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageNoPlaceholderPreview$lambda$18(int i, Composer composer, int i2) {
        RemoteImageNoPlaceholderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImagePlaceholderHugeIconWithShapePreview$lambda$17(int i, Composer composer, int i2) {
        RemoteImagePlaceholderHugeIconWithShapePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImagePlaceholderWithShapePreview$lambda$16(int i, Composer composer, int i2) {
        RemoteImagePlaceholderWithShapePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageWithShapeLoadingPreview$lambda$14(int i, Composer composer, int i2) {
        RemoteImageWithShapeLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageWithShapePreview$lambda$12(int i, Composer composer, int i2) {
        RemoteImageWithShapePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageWithoutShapeLoadingPreview$lambda$15(int i, Composer composer, int i2) {
        RemoteImageWithoutShapeLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageWithoutShapePreview$lambda$13(int i, Composer composer, int i2) {
        RemoteImageWithoutShapePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteLoadingPlaceHolder$lambda$5(BoxScope boxScope, int i, Composer composer, int i2) {
        RemoteLoadingPlaceHolder(boxScope, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void RemoteImage(final String str, final Shape shape, Modifier modifier, Illustration illustration, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Illustration illustration2;
        final Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-1360909005);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImage)N(url,shape,modifier,placeholder):RemoteImage.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(shape) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                illustration2 = illustration;
                i3 |= startRestartGroup.changed(illustration2) ? 2048 : 1024;
                if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                    companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i4 != 0) {
                        illustration2 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1360909005, i3, -1, "com.moneyfarm.ds.composables.RemoteImage (RemoteImage.kt:33)");
                    }
                    if (shape != null) {
                        startRestartGroup.startReplaceGroup(1651277562);
                        ComposerKt.sourceInformation(startRestartGroup, "40@1754L6,42@1859L6,35@1527L773");
                        Modifier m658borderxT4_qwU = BorderKt.m658borderxT4_qwU(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(AspectRatioKt.aspectRatio(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), 1.0f, true), shape), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12586getLightest0d7_KjU(), null, 2, null), Dp.m8848constructorimpl(3), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getSpace().getSecondary().m12634getRegular0d7_KjU(), shape);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                        Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m658borderxT4_qwU);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(startRestartGroup.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        startRestartGroup.startReusableNode();
                        if (startRestartGroup.getInserting()) {
                            startRestartGroup.createNode(constructor);
                        } else {
                            startRestartGroup.useNode();
                        }
                        Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                        Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                            m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                            m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                        }
                        Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1112136386, "C49@2051L239:RemoteImage.kt#o4hur0");
                        RemoteImageImpl(str, ClipKt.clip(PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8848constructorimpl(1)), shape), illustration2, startRestartGroup, (i3 & 14) | ((i3 >> 3) & 896), 0);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.endReplaceGroup();
                    } else {
                        startRestartGroup.startReplaceGroup(1652049369);
                        ComposerKt.sourceInformation(startRestartGroup, "59@2322L230");
                        RemoteImageImpl(str, AspectRatioKt.aspectRatio(SizeKt.fillMaxHeight$default(companion, 0.0f, 1, null), 1.0f, true), illustration2, startRestartGroup, (i3 & 14) | ((i3 >> 3) & 896), 0);
                        startRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                }
                final Illustration illustration3 = illustration2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit RemoteImage$lambda$1;
                            RemoteImage$lambda$1 = RemoteImageKt.RemoteImage$lambda$1(str, shape, companion, illustration3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return RemoteImage$lambda$1;
                        }
                    });
                    return;
                }
                return;
            }
            illustration2 = illustration;
            if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            }
            final Illustration illustration32 = illustration2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        illustration2 = illustration;
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
        }
        final Illustration illustration322 = illustration2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void RemoteImageImpl(final String str, Modifier modifier, Illustration illustration, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Illustration illustration2;
        Composer composer2;
        final Modifier modifier3;
        final Illustration illustration3;
        ScopeUpdateScope endRestartGroup;
        int i5;
        Modifier modifier4;
        Composer startRestartGroup = composer.startRestartGroup(-1970749666);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImageImpl)N(url,modifier,placeholder)72@2752L7,80@2987L95,71@2688L401:RemoteImage.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                illustration2 = illustration;
                i3 |= startRestartGroup.changed(illustration2) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    illustration3 = illustration2;
                } else {
                    if (i6 != 0) {
                        modifier4 = Modifier.INSTANCE;
                        i5 = i4;
                    } else {
                        i5 = i4;
                        modifier4 = modifier2;
                    }
                    final Illustration illustration4 = i5 != 0 ? null : illustration2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1970749666, i3, -1, "com.moneyfarm.ds.composables.RemoteImageImpl (RemoteImage.kt:70)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    Illustration illustration5 = illustration4;
                    composer2 = startRestartGroup;
                    SingletonSubcomposeAsyncImageKt.m9930SubcomposeAsyncImagenc27qi8(new ImageRequest.Builder((Context) consume).data(str).build(), null, modifier4, null, ComposableSingletons$RemoteImageKt.INSTANCE.getLambda$237357111$designSystem_playStoreRelease(), null, ComposableLambdaKt.rememberComposableLambda(-1684289343, true, new Function4() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                            Unit RemoteImageImpl$lambda$3;
                            RemoteImageImpl$lambda$3 = RemoteImageKt.RemoteImageImpl$lambda$3(Illustration.this, (SubcomposeAsyncImageScope) obj, (AsyncImagePainter.State.Error) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            return RemoteImageImpl$lambda$3;
                        }
                    }, startRestartGroup, 54), null, null, null, null, ContentScale.INSTANCE.getInside(), 0.0f, null, 0, false, composer2, ((i3 << 3) & 896) | 1597488, 48, 63400);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    illustration3 = illustration5;
                    modifier3 = modifier4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit RemoteImageImpl$lambda$4;
                            RemoteImageImpl$lambda$4 = RemoteImageKt.RemoteImageImpl$lambda$4(str, modifier3, illustration3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return RemoteImageImpl$lambda$4;
                        }
                    });
                    return;
                }
                return;
            }
            illustration2 = illustration;
            if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        illustration2 = illustration;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteImageImpl$lambda$3(Illustration illustration, SubcomposeAsyncImageScope SubcomposeAsyncImage, AsyncImagePainter.State.Error it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(SubcomposeAsyncImage, "$this$SubcomposeAsyncImage");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):RemoteImage.kt#o4hur0");
        if ((i & 6) == 0) {
            i |= composer.changed(SubcomposeAsyncImage) ? 4 : 2;
        }
        if (composer.shouldExecute((i & 131) != 130, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1684289343, i, -1, "com.moneyfarm.ds.composables.RemoteImageImpl.<anonymous> (RemoteImage.kt:81)");
            }
            if (illustration == null) {
                composer.startReplaceGroup(1439130438);
            } else {
                composer.startReplaceGroup(1439130439);
                ComposerKt.sourceInformation(composer, "*81@3035L35");
                RemoteErrorPlaceHolder(SubcomposeAsyncImage, illustration, composer, i & 14);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RemoteLoadingPlaceHolder(final BoxScope boxScope, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-18691993);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteLoadingPlaceHolder)93@3269L15,89@3159L131:RemoteImage.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-18691993, i2, -1, "com.moneyfarm.ds.composables.RemoteLoadingPlaceHolder (RemoteImage.kt:88)");
            }
            BoxKt.Box(MfShimmerKt.m12098mfShimmerFAJjwEA(SizeKt.fillMaxSize$default(boxScope.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0.0f, 1, null), true, 0L, null, 0L, null, null, startRestartGroup, 48, 62), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteLoadingPlaceHolder$lambda$5;
                    RemoteLoadingPlaceHolder$lambda$5 = RemoteImageKt.RemoteLoadingPlaceHolder$lambda$5(BoxScope.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteLoadingPlaceHolder$lambda$5;
                }
            });
        }
    }

    private static final void RemoteErrorPlaceHolder(final BoxScope boxScope, final Illustration illustration, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1466917475);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteErrorPlaceHolder)N(placeHolder)102@3445L738:RemoteImage.kt#o4hur0");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(illustration) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1466917475, i2, -1, "com.moneyfarm.ds.composables.RemoteErrorPlaceHolder (RemoteImage.kt:98)");
            }
            Modifier fillMaxSize = SizeKt.fillMaxSize(Modifier.INSTANCE, 0.375f);
            Modifier matchParentSize = boxScope.matchParentSize(Modifier.INSTANCE);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, matchParentSize);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -574713191, "C:RemoteImage.kt#o4hur0");
            if (illustration instanceof Illustration.Drawable) {
                startRestartGroup.startReplaceGroup(-574666320);
                ComposerKt.sourceInformation(startRestartGroup, "106@3660L32,104@3585L213");
                ImageKt.Image(PainterResources_androidKt.painterResource(((Illustration.Drawable) illustration).m11297unboximpl(), startRestartGroup, 0), (String) null, fillMaxSize, (Alignment) null, ContentScale.INSTANCE.getFit(), 0.0f, (ColorFilter) null, startRestartGroup, 25008, 104);
                startRestartGroup.endReplaceGroup();
            } else if (illustration instanceof Illustration.Icon) {
                startRestartGroup.startReplaceGroup(1366943737);
                ComposerKt.sourceInformation(startRestartGroup, "115@4008L6,111@3836L220");
                UniconKt.m12227UniconfWhpE4E(((Illustration.Icon) illustration).m11304unboximpl(), null, fillMaxSize, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, 6).getInterface().getNeutral().m12587getRegular0d7_KjU(), false, 0, startRestartGroup, 432, 48);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(illustration instanceof Illustration.Url)) {
                    startRestartGroup.startReplaceGroup(1366934186);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-574166693);
                startRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteErrorPlaceHolder$lambda$7;
                    RemoteErrorPlaceHolder$lambda$7 = RemoteImageKt.RemoteErrorPlaceHolder$lambda$7(BoxScope.this, illustration, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteErrorPlaceHolder$lambda$7;
                }
            });
        }
    }

    private static final void Preview(final boolean z, final boolean z2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1916035816);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(mockImage,loading,content)127@4319L317,127@4304L332:RemoteImage.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(function2) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                z2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1916035816, i3, -1, "com.moneyfarm.ds.composables.Preview (RemoteImage.kt:126)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1522958572, true, new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$10;
                    Preview$lambda$10 = RemoteImageKt.Preview$lambda$10(z, z2, function2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$10;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final boolean z3 = z2;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$11;
                    Preview$lambda$11 = RemoteImageKt.Preview$lambda$11(z, z3, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10(boolean z, boolean z2, final Function2 function2, Composer composer, int i) {
        Composer composer2;
        ComposerKt.sourceInformation(composer, "C128@4329L301:RemoteImage.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1522958572, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous> (RemoteImage.kt:128)");
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1715116805, "C:RemoteImage.kt#o4hur0");
            if (z) {
                composer.startReplaceGroup(-1715103848);
                ComposerKt.sourceInformation(composer, "132@4510L49,132@4439L120");
                composer2 = composer;
                CoilAsyncImagePreviewKt.CoilAsyncImagePreview(R.drawable.debug_ic_avatar_placeholder, z2, ComposableLambdaKt.rememberComposableLambda(1471665306, true, new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Preview$lambda$10$lambda$9$lambda$8;
                        Preview$lambda$10$lambda$9$lambda$8 = RemoteImageKt.Preview$lambda$10$lambda$9$lambda$8(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Preview$lambda$10$lambda$9$lambda$8;
                    }
                }, composer, 54), composer2, 384, 0);
                composer2.endReplaceGroup();
            } else {
                composer2 = composer;
                composer2.startReplaceGroup(-1714950553);
                ComposerKt.sourceInformation(composer2, "136@4597L9");
                function2.invoke(composer2, 0);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$10$lambda$9$lambda$8(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C133@4532L9:RemoteImage.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1471665306, i, -1, "com.moneyfarm.ds.composables.Preview.<anonymous>.<anonymous>.<anonymous> (RemoteImage.kt:133)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void RemoteImageWithShapePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2117480455);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImageWithShapePreview)146@4793L300:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2117480455, i, -1, "com.moneyfarm.ds.composables.RemoteImageWithShapePreview (RemoteImage.kt:145)");
            }
            Preview(true, false, ComposableSingletons$RemoteImageKt.INSTANCE.m11760getLambda$2020007092$designSystem_playStoreRelease(), startRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImageWithShapePreview$lambda$12;
                    RemoteImageWithShapePreview$lambda$12 = RemoteImageKt.RemoteImageWithShapePreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImageWithShapePreview$lambda$12;
                }
            });
        }
    }

    public static final void RemoteImageWithoutShapePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(70447795);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImageWithoutShapePreview)160@5253L279:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(70447795, i, -1, "com.moneyfarm.ds.composables.RemoteImageWithoutShapePreview (RemoteImage.kt:159)");
            }
            Preview(true, false, ComposableSingletons$RemoteImageKt.INSTANCE.getLambda$1445363022$designSystem_playStoreRelease(), startRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImageWithoutShapePreview$lambda$13;
                    RemoteImageWithoutShapePreview$lambda$13 = RemoteImageKt.RemoteImageWithoutShapePreview$lambda$13(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImageWithoutShapePreview$lambda$13;
                }
            });
        }
    }

    public static final void RemoteImageWithShapeLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(418920379);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImageWithShapeLoadingPreview)174@5696L316:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(418920379, i, -1, "com.moneyfarm.ds.composables.RemoteImageWithShapeLoadingPreview (RemoteImage.kt:173)");
            }
            Preview(true, true, ComposableSingletons$RemoteImageKt.INSTANCE.m11762getLambda$627114794$designSystem_playStoreRelease(), startRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImageWithShapeLoadingPreview$lambda$14;
                    RemoteImageWithShapeLoadingPreview$lambda$14 = RemoteImageKt.RemoteImageWithShapeLoadingPreview$lambda$14(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImageWithShapeLoadingPreview$lambda$14;
                }
            });
        }
    }

    public static final void RemoteImageWithoutShapeLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1899537521);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImageWithoutShapeLoadingPreview)188@6179L295:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1899537521, i, -1, "com.moneyfarm.ds.composables.RemoteImageWithoutShapeLoadingPreview (RemoteImage.kt:187)");
            }
            Preview(true, true, ComposableSingletons$RemoteImageKt.INSTANCE.m11761getLambda$50676588$designSystem_playStoreRelease(), startRestartGroup, 438, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImageWithoutShapeLoadingPreview$lambda$15;
                    RemoteImageWithoutShapeLoadingPreview$lambda$15 = RemoteImageKt.RemoteImageWithoutShapeLoadingPreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImageWithoutShapeLoadingPreview$lambda$15;
                }
            });
        }
    }

    public static final void RemoteImagePlaceholderWithShapePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1669867138);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImagePlaceholderWithShapePreview)202@6642L274:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1669867138, i, -1, "com.moneyfarm.ds.composables.RemoteImagePlaceholderWithShapePreview (RemoteImage.kt:201)");
            }
            Preview(false, false, ComposableSingletons$RemoteImageKt.INSTANCE.m11759getLambda$1144986083$designSystem_playStoreRelease(), startRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImagePlaceholderWithShapePreview$lambda$16;
                    RemoteImagePlaceholderWithShapePreview$lambda$16 = RemoteImageKt.RemoteImagePlaceholderWithShapePreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImagePlaceholderWithShapePreview$lambda$16;
                }
            });
        }
    }

    public static final void RemoteImagePlaceholderHugeIconWithShapePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1532168734);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImagePlaceholderHugeIconWithShapePreview)216@7092L247:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1532168734, i, -1, "com.moneyfarm.ds.composables.RemoteImagePlaceholderHugeIconWithShapePreview (RemoteImage.kt:215)");
            }
            Preview(false, false, ComposableSingletons$RemoteImageKt.INSTANCE.m11763getLambda$808714567$designSystem_playStoreRelease(), startRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImagePlaceholderHugeIconWithShapePreview$lambda$17;
                    RemoteImagePlaceholderHugeIconWithShapePreview$lambda$17 = RemoteImageKt.RemoteImagePlaceholderHugeIconWithShapePreview$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImagePlaceholderHugeIconWithShapePreview$lambda$17;
                }
            });
        }
    }

    public static final void RemoteImageNoPlaceholderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(994239550);
        ComposerKt.sourceInformation(startRestartGroup, "C(RemoteImageNoPlaceholderPreview)230@7500L215:RemoteImage.kt#o4hur0");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(994239550, i, -1, "com.moneyfarm.ds.composables.RemoteImageNoPlaceholderPreview (RemoteImage.kt:229)");
            }
            Preview(false, false, ComposableSingletons$RemoteImageKt.INSTANCE.getLambda$666938627$designSystem_playStoreRelease(), startRestartGroup, 390, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.RemoteImageKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RemoteImageNoPlaceholderPreview$lambda$18;
                    RemoteImageNoPlaceholderPreview$lambda$18 = RemoteImageKt.RemoteImageNoPlaceholderPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RemoteImageNoPlaceholderPreview$lambda$18;
                }
            });
        }
    }
}
