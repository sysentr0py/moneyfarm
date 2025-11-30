package com.moneyfarm.sections.wizard.components.portfolioPreview.composables;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ModalBottomSheetKt;
import androidx.compose.material.ModalBottomSheetState;
import androidx.compose.material.ModalBottomSheetValue;
import androidx.compose.material.TextKt;
import androidx.compose.material.navigation.BottomSheetNavigator;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import com.moneyfarm.composeext.navigation.MfNavHostKt;
import com.moneyfarm.composeext.permissions.PermissionsRequester;
import com.moneyfarm.composeext.permissions.PermissionsRequesterKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertCta;
import com.moneyfarm.ds.composables.AlertKt;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.BottomSheetStyle;
import com.moneyfarm.ds.composables.CardSimpleKt;
import com.moneyfarm.ds.composables.DividersKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SegmentedControlKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.Variant;
import com.moneyfarm.ds.composables.models.CardBorder;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownRoute;
import com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PortfolioPreviewExAnteBreakdownScreen.kt */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001ag\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e26\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010\u0010H\u0003¢\u0006\u0002\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u0019\u001a;\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001c\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010\u001f\u001a\b\u0010 \u001a\u00020\u0003H\u0007\u001a\r\u0010!\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002"}, d2 = {"PortfolioPreviewExAnteBreakdownScreen", "", "data", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;", "feesState", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "(Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown;Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;Landroidx/compose/runtime/Composer;I)V", "BreakdownTable", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table;", "titleStyle", "Landroidx/compose/ui/text/TextStyle;", "selectedSegmentType", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;", "modifier", "Landroidx/compose/ui/Modifier;", "onShowInfoBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "markdown", "(Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table;Landroidx/compose/ui/text/TextStyle;Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "BreakdownTableEntry", "Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry;", "(Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Table$Entry;Lcom/moneyfarm/sections/wizard/components/portfolioPreview/models/CostsAndChargesUiState$Success$Breakdown$Segment$Type;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "label", "note", "value", "tagStyle", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/ds/composables/MfTag$Style;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "portfolioPreviewExAnteBreakdownScreenData", "PortfolioPreviewExAnteBreakdownScreenPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "selectedSegmentIndex", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewExAnteBreakdownScreenKt {

    /* compiled from: PortfolioPreviewExAnteBreakdownScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CostsAndChargesUiState.Success.Breakdown.Segment.Type.values().length];
            try {
                iArr[CostsAndChargesUiState.Success.Breakdown.Segment.Type.YEARLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CostsAndChargesUiState.Success.Breakdown.Segment.Type.MONTHLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownTable$lambda$43(CostsAndChargesUiState.Success.Breakdown.Table table, TextStyle textStyle, CostsAndChargesUiState.Success.Breakdown.Segment.Type type, Modifier modifier, Function2 function2, int i, int i2, Composer composer, int i3) {
        BreakdownTable(table, textStyle, type, modifier, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownTableEntry$lambda$44(CostsAndChargesUiState.Success.Breakdown.Table.Entry entry, CostsAndChargesUiState.Success.Breakdown.Segment.Type type, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BreakdownTableEntry(entry, type, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownTableEntry$lambda$51(String str, String str2, String str3, MfTag.Style style, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BreakdownTableEntry(str, str2, str3, style, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$30(CostsAndChargesUiState.Success.Breakdown breakdown, FeesUtils.FeesUI feesUI, int i, Composer composer, int i2) {
        PortfolioPreviewExAnteBreakdownScreen(breakdown, feesUI, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreenPreview$lambda$52(int i, Composer composer, int i2) {
        PortfolioPreviewExAnteBreakdownScreenPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PortfolioPreviewExAnteBreakdownScreen(final CostsAndChargesUiState.Success.Breakdown data, final FeesUtils.FeesUI feesState, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feesState, "feesState");
        Composer startRestartGroup = composer.startRestartGroup(-97284100);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioPreviewExAnteBreakdownScreen)N(data,feesState)68@3289L121,72@3442L45,73@3512L43,75@3576L58,76@3667L43,77@3741L75,80@3871L233,88@4144L4697,79@3822L5019:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(data) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? startRestartGroup.changed(feesState) : startRestartGroup.changedInstance(feesState) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-97284100, i2, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen (PortfolioPreviewExAnteBreakdownScreen.kt:67)");
            }
            final ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 999269289, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, startRestartGroup, 0);
            List<CostsAndChargesUiState.Success.Breakdown.Segment> segments = data.getSegments();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 999273590, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(segments);
            ArrayList rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                List<CostsAndChargesUiState.Success.Breakdown.Segment> segments2 = data.getSegments();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(segments2, 10));
                Iterator<T> it = segments2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CostsAndChargesUiState.Success.Breakdown.Segment) it.next()).getLabel());
                }
                rememberedValue2 = arrayList;
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final List list = (List) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 999276487, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(list);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotIntStateKt.mutableIntStateOf(0);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int PortfolioPreviewExAnteBreakdownScreen$lambda$4 = PortfolioPreviewExAnteBreakdownScreen$lambda$4(mutableIntState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 999278887, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            boolean changed3 = startRestartGroup.changed(PortfolioPreviewExAnteBreakdownScreen$lambda$4);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changed3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = data.getSegments().get(PortfolioPreviewExAnteBreakdownScreen$lambda$4(mutableIntState)).getType();
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final CostsAndChargesUiState.Success.Breakdown.Segment.Type type = (CostsAndChargesUiState.Success.Breakdown.Segment.Type) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(ComposableLambdaKt.rememberComposableLambda(-1707102573, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$7;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$7 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$7(BottomSheetNavigator.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$7;
                }
            }, startRestartGroup, 54), null, null, rememberModalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1122442154, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29(CostsAndChargesUiState.Success.Breakdown.this, rememberNavController, mutableIntState, list, type, feesState, rememberModalBottomSheetState, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29;
                }
            }, startRestartGroup, 54), startRestartGroup, (ModalBottomSheetState.$stable << 9) | 6, 6, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$30;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$30 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$30(CostsAndChargesUiState.Success.Breakdown.this, feesState, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$30;
                }
            });
        }
    }

    private static final int PortfolioPreviewExAnteBreakdownScreen$lambda$4(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$7(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3885L209:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1707102573, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:81)");
            }
            BottomSheetContentKt.BottomSheetContent(null, PaddingKt.m1214PaddingValues0680j_4(Dp.m8848constructorimpl(0)), null, BottomSheetStyle.Custom, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 3120, 21);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29(final CostsAndChargesUiState.Success.Breakdown breakdown, final NavHostController navHostController, final MutableIntState mutableIntState, final List list, final CostsAndChargesUiState.Success.Breakdown.Segment.Type type, final FeesUtils.FeesUI feesUI, final ModalBottomSheetState modalBottomSheetState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C90@4187L296,101@4494L4341,89@4154L4681:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1122442154, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:89)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(1817127435, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9(CostsAndChargesUiState.Success.Breakdown.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-840530062, true, new Function3() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28(NavHostController.this, mutableIntState, list, breakdown, type, feesUI, modalBottomSheetState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9(final CostsAndChargesUiState.Success.Breakdown breakdown, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C92@4244L71,91@4205L264:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1817127435, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:91)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-263069772, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9$lambda$8;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9$lambda$8 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9$lambda$8(CostsAndChargesUiState.Success.Breakdown.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9$lambda$8;
                }
            }, composer, 54), null, null, false, ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.INSTANCE.m21157getLambda$1559103304$app_playStoreRelease(), ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.INSTANCE.m21159getLambda$925428575$app_playStoreRelease(), null, composer, 221190, 78);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$9$lambda$8(CostsAndChargesUiState.Success.Breakdown breakdown, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C93@4270L23:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-263069772, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:93)");
            }
            TextKt.m2626Text4IGK_g(breakdown.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28(final NavHostController navHostController, final MutableIntState mutableIntState, final List list, final CostsAndChargesUiState.Success.Breakdown breakdown, final CostsAndChargesUiState.Success.Breakdown.Segment.Type type, final FeesUtils.FeesUI feesUI, final ModalBottomSheetState modalBottomSheetState, PaddingValues padding, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)105@4675L4150,102@4519L4306:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-840530062, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:102)");
            }
            PortfolioPreviewExAnteBreakdownRoute.MainContent mainContent = PortfolioPreviewExAnteBreakdownRoute.MainContent.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -295527992, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            boolean changed = composer.changed(mutableIntState) | composer.changedInstance(list) | composer.changedInstance(breakdown) | composer.changed(type.ordinal()) | composer.changedInstance(feesUI) | composer.changedInstance(navHostController) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26;
                        PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26(list, mutableIntState, breakdown, type, feesUI, navHostController, modalBottomSheetState, (NavGraphBuilder) obj);
                        return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, mainContent, null, null, null, null, (Function1) rememberedValue, composer, 48, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26(final List list, final MutableIntState mutableIntState, final CostsAndChargesUiState.Success.Breakdown breakdown, final CostsAndChargesUiState.Success.Breakdown.Segment.Type type, final FeesUtils.FeesUI feesUI, final NavHostController navHostController, final ModalBottomSheetState modalBottomSheetState, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1822364682, true, new Function4() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20;
                PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20(list, mutableIntState, breakdown, type, feesUI, navHostController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(PortfolioPreviewExAnteBreakdownRoute.MainContent.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, PortfolioPreviewExAnteBreakdownRoute.StaticFeesBottomSheet.ROUTE, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(-186869369, true, new Function4() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
                PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(FeesUtils.FeesUI.this, modalBottomSheetState, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25;
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20(List list, final MutableIntState mutableIntState, final CostsAndChargesUiState.Success.Breakdown breakdown, CostsAndChargesUiState.Success.Breakdown.Segment.Type type, FeesUtils.FeesUI feesUI, final NavHostController navHostController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)107@4803L7,116@5139L21,113@4999L2670:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1822364682, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:107)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) consume;
        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
        ComposerKt.sourceInformationMarkerStart(composer, 2029499723, "C125@5648L29,120@5351L352,139@6291L6,138@6221L128,145@6561L10,147@6699L23,142@6375L373:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Variant.Secondary secondary = Variant.Secondary.INSTANCE;
        int PortfolioPreviewExAnteBreakdownScreen$lambda$4 = PortfolioPreviewExAnteBreakdownScreen$lambda$4(mutableIntState);
        Variant.Secondary secondary2 = secondary;
        ComposerKt.sourceInformationMarkerStart(composer, -904356355, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
        boolean changed = composer.changed(mutableIntState);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$11$lambda$10;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$11$lambda$10 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$11$lambda$10(MutableIntState.this, ((Integer) obj).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$11$lambda$10;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        SegmentedControlKt.SegmentedControl(secondary2, list, fillMaxWidth$default, PortfolioPreviewExAnteBreakdownScreen$lambda$4, (Function1) rememberedValue, composer, Variant.Secondary.$stable | 384, 0);
        composer.startReplaceGroup(-904352954);
        ComposerKt.sourceInformation(composer, "*132@5966L10,134@6116L23,129@5779L390");
        for (CostsAndChargesUiState.Success.Breakdown.Table table : breakdown.getTables()) {
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            TextStyle label2 = MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2();
            ComposerKt.sourceInformationMarkerStart(composer, -108488658, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = (KFunction) new PortfolioPreviewExAnteBreakdownScreenKt$PortfolioPreviewExAnteBreakdownScreen$2$2$1$1$1$1$2$1$1(context);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BreakdownTable(table, label2, type, fillMaxWidth$default2, (Function2) ((KFunction) rememberedValue2), composer, 3072, 0);
        }
        composer.endReplaceGroup();
        DividersKt.m12016HorizontalDivider9IZ8Weo(null, 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), composer, 0, 3);
        Modifier fillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        CostsAndChargesUiState.Success.Breakdown.Table sumTable = breakdown.getSumTable();
        TextStyle h6 = MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6();
        ComposerKt.sourceInformationMarkerStart(composer, -904322729, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(context);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = (KFunction) new PortfolioPreviewExAnteBreakdownScreenKt$PortfolioPreviewExAnteBreakdownScreen$2$2$1$1$1$1$3$1(context);
            composer.updateRememberedValue(rememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        BreakdownTable(sumTable, h6, type, fillMaxWidth$default3, (Function2) ((KFunction) rememberedValue3), composer, 3072, 0);
        FeesUtils.FeesUI.Success success = feesUI instanceof FeesUtils.FeesUI.Success ? (FeesUtils.FeesUI.Success) feesUI : null;
        if ((success != null ? success.getData() : null) == null) {
            composer.startReplaceGroup(2030913352);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(2030913353);
            ComposerKt.sourceInformation(composer, "*151@6903L718,151@6868L753");
            AnimatedVisibilityKt.AnimatedVisibility((ColumnScope) columnScopeInstance, true, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, (Function3<? super AnimatedVisibilityScope, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(247098609, true, new Function3() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17(CostsAndChargesUiState.Success.Breakdown.this, navHostController, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17;
                }
            }, composer, 54), composer, 1572918, 30);
            composer.endReplaceGroup();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        composer.endNode();
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$11$lambda$10(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17(CostsAndChargesUiState.Success.Breakdown breakdown, final NavHostController navHostController, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C159@7389L168,152@6937L654:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(247098609, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:152)");
        }
        Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
        String title = breakdown.getFeesAlert().getTitle();
        String subtitle = breakdown.getFeesAlert().getSubtitle();
        AlertStyle.Tip tip = new AlertStyle.Tip(null, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, 1238577689, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(navHostController);
        Object rememberedValue = composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                    PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavHostController.this);
                    return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        AlertKt.Alert(title, subtitle, m1225paddingqDBjuR0$default, tip, new AlertCta.FullCard(null, (Function0) rememberedValue, 1, null), false, composer, AlertStyle.Tip.$stable << 9, 32);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, PortfolioPreviewExAnteBreakdownRoute.StaticFeesBottomSheet.ROUTE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(FeesUtils.FeesUI feesUI, final ModalBottomSheetState modalBottomSheetState, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)169@7826L24,170@7898L30:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-186869369, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:169)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683737348, "CC(remember):Effects.kt#9igjgp");
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(rememberedValue);
        }
        final CoroutineScope coroutineScope = (CoroutineScope) rememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final PermissionsRequester rememberPermissionsRequester = PermissionsRequesterKt.rememberPermissionsRequester(composer, 0);
        FeesUtils.FeesUI.Success success = feesUI instanceof FeesUtils.FeesUI.Success ? (FeesUtils.FeesUI.Success) feesUI : null;
        final FeesTableBottomSheet.BottomSheetData data = success != null ? success.getData() : null;
        if (data == null) {
            composer.startReplaceGroup(-747518337);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-747518336);
            ComposerKt.sourceInformation(composer, "*175@8155L590,173@8040L731");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -568419570, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(data) | composer.changedInstance(rememberPermissionsRequester) | composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        View PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                        PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(FeesTableBottomSheet.BottomSheetData.this, rememberPermissionsRequester, coroutineScope, modalBottomSheetState, (Context) obj);
                        return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidView_androidKt.AndroidView((Function1) rememberedValue2, fillMaxWidth$default, null, composer, 48, 4);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(FeesTableBottomSheet.BottomSheetData bottomSheetData, PermissionsRequester permissionsRequester, final CoroutineScope coroutineScope, final ModalBottomSheetState modalBottomSheetState, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FeesUtils.INSTANCE.getFeesBottomSheetContent(context, bottomSheetData, permissionsRequester, new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21;
                PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(CoroutineScope.this, modalBottomSheetState);
                return PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioPreviewExAnteBreakdownScreen$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PortfolioPreviewExAnteBreakdownScreenKt$PortfolioPreviewExAnteBreakdownScreen$2$2$1$1$2$1$1$1$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void BreakdownTable(final CostsAndChargesUiState.Success.Breakdown.Table table, final TextStyle textStyle, final CostsAndChargesUiState.Success.Breakdown.Segment.Type type, Modifier modifier, final Function2<? super String, ? super String, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        TextStyle textStyle2;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Modifier.Companion m687clickableoSLSa3U$default;
        Composer startRestartGroup = composer.startRestartGroup(-875697282);
        ComposerKt.sourceInformation(startRestartGroup, "C(BreakdownTable)N(data,titleStyle,selectedSegmentType,modifier,onShowInfoBottomSheet)203@9100L1991:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(table) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            textStyle2 = textStyle;
            i3 |= startRestartGroup.changed(textStyle2) ? 32 : 16;
        } else {
            textStyle2 = textStyle;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(type.ordinal()) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
            }
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-875697282, i3, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.BreakdownTable (PortfolioPreviewExAnteBreakdownScreen.kt:202)");
                }
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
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
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 39661897, "C207@9223L970,235@10313L549,232@10203L659:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
                String moreInfo = table.getMoreInfo();
                if (moreInfo == null || StringsKt.isBlank(moreInfo)) {
                    moreInfo = null;
                }
                if (moreInfo == null) {
                    startRestartGroup.startReplaceGroup(39680278);
                    startRestartGroup.endReplaceGroup();
                    m687clickableoSLSa3U$default = null;
                } else {
                    startRestartGroup.startReplaceGroup(39680279);
                    ComposerKt.sourceInformation(startRestartGroup, "*210@9366L6,211@9411L52");
                    Modifier clip = ClipKt.clip(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, MoneyfarmTheme.$stable).getSmall());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1261829442, "CC(remember):PortfolioPreviewExAnteBreakdownScreen.kt#9igjgp");
                    boolean changedInstance = ((57344 & i3) == 16384) | startRestartGroup.changedInstance(table);
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new Function0() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit BreakdownTable$lambda$42$lambda$34$lambda$33$lambda$32;
                                BreakdownTable$lambda$42$lambda$34$lambda$33$lambda$32 = PortfolioPreviewExAnteBreakdownScreenKt.BreakdownTable$lambda$42$lambda$34$lambda$33$lambda$32(Function2.this, table);
                                return BreakdownTable$lambda$42$lambda$34$lambda$33$lambda$32;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(clip, false, null, null, null, (Function0) rememberedValue, 15, null);
                    startRestartGroup.endReplaceGroup();
                }
                if (m687clickableoSLSa3U$default == null) {
                    m687clickableoSLSa3U$default = Modifier.INSTANCE;
                }
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_42, centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m687clickableoSLSa3U$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1180089784, "C218@9732L6,216@9652L155:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
                Modifier modifier4 = companion;
                TextKt.m2626Text4IGK_g(table.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle2, startRestartGroup, 0, (i3 << 15) & 3670016, 65530);
                Composer composer3 = startRestartGroup;
                String moreInfo2 = table.getMoreInfo();
                if (moreInfo2 == null || StringsKt.isBlank(moreInfo2)) {
                    moreInfo2 = null;
                }
                if (moreInfo2 == null) {
                    composer3.startReplaceGroup(1180293514);
                    composer3.endReplaceGroup();
                } else {
                    composer3.startReplaceGroup(1180293515);
                    ComposerKt.sourceInformation(composer3, "*226@10037L6,223@9886L283");
                    UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), "", SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), false, 0, composer3, HugeIcons.$stable | 48, 48);
                    composer3 = composer3;
                    Unit unit = Unit.INSTANCE;
                    composer3.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                CardSimpleKt.CardSimple(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), CardBorder.Default.INSTANCE, null, ComposableLambdaKt.rememberComposableLambda(-1105630490, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BreakdownTable$lambda$42$lambda$40;
                        BreakdownTable$lambda$42$lambda$40 = PortfolioPreviewExAnteBreakdownScreenKt.BreakdownTable$lambda$42$lambda$40(CostsAndChargesUiState.Success.Breakdown.Table.this, type, (Composer) obj, ((Integer) obj2).intValue());
                        return BreakdownTable$lambda$42$lambda$40;
                    }
                }, composer3, 54), composer3, 3126, 4);
                String footer = table.getFooter();
                if (footer == null) {
                    composer3.startReplaceGroup(41259077);
                    composer3.endReplaceGroup();
                    composer2 = composer3;
                } else {
                    composer3.startReplaceGroup(41259078);
                    ComposerKt.sourceInformation(composer3, "*254@10975L10,255@11034L6,252@10903L172");
                    composer2 = composer3;
                    TextKt.m2626Text4IGK_g(footer, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer3, MoneyfarmTheme.$stable).getText().getParagraph().m12677getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer3, MoneyfarmTheme.$stable).getFooter1(), composer2, 0, 0, 65530);
                    Unit unit3 = Unit.INSTANCE;
                    composer2.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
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
                modifier3 = modifier4;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BreakdownTable$lambda$43;
                        BreakdownTable$lambda$43 = PortfolioPreviewExAnteBreakdownScreenKt.BreakdownTable$lambda$43(CostsAndChargesUiState.Success.Breakdown.Table.this, textStyle, type, modifier3, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BreakdownTable$lambda$43;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 24576) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownTable$lambda$42$lambda$34$lambda$33$lambda$32(Function2 function2, CostsAndChargesUiState.Success.Breakdown.Table table) {
        function2.invoke(table.getTitle(), table.getMoreInfo());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownTable$lambda$42$lambda$40(CostsAndChargesUiState.Success.Breakdown.Table table, CostsAndChargesUiState.Success.Breakdown.Segment.Type type, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C236@10327L525:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        int i2 = 0;
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1105630490, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.BreakdownTable.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:236)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -348842779, "C:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
            composer.startReplaceGroup(-1119631247);
            ComposerKt.sourceInformation(composer, "*242@10614L206");
            for (Object obj : table.getEntries()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CostsAndChargesUiState.Success.Breakdown.Table.Entry entry = (CostsAndChargesUiState.Success.Breakdown.Table.Entry) obj;
                if (i2 != 0) {
                    composer.startReplaceGroup(1792075703);
                    ComposerKt.sourceInformation(composer, "239@10537L6,239@10496L74");
                    DividersKt.m12016HorizontalDivider9IZ8Weo(null, 0.0f, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12585getLight0d7_KjU(), composer, 0, 3);
                } else {
                    composer.startReplaceGroup(1781684689);
                }
                composer.endReplaceGroup();
                BreakdownTableEntry(entry, type, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 384, 0);
                i2 = i3;
            }
            composer.endReplaceGroup();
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

    private static final void BreakdownTableEntry(final CostsAndChargesUiState.Success.Breakdown.Table.Entry entry, final CostsAndChargesUiState.Success.Breakdown.Segment.Type type, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        String yearlyPercentage;
        Modifier modifier3;
        String yearlyPercentage2;
        Composer startRestartGroup = composer.startRestartGroup(1893446948);
        ComposerKt.sourceInformation(startRestartGroup, "C(BreakdownTableEntry)N(data,selectedSegmentType,modifier):PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(entry) : startRestartGroup.changedInstance(entry) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(type.ordinal()) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1893446948, i3, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.BreakdownTableEntry (PortfolioPreviewExAnteBreakdownScreen.kt:262)");
            }
            if (entry instanceof CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple) {
                startRestartGroup.startReplaceGroup(-1463609335);
                ComposerKt.sourceInformation(startRestartGroup, "264@11307L357");
                CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple simple = (CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple) entry;
                String label = simple.getLabel();
                String note = simple.getNote();
                int i5 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i5 == 1) {
                    yearlyPercentage2 = simple.getYearlyPercentage();
                } else {
                    if (i5 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    yearlyPercentage2 = simple.getMonthlyAmount();
                }
                modifier3 = modifier;
                BreakdownTableEntry(label, note, yearlyPercentage2, null, modifier3, startRestartGroup, ((i3 << 6) & 57344) | 3072, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                if (!(entry instanceof CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free)) {
                    startRestartGroup.startReplaceGroup(-1463610685);
                    startRestartGroup.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                startRestartGroup.startReplaceGroup(-1463596524);
                ComposerKt.sourceInformation(startRestartGroup, "275@11707L368");
                CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free free = (CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free) entry;
                String label2 = free.getLabel();
                int i6 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i6 == 1) {
                    yearlyPercentage = free.getYearlyPercentage();
                } else {
                    if (i6 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    yearlyPercentage = free.getMonthlyAmount();
                }
                modifier3 = modifier;
                BreakdownTableEntry(label2, null, yearlyPercentage, MfTag.Style.Positive, modifier3, startRestartGroup, ((i3 << 6) & 57344) | 3120, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BreakdownTableEntry$lambda$44;
                    BreakdownTableEntry$lambda$44 = PortfolioPreviewExAnteBreakdownScreenKt.BreakdownTableEntry$lambda$44(CostsAndChargesUiState.Success.Breakdown.Table.Entry.this, type, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return BreakdownTableEntry$lambda$44;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void BreakdownTableEntry(final String str, final String str2, final String str3, final MfTag.Style style, Modifier modifier, Composer composer, final int i, final int i2) {
        String str4;
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Unit unit;
        Composer startRestartGroup = composer.startRestartGroup(1268361510);
        ComposerKt.sourceInformation(startRestartGroup, "C(BreakdownTableEntry)N(label,note,value,tagStyle,modifier)290@12235L1108:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if ((i & 6) == 0) {
            str4 = str;
            i3 = (startRestartGroup.changed(str4) ? 4 : 2) | i;
        } else {
            str4 = str;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(style == null ? -1 : style.ordinal()) ? 2048 : 1024;
        }
        int i4 = i2 & 16;
        if (i4 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 16384 : 8192;
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1268361510, i3, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.BreakdownTableEntry (PortfolioPreviewExAnteBreakdownScreen.kt:289)");
                }
                Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(companion, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1222paddingVpY3zN4);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -637446453, "C298@12515L474:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, weight$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(startRestartGroup);
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 473674236, "C301@12643L10,302@12700L6,299@12568L171:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
                int i5 = i3;
                Modifier modifier4 = companion;
                TextKt.m2626Text4IGK_g(str4, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, i3 & 14, 0, 65530);
                startRestartGroup = startRestartGroup;
                if (str2 == null) {
                    startRestartGroup.startReplaceGroup(473857785);
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(473857786);
                    ComposerKt.sourceInformation(startRestartGroup, "*308@12861L10,309@12924L6,306@12781L184");
                    TextKt.m2626Text4IGK_g(str2, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getFooter1(), startRestartGroup, 0, 0, 65530);
                    startRestartGroup = startRestartGroup;
                    Unit unit2 = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (style == null) {
                    startRestartGroup.startReplaceGroup(-636978045);
                    startRestartGroup.endReplaceGroup();
                    unit = null;
                } else {
                    startRestartGroup.startReplaceGroup(-636978044);
                    ComposerKt.sourceInformation(startRestartGroup, "*317@13094L15,315@13033L90");
                    MfTag.INSTANCE.WithText(style, null, null, ComposableLambdaKt.rememberComposableLambda(831744296, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit BreakdownTableEntry$lambda$50$lambda$48$lambda$47;
                            BreakdownTableEntry$lambda$50$lambda$48$lambda$47 = PortfolioPreviewExAnteBreakdownScreenKt.BreakdownTableEntry$lambda$50$lambda$48$lambda$47(str3, (Composer) obj, ((Integer) obj2).intValue());
                            return BreakdownTableEntry$lambda$50$lambda$48$lambda$47;
                        }
                    }, startRestartGroup, 54), startRestartGroup, (MfTag.$stable << 12) | 3072, 6);
                    Unit unit4 = Unit.INSTANCE;
                    startRestartGroup.endReplaceGroup();
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    startRestartGroup.startReplaceGroup(949283540);
                    startRestartGroup.endReplaceGroup();
                } else {
                    startRestartGroup.startReplaceGroup(-636848712);
                    ComposerKt.sourceInformation(startRestartGroup, "*322@13230L6,323@13296L10,320@13155L172");
                    Composer composer2 = startRestartGroup;
                    TextKt.m2626Text4IGK_g(str3, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getLabel2(), composer2, (i5 >> 6) & 14, 0, 65530);
                    startRestartGroup = composer2;
                    Unit unit5 = Unit.INSTANCE;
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
                modifier3 = modifier4;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BreakdownTableEntry$lambda$51;
                        BreakdownTableEntry$lambda$51 = PortfolioPreviewExAnteBreakdownScreenKt.BreakdownTableEntry$lambda$51(str, str2, str3, style, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BreakdownTableEntry$lambda$51;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreakdownTableEntry$lambda$50$lambda$48$lambda$47(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C317@13096L11:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(831744296, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.BreakdownTableEntry.<anonymous>.<anonymous>.<anonymous> (PortfolioPreviewExAnteBreakdownScreen.kt:317)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final CostsAndChargesUiState.Success.Breakdown portfolioPreviewExAnteBreakdownScreenData() {
        return new CostsAndChargesUiState.Success.Breakdown("Your estimated fees", CollectionsKt.listOf((Object[]) new CostsAndChargesUiState.Success.Breakdown.Segment[]{new CostsAndChargesUiState.Success.Breakdown.Segment("Yearly (%)", CostsAndChargesUiState.Success.Breakdown.Segment.Type.YEARLY), new CostsAndChargesUiState.Success.Breakdown.Segment("Monthly (£)", CostsAndChargesUiState.Success.Breakdown.Segment.Type.MONTHLY)}), CollectionsKt.listOf((Object[]) new CostsAndChargesUiState.Success.Breakdown.Table[]{new CostsAndChargesUiState.Success.Breakdown.Table("Moneyfarm Management fees", CollectionsKt.listOf((Object[]) new CostsAndChargesUiState.Success.Breakdown.Table.Entry[]{new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple("Actively managed fee", "0.20%", "£2.00", null, 8, null), new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free("Entry and exit fees", "Free", "Free"), new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free("Withdrawal and top-up fees", "Free", "Free"), new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free("Performance fee", "Free", "Free")}), null, null, 12, null), new CostsAndChargesUiState.Success.Breakdown.Table("Platform fee", CollectionsKt.listOf(new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple("All managed portfolios", "0.25%", "£2.50", "(Min £1.25/month)")), "VAT included where applicable.", null, 8, null), new CostsAndChargesUiState.Success.Breakdown.Table("Other fees", CollectionsKt.listOf((Object[]) new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple[]{new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple("Funds fees (up to)", "0.14%", "£1.40", null, 8, null), new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple("Market spread (up)", "0.25%", "£2.50", null, 8, null)}), null, "More info markdown", 4, null)}), new CostsAndChargesUiState.Success.Breakdown.Table("Total fee", CollectionsKt.listOf(new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple("Estimated amount", "0.84%", "£125.87", null, 8, null)), null, "More info markdown", 4, null), new CostsAndChargesUiState.Success.Breakdown.FeesAlert("The more you invest, the less you pay", "As your wealth grows, your management fee can shrink to as little as 0.10%.", PlatformEntity.GB, ProductEntity.GiaDiscretionary));
    }

    public static final void PortfolioPreviewExAnteBreakdownScreenPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-179823756);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioPreviewExAnteBreakdownScreenPreview)419@16430L357:PortfolioPreviewExAnteBreakdownScreen.kt#urqfs8");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-179823756, i, -1, "com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenPreview (PortfolioPreviewExAnteBreakdownScreen.kt:418)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$PortfolioPreviewExAnteBreakdownScreenKt.INSTANCE.m21158getLambda$494400335$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.composables.PortfolioPreviewExAnteBreakdownScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioPreviewExAnteBreakdownScreenPreview$lambda$52;
                    PortfolioPreviewExAnteBreakdownScreenPreview$lambda$52 = PortfolioPreviewExAnteBreakdownScreenKt.PortfolioPreviewExAnteBreakdownScreenPreview$lambda$52(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioPreviewExAnteBreakdownScreenPreview$lambda$52;
                }
            });
        }
    }
}
