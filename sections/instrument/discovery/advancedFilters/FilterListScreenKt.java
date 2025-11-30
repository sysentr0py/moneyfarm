package com.moneyfarm.sections.instrument.discovery.advancedFilters;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.ProgressIndicatorKt;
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
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.AdvancedFilterViewState;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.AdvancedFilterAtomsKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.atoms.FilterPageContentKt;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter;
import com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilterGroup;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import net.zetetic.database.sqlcipher.SQLiteDatabase;

/* compiled from: FilterListScreen.kt */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\n\u001a¸\u0002\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052O\u0010\u0010\u001aK\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u00112K\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00010\u00112!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110!¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00010 H\u0001¢\u0006\u0002\u0010\"\u001a\r\u0010#\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010$¨\u0006%²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002"}, d2 = {"FilterListScreen", "", "viewModel", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersViewModel;", "onSeeAllAssetClassClick", "Lkotlin/Function0;", "onSeeAllCouponFrequencyClick", "onSeeAllBondIssuerClick", "onSeeAllEtfIssuerClick", "onCloseClick", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFiltersViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FilterListLayout", "state", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;", "onResetClick", "onApplyClick", "onFilterChanged", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "group", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "filter", "", "isSelected", "onRangeChanged", "groupId", "", "min", "max", "onOpenCta", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilterGroup;", "(Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/AdvancedFilterViewState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewFilterListLayout", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FilterListScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListLayout$lambda$33(AdvancedFilterViewState advancedFilterViewState, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function3 function3, Function3 function32, Function1 function1, int i, int i2, Composer composer, int i3) {
        FilterListLayout(advancedFilterViewState, function0, function02, function03, function04, function05, function06, function07, function3, function32, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$21(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, int i, Composer composer, int i2) {
        FilterListScreen(advancedFiltersViewModel, function0, function02, function03, function04, function05, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFilterListLayout$lambda$34(int i, Composer composer, int i2) {
        PreviewFilterListLayout(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:99:0x0236, code lost:
    
        if (r0 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FilterListScreen(final AdvancedFiltersViewModel viewModel, final Function0<Unit> onSeeAllAssetClassClick, final Function0<Unit> onSeeAllCouponFrequencyClick, final Function0<Unit> onSeeAllBondIssuerClick, final Function0<Unit> onSeeAllEtfIssuerClick, final Function0<Unit> onCloseClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Function0 function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onSeeAllAssetClassClick, "onSeeAllAssetClassClick");
        Intrinsics.checkNotNullParameter(onSeeAllCouponFrequencyClick, "onSeeAllCouponFrequencyClick");
        Intrinsics.checkNotNullParameter(onSeeAllBondIssuerClick, "onSeeAllBondIssuerClick");
        Intrinsics.checkNotNullParameter(onSeeAllEtfIssuerClick, "onSeeAllEtfIssuerClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Composer startRestartGroup = composer.startRestartGroup(941501542);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterListScreen)N(viewModel,onSeeAllAssetClassClick,onSeeAllCouponFrequencyClick,onSeeAllBondIssuerClick,onSeeAllEtfIssuerClick,onCloseClick)39@1870L16,43@1956L87,47@2068L50,50@2143L84,54@2263L95,58@2393L94,66@2664L95,62@2528L100,70@2787L149,73@2963L110,76@3095L27,41@1892L1236:FilterListScreen.kt#kbvmi9");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onSeeAllAssetClassClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onSeeAllCouponFrequencyClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onSeeAllBondIssuerClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onSeeAllEtfIssuerClick) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onCloseClick) ? 131072 : 65536;
        }
        if (!startRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(941501542, i2, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreen (FilterListScreen.kt:38)");
            }
            AdvancedFilterViewState FilterListScreen$lambda$0 = FilterListScreen$lambda$0(SnapshotStateKt.collectAsState(viewModel.getState(), null, startRestartGroup, 0, 1));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455104867, "CC(remember):FilterListScreen.kt#9igjgp");
            int i3 = i2 & 458752;
            boolean changedInstance = startRestartGroup.changedInstance(viewModel) | (i3 == 131072);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$2$lambda$1;
                        FilterListScreen$lambda$2$lambda$1 = FilterListScreenKt.FilterListScreen$lambda$2$lambda$1(AdvancedFiltersViewModel.this, onCloseClick);
                        return FilterListScreen$lambda$2$lambda$1;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function02 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455101320, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$4$lambda$3;
                        FilterListScreen$lambda$4$lambda$3 = FilterListScreenKt.FilterListScreen$lambda$4$lambda$3(AdvancedFiltersViewModel.this);
                        return FilterListScreen$lambda$4$lambda$3;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function03 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455098886, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(viewModel) | (i3 == 131072);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$6$lambda$5;
                        FilterListScreen$lambda$6$lambda$5 = FilterListScreenKt.FilterListScreen$lambda$6$lambda$5(AdvancedFiltersViewModel.this, onCloseClick);
                        return FilterListScreen$lambda$6$lambda$5;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            Function0 function04 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455095035, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance4 = ((i2 & b.p) == 32) | startRestartGroup.changedInstance(viewModel);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$8$lambda$7;
                        FilterListScreen$lambda$8$lambda$7 = FilterListScreenKt.FilterListScreen$lambda$8$lambda$7(AdvancedFiltersViewModel.this, onSeeAllAssetClassClick);
                        return FilterListScreen$lambda$8$lambda$7;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            Function0 function05 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455090876, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(viewModel) | ((57344 & i2) == 16384);
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$10$lambda$9;
                        FilterListScreen$lambda$10$lambda$9 = FilterListScreenKt.FilterListScreen$lambda$10$lambda$9(AdvancedFiltersViewModel.this, onSeeAllEtfIssuerClick);
                        return FilterListScreen$lambda$10$lambda$9;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            Function0 function06 = (Function0) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455082203, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance6 = startRestartGroup.changedInstance(viewModel) | ((i2 & 7168) == 2048);
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$12$lambda$11;
                        FilterListScreen$lambda$12$lambda$11 = FilterListScreenKt.FilterListScreen$lambda$12$lambda$11(AdvancedFiltersViewModel.this, onSeeAllBondIssuerClick);
                        return FilterListScreen$lambda$12$lambda$11;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            Function0 function07 = (Function0) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455086550, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance7 = startRestartGroup.changedInstance(viewModel) | ((i2 & 896) == 256);
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                rememberedValue7 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FilterListScreen$lambda$14$lambda$13;
                        FilterListScreen$lambda$14$lambda$13 = FilterListScreenKt.FilterListScreen$lambda$14$lambda$13(AdvancedFiltersViewModel.this, onSeeAllCouponFrequencyClick);
                        return FilterListScreen$lambda$14$lambda$13;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            Function0 function08 = (Function0) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455078213, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance8 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if (changedInstance8) {
                function0 = function07;
            } else {
                function0 = function07;
            }
            rememberedValue8 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FilterListScreen$lambda$16$lambda$15;
                    FilterListScreen$lambda$16$lambda$15 = FilterListScreenKt.FilterListScreen$lambda$16$lambda$15(AdvancedFiltersViewModel.this, (String) obj, (AdvancedFilter) obj2, ((Boolean) obj3).booleanValue());
                    return FilterListScreen$lambda$16$lambda$15;
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue8);
            Function3 function3 = (Function3) rememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455072620, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance9 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                rememberedValue9 = new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit FilterListScreen$lambda$18$lambda$17;
                        FilterListScreen$lambda$18$lambda$17 = FilterListScreenKt.FilterListScreen$lambda$18$lambda$17(AdvancedFiltersViewModel.this, (String) obj, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        return FilterListScreen$lambda$18$lambda$17;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue9);
            }
            Function3 function32 = (Function3) rememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1455068479, "CC(remember):FilterListScreen.kt#9igjgp");
            boolean changedInstance10 = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue10 = startRestartGroup.rememberedValue();
            if (changedInstance10 || rememberedValue10 == Composer.INSTANCE.getEmpty()) {
                rememberedValue10 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit FilterListScreen$lambda$20$lambda$19;
                        FilterListScreen$lambda$20$lambda$19 = FilterListScreenKt.FilterListScreen$lambda$20$lambda$19(AdvancedFiltersViewModel.this, (AdvancedFilterGroup) obj);
                        return FilterListScreen$lambda$20$lambda$19;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            FilterListLayout(FilterListScreen$lambda$0, function02, function03, function04, function05, function06, function0, function08, function3, function32, (Function1) rememberedValue10, composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FilterListScreen$lambda$21;
                    FilterListScreen$lambda$21 = FilterListScreenKt.FilterListScreen$lambda$21(AdvancedFiltersViewModel.this, onSeeAllAssetClassClick, onSeeAllCouponFrequencyClick, onSeeAllBondIssuerClick, onSeeAllEtfIssuerClick, onCloseClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FilterListScreen$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$2$lambda$1(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onScreenDismissed();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$4$lambda$3(AdvancedFiltersViewModel advancedFiltersViewModel) {
        AdvancedFiltersViewModel.onResetFilters$default(advancedFiltersViewModel, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$6$lambda$5(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onApplyFilters();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$8$lambda$7(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onApplyFilters();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$10$lambda$9(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onApplyFilters();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$14$lambda$13(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onApplyFilters();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$12$lambda$11(AdvancedFiltersViewModel advancedFiltersViewModel, Function0 function0) {
        advancedFiltersViewModel.onApplyFilters();
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$16$lambda$15(AdvancedFiltersViewModel advancedFiltersViewModel, String groupId, AdvancedFilter filterId, boolean z) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(filterId, "filterId");
        advancedFiltersViewModel.onFilterChanged(groupId, filterId, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$18$lambda$17(AdvancedFiltersViewModel advancedFiltersViewModel, String groupId, float f, float f2) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        advancedFiltersViewModel.onRangeChanged(groupId, f, f2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListScreen$lambda$20$lambda$19(AdvancedFiltersViewModel advancedFiltersViewModel, AdvancedFilterGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        advancedFiltersViewModel.onOpenCta(it);
        return Unit.INSTANCE;
    }

    public static final void FilterListLayout(final AdvancedFilterViewState state, final Function0<Unit> onCloseClick, final Function0<Unit> onResetClick, final Function0<Unit> onApplyClick, final Function0<Unit> onSeeAllAssetClassClick, final Function0<Unit> onSeeAllEtfIssuerClick, final Function0<Unit> onSeeAllBondIssuerClick, final Function0<Unit> onSeeAllCouponFrequencyClick, final Function3<? super String, ? super AdvancedFilter<?>, ? super Boolean, Unit> onFilterChanged, final Function3<? super String, ? super Float, ? super Float, Unit> onRangeChanged, final Function1<? super AdvancedFilterGroup, Unit> onOpenCta, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(onResetClick, "onResetClick");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onSeeAllAssetClassClick, "onSeeAllAssetClassClick");
        Intrinsics.checkNotNullParameter(onSeeAllEtfIssuerClick, "onSeeAllEtfIssuerClick");
        Intrinsics.checkNotNullParameter(onSeeAllBondIssuerClick, "onSeeAllBondIssuerClick");
        Intrinsics.checkNotNullParameter(onSeeAllCouponFrequencyClick, "onSeeAllCouponFrequencyClick");
        Intrinsics.checkNotNullParameter(onFilterChanged, "onFilterChanged");
        Intrinsics.checkNotNullParameter(onRangeChanged, "onRangeChanged");
        Intrinsics.checkNotNullParameter(onOpenCta, "onOpenCta");
        Composer startRestartGroup = composer.startRestartGroup(-2094931842);
        ComposerKt.sourceInformation(startRestartGroup, "C(FilterListLayout)N(state,onCloseClick,onResetClick,onApplyClick,onSeeAllAssetClassClick,onSeeAllEtfIssuerClick,onSeeAllBondIssuerClick,onSeeAllCouponFrequencyClick,onFilterChanged,onRangeChanged,onOpenCta)94@3717L7,97@3864L7,104@4128L2788,95@3729L3187:FilterListScreen.kt#kbvmi9");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onCloseClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onResetClick) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onApplyClick) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= startRestartGroup.changedInstance(onSeeAllAssetClassClick) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onSeeAllEtfIssuerClick) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onSeeAllBondIssuerClick) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onSeeAllCouponFrequencyClick) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onFilterChanged) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= startRestartGroup.changedInstance(onRangeChanged) ? SQLiteDatabase.ENABLE_WRITE_AHEAD_LOGGING : SQLiteDatabase.CREATE_IF_NECESSARY;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (startRestartGroup.changedInstance(onOpenCta) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (!startRestartGroup.shouldExecute(((i5 & 306783379) == 306783378 && (i4 & 3) == 2) ? false : true, i5 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2094931842, i5, i4, "com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListLayout (FilterListScreen.kt:93)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13546getDiscoverExecutionOnlySearchFilterJxLJQgU(), new MfSParam[0]);
            ProvidableCompositionLocal<SmithersContext> localSmithers2 = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localSmithers2);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            FilterPageContentKt.FilterPageContent(null, null, null, ((SmithersContext) consume2).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13550getDiscoverExecutionOnlySearchFilterApplyJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Count.INSTANCE, 1)), false, false, mo10998smithersCeaDx_A, onCloseClick, onResetClick, onApplyClick, ComposableLambdaKt.rememberComposableLambda(1696737014, true, new Function3() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FilterListLayout$lambda$32;
                    FilterListLayout$lambda$32 = FilterListScreenKt.FilterListLayout$lambda$32(AdvancedFilterViewState.this, onFilterChanged, onOpenCta, onSeeAllAssetClassClick, onSeeAllEtfIssuerClick, onSeeAllBondIssuerClick, onSeeAllCouponFrequencyClick, onRangeChanged, smithersContext, onCloseClick, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FilterListLayout$lambda$32;
                }
            }, startRestartGroup, 54), composer2, (i5 << 18) & 2143289344, 6, 55);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FilterListLayout$lambda$33;
                    FilterListLayout$lambda$33 = FilterListScreenKt.FilterListLayout$lambda$33(AdvancedFilterViewState.this, onCloseClick, onResetClick, onApplyClick, onSeeAllAssetClassClick, onSeeAllEtfIssuerClick, onSeeAllBondIssuerClick, onSeeAllCouponFrequencyClick, onFilterChanged, onRangeChanged, onOpenCta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return FilterListLayout$lambda$33;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListLayout$lambda$32(AdvancedFilterViewState advancedFilterViewState, final Function3 function3, final Function1 function1, final Function0 function0, final Function0 function02, final Function0 function03, final Function0 function04, final Function3 function32, SmithersContext smithersContext, final Function0 function05, ColumnScope it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):FilterListScreen.kt#kbvmi9");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1696737014, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListLayout.<anonymous> (FilterListScreen.kt:105)");
            }
            if (advancedFilterViewState instanceof AdvancedFilterViewState.Loading) {
                composer.startReplaceGroup(22359075);
                ComposerKt.sourceInformation(composer, "107@4221L201");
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
                ComposerKt.sourceInformationMarkerStart(composer, 471908500, "C111@4377L27:FilterListScreen.kt#kbvmi9");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(null, 0L, 0.0f, 0L, 0, composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else if (advancedFilterViewState instanceof AdvancedFilterViewState.FiltersReady) {
                composer.startReplaceGroup(22693379);
                ComposerKt.sourceInformation(composer, "122@4802L1414,117@4564L1652");
                final AdvancedFiltersState filterState = ((AdvancedFilterViewState.FiltersReady) advancedFilterViewState).getFilterState();
                PaddingValues m1216PaddingValuesYgX7TsA$default = PaddingKt.m1216PaddingValuesYgX7TsA$default(0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 1, null);
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, -1523279044, "CC(remember):FilterListScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(filterState) | composer.changed(function3) | composer.changed(function1) | composer.changed(function0) | composer.changed(function02) | composer.changed(function03) | composer.changed(function04) | composer.changed(function32);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    Object obj = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Unit FilterListLayout$lambda$32$lambda$29$lambda$28;
                            FilterListLayout$lambda$32$lambda$29$lambda$28 = FilterListScreenKt.FilterListLayout$lambda$32$lambda$29$lambda$28(AdvancedFiltersState.this, function3, function1, function0, function02, function03, function04, function32, (LazyListScope) obj2);
                            return FilterListLayout$lambda$32$lambda$29$lambda$28;
                        }
                    };
                    composer.updateRememberedValue(obj);
                    rememberedValue = obj;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(null, null, m1216PaddingValuesYgX7TsA$default, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 0, 491);
                composer.endReplaceGroup();
            } else {
                if (!(advancedFilterViewState instanceof AdvancedFilterViewState.Error)) {
                    composer.startReplaceGroup(-1523298934);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(24431456);
                ComposerKt.sourceInformation(composer, "159@6799L69,151@6298L588");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, -1523216485, "CC(remember):FilterListScreen.kt#9igjgp");
                boolean changed = composer.changed(function05);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FilterListLayout$lambda$32$lambda$31$lambda$30;
                            FilterListLayout$lambda$32$lambda$31$lambda$30 = FilterListScreenKt.FilterListLayout$lambda$32$lambda$31$lambda$30(Function0.this);
                            return FilterListLayout$lambda$32$lambda$31$lambda$30;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) rememberedValue2, 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Error.$stable, 4);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListLayout$lambda$32$lambda$29$lambda$28(final AdvancedFiltersState advancedFiltersState, final Function3 function3, final Function1 function1, final Function0 function0, final Function0 function02, final Function0 function03, final Function0 function04, final Function3 function32, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<AdvancedFilterGroup> groups = advancedFiltersState.getGroups();
        final Function1 function12 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object FilterListLayout$lambda$32$lambda$29$lambda$28$lambda$23;
                FilterListLayout$lambda$32$lambda$29$lambda$28$lambda$23 = FilterListScreenKt.FilterListLayout$lambda$32$lambda$29$lambda$28$lambda$23((AdvancedFilterGroup) obj);
                return FilterListLayout$lambda$32$lambda$29$lambda$28$lambda$23;
            }
        };
        final FilterListScreenKt$FilterListLayout$lambda$32$lambda$29$lambda$28$$inlined$items$default$1 filterListScreenKt$FilterListLayout$lambda$32$lambda$29$lambda$28$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$lambda$32$lambda$29$lambda$28$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(AdvancedFilterGroup advancedFilterGroup) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((AdvancedFilterGroup) obj);
            }
        };
        LazyColumn.items(groups.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$lambda$32$lambda$29$lambda$28$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(groups.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$lambda$32$lambda$29$lambda$28$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(groups.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$lambda$32$lambda$29$lambda$28$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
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
                final AdvancedFilterGroup advancedFilterGroup = (AdvancedFilterGroup) groups.get(i);
                composer.startReplaceGroup(1209485951);
                ComposerKt.sourceInformation(composer, "CN(group)*130@5312L139,137@5817L27,138@5891L259,126@5088L1088:FilterListScreen.kt#kbvmi9");
                Set<String> selection = AdvancedFiltersViewModelKt.getSelection(advancedFiltersState.getWorkingValues(), advancedFilterGroup.getId());
                Pair<Float, Float> range = AdvancedFiltersViewModelKt.getRange(advancedFiltersState.getWorkingValues(), advancedFilterGroup.getId());
                ComposerKt.sourceInformationMarkerStart(composer, 316122294, "CC(remember):FilterListScreen.kt#9igjgp");
                boolean changed = composer.changed(function3) | composer.changedInstance(advancedFilterGroup);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function3 function33 = function3;
                    rememberedValue = (Function2) new Function2<AdvancedFilter<?>, Boolean, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$1$2$1$2$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(AdvancedFilter<?> advancedFilter, Boolean bool) {
                            invoke(advancedFilter, bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AdvancedFilter<?> filterType, boolean z) {
                            Intrinsics.checkNotNullParameter(filterType, "filterType");
                            function33.invoke(advancedFilterGroup.getId(), filterType, Boolean.valueOf(z));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                Function2 function2 = (Function2) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 316138342, "CC(remember):FilterListScreen.kt#9igjgp");
                boolean changed2 = composer.changed(function1) | composer.changedInstance(advancedFilterGroup);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    final Function1 function13 = function1;
                    rememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$1$2$1$2$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function13.invoke(advancedFilterGroup);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                Function0 function05 = (Function0) rememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Function0 function06 = function0;
                Function0 function07 = function02;
                Function0 function08 = function03;
                Function0 function09 = function04;
                ComposerKt.sourceInformationMarkerStart(composer, 316140942, "CC(remember):FilterListScreen.kt#9igjgp");
                boolean changed3 = composer.changed(function32) | composer.changedInstance(advancedFilterGroup);
                Object rememberedValue3 = composer.rememberedValue();
                if (changed3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    final Function3 function34 = function32;
                    rememberedValue3 = (Function2) new Function2<Float, Float, Unit>() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$FilterListLayout$1$2$1$2$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                            invoke(f.floatValue(), f2.floatValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(float f, float f2) {
                            function34.invoke(advancedFilterGroup.getId(), Float.valueOf(f), Float.valueOf(f2));
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AdvancedFilterAtomsKt.DisplayAtom(advancedFilterGroup, null, 0, false, range, selection, function2, function05, function06, function07, function08, function09, (Function2) rememberedValue3, composer, 0, 0, 14);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object FilterListLayout$lambda$32$lambda$29$lambda$28$lambda$23(AdvancedFilterGroup it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FilterListLayout$lambda$32$lambda$31$lambda$30(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void PreviewFilterListLayout(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1163418699);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewFilterListLayout)171@7078L600:FilterListScreen.kt#kbvmi9");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1163418699, i, -1, "com.moneyfarm.sections.instrument.discovery.advancedFilters.PreviewFilterListLayout (FilterListScreen.kt:171)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$FilterListScreenKt.INSTANCE.m19337getLambda$1760884366$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.FilterListScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewFilterListLayout$lambda$34;
                    PreviewFilterListLayout$lambda$34 = FilterListScreenKt.PreviewFilterListLayout$lambda$34(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewFilterListLayout$lambda$34;
                }
            });
        }
    }

    private static final AdvancedFilterViewState FilterListScreen$lambda$0(State<? extends AdvancedFilterViewState> state) {
        return state.getValue();
    }
}
