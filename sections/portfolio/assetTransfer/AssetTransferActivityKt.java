package com.moneyfarm.sections.portfolio.assetTransfer;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.compose.SingletonAsyncImageKt;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferAction;
import com.moneyfarm.ui.models.ImageModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AssetTransferActivity.kt */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aT\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\bH\u0001¢\u0006\u0002\u0010\r\u001a^\u0010\u000e\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\bH\u0001¢\u0006\u0002\u0010\u0011\u001aH\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00032'\b\u0002\u0010\u0014\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\bH\u0003¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019¨\u0006\u001b"}, d2 = {"AssetTransferScreen", "", "userId", "", "onBackClick", "Lkotlin/Function0;", "onContactUs", "openEmailIntent", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferAction;", "Lkotlin/ParameterName;", "name", "event", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AssetTransferLayout", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PageStepMarkdown", "message", "onUrlClick", "url", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "AssetTransferScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "AssetTransferScreenDarkPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AssetTransferActivityKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$17(Modifier modifier, String str, Function0 function0, Function0 function02, Function1 function1, int i, int i2, Composer composer, int i3) {
        AssetTransferLayout(modifier, str, function0, function02, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferScreen$lambda$0(String str, Function0 function0, Function0 function02, Function1 function1, int i, Composer composer, int i2) {
        AssetTransferScreen(str, function0, function02, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferScreenDarkPreview$lambda$21(int i, Composer composer, int i2) {
        AssetTransferScreenDarkPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferScreenPreview$lambda$20(int i, Composer composer, int i2) {
        AssetTransferScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PageStepMarkdown$lambda$19(Modifier modifier, String str, Function1 function1, int i, int i2, Composer composer, int i3) {
        PageStepMarkdown(modifier, str, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void AssetTransferScreen(String userId, Function0<Unit> onBackClick, Function0<Unit> onContactUs, Function1<? super AssetTransferAction, Unit> openEmailIntent, Composer composer, final int i) {
        int i2;
        final Function1<? super AssetTransferAction, Unit> function1;
        final Function0<Unit> function0;
        final Function0<Unit> function02;
        final String str;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
        Intrinsics.checkNotNullParameter(openEmailIntent, "openEmailIntent");
        Composer startRestartGroup = composer.startRestartGroup(1028301937);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetTransferScreen)N(userId,onBackClick,onContactUs,openEmailIntent)119@4991L163:AssetTransferActivity.kt#b6sj8m");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(userId) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onBackClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onContactUs) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(openEmailIntent) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            function1 = openEmailIntent;
            function0 = onContactUs;
            function02 = onBackClick;
            str = userId;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1028301937, i2, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferScreen (AssetTransferActivity.kt:118)");
            }
            AssetTransferLayout(null, userId, onBackClick, onContactUs, openEmailIntent, startRestartGroup, (i2 << 3) & 65520, 1);
            str = userId;
            function02 = onBackClick;
            function0 = onContactUs;
            function1 = openEmailIntent;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferScreen$lambda$0;
                    AssetTransferScreen$lambda$0 = AssetTransferActivityKt.AssetTransferScreen$lambda$0(str, function02, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferScreen$lambda$0;
                }
            });
        }
    }

    public static final void AssetTransferLayout(Modifier modifier, final String userId, final Function0<Unit> onBackClick, final Function0<Unit> onContactUs, final Function1<? super AssetTransferAction, Unit> openEmailIntent, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
        Intrinsics.checkNotNullParameter(openEmailIntent, "openEmailIntent");
        Composer startRestartGroup = composer.startRestartGroup(666214278);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetTransferLayout)N(modifier,userId,onBackClick,onContactUs,openEmailIntent)129@5384L7,132@5454L967,154@6428L3443,130@5396L4475:AssetTransferActivity.kt#b6sj8m");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(userId) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onBackClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onContactUs) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(openEmailIntent) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(666214278, i3, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout (AssetTransferActivity.kt:128)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, modifier2, null, ComposableLambdaKt.rememberComposableLambda(-1673960891, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferLayout$lambda$4;
                    AssetTransferLayout$lambda$4 = AssetTransferActivityKt.AssetTransferLayout$lambda$4(Function0.this, onContactUs, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferLayout$lambda$4;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1583846590, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AssetTransferLayout$lambda$16;
                    AssetTransferLayout$lambda$16 = AssetTransferActivityKt.AssetTransferLayout$lambda$16(SmithersContext.this, userId, openEmailIntent, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AssetTransferLayout$lambda$16;
                }
            }, startRestartGroup, 54), composer2, ((i3 << 3) & b.p) | 3072, 100663296, 262133);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier3 = modifier2;
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferLayout$lambda$17;
                    AssetTransferLayout$lambda$17 = AssetTransferActivityKt.AssetTransferLayout$lambda$17(Modifier.this, userId, onBackClick, onContactUs, openEmailIntent, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferLayout$lambda$17;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$4(final Function0 function0, final Function0 function02, final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C136@5739L321,144@6088L309,133@5468L943:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1673960891, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout.<anonymous> (AssetTransferActivity.kt:133)");
            }
            MfToolbarKt.MfToolbar(ComposableSingletons$AssetTransferActivityKt.INSTANCE.m20286getLambda$1210790212$app_playStoreRelease(), null, null, true, ComposableLambdaKt.rememberComposableLambda(-1324520904, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferLayout$lambda$4$lambda$1;
                    AssetTransferLayout$lambda$4$lambda$1 = AssetTransferActivityKt.AssetTransferLayout$lambda$4$lambda$1(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferLayout$lambda$4$lambda$1;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-444958609, true, new Function3() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AssetTransferLayout$lambda$4$lambda$3;
                    AssetTransferLayout$lambda$4$lambda$3 = AssetTransferActivityKt.AssetTransferLayout$lambda$4$lambda$3(Function0.this, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AssetTransferLayout$lambda$4$lambda$3;
                }
            }, composer, 54), null, composer, 224262, 70);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$4$lambda$1(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C137@5761L281:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1324520904, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout.<anonymous>.<anonymous> (AssetTransferActivity.kt:137)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableSingletons$AssetTransferActivityKt.INSTANCE.getLambda$1979789084$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$4$lambda$3(Function0 function0, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C145@6144L235,145@6110L269:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-444958609, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout.<anonymous>.<anonymous> (AssetTransferActivity.kt:145)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(-840174581, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferLayout$lambda$4$lambda$3$lambda$2;
                    AssetTransferLayout$lambda$4$lambda$3$lambda$2 = AssetTransferActivityKt.AssetTransferLayout$lambda$4$lambda$3$lambda$2(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferLayout$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$4$lambda$3$lambda$2(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C146@6170L187:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-840174581, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout.<anonymous>.<anonymous>.<anonymous> (AssetTransferActivity.kt:146)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$16(final SmithersContext smithersContext, String str, final Function1 function1, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        ComposerKt.sourceInformation(composer, "CN(paddingValues)159@6598L21,155@6455L3410:AssetTransferActivity.kt#b6sj8m");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(paddingValues) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583846590, i2, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout.<anonymous> (AssetTransferActivity.kt:155)");
            }
            Modifier verticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), paddingValues), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, verticalScroll$default);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -743322235, "C164@6809L6,165@6854L1360,162@6709L1505,194@8228L1627:AssetTransferActivity.kt#b6sj8m");
            SurfaceKt.m2553SurfaceFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSecondary().m12634getRegular0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(-312241808, true, new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferLayout$lambda$16$lambda$15$lambda$6;
                    AssetTransferLayout$lambda$16$lambda$15$lambda$6 = AssetTransferActivityKt.AssetTransferLayout$lambda$16$lambda$15$lambda$6(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferLayout$lambda$16$lambda$15$lambda$6;
                }
            }, composer, 54), composer, 1572870, 58);
            Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1964937369, "C201@8526L10,199@8383L282,205@8682L10,211@8948L113,206@8709L352,215@9078L10,216@9197L130,216@9105L222,220@9344L10,221@9371L91,222@9479L27,226@9715L52,223@9523L318:AssetTransferActivity.kt#b6sj8m");
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14967getPortfolioAssetTransferPageDescriptionJxLJQgU(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8709getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 48, 0, 65020);
            SpacersKt.Spacer16(composer, 0);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14969getPortfolioAssetTransferPageMarkdown1JxLJQgU(), new MfSParam(MfSParam.Key.UserId.INSTANCE, str));
            ComposerKt.sourceInformationMarkerStart(composer, 490820987, "CC(remember):AssetTransferActivity.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$8$lambda$7;
                        AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$8$lambda$7 = AssetTransferActivityKt.AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$8$lambda$7(Function1.this, (String) obj);
                        return Boolean.valueOf(AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$8$lambda$7);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PageStepMarkdown(null, mo10998smithersCeaDx_A, (Function1) rememberedValue, composer, 0, 1);
            SpacersKt.Spacer16(composer, 0);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14970getPortfolioAssetTransferPageMarkdown2JxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 490828972, "CC(remember):AssetTransferActivity.kt#9igjgp");
            boolean changed2 = composer.changed(function1);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        boolean AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10;
                        AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10 = AssetTransferActivityKt.AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10(Function1.this, (String) obj);
                        return Boolean.valueOf(AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PageStepMarkdown(null, mo10998smithersCeaDx_A2, (Function1) rememberedValue2, composer, 0, 1);
            SpacersKt.Spacer16(composer, 0);
            PageStepMarkdown(null, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14971getPortfolioAssetTransferPageMarkdown3JxLJQgU(), new MfSParam[0]), null, composer, 0, 5);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14966getPortfolioAssetTransferPageCtaJxLJQgU(), new MfSParam[0]);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Primary primary2 = primary;
            ComposerKt.sourceInformationMarkerStart(composer, 490845470, "CC(remember):AssetTransferActivity.kt#9igjgp");
            boolean changed3 = composer.changed(function1);
            Object rememberedValue3 = composer.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
                        AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12 = AssetTransferActivityKt.AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(Function1.this);
                        return AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A3, fillMaxWidth$default, primary2, null, null, null, false, false, (Function0) rememberedValue3, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 248);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$16$lambda$15$lambda$6(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C166@6872L1328:AssetTransferActivity.kt#b6sj8m");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-312241808, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferLayout.<anonymous>.<anonymous>.<anonymous> (AssetTransferActivity.kt:166)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1409798699, "C174@7269L7,176@7424L45,177@7503L45,173@7192L496,183@7854L10,181@7709L234,186@7964L27,189@8128L6,187@8012L170:AssetTransferActivity.kt#b6sj8m");
            ImageModel.Companion companion = ImageModel.INSTANCE;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SingletonAsyncImageKt.m9926AsyncImagex1rPTaM(companion.m21345cdnImage3PEb7I8((Context) consume, MfSSmithersKey.INSTANCE.m14968getPortfolioAssetTransferPageImagePathJxLJQgU()), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(164)), PainterResources_androidKt.painterResource(R.drawable.ic_placeholder_mf, composer, 0), PainterResources_androidKt.painterResource(R.drawable.ic_placeholder_mf, composer, 0), null, null, null, null, null, ContentScale.INSTANCE.getInside(), 0.0f, null, 0, false, composer, 432, 6, 31712);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14972getPortfolioAssetTransferPageTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m8697boximpl(TextAlign.INSTANCE.m8704getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65022);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            DividerKt.m2371DivideroMI9zvI(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), 0.0f, 0.0f, composer, 6, 12);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$8$lambda$7(Function1 function1, String str) {
        function1.invoke(AssetTransferAction.SendRequest.INSTANCE);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10(Function1 function1, String str) {
        if (str == null) {
            return true;
        }
        function1.invoke(new AssetTransferAction.CompleteForm(str));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssetTransferLayout$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(Function1 function1) {
        function1.invoke(AssetTransferAction.SendRequest.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void PageStepMarkdown(Modifier modifier, final String str, Function1<? super String, Boolean> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        String str2;
        Function1<? super String, Boolean> function12;
        final Modifier.Companion companion;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(449545743);
        ComposerKt.sourceInformation(startRestartGroup, "C(PageStepMarkdown)N(modifier,message,onUrlClick)236@10019L493:AssetTransferActivity.kt#b6sj8m");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            function12 = function1;
            i3 |= startRestartGroup.changedInstance(function12) ? 256 : 128;
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                companion = modifier2;
            } else {
                companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (i5 != 0) {
                    function12 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(449545743, i3, -1, "com.moneyfarm.sections.portfolio.assetTransfer.PageStepMarkdown (AssetTransferActivity.kt:235)");
                }
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                Alignment.Vertical top = Alignment.INSTANCE.getTop();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, top, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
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
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1861692839, "C246@10399L6,241@10187L257,248@10453L53:AssetTransferActivity.kt#b6sj8m");
                BoxKt.Box(BackgroundKt.m646backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1273size3ABfNKs(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null), Dimens.ShapeSize.INSTANCE.m12340getMediumD9Ej5fM()), RoundedCornerShapeKt.getCircleShape()), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getNeutral().m12587getRegular0d7_KjU(), null, 2, null), startRestartGroup, 0);
                MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str2, null, function12, 0, 0, 0, 0, startRestartGroup, ((i3 >> 3) & 14) | (i3 & 896), 122);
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
            final Function1<? super String, Boolean> function13 = function12;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageStepMarkdown$lambda$19;
                        PageStepMarkdown$lambda$19 = AssetTransferActivityKt.PageStepMarkdown$lambda$19(Modifier.this, str, function13, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return PageStepMarkdown$lambda$19;
                    }
                });
                return;
            }
            return;
        }
        function12 = function1;
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        final Function1 function132 = function12;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final void AssetTransferScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-9005883);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetTransferScreenPreview)255@10650L245:AssetTransferActivity.kt#b6sj8m");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-9005883, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferScreenPreview (AssetTransferActivity.kt:254)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$AssetTransferActivityKt.INSTANCE.m20287getLambda$1311257399$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferScreenPreview$lambda$20;
                    AssetTransferScreenPreview$lambda$20 = AssetTransferActivityKt.AssetTransferScreenPreview$lambda$20(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferScreenPreview$lambda$20;
                }
            });
        }
    }

    private static final void AssetTransferScreenDarkPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(2076813659);
        ComposerKt.sourceInformation(startRestartGroup, "C(AssetTransferScreenDarkPreview)274@11092L245:AssetTransferActivity.kt#b6sj8m");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2076813659, i, -1, "com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferScreenDarkPreview (AssetTransferActivity.kt:273)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$AssetTransferActivityKt.INSTANCE.getLambda$721895263$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferActivityKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AssetTransferScreenDarkPreview$lambda$21;
                    AssetTransferScreenDarkPreview$lambda$21 = AssetTransferActivityKt.AssetTransferScreenDarkPreview$lambda$21(i, (Composer) obj, ((Integer) obj2).intValue());
                    return AssetTransferScreenDarkPreview$lambda$21;
                }
            });
        }
    }
}
