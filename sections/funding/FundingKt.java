package com.moneyfarm.sections.funding;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.SurfaceKt;
import androidx.compose.material.TextKt;
import androidx.compose.material.pullrefresh.PullRefreshIndicatorKt;
import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.material.pullrefresh.PullRefreshStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.funding.FundingViewModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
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

/* compiled from: Funding.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a \u0010\t\u001a\u00020\u00012\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u000e¨\u0006\u0012"}, d2 = {"Funding", "", "toolbarTitle", "", "onToolbarBack", "Lkotlin/Function0;", "state", "Lcom/moneyfarm/sections/funding/FundingViewModel$UiState;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/funding/FundingViewModel$UiState;Landroidx/compose/runtime/Composer;I)V", "Preview", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "FundingLoadingContent", "(Landroidx/compose/runtime/Composer;I)V", "FundingLoadingPreview", "FundingSuccessContent", "FundingSuccessPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$11(String str, Function0 function0, FundingViewModel.UiState uiState, int i, Composer composer, int i2) {
        Funding(str, function0, uiState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingLoadingContent$lambda$17(int i, Composer composer, int i2) {
        FundingLoadingContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingLoadingPreview$lambda$18(int i, Composer composer, int i2) {
        FundingLoadingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingSuccessContent$lambda$27(int i, Composer composer, int i2) {
        FundingSuccessContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingSuccessPreview$lambda$28(int i, Composer composer, int i2) {
        FundingSuccessPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$14(Function2 function2, int i, Composer composer, int i2) {
        Preview(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Funding(final String toolbarTitle, final Function0<Unit> onToolbarBack, final FundingViewModel.UiState state, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(onToolbarBack, "onToolbarBack");
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(464102248);
        ComposerKt.sourceInformation(startRestartGroup, "C(Funding)N(toolbarTitle,onToolbarBack,state)39@1767L530,55@2304L2303,38@1738L2869:Funding.kt#aqcj7i");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(toolbarTitle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onToolbarBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(464102248, i2, -1, "com.moneyfarm.sections.funding.Funding (Funding.kt:37)");
            }
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-245907319, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Funding$lambda$2;
                    Funding$lambda$2 = FundingKt.Funding$lambda$2(toolbarTitle, onToolbarBack, (Composer) obj, ((Integer) obj2).intValue());
                    return Funding$lambda$2;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-1381460688, true, new Function3() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Funding$lambda$10;
                    Funding$lambda$10 = FundingKt.Funding$lambda$10(FundingViewModel.UiState.this, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Funding$lambda$10;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Funding$lambda$11;
                    Funding$lambda$11 = FundingKt.Funding$lambda$11(toolbarTitle, onToolbarBack, state, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Funding$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$2(final String str, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C41@1816L58,45@1950L323,40@1781L506:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-245907319, i, -1, "com.moneyfarm.sections.funding.Funding.<anonymous> (Funding.kt:40)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1443779854, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Funding$lambda$2$lambda$0;
                    Funding$lambda$2$lambda$0 = FundingKt.Funding$lambda$2$lambda$0(str, (Composer) obj, ((Integer) obj2).intValue());
                    return Funding$lambda$2$lambda$0;
                }
            }, composer, 54), null, null, true, ComposableLambdaKt.rememberComposableLambda(40804086, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Funding$lambda$2$lambda$1;
                    Funding$lambda$2$lambda$1 = FundingKt.Funding$lambda$2$lambda$1(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Funding$lambda$2$lambda$1;
                }
            }, composer, 54), null, null, composer, 27654, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$2$lambda$0(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@1838L18:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1443779854, i, -1, "com.moneyfarm.sections.funding.Funding.<anonymous>.<anonymous> (Funding.kt:42)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$2$lambda$1(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C46@1972L283:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(40804086, i, -1, "com.moneyfarm.sections.funding.Funding.<anonymous>.<anonymous> (Funding.kt:46)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableSingletons$FundingKt.INSTANCE.m18742getLambda$1803659630$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$10(final FundingViewModel.UiState uiState, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)56@2325L2276:Funding.kt#aqcj7i");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1381460688, i2, -1, "com.moneyfarm.sections.funding.Funding.<anonymous> (Funding.kt:56)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(PaddingKt.padding(Modifier.INSTANCE, padding), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
            ComposerKt.sourceInformationMarkerStart(composer, 127771453, "C:Funding.kt#aqcj7i");
            if (uiState instanceof FundingViewModel.UiState.Loading) {
                composer.startReplaceGroup(127786084);
                ComposerKt.sourceInformation(composer, "67@2753L2,65@2640L141,63@2543L332");
                ComposerKt.sourceInformationMarkerStart(composer, -1796986132, "CC(remember):Funding.kt#9igjgp");
                Object rememberedValue = composer.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(true, PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(true, (Function0) rememberedValue, 0.0f, 0.0f, composer, 54, 12), boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, composer, (PullRefreshState.$stable << 3) | 6, 56);
                composer.endReplaceGroup();
            } else {
                if (!(uiState instanceof FundingViewModel.UiState.Success)) {
                    composer.startReplaceGroup(-1796993658);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(128250557);
                ComposerKt.sourceInformation(composer, "74@2988L23,81@3399L1160,75@3032L1527");
                LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
                Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                PaddingValues m1215PaddingValuesYgX7TsA = PaddingKt.m1215PaddingValuesYgX7TsA(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, -1796964302, "CC(remember):Funding.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(uiState);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Funding$lambda$10$lambda$9$lambda$8$lambda$7;
                            Funding$lambda$10$lambda$9$lambda$8$lambda$7 = FundingKt.Funding$lambda$10$lambda$9$lambda$8$lambda$7(FundingViewModel.UiState.this, (LazyListScope) obj);
                            return Funding$lambda$10$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(fillMaxSize$default2, rememberLazyListState, m1215PaddingValuesYgX7TsA, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue2, composer, 6, 488);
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
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$10$lambda$9$lambda$8$lambda$7(final FundingViewModel.UiState uiState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(295732148, true, new Function3() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Funding$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5;
                Funding$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5 = FundingKt.Funding$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5(FundingViewModel.UiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Funding$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5;
            }
        }), 3, null);
        final List<FundingViewModel.UiState.Success.Entry> entries = ((FundingViewModel.UiState.Success) uiState).getEntries();
        final FundingKt$Funding$lambda$10$lambda$9$lambda$8$lambda$7$$inlined$items$default$1 fundingKt$Funding$lambda$10$lambda$9$lambda$8$lambda$7$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.funding.FundingKt$Funding$lambda$10$lambda$9$lambda$8$lambda$7$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(FundingViewModel.UiState.Success.Entry entry) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((FundingViewModel.UiState.Success.Entry) obj);
            }
        };
        LazyColumn.items(entries.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.funding.FundingKt$Funding$lambda$10$lambda$9$lambda$8$lambda$7$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(entries.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.funding.FundingKt$Funding$lambda$10$lambda$9$lambda$8$lambda$7$$inlined$items$default$4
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
                FundingViewModel.UiState.Success.Entry entry = (FundingViewModel.UiState.Success.Entry) entries.get(i);
                composer.startReplaceGroup(-254044032);
                ComposerKt.sourceInformation(composer, "CN(entry)*98@4164L347:Funding.kt#aqcj7i");
                StepChoiceKt.StepChoice(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Illustration.Icon.m11298boximpl(Illustration.Icon.m11299constructorimpl(entry.getIcon())), entry.getTitle(), entry.getSubtitle(), null, null, null, entry.getOnClick(), composer, 6, b.p);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Funding$lambda$10$lambda$9$lambda$8$lambda$7$lambda$5(FundingViewModel.UiState uiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C85@3573L10,86@3643L6,83@3460L238,88@3727L9,91@3881L10,92@3954L6,89@3765L248,94@4042L10:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(295732148, i, -1, "com.moneyfarm.sections.funding.Funding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Funding.kt:83)");
            }
            FundingViewModel.UiState.Success success = (FundingViewModel.UiState.Success) uiState;
            TextKt.m2626Text4IGK_g(success.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH3(), composer, 0, 0, 65530);
            SpacersKt.Spacer8(composer, 0);
            TextKt.m2626Text4IGK_g(success.getSubtitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            SpacersKt.Spacer16(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void Preview(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1483689918);
        ComposerKt.sourceInformation(startRestartGroup, "C(Preview)N(content)115@4697L57,115@4682L72:Funding.kt#aqcj7i");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1483689918, i2, -1, "com.moneyfarm.sections.funding.Preview (Funding.kt:114)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1864345282, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13;
                    Preview$lambda$13 = FundingKt.Preview$lambda$13(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$14;
                    Preview$lambda$14 = FundingKt.Preview$lambda$14(Function2.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13(final Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C116@4715L33,116@4707L41:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1864345282, i, -1, "com.moneyfarm.sections.funding.Preview.<anonymous> (Funding.kt:116)");
            }
            SurfaceKt.m2553SurfaceFjzlyU(null, null, 0L, 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1097133566, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Preview$lambda$13$lambda$12;
                    Preview$lambda$13$lambda$12 = FundingKt.Preview$lambda$13$lambda$12(Function2.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Preview$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 1572864, 63);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Preview$lambda$13$lambda$12(Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C117@4729L9:Funding.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1097133566, i, -1, "com.moneyfarm.sections.funding.Preview.<anonymous>.<anonymous> (Funding.kt:117)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void FundingLoadingContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(109434493);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingLoadingContent)126@4880L2,124@4819L111:Funding.kt#aqcj7i");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(109434493, i, -1, "com.moneyfarm.sections.funding.FundingLoadingContent (Funding.kt:124)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2087336575, "CC(remember):Funding.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Funding("Add funds", (Function0) rememberedValue, FundingViewModel.UiState.Loading.INSTANCE, startRestartGroup, 438);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingLoadingContent$lambda$17;
                    FundingLoadingContent$lambda$17 = FundingKt.FundingLoadingContent$lambda$17(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingLoadingContent$lambda$17;
                }
            });
        }
    }

    private static final void FundingLoadingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1286788594);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingLoadingPreview)134@5070L35:Funding.kt#aqcj7i");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1286788594, i, -1, "com.moneyfarm.sections.funding.FundingLoadingPreview (Funding.kt:133)");
            }
            Preview(ComposableSingletons$FundingKt.INSTANCE.m18744getLambda$866661807$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingLoadingPreview$lambda$18;
                    FundingLoadingPreview$lambda$18 = FundingKt.FundingLoadingPreview$lambda$18(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingLoadingPreview$lambda$18;
                }
            });
        }
    }

    public static final void FundingSuccessContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(554728772);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingSuccessContent)141@5231L2,150@5658L2,155@5868L2,160@6114L2,139@5170L964:Funding.kt#aqcj7i");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(554728772, i, -1, "com.moneyfarm.sections.funding.FundingSuccessContent (Funding.kt:139)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 518409094, "CC(remember):Funding.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            FundingViewModel.UiState.Success.Entry[] entryArr = new FundingViewModel.UiState.Success.Entry[3];
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("energy");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 518422758, "CC(remember):Funding.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            entryArr[0] = new FundingViewModel.UiState.Success.Entry("One-off", "Add a lump-sum to your portfolio", icon, (Function0) rememberedValue2);
            HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("exchange-01");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 518429478, "CC(remember):Funding.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            entryArr[1] = new FundingViewModel.UiState.Success.Entry("Monthly ", "Set up a recurring investment", icon2, (Function0) rememberedValue3);
            HugeIcons icon3 = HugeIcons.INSTANCE.getIcon("money-remove-01");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 518437350, "CC(remember):Funding.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            entryArr[2] = new FundingViewModel.UiState.Success.Entry("Transfer ", "Transfer an existing pension or ISA to your Moneyfarm account", icon3, (Function0) rememberedValue4);
            Funding("Add funds", function0, new FundingViewModel.UiState.Success("Every contribution counts", "Reach your goals sooner by adding cash or by transferring an existing portfolio", CollectionsKt.listOf((Object[]) entryArr)), startRestartGroup, 54);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingSuccessContent$lambda$27;
                    FundingSuccessContent$lambda$27 = FundingKt.FundingSuccessContent$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingSuccessContent$lambda$27;
                }
            });
        }
    }

    private static final void FundingSuccessPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-841494315);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingSuccessPreview)169@6274L35:Funding.kt#aqcj7i");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-841494315, i, -1, "com.moneyfarm.sections.funding.FundingSuccessPreview (Funding.kt:168)");
            }
            Preview(ComposableSingletons$FundingKt.INSTANCE.m18743getLambda$421367528$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.funding.FundingKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingSuccessPreview$lambda$28;
                    FundingSuccessPreview$lambda$28 = FundingKt.FundingSuccessPreview$lambda$28(i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingSuccessPreview$lambda$28;
                }
            });
        }
    }
}
