package com.moneyfarm.sections.instrument.discovery.advancedFilters.details;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ProgressIndicatorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModel;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFiltersViewModelKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BondIssuerClassDetail.kt */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0090\u0001\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052O\u0010\r\u001aK\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00010\u000eH\u0001¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0019¨\u0006\u001a²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002"}, d2 = {"BondIssuerClassDetail", "", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersViewModel;", "onNavBackClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BondIssuerClassDetailLayout", "state", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "onCloseClick", "onResetClick", "onApplyClick", "onFilterChanged", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "group", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "filter", "", "isSelected", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "PreviewBondIssuerClassDetailLayout", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BondIssuerClassDetailKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetail$lambda$10(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0, int i, Composer composer, int i2) {
        BondIssuerClassDetail(advancedFiltersViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetailLayout$lambda$30(AdvancedFilterViewState advancedFilterViewState, Function0 function0, Function0 function02, Function0 function03, Function3 function3, int i, Composer composer, int i2) {
        BondIssuerClassDetailLayout(advancedFilterViewState, function0, function02, function03, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewBondIssuerClassDetailLayout$lambda$31(int i, Composer composer, int i2) {
        PreviewBondIssuerClassDetailLayout(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BondIssuerClassDetail(final AdvancedFiltersViewModel viewModel, final Function0<Unit> onNavBackClick, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onNavBackClick, "onNavBackClick");
        Composer startRestartGroup = composer.startRestartGroup(558233132);
        ComposerKt.sourceInformation(startRestartGroup, "C(BondIssuerClassDetail)N(viewModel,onNavBackClick)45@2464L16,49@2561L89,53@2675L319,61@3019L86,65@3133L149,47@2486L802:BondIssuerClassDetail.kt#imud0d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onNavBackClick) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(558233132, i2, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetail (BondIssuerClassDetail.kt:44)");
            }
            final State collectAsState = SnapshotStateKt.collectAsState(viewModel.getState(), null, startRestartGroup, 0, 1);
            AdvancedFilterViewState BondIssuerClassDetail$lambda$0 = BondIssuerClassDetail$lambda$0(collectAsState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -408864539, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            int i3 = i2 & b.p;
            boolean z = changedInstance | (i3 == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BondIssuerClassDetail$lambda$2$lambda$1;
                        BondIssuerClassDetail$lambda$2$lambda$1 = BondIssuerClassDetailKt.BondIssuerClassDetail$lambda$2$lambda$1(AdvancedFiltersViewModel.this, onNavBackClick);
                        return BondIssuerClassDetail$lambda$2$lambda$1;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -408860661, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
            boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changedInstance(viewModel);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BondIssuerClassDetail$lambda$5$lambda$4;
                        BondIssuerClassDetail$lambda$5$lambda$4 = BondIssuerClassDetailKt.BondIssuerClassDetail$lambda$5$lambda$4(AdvancedFiltersViewModel.this, collectAsState);
                        return BondIssuerClassDetail$lambda$5$lambda$4;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -408849886, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(viewModel) | (i3 == 32);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BondIssuerClassDetail$lambda$7$lambda$6;
                        BondIssuerClassDetail$lambda$7$lambda$6 = BondIssuerClassDetailKt.BondIssuerClassDetail$lambda$7$lambda$6(AdvancedFiltersViewModel.this, onNavBackClick);
                        return BondIssuerClassDetail$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            Function0 function03 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -408846175, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit BondIssuerClassDetail$lambda$9$lambda$8;
                        BondIssuerClassDetail$lambda$9$lambda$8 = BondIssuerClassDetailKt.BondIssuerClassDetail$lambda$9$lambda$8(AdvancedFiltersViewModel.this, (String) obj, (AdvancedFilter) obj2, ((Boolean) obj3).booleanValue());
                        return BondIssuerClassDetail$lambda$9$lambda$8;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BondIssuerClassDetailLayout(BondIssuerClassDetail$lambda$0, function0, function02, function03, (Function3) rememberedValue4, startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BondIssuerClassDetail$lambda$10;
                    BondIssuerClassDetail$lambda$10 = BondIssuerClassDetailKt.BondIssuerClassDetail$lambda$10(AdvancedFiltersViewModel.this, onNavBackClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BondIssuerClassDetail$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetail$lambda$2$lambda$1(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onScreenDismissed();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetail$lambda$5$lambda$4(AdvancedFiltersViewModel advancedFiltersViewModel, State state) {
        ArrayList emptyList;
        AdvancedFiltersState filterState;
        List<AdvancedFilterGroup> groups;
        AdvancedFilterViewState BondIssuerClassDetail$lambda$0 = BondIssuerClassDetail$lambda$0(state);
        AdvancedFilterViewState.FiltersReady filtersReady = BondIssuerClassDetail$lambda$0 instanceof AdvancedFilterViewState.FiltersReady ? (AdvancedFilterViewState.FiltersReady) BondIssuerClassDetail$lambda$0 : null;
        if (filtersReady == null || (filterState = filtersReady.getFilterState()) == null || (groups = filterState.getGroups()) == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : groups) {
                if (obj instanceof AdvancedFilterGroup.BondIssuer) {
                    arrayList.add(obj);
                }
            }
            emptyList = arrayList;
        }
        List list = emptyList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((AdvancedFilterGroup.BondIssuer) it.next()).getId());
        }
        advancedFiltersViewModel.onResetFilters(arrayList2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetail$lambda$7$lambda$6(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onApplyFilters();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetail$lambda$9$lambda$8(AdvancedFiltersViewModel advancedFiltersViewModel, String groupId, AdvancedFilter filterId, boolean z) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        advancedFiltersViewModel.onFilterChanged(groupId, filterId, z);
        return Unit.INSTANCE;
    }

    public static final void BondIssuerClassDetailLayout(final AdvancedFilterViewState state, final Function0<Unit> onCloseClick, final Function0<Unit> onResetClick, final Function0<Unit> onApplyClick, final Function3<? super String, ? super AdvancedFilter<?>, ? super Boolean, Unit> onFilterChanged, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(onResetClick, "onResetClick");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onFilterChanged, "onFilterChanged");
        Composer startRestartGroup = composer.startRestartGroup(545749606);
        ComposerKt.sourceInformation(startRestartGroup, "C(BondIssuerClassDetailLayout)N(state,onCloseClick,onResetClick,onApplyClick,onFilterChanged)79@3596L7,82@3709L7,83@3828L7,88@4087L4659,80@3608L5138:BondIssuerClassDetail.kt#imud0d");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onCloseClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onResetClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onApplyClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onFilterChanged) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(545749606, i2, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailLayout (BondIssuerClassDetail.kt:78)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-left-01");
            ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localSmithers2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            String mo10998smithersCeaDx_A = ((SmithersContext) consume2).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13598getDiscoverExecutionOnlySearchFilterResetSelectionJxLJQgU(), new MfSParam[0]);
            ProvidableCompositionLocal<SmithersContext> localSmithers3 = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume3 = startRestartGroup.consume(localSmithers3);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            int i3 = i2 << 18;
            FilterPageContentKt.FilterPageContent(null, icon, mo10998smithersCeaDx_A, ((SmithersContext) consume3).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13895getGenericCtaApplyJxLJQgU(), new MfSParam[0]), false, false, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13570getDiscoverExecutionOnlySearchFilterIssuerJxLJQgU(), new MfSParam[0]), onCloseClick, onResetClick, onApplyClick, ComposableLambdaKt.rememberComposableLambda(1220910302, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit BondIssuerClassDetailLayout$lambda$29;
                    BondIssuerClassDetailLayout$lambda$29 = BondIssuerClassDetailKt.BondIssuerClassDetailLayout$lambda$29(AdvancedFilterViewState.this, onFilterChanged, smithersContext, onCloseClick, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return BondIssuerClassDetailLayout$lambda$29;
                }
            }, startRestartGroup, 54), startRestartGroup, (HugeIcons.$stable << 3) | (29360128 & i3) | (234881024 & i3) | (i3 & 1879048192), 6, 49);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BondIssuerClassDetailLayout$lambda$30;
                    BondIssuerClassDetailLayout$lambda$30 = BondIssuerClassDetailKt.BondIssuerClassDetailLayout$lambda$30(AdvancedFilterViewState.this, onCloseClick, onResetClick, onApplyClick, onFilterChanged, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BondIssuerClassDetailLayout$lambda$30;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetailLayout$lambda$29(final AdvancedFilterViewState advancedFilterViewState, final Function3 function3, SmithersContext smithersContext, final Function0 function0, ColumnScope it, Composer composer, int i) {
        boolean z;
        String m13600getDiscoverExecutionOnlySearchFilterSelectAllJxLJQgU;
        List<AdvancedFilter.CheckBox<AdvancedFilterGroup.BondIssuer.Issuer>> filters;
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):BondIssuerClassDetail.kt#imud0d");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1220910302, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailLayout.<anonymous> (BondIssuerClassDetail.kt:89)");
            }
            if (advancedFilterViewState instanceof AdvancedFilterViewState.Loading) {
                composer.startReplaceGroup(-1939141317);
                ComposerKt.sourceInformation(composer, "91@4180L201");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, -1431971156, "C95@4336L27:BondIssuerClassDetail.kt#imud0d");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (advancedFilterViewState instanceof AdvancedFilterViewState.FiltersReady) {
                composer.startReplaceGroup(-1938749012);
                ComposerKt.sourceInformation(composer, "100@4483L131,104@4660L285,111@4963L2196,159@7366L680,156@7176L870");
                AdvancedFilterViewState.FiltersReady filtersReady = (AdvancedFilterViewState.FiltersReady) advancedFilterViewState;
                ComposerKt.sourceInformationMarkerStart(composer, 768741217, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
                boolean changed = composer.changed(filtersReady);
                ArrayList rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    List<AdvancedFilterGroup> groups = filtersReady.getFilterState().getGroups();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : groups) {
                        if (obj instanceof AdvancedFilterGroup.BondIssuer) {
                            arrayList.add(obj);
                        }
                    }
                    rememberedValue = arrayList;
                    composer.updateRememberedValue(rememberedValue);
                }
                final List list = (List) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 768747035, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
                boolean changed2 = composer.changed(filtersReady);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    List<AdvancedFilterGroup.BondIssuer> list2 = list;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        loop0: for (AdvancedFilterGroup.BondIssuer bondIssuer : list2) {
                            Set<String> selection = AdvancedFiltersViewModelKt.getSelection(filtersReady.getFilterState().getWorkingValues(), bondIssuer.getId());
                            List<AdvancedFilter.CheckBox<AdvancedFilterGroup.BondIssuer.Issuer>> filters2 = bondIssuer.getFilters();
                            if (!(filters2 instanceof Collection) || !filters2.isEmpty()) {
                                Iterator<T> it2 = filters2.iterator();
                                while (it2.hasNext()) {
                                    if (!selection.contains(((AdvancedFilter.CheckBox) it2.next()).getId())) {
                                        z = false;
                                        break loop0;
                                    }
                                }
                            }
                        }
                    }
                    z = true;
                    rememberedValue2 = Boolean.valueOf(z);
                    composer.updateRememberedValue(rememberedValue2);
                }
                final boolean booleanValue = ((Boolean) rememberedValue2).booleanValue();
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 5, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
                Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 853329606, "C117@5181L1960:BondIssuerClassDetail.kt#imud0d");
                Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 2, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, m1223paddingVpY3zN4$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl3, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -285704767, "C132@5978L10,133@6048L6,123@5478L621,146@6764L329,135@6124L995:BondIssuerClassDetail.kt#imud0d");
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                String m13571getDiscoverExecutionOnlySearchFilterIssuerCounterJxLJQgU = MfSSmithersKey.INSTANCE.m13571getDiscoverExecutionOnlySearchFilterIssuerCounterJxLJQgU();
                MfSParam[] mfSParamArr = new MfSParam[1];
                MfSParam.Key.Count count = MfSParam.Key.Count.INSTANCE;
                AdvancedFilterGroup.BondIssuer bondIssuer2 = (AdvancedFilterGroup.BondIssuer) CollectionsKt.firstOrNull(list);
                mfSParamArr[0] = new MfSParam((MfSParam.Key) count, (bondIssuer2 == null || (filters = bondIssuer2.getFilters()) == null) ? 0 : filters.size());
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(m13571getDiscoverExecutionOnlySearchFilterIssuerCounterJxLJQgU, mfSParamArr), weight$default, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getLabel2(), composer, 0, 0, 65528);
                Modifier weight$default2 = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                int m8705getEnde0LSkKk = TextAlign.INSTANCE.m8705getEnde0LSkKk();
                Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                if (booleanValue) {
                    m13600getDiscoverExecutionOnlySearchFilterSelectAllJxLJQgU = MfSSmithersKey.INSTANCE.m13562getDiscoverExecutionOnlySearchFilterDeselectAllJxLJQgU();
                } else {
                    m13600getDiscoverExecutionOnlySearchFilterSelectAllJxLJQgU = MfSSmithersKey.INSTANCE.m13600getDiscoverExecutionOnlySearchFilterSelectAllJxLJQgU();
                }
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(m13600getDiscoverExecutionOnlySearchFilterSelectAllJxLJQgU, new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, 960654882, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(list) | composer.changed(function3) | composer.changed(booleanValue);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BondIssuerClassDetailLayout$lambda$29$lambda$21$lambda$20$lambda$19$lambda$18;
                            BondIssuerClassDetailLayout$lambda$29$lambda$21$lambda$20$lambda$19$lambda$18 = BondIssuerClassDetailKt.BondIssuerClassDetailLayout$lambda$29$lambda$21$lambda$20$lambda$19$lambda$18(list, function3, booleanValue);
                            return BondIssuerClassDetailLayout$lambda$29$lambda$21$lambda$20$lambda$19$lambda$18;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A, weight$default2, m8705getEnde0LSkKk, end, null, null, null, false, (Function0) rememberedValue3, composer, 3072, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH);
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
                PaddingValues m1218PaddingValuesa9UjIt4$default = PaddingKt.m1218PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 7, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_42 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 768834022, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(list) | composer.changed(advancedFilterViewState) | composer.changed(function3);
                Object rememberedValue4 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25;
                            BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25 = BondIssuerClassDetailKt.BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25(list, advancedFilterViewState, function3, (LazyListScope) obj2);
                            return BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(null, null, m1218PaddingValuesa9UjIt4$default, false, m1080spacedBy0680j_42, null, null, false, null, (Function1) rememberedValue4, composer, 0, 491);
                composer.endReplaceGroup();
            } else {
                if (!(advancedFilterViewState instanceof AdvancedFilterViewState.Error)) {
                    composer.startReplaceGroup(768733377);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-1935212904);
                ComposerKt.sourceInformation(composer, "186@8629L69,178@8128L588");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, 768873827, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
                boolean changed3 = composer.changed(function0);
                Object rememberedValue5 = composer.rememberedValue();
                if (changed3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BondIssuerClassDetailLayout$lambda$29$lambda$28$lambda$27;
                            BondIssuerClassDetailLayout$lambda$29$lambda$28$lambda$27 = BondIssuerClassDetailKt.BondIssuerClassDetailLayout$lambda$29$lambda$28$lambda$27(Function0.this);
                            return BondIssuerClassDetailLayout$lambda$29$lambda$28$lambda$27;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, (Function0) rememberedValue5, 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Error.$stable, 4);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetailLayout$lambda$29$lambda$21$lambda$20$lambda$19$lambda$18(List list, Function3 function3, boolean z) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AdvancedFilterGroup.BondIssuer bondIssuer = (AdvancedFilterGroup.BondIssuer) it.next();
            Iterator<T> it2 = bondIssuer.getFilters().iterator();
            while (it2.hasNext()) {
                function3.invoke(bondIssuer.getId(), (AdvancedFilter.CheckBox) it2.next(), Boolean.valueOf(!z));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25(final List list, final AdvancedFilterViewState advancedFilterViewState, final Function3 function3, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$lambda$22;
                BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$lambda$22 = BondIssuerClassDetailKt.BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$lambda$22((AdvancedFilterGroup.BondIssuer) obj);
                return BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$lambda$22;
            }
        };
        final BondIssuerClassDetailKt$BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$$inlined$items$default$1 bondIssuerClassDetailKt$BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(AdvancedFilterGroup.BondIssuer bondIssuer) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((AdvancedFilterGroup.BondIssuer) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final AdvancedFilterGroup.BondIssuer bondIssuer = (AdvancedFilterGroup.BondIssuer) list.get(i);
                composer.startReplaceGroup(170617351);
                ComposerKt.sourceInformation(composer, "CN(group)*169@7841L139,166@7661L345:BondIssuerClassDetail.kt#imud0d");
                Set<String> selection = AdvancedFiltersViewModelKt.getSelection(((AdvancedFilterViewState.FiltersReady) advancedFilterViewState).getFilterState().getWorkingValues(), bondIssuer.getId());
                List<AdvancedFilter.CheckBox<AdvancedFilterGroup.BondIssuer.Issuer>> filters = bondIssuer.getFilters();
                ComposerKt.sourceInformationMarkerStart(composer, -1518507315, "CC(remember):BondIssuerClassDetail.kt#9igjgp");
                boolean changed = composer.changed(function3) | composer.changed(bondIssuer);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function3 function32 = function3;
                    rememberedValue = (Function2) new Function2<AdvancedFilter<? extends AdvancedFilterGroup.BondIssuer.Issuer>, Boolean, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$BondIssuerClassDetailLayout$1$3$1$2$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(AdvancedFilter<? extends AdvancedFilterGroup.BondIssuer.Issuer> advancedFilter, Boolean bool) {
                            invoke(advancedFilter, bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AdvancedFilter<? extends AdvancedFilterGroup.BondIssuer.Issuer> filterType, boolean z) {
                            Intrinsics.checkNotNullParameter(filterType, "filterType");
                            function32.invoke(bondIssuer.getId(), filterType, Boolean.valueOf(z));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AdvancedFilterAtomsKt.FiltersByType(filters, selection, (Function2) rememberedValue, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object BondIssuerClassDetailLayout$lambda$29$lambda$26$lambda$25$lambda$22(AdvancedFilterGroup.BondIssuer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BondIssuerClassDetailLayout$lambda$29$lambda$28$lambda$27(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void PreviewBondIssuerClassDetailLayout(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-565139967);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewBondIssuerClassDetailLayout)198@8919L391:BondIssuerClassDetail.kt#imud0d");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-565139967, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.details.PreviewBondIssuerClassDetailLayout (BondIssuerClassDetail.kt:198)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$BondIssuerClassDetailKt.INSTANCE.getLambda$666756286$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.details.BondIssuerClassDetailKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewBondIssuerClassDetailLayout$lambda$31;
                    PreviewBondIssuerClassDetailLayout$lambda$31 = BondIssuerClassDetailKt.PreviewBondIssuerClassDetailLayout$lambda$31(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewBondIssuerClassDetailLayout$lambda$31;
                }
            });
        }
    }

    private static final AdvancedFilterViewState BondIssuerClassDetail$lambda$0(State<? extends AdvancedFilterViewState> state) {
        return state.getValue();
    }
}
