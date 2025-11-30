package com.moneyfarm.sections.portfolioanalytics.composables;

import android.content.Context;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.IconButtonKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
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
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioBreakdownEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.ActionCardKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.BottomSheetStyle;
import com.moneyfarm.ds.composables.MfChipGroupKt;
import com.moneyfarm.ds.composables.MfModalBottomSheetLayoutKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.composables.models.BorderedListData;
import com.moneyfarm.ds.composables.models.PieChartData;
import com.moneyfarm.ds.composables.utils.BorderedListActionHandler;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsRoute;
import com.moneyfarm.sections.portfolioanalytics.PortfolioAnalyticsViewModel;
import com.moneyfarm.sections.portfolioanalytics.models.PortfolioAnalyticsChipsUiState;
import com.moneyfarm.sections.portfolioanalytics.portfolioinsight.PortfolioInsightViewModel;
import com.moneyfarm.sections.portfolioanalytics.portfolioinsight.model.PortfolioFilterUIModel;
import com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel;
import com.moneyfarm.sections.portfolioanalytics.utils.PortfolioAnalyticsUtils;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KFunction;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PortfolioAnalyticsScreen.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002²\u0006\u0016\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000fX\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\u0016\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015X\u008a\u0084\u0002²\u0006\"\u0010\u0018\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00160\u0019X\u008a\u008e\u0002²\u0006\u0012\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0015X\u008a\u0084\u0002²\u0006\"\u0010\u0018\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00160\u0019X\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002"}, d2 = {"PortfolioAnalyticsScreen", "", "analyticsViewModel", "Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel;", "insightViewModel", "Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/PortfolioInsightViewModel;", "distributionViewModel", "Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel;", "(Lcom/moneyfarm/sections/portfolioanalytics/PortfolioAnalyticsViewModel;Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/PortfolioInsightViewModel;Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "chipsState", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState;", "selectedChip", "Lcom/moneyfarm/sections/portfolioanalytics/models/PortfolioAnalyticsChipsUiState$ChipUiState;", "slideAnimationOffset", "Lkotlin/Function1;", "", "badgeState", "Lcom/moneyfarm/sections/portfolioanalytics/portfolioinsight/model/PortfolioFilterUIModel;", "badgeCount", "state", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/portfolioanalytics/productdistribution/ProductDistributionViewModel$UiItem;", "data", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/composables/models/PieChartData;", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioBreakdownEntity;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAnalyticsScreenKt {

    /* compiled from: PortfolioAnalyticsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PortfolioAnalyticsChipsUiState.PreviousSelected.values().length];
            try {
                iArr[PortfolioAnalyticsChipsUiState.PreviousSelected.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioAnalyticsChipsUiState.PreviousSelected.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioAnalyticsChipsUiState.Action.values().length];
            try {
                iArr2[PortfolioAnalyticsChipsUiState.Action.PortfolioInsightFilters.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PortfolioAnalyticsScreen$lambda$8$lambda$7(int i) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$84(PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, PortfolioInsightViewModel portfolioInsightViewModel, ProductDistributionViewModel productDistributionViewModel, int i, Composer composer, int i2) {
        PortfolioAnalyticsScreen(portfolioAnalyticsViewModel, portfolioInsightViewModel, productDistributionViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PortfolioAnalyticsScreen(final PortfolioAnalyticsViewModel analyticsViewModel, final PortfolioInsightViewModel insightViewModel, final ProductDistributionViewModel distributionViewModel, Composer composer, final int i) {
        Function1 function1;
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        Intrinsics.checkNotNullParameter(insightViewModel, "insightViewModel");
        Intrinsics.checkNotNullParameter(distributionViewModel, "distributionViewModel");
        Composer startRestartGroup = composer.startRestartGroup(-1192189572);
        ComposerKt.sourceInformation(startRestartGroup, "C(PortfolioAnalyticsScreen)N(analyticsViewModel,insightViewModel,distributionViewModel)66@3493L121,70@3646L45,71@3716L43,72@3787L7,74@3854L29,75@3908L79,76@4036L502,95@4593L233,103@4866L11336,94@4544L11658:PortfolioAnalyticsScreen.kt#9ovmz3");
        int i2 = (i & 6) == 0 ? (startRestartGroup.changedInstance(analyticsViewModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(insightViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(distributionViewModel) ? 256 : 128;
        }
        boolean z = true;
        if (startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1192189572, i2, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen (PortfolioAnalyticsScreen.kt:65)");
            }
            ModalBottomSheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(ModalBottomSheetValue.Hidden, null, null, true, startRestartGroup, 3078, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1062101033, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new BottomSheetNavigator(rememberModalBottomSheetState);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final BottomSheetNavigator bottomSheetNavigator = (BottomSheetNavigator) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final NavHostController rememberNavController = NavHostControllerKt.rememberNavController(new Navigator[]{bottomSheetNavigator}, startRestartGroup, 0);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(analyticsViewModel.getChipsUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            PortfolioAnalyticsChipsUiState PortfolioAnalyticsScreen$lambda$1 = PortfolioAnalyticsScreen$lambda$1(collectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1062109451, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(PortfolioAnalyticsScreen$lambda$1);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                for (Object obj : PortfolioAnalyticsScreen$lambda$1(collectAsStateWithLifecycle).getChips()) {
                    if (((PortfolioAnalyticsChipsUiState.ChipUiState) obj).getSelected()) {
                        rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(obj, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    } else {
                        rememberModalBottomSheetState = rememberModalBottomSheetState;
                        z = z;
                        collectAsStateWithLifecycle = collectAsStateWithLifecycle;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            final MutableState mutableState = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            PortfolioAnalyticsChipsUiState.PreviousSelected previousSelected = PortfolioAnalyticsScreen$lambda$4(mutableState).getPreviousSelected();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1062113970, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
            boolean changed2 = startRestartGroup.changed(previousSelected == null ? -1 : previousSelected.ordinal());
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                PortfolioAnalyticsChipsUiState.PreviousSelected previousSelected2 = PortfolioAnalyticsScreen$lambda$4(mutableState).getPreviousSelected();
                int i3 = previousSelected2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[previousSelected2.ordinal()];
                if (i3 == -1) {
                    function1 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int PortfolioAnalyticsScreen$lambda$8$lambda$7;
                            PortfolioAnalyticsScreen$lambda$8$lambda$7 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$8$lambda$7(((Integer) obj2).intValue());
                            return Integer.valueOf(PortfolioAnalyticsScreen$lambda$8$lambda$7);
                        }
                    };
                } else if (i3 == z) {
                    function1 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int PortfolioAnalyticsScreen$lambda$8$lambda$5;
                            PortfolioAnalyticsScreen$lambda$8$lambda$5 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$8$lambda$5(((Integer) obj2).intValue());
                            return Integer.valueOf(PortfolioAnalyticsScreen$lambda$8$lambda$5);
                        }
                    };
                } else {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    function1 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int PortfolioAnalyticsScreen$lambda$8$lambda$6;
                            PortfolioAnalyticsScreen$lambda$8$lambda$6 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$8$lambda$6(((Integer) obj2).intValue());
                            return Integer.valueOf(PortfolioAnalyticsScreen$lambda$8$lambda$6);
                        }
                    };
                }
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(function1, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1769985261, z, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit PortfolioAnalyticsScreen$lambda$10;
                    PortfolioAnalyticsScreen$lambda$10 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$10(BottomSheetNavigator.this, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioAnalyticsScreen$lambda$10;
                }
            }, startRestartGroup, 54);
            boolean z2 = z;
            final ModalBottomSheetState modalBottomSheetState = rememberModalBottomSheetState;
            final State state = collectAsStateWithLifecycle;
            MfModalBottomSheetLayoutKt.m12094MfModalBottomSheetLayouto05iCJo(rememberComposableLambda, null, null, modalBottomSheetState, false, null, 0.0f, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-347634902, z2, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit PortfolioAnalyticsScreen$lambda$83;
                    PortfolioAnalyticsScreen$lambda$83 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83(PortfolioAnalyticsViewModel.this, mutableState, insightViewModel, rememberNavController, smithersContext, state, mutableState2, distributionViewModel, modalBottomSheetState, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioAnalyticsScreen$lambda$83;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit PortfolioAnalyticsScreen$lambda$84;
                    PortfolioAnalyticsScreen$lambda$84 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$84(PortfolioAnalyticsViewModel.this, insightViewModel, distributionViewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioAnalyticsScreen$lambda$84;
                }
            });
        }
    }

    private static final PortfolioAnalyticsChipsUiState.ChipUiState PortfolioAnalyticsScreen$lambda$4(MutableState<PortfolioAnalyticsChipsUiState.ChipUiState> mutableState) {
        return mutableState.getValue();
    }

    private static final Function1<Integer, Integer> PortfolioAnalyticsScreen$lambda$9(MutableState<Function1<Integer, Integer>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PortfolioAnalyticsScreen$lambda$8$lambda$5(int i) {
        return MathKt.roundToInt(i * 0.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PortfolioAnalyticsScreen$lambda$8$lambda$6(int i) {
        return MathKt.roundToInt(i * (-0.1f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$10(BottomSheetNavigator bottomSheetNavigator, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@4607L209:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1769985261, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous> (PortfolioAnalyticsScreen.kt:96)");
            }
            BottomSheetContentKt.BottomSheetContent(null, PaddingKt.m1214PaddingValues0680j_4(Dp.m8848constructorimpl(0)), null, BottomSheetStyle.Custom, null, isNotAttached.sheetContent(bottomSheetNavigator), composer, 3120, 21);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83(final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, final MutableState mutableState, final PortfolioInsightViewModel portfolioInsightViewModel, final NavHostController navHostController, final SmithersContext smithersContext, final State state, final MutableState mutableState2, final ProductDistributionViewModel productDistributionViewModel, final ModalBottomSheetState modalBottomSheetState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C105@4909L1579,136@6499L9697,104@4876L11320:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-347634902, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous> (PortfolioAnalyticsScreen.kt:104)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(389201547, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$21;
                    PortfolioAnalyticsScreen$lambda$83$lambda$21 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$21(PortfolioAnalyticsViewModel.this, mutableState, portfolioInsightViewModel, navHostController, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsScreen$lambda$83$lambda$21;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1624107278, true, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82(State.this, portfolioAnalyticsViewModel, navHostController, mutableState2, productDistributionViewModel, portfolioInsightViewModel, modalBottomSheetState, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$21(final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, final MutableState mutableState, final PortfolioInsightViewModel portfolioInsightViewModel, final NavHostController navHostController, final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@4966L85,113@5186L1270,106@4927L1547:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(389201547, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:106)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1618392780, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$11;
                    PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$11 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$11(PortfolioAnalyticsViewModel.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$11;
                }
            }, composer, 54), null, null, false, ComposableSingletons$PortfolioAnalyticsScreenKt.INSTANCE.m20400getLambda$628124104$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(-1452685535, true, new Function3() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20;
                    PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20(MutableState.this, portfolioInsightViewModel, navHostController, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20;
                }
            }, composer, 54), null, composer, 221190, 78);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$11(PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@4992L37:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1618392780, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:108)");
            }
            TextKt.m2626Text4IGK_g(portfolioAnalyticsViewModel.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20(MutableState mutableState, PortfolioInsightViewModel portfolioInsightViewModel, final NavHostController navHostController, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1452685535, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:114)");
            }
            Iterator<T> it = PortfolioAnalyticsScreen$lambda$4(mutableState).getActions().iterator();
            while (it.hasNext()) {
                if (WhenMappings.$EnumSwitchMapping$1[((PortfolioAnalyticsChipsUiState.Action) it.next()).ordinal()] != 1) {
                    composer.startReplaceGroup(-1741788429);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(1839241214);
                ComposerKt.sourceInformation(composer, "117@5494L29,118@5578L82,121@5760L81,122@5880L464,120@5698L646");
                final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(portfolioInsightViewModel.getPortfolioFilterUIModelFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
                PortfolioFilterUIModel PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12 = PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12(collectAsStateWithLifecycle);
                ComposerKt.sourceInformationMarkerStart(composer, -1741779970, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
                boolean changed = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$14$lambda$13;
                            PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$14$lambda$13 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$14$lambda$13(State.this);
                            return Integer.valueOf(PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$14$lambda$13);
                        }
                    });
                    composer.updateRememberedValue(rememberedValue);
                }
                final State state = (State) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, -1741774147, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(navHostController);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$17$lambda$16;
                            PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$17$lambda$16 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$17$lambda$16(NavHostController.this);
                            return PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$17$lambda$16;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                IconButtonKt.IconButton((Function0) rememberedValue2, null, false, null, ComposableLambdaKt.rememberComposableLambda(-635326304, true, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$18;
                        PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$18 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$18(SmithersContext.this, state, (Composer) obj, ((Integer) obj2).intValue());
                        return PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$18;
                    }
                }, composer, 54), composer, 24576, 14);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$14$lambda$13(State state) {
        Set<String> userSelectedIds;
        PortfolioFilterUIModel PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12 = PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12(state);
        if (PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12 == null || (userSelectedIds = PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12.getUserSelectedIds()) == null) {
            return 0;
        }
        return userSelectedIds.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$17$lambda$16(NavHostController navHostController) {
        NavController.navigate$default((NavController) navHostController, PortfolioAnalyticsRoute.PortfolioInsightFilters.ROUTE, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$18(SmithersContext smithersContext, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C123@5922L384:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-635326304, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:123)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("filter-vertical"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12958getActivityListFilterTitleJxLJQgU(), new MfSParam[0]), null, 0L, PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$15(state) > 0, PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$15(state), composer, HugeIcons.$stable, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82(final State state, final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, NavHostController navHostController, final MutableState mutableState, final ProductDistributionViewModel productDistributionViewModel, final PortfolioInsightViewModel portfolioInsightViewModel, final ModalBottomSheetState modalBottomSheetState, MutableState mutableState2, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)140@6640L21,137@6524L9662:PortfolioAnalyticsScreen.kt#9ovmz3");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1624107278, i2, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:137)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.padding(ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), padding), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -193184638, "C147@6960L352,144@6791L521,157@7330L9,162@7501L8671,159@7357L8815:PortfolioAnalyticsScreen.kt#9ovmz3");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, -421877380, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
            boolean changed = composer.changed(state) | composer.changedInstance(portfolioAnalyticsViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24;
                        PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24(State.this, portfolioAnalyticsViewModel, (LazyListScope) obj);
                        return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfChipGroupKt.MfChipGroup(fillMaxWidth$default, m1216PaddingValuesYgX7TsA$default, (Function1) rememberedValue, composer, 6, 0);
            SpacersKt.Spacer8(composer, 0);
            PortfolioAnalyticsRoute destination = PortfolioAnalyticsScreen$lambda$4(mutableState2).getDestination();
            ComposerKt.sourceInformationMarkerStart(composer, -421851749, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
            boolean changed2 = composer.changed(mutableState) | composer.changedInstance(productDistributionViewModel) | composer.changedInstance(portfolioAnalyticsViewModel) | composer.changedInstance(portfolioInsightViewModel) | composer.changedInstance(modalBottomSheetState);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79;
                        PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79(MutableState.this, productDistributionViewModel, portfolioAnalyticsViewModel, portfolioInsightViewModel, modalBottomSheetState, (NavGraphBuilder) obj);
                        return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79;
                    }
                };
                composer.updateRememberedValue(function1);
                rememberedValue2 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            MfNavHostKt.MfNavHost(navHostController, destination, null, null, null, null, (Function1) rememberedValue2, composer, 0, 60);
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
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24(State state, final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, LazyListScope MfChipGroup) {
        Intrinsics.checkNotNullParameter(MfChipGroup, "$this$MfChipGroup");
        final List<PortfolioAnalyticsChipsUiState.ChipUiState> chips = PortfolioAnalyticsScreen$lambda$1(state).getChips();
        MfChipGroup.items(chips.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                chips.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$25$lambda$24$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, final int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                PortfolioAnalyticsChipsUiState.ChipUiState chipUiState = (PortfolioAnalyticsChipsUiState.ChipUiState) chips.get(i);
                composer.startReplaceGroup(-435349950);
                ComposerKt.sourceInformation(composer, "CN(index,chip)*152@7202L44,149@7054L218:PortfolioAnalyticsScreen.kt#9ovmz3");
                boolean selected = chipUiState.getSelected();
                String label = chipUiState.getLabel();
                ComposerKt.sourceInformationMarkerStart(composer, -152586317, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(portfolioAnalyticsViewModel) | ((((i3 & b.p) ^ 48) > 32 && composer.changed(i)) || (i3 & 48) == 32);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel2 = portfolioAnalyticsViewModel;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$2$2$1$1$1$1$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            PortfolioAnalyticsViewModel.this.onChipSelected(i);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                MfChipGroupKt.MfChip(selected, label, null, false, null, (Function0) rememberedValue, composer, 0, 28);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79(final MutableState mutableState, final ProductDistributionViewModel productDistributionViewModel, final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, final PortfolioInsightViewModel portfolioInsightViewModel, final ModalBottomSheetState modalBottomSheetState, NavGraphBuilder MfNavHost) {
        Intrinsics.checkNotNullParameter(MfNavHost, "$this$MfNavHost");
        Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                EnterTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$26;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$26 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$26(MutableState.this, (AnimatedContentTransitionScope) obj);
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$26;
            }
        };
        Function1 function12 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ExitTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$27;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$27 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$27(MutableState.this, (AnimatedContentTransitionScope) obj);
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$27;
            }
        };
        ComposableLambda composableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-83806124, true, new Function4() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49(ProductDistributionViewModel.this, portfolioAnalyticsViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(PortfolioAnalyticsRoute.ProductDistribution.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function1, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function12, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function1, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function12, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance);
        Function1 function13 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                EnterTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$50;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$50 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$50(MutableState.this, (AnimatedContentTransitionScope) obj);
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$50;
            }
        };
        Function1 function14 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ExitTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$51;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$51 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$51(MutableState.this, (AnimatedContentTransitionScope) obj);
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$51;
            }
        };
        ComposableLambda composableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(694175883, true, new Function4() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda26
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71(PortfolioAnalyticsViewModel.this, portfolioInsightViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71;
            }
        });
        NavGraphBuilderKt.composable(MfNavHost, Reflection.getOrCreateKotlinClass(PortfolioAnalyticsRoute.PortfolioInsight.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function13, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function14, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function13, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function14, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaInstance2);
        androidx.compose.material.navigation.NavGraphBuilderKt.bottomSheet$default(MfNavHost, PortfolioAnalyticsRoute.PortfolioInsightFilters.ROUTE, (List) null, (List) null, ComposableLambdaKt.composableLambdaInstance(1414201937, true, new Function4() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda27
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78;
                PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78(PortfolioAnalyticsViewModel.this, portfolioInsightViewModel, modalBottomSheetState, (ColumnScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78;
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$26(MutableState mutableState, AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideInHorizontally$default(null, PortfolioAnalyticsScreen$lambda$9(mutableState), 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$27(MutableState mutableState, AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideOutHorizontally$default(null, PortfolioAnalyticsScreen$lambda$9(mutableState), 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014c, code lost:
    
        if (r2 == null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49(final ProductDistributionViewModel productDistributionViewModel, final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Pair pair;
        List list;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)167@7888L7,169@7967L29,170@8035L51,171@8123L51,172@8261L410,180@8723L535,192@9306L257,198@9589L1914:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-83806124, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:167)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) consume;
        State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(productDistributionViewModel.getResultFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(collectAsStateWithLifecycle);
        ComposerKt.sourceInformationMarkerStart(composer, 1066699911, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = Boolean.valueOf(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(collectAsStateWithLifecycle) instanceof LiveDataResult.Loading);
            composer.updateRememberedValue(rememberedValue);
        }
        boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$282 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(collectAsStateWithLifecycle);
        ComposerKt.sourceInformationMarkerStart(composer, 1066702727, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed2 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$282);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = Boolean.valueOf(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(collectAsStateWithLifecycle) instanceof LiveDataResult.Failure);
            composer.updateRememberedValue(rememberedValue2);
        }
        boolean booleanValue2 = ((Boolean) rememberedValue2).booleanValue();
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$283 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(collectAsStateWithLifecycle);
        ComposerKt.sourceInformationMarkerStart(composer, 1066707502, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed3 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$283);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            LiveDataResult<List<ProductDistributionViewModel.UiItem>> PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$284 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(collectAsStateWithLifecycle);
            LiveDataResult.Success success = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$284 instanceof LiveDataResult.Success ? (LiveDataResult.Success) PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$284 : null;
            if (success != null && (list = (List) success.getData()) != null) {
                List<ProductDistributionViewModel.UiItem> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (ProductDistributionViewModel.UiItem uiItem : list2) {
                    arrayList.add(TuplesKt.to(Double.valueOf(uiItem.getAmount()), uiItem.getData()));
                }
                List<PieChartData> pieChartData = portfolioAnalyticsViewModel.getPieChartData(arrayList);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ProductDistributionViewModel.UiItem) it2.next()).getData());
                }
                pair = TuplesKt.to(pieChartData, arrayList2);
            }
            pair = TuplesKt.to(PortfolioAnalyticsUtils.INSTANCE.getEMPTY_PIE_CHART_DATA(), CollectionsKt.emptyList());
            rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(pair, null, 2, null);
            composer.updateRememberedValue(rememberedValue3);
        }
        final MutableState mutableState = (MutableState) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35(mutableState);
        ComposerKt.sourceInformationMarkerStart(composer, 1066722411, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed4 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35);
        Object rememberedValue4 = composer.rememberedValue();
        if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new BorderedListActionHandler(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35(mutableState).getSecond(), new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$37;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$37 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$37(MutableState.this, (List) obj);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$37;
                }
            }, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$38;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$38 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$38(context, (BorderedListData.Item) obj, (BorderedListData.Action.Info) obj2);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$38;
                }
            });
            composer.updateRememberedValue(rememberedValue4);
        }
        final BorderedListActionHandler borderedListActionHandler = (BorderedListActionHandler) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1066740789, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed5 = composer.changed(context);
        Object rememberedValue5 = composer.rememberedValue();
        if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = portfolioAnalyticsViewModel.getExploreCardData(new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$41$lambda$40;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$41$lambda$40 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$41$lambda$40(PortfolioAnalyticsViewModel.this, context);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$41$lambda$40;
                }
            });
            composer.updateRememberedValue(rememberedValue5);
        }
        ActionCardRow actionCardRow = (ActionCardRow) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer);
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
        ComposerKt.sourceInformationMarkerStart(composer, -505324798, "C207@10244L48,209@10413L36,214@10731L40,199@9662L1139,217@10831L646:PortfolioAnalyticsScreen.kt#9ovmz3");
        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        List<PieChartData> first = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35(mutableState).getFirst();
        float m8848constructorimpl = Dp.m8848constructorimpl(70);
        List<String> segments = productDistributionViewModel.getSegments();
        int selectedSegment = productDistributionViewModel.getSelectedSegment();
        List<BorderedListData> second = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35(mutableState).getSecond();
        boolean sensitiveContent = productDistributionViewModel.sensitiveContent();
        ComposerKt.sourceInformationMarkerStart(composer, 1092094714, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(productDistributionViewModel);
        Object rememberedValue6 = composer.rememberedValue();
        if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$43$lambda$42;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$43$lambda$42 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$43$lambda$42(ProductDistributionViewModel.this, ((Integer) obj).intValue());
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$43$lambda$42;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function1 function1 = (Function1) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1092100110, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(borderedListActionHandler);
        Object rememberedValue7 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$45$lambda$44;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$45$lambda$44 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$45$lambda$44(BorderedListActionHandler.this, (BorderedListData.Item) obj);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$45$lambda$44;
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        Function1 function12 = (Function1) rememberedValue7;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Dp m8846boximpl = Dp.m8846boximpl(m8848constructorimpl);
        ComposerKt.sourceInformationMarkerStart(composer, 1092110290, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(productDistributionViewModel);
        Object rememberedValue8 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$47$lambda$46;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$47$lambda$46 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$47$lambda$46(ProductDistributionViewModel.this);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$47$lambda$46;
                }
            };
            composer.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        PortfolioAnalyticsContentKt.m20414PortfolioAnalyticsContentluiLJQ(first, segments, selectedSegment, function1, second, function12, m1221padding3ABfNKs, booleanValue, booleanValue2, sensitiveContent, null, m8846boximpl, (Function0) rememberedValue8, composer, 0, 54, 0);
        ActionCardKt.ActionCard(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1225paddingqDBjuR0$default(PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null), 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, 0.0f, 13, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), actionCardRow.getInteraction(), actionCardRow.getImage(), actionCardRow.getTitle(), actionCardRow.getBody(), null, null, null, null, composer, 0, 480);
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

    private static final Pair<List<PieChartData>, List<BorderedListData>> PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35(MutableState<Pair<List<PieChartData>, List<BorderedListData>>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$37(MutableState mutableState, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(Pair.copy$default(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$35(mutableState), null, it, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$39$lambda$38(Context context, BorderedListData.Item item, BorderedListData.Action.Info action) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(action, "action");
        isNotAttached.showInfoSheet(context, item.getLabel(), action.getMarkdown());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$41$lambda$40(PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, Context context) {
        portfolioAnalyticsViewModel.onAction(context, PortfolioAnalyticsViewModel.PortfolioAnalyticsAction.NavigateToExplore.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$43$lambda$42(ProductDistributionViewModel productDistributionViewModel, int i) {
        productDistributionViewModel.setSelectedSegment(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$45$lambda$44(BorderedListActionHandler borderedListActionHandler, BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        borderedListActionHandler.onAction(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$48$lambda$47$lambda$46(ProductDistributionViewModel productDistributionViewModel) {
        productDistributionViewModel.onErrorRetry();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$50(MutableState mutableState, AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideInHorizontally$default(null, PortfolioAnalyticsScreen$lambda$9(mutableState), 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$51(MutableState mutableState, AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideOutHorizontally$default(null, PortfolioAnalyticsScreen$lambda$9(mutableState), 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0126, code lost:
    
        if (r1 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71(PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, final PortfolioInsightViewModel portfolioInsightViewModel, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Pair pair;
        PortfolioBreakdownEntity portfolioBreakdownEntity;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)237@11975L7,239@12049L29,240@12117L51,241@12205L51,242@12343L482,251@12877L535,263@13500L29,264@13567L53,273@14134L44,275@14291L36,279@14507L35,266@13646L922:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(694175883, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:235)");
        }
        portfolioAnalyticsViewModel.trackScreenInsights();
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final Context context = (Context) consume;
        State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(portfolioInsightViewModel.getResultFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(collectAsStateWithLifecycle);
        ComposerKt.sourceInformationMarkerStart(composer, 1383101086, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52);
        Object rememberedValue = composer.rememberedValue();
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = Boolean.valueOf(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(collectAsStateWithLifecycle) instanceof LiveDataResult.Loading);
            composer.updateRememberedValue(rememberedValue);
        }
        boolean booleanValue = ((Boolean) rememberedValue).booleanValue();
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$522 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(collectAsStateWithLifecycle);
        ComposerKt.sourceInformationMarkerStart(composer, 1383103902, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed2 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$522);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = Boolean.valueOf(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(collectAsStateWithLifecycle) instanceof LiveDataResult.Failure);
            composer.updateRememberedValue(rememberedValue2);
        }
        boolean booleanValue2 = ((Boolean) rememberedValue2).booleanValue();
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$523 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(collectAsStateWithLifecycle);
        ComposerKt.sourceInformationMarkerStart(composer, 1383108749, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed3 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$523);
        Object rememberedValue3 = composer.rememberedValue();
        if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            LiveDataResult<PortfolioBreakdownEntity> PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$524 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(collectAsStateWithLifecycle);
            LiveDataResult.Success success = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$524 instanceof LiveDataResult.Success ? (LiveDataResult.Success) PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$524 : null;
            if (success != null && (portfolioBreakdownEntity = (PortfolioBreakdownEntity) success.getData()) != null) {
                List<Pair<Double, BorderedListData>> listByCategory = portfolioInsightViewModel.getListByCategory(portfolioBreakdownEntity.getBreakdowns());
                List<PieChartData> pieChartData = portfolioAnalyticsViewModel.getPieChartData(listByCategory);
                List<Pair<Double, BorderedListData>> list = listByCategory;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add((BorderedListData) ((Pair) it2.next()).getSecond());
                }
                pair = TuplesKt.to(pieChartData, arrayList);
            }
            pair = TuplesKt.to(PortfolioAnalyticsUtils.INSTANCE.getEMPTY_PIE_CHART_DATA(), CollectionsKt.emptyList());
            rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(pair, null, 2, null);
            composer.updateRememberedValue(rememberedValue3);
        }
        final MutableState mutableState = (MutableState) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58(mutableState);
        ComposerKt.sourceInformationMarkerStart(composer, 1383125890, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed4 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58);
        Object rememberedValue4 = composer.rememberedValue();
        if (changed4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = new BorderedListActionHandler(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58(mutableState).getSecond(), new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda34
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$60;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$60 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$60(MutableState.this, (List) obj);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$60;
                }
            }, new Function2() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$61;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$61 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$61(context, (BorderedListData.Item) obj, (BorderedListData.Action.Info) obj2);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$61;
                }
            });
            composer.updateRememberedValue(rememberedValue4);
        }
        final BorderedListActionHandler borderedListActionHandler = (BorderedListActionHandler) rememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Object PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$63 = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$63(FlowExtKt.collectAsStateWithLifecycle(portfolioInsightViewModel.getPortfolioFilterUIModelFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7));
        ComposerKt.sourceInformationMarkerStart(composer, 1383147488, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changed5 = composer.changed(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$63);
        Object rememberedValue5 = composer.rememberedValue();
        if (changed5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = portfolioInsightViewModel.getFooter();
            composer.updateRememberedValue(rememberedValue5);
        }
        String str = (String) rememberedValue5;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        List<PieChartData> first = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58(mutableState).getFirst();
        List<String> supportedCriteria = portfolioInsightViewModel.supportedCriteria();
        int selectedCriteria = portfolioInsightViewModel.getSelectedCriteria();
        List<BorderedListData> second = PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58(mutableState).getSecond();
        ComposerKt.sourceInformationMarkerStart(composer, 1383165623, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(portfolioInsightViewModel);
        Object rememberedValue6 = composer.rememberedValue();
        if (changedInstance || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
            rememberedValue6 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$66$lambda$65;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$66$lambda$65 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$66$lambda$65(PortfolioInsightViewModel.this, ((Integer) obj).intValue());
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$66$lambda$65;
                }
            };
            composer.updateRememberedValue(rememberedValue6);
        }
        Function1 function1 = (Function1) rememberedValue6;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1383170639, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(borderedListActionHandler);
        Object rememberedValue7 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
            rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$68$lambda$67;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$68$lambda$67 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$68$lambda$67(BorderedListActionHandler.this, (BorderedListData.Item) obj);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$68$lambda$67;
                }
            };
            composer.updateRememberedValue(rememberedValue7);
        }
        Function1 function12 = (Function1) rememberedValue7;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1383177550, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(portfolioInsightViewModel);
        Object rememberedValue8 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
            rememberedValue8 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$70$lambda$69;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$70$lambda$69 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$70$lambda$69(PortfolioInsightViewModel.this);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$70$lambda$69;
                }
            };
            composer.updateRememberedValue(rememberedValue8);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        PortfolioAnalyticsContentKt.m20414PortfolioAnalyticsContentluiLJQ(first, supportedCriteria, selectedCriteria, function1, second, function12, m1221padding3ABfNKs, booleanValue, booleanValue2, false, str, null, (Function0) rememberedValue8, composer, 0, 0, 2560);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    private static final Pair<List<PieChartData>, List<BorderedListData>> PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58(MutableState<Pair<List<PieChartData>, List<BorderedListData>>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$60(MutableState mutableState, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(Pair.copy$default(PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$58(mutableState), null, it, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$62$lambda$61(Context context, BorderedListData.Item item, BorderedListData.Action.Info action) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(action, "action");
        isNotAttached.showInfoSheet(context, item.getLabel(), action.getMarkdown());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$66$lambda$65(PortfolioInsightViewModel portfolioInsightViewModel, int i) {
        portfolioInsightViewModel.setSelectedCriteria(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$68$lambda$67(BorderedListActionHandler borderedListActionHandler, BorderedListData.Item it) {
        Intrinsics.checkNotNullParameter(it, "it");
        borderedListActionHandler.onAction(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$70$lambda$69(PortfolioInsightViewModel portfolioInsightViewModel) {
        portfolioInsightViewModel.onErrorRetry();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78(final PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, final PortfolioInsightViewModel portfolioInsightViewModel, final ModalBottomSheetState modalBottomSheetState, ColumnScope bottomSheet, NavBackStackEntry it, Composer composer, int i) {
        List<AccountEntity.PortfolioPreview> emptyList;
        Intrinsics.checkNotNullParameter(bottomSheet, "$this$bottomSheet");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)284@14726L24,285@14831L29,293@15420L41,294@15511L51,295@15609L32,296@15683L423,287@14886L1246:PortfolioAnalyticsScreen.kt#9ovmz3");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1414201937, i, -1, "com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PortfolioAnalyticsScreen.kt:284)");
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
        State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(portfolioAnalyticsViewModel.getSelectedPortfolioIdsFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
        String filterSheetTitle = portfolioAnalyticsViewModel.getFilterSheetTitle();
        String filterSheetApplyCtaLabel = portfolioAnalyticsViewModel.getFilterSheetApplyCtaLabel();
        String filterSheetResetCtaLabel = portfolioAnalyticsViewModel.getFilterSheetResetCtaLabel();
        PortfolioFilterUIModel value = portfolioInsightViewModel.getPortfolioFilterUIModelFlow().getValue();
        if (value == null || (emptyList = value.getAvailablePortfolios()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        Set set = (Set) collectAsStateWithLifecycle.getValue();
        ComposerKt.sourceInformationMarkerStart(composer, 1838419674, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance = composer.changedInstance(portfolioInsightViewModel);
        Object rememberedValue2 = composer.rememberedValue();
        if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = (KFunction) new PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$2$2$1$2$1$7$1$1(portfolioInsightViewModel);
            composer.updateRememberedValue(rememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Function1 function1 = (Function1) ((KFunction) rememberedValue2);
        ComposerKt.sourceInformationMarkerStart(composer, 1838422596, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance2 = composer.changedInstance(portfolioAnalyticsViewModel);
        Object rememberedValue3 = composer.rememberedValue();
        if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
            rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$74$lambda$73;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$74$lambda$73 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$74$lambda$73(PortfolioAnalyticsViewModel.this, (String) obj);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$74$lambda$73;
                }
            };
            composer.updateRememberedValue(rememberedValue3);
        }
        Function1 function12 = (Function1) rememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1838425713, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance3 = composer.changedInstance(portfolioAnalyticsViewModel);
        Object rememberedValue4 = composer.rememberedValue();
        if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
            rememberedValue4 = (KFunction) new PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$2$2$1$2$1$7$3$1(portfolioAnalyticsViewModel);
            composer.updateRememberedValue(rememberedValue4);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Function0 function0 = (Function0) ((KFunction) rememberedValue4);
        ComposerKt.sourceInformationMarkerStart(composer, 1838428472, "CC(remember):PortfolioAnalyticsScreen.kt#9igjgp");
        boolean changedInstance4 = composer.changedInstance(portfolioAnalyticsViewModel) | composer.changedInstance(portfolioInsightViewModel) | composer.changedInstance(coroutineScope) | composer.changedInstance(modalBottomSheetState);
        Object rememberedValue5 = composer.rememberedValue();
        if (changedInstance4 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
            rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.portfolioanalytics.composables.PortfolioAnalyticsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$76;
                    PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$76 = PortfolioAnalyticsScreenKt.PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$76(PortfolioAnalyticsViewModel.this, portfolioInsightViewModel, coroutineScope, modalBottomSheetState);
                    return PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$76;
                }
            };
            composer.updateRememberedValue(rememberedValue5);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        PortfolioInsightFilterSheetContentKt.PortfolioInsightFilterSheetContent(filterSheetTitle, filterSheetApplyCtaLabel, filterSheetResetCtaLabel, emptyList, set, function1, function12, function0, (Function0) rememberedValue5, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$74$lambda$73(PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        portfolioAnalyticsViewModel.togglePortfolioSelection(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$78$lambda$77$lambda$76(PortfolioAnalyticsViewModel portfolioAnalyticsViewModel, PortfolioInsightViewModel portfolioInsightViewModel, CoroutineScope coroutineScope, ModalBottomSheetState modalBottomSheetState) {
        Set<String> emptySet;
        PortfolioFilterUIModel value = portfolioInsightViewModel.getPortfolioFilterUIModelFlow().getValue();
        if (value == null || (emptySet = value.getUserSelectedIds()) == null) {
            emptySet = SetsKt.emptySet();
        }
        portfolioAnalyticsViewModel.setSelectedPortfolioIds(emptySet);
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PortfolioAnalyticsScreenKt$PortfolioAnalyticsScreen$2$2$1$2$1$7$4$1$1(modalBottomSheetState, null), 3, null);
        return Unit.INSTANCE;
    }

    private static final PortfolioAnalyticsChipsUiState PortfolioAnalyticsScreen$lambda$1(State<PortfolioAnalyticsChipsUiState> state) {
        return state.getValue();
    }

    private static final PortfolioFilterUIModel PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$12(State<PortfolioFilterUIModel> state) {
        return state.getValue();
    }

    private static final int PortfolioAnalyticsScreen$lambda$83$lambda$21$lambda$20$lambda$19$lambda$15(State<Integer> state) {
        return state.getValue().intValue();
    }

    private static final LiveDataResult<List<ProductDistributionViewModel.UiItem>> PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$49$lambda$28(State<? extends LiveDataResult<List<ProductDistributionViewModel.UiItem>>> state) {
        return state.getValue();
    }

    private static final LiveDataResult<PortfolioBreakdownEntity> PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$52(State<? extends LiveDataResult<PortfolioBreakdownEntity>> state) {
        return state.getValue();
    }

    private static final PortfolioFilterUIModel PortfolioAnalyticsScreen$lambda$83$lambda$82$lambda$81$lambda$80$lambda$79$lambda$71$lambda$63(State<PortfolioFilterUIModel> state) {
        return state.getValue();
    }
}
