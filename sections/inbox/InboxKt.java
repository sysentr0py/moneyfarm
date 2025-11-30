package com.moneyfarm.sections.inbox;

import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.material.TextKt;
import androidx.compose.material.pullrefresh.PullRefreshIndicatorKt;
import androidx.compose.material.pullrefresh.PullRefreshKt;
import androidx.compose.material.pullrefresh.PullRefreshState;
import androidx.compose.material.pullrefresh.PullRefreshStateKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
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
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MessageData;
import com.moneyfarm.ds.composables.MessageKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.inbox.InboxViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Inbox.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"Inbox", "", "toolbarTitle", "", "onToolbarBack", "Lkotlin/Function0;", "onRefresh", "state", "Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/moneyfarm/sections/inbox/InboxViewModel$UiState;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "refreshing", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InboxKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Inbox$lambda$13(String str, Function0 function0, Function0 function02, InboxViewModel.UiState uiState, int i, Composer composer, int i2) {
        Inbox(str, function0, function02, uiState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void Inbox(final String toolbarTitle, final Function0<Unit> onToolbarBack, final Function0<Unit> onRefresh, final InboxViewModel.UiState state, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(toolbarTitle, "toolbarTitle");
        Intrinsics.checkNotNullParameter(onToolbarBack, "onToolbarBack");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Intrinsics.checkNotNullParameter(state, "state");
        Composer startRestartGroup = composer.startRestartGroup(-1219805397);
        ComposerKt.sourceInformation(startRestartGroup, "C(Inbox)N(toolbarTitle,onToolbarBack,onRefresh,state)40@1843L34,44@1985L65,42@1906L150,51@2091L530,67@2628L2489,50@2062L3055:Inbox.kt#1477v");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(toolbarTitle) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onToolbarBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onRefresh) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? startRestartGroup.changed(state) : startRestartGroup.changedInstance(state) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1219805397, i2, -1, "com.moneyfarm.sections.inbox.Inbox (Inbox.kt:39)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 293091341, "CC(remember):Inbox.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean Inbox$lambda$1 = Inbox$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 293095916, "CC(remember):Inbox.kt#9igjgp");
            boolean z = (i2 & 896) == 256;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Inbox$lambda$4$lambda$3;
                        Inbox$lambda$4$lambda$3 = InboxKt.Inbox$lambda$4$lambda$3(Function0.this, mutableState);
                        return Inbox$lambda$4$lambda$3;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final PullRefreshState m2656rememberPullRefreshStateUuyPYSY = PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(Inbox$lambda$1, (Function0) rememberedValue2, 0.0f, 0.0f, startRestartGroup, 0, 12);
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1603017780, true, new Function2() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Inbox$lambda$7;
                    Inbox$lambda$7 = InboxKt.Inbox$lambda$7(toolbarTitle, onToolbarBack, (Composer) obj, ((Integer) obj2).intValue());
                    return Inbox$lambda$7;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(1768688883, true, new Function3() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Inbox$lambda$12;
                    Inbox$lambda$12 = InboxKt.Inbox$lambda$12(InboxViewModel.UiState.this, m2656rememberPullRefreshStateUuyPYSY, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Inbox$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 100663296, 262135);
            startRestartGroup = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Inbox$lambda$13;
                    Inbox$lambda$13 = InboxKt.Inbox$lambda$13(toolbarTitle, onToolbarBack, onRefresh, state, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Inbox$lambda$13;
                }
            });
        }
    }

    private static final boolean Inbox$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void Inbox$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Inbox$lambda$4$lambda$3(Function0 function0, MutableState mutableState) {
        Inbox$lambda$2(mutableState, true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Inbox$lambda$7(final String str, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2140L58,57@2274L323,52@2105L506:Inbox.kt#1477v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1603017780, i, -1, "com.moneyfarm.sections.inbox.Inbox.<anonymous> (Inbox.kt:52)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1271951797, true, new Function2() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Inbox$lambda$7$lambda$5;
                    Inbox$lambda$7$lambda$5 = InboxKt.Inbox$lambda$7$lambda$5(str, (Composer) obj, ((Integer) obj2).intValue());
                    return Inbox$lambda$7$lambda$5;
                }
            }, composer, 54), null, null, true, ComposableLambdaKt.rememberComposableLambda(1961608121, true, new Function2() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Inbox$lambda$7$lambda$6;
                    Inbox$lambda$7$lambda$6 = InboxKt.Inbox$lambda$7$lambda$6(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Inbox$lambda$7$lambda$6;
                }
            }, composer, 54), null, null, composer, 27654, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Inbox$lambda$7$lambda$5(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C54@2162L18:Inbox.kt#1477v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1271951797, i, -1, "com.moneyfarm.sections.inbox.Inbox.<anonymous>.<anonymous> (Inbox.kt:54)");
            }
            TextKt.m2626Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Inbox$lambda$7$lambda$6(Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@2296L283:Inbox.kt#1477v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1961608121, i, -1, "com.moneyfarm.sections.inbox.Inbox.<anonymous>.<anonymous> (Inbox.kt:58)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableSingletons$InboxKt.INSTANCE.m18882getLambda$2099360427$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0222  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit Inbox$lambda$12(final InboxViewModel.UiState uiState, PullRefreshState pullRefreshState, MutableState mutableState, PaddingValues padding, Composer composer, int i) {
        int i2;
        BoxScopeInstance boxScopeInstance;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)68@2649L2462:Inbox.kt#1477v");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1768688883, i2, -1, "com.moneyfarm.sections.inbox.Inbox.<anonymous> (Inbox.kt:68)");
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
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 324113440, "C122@4920L181:Inbox.kt#1477v");
            if (uiState instanceof InboxViewModel.UiState.Loading) {
                composer.startReplaceGroup(324110556);
                composer.endReplaceGroup();
                Inbox$lambda$2(mutableState, true);
            } else if (uiState instanceof InboxViewModel.UiState.Empty) {
                composer.startReplaceGroup(324231022);
                ComposerKt.sourceInformation(composer, "85@3259L21,80@3014L344");
                Inbox$lambda$2(mutableState, false);
                EmptyStateKt.m12026EmptyState8iNrtrE(((InboxViewModel.UiState.Empty) uiState).getData(), PaddingKt.m1221padding3ABfNKs(ScrollKt.verticalScroll$default(PullRefreshKt.pullRefresh$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), pullRefreshState, false, 2, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), 0, composer, EmptyStateData.Generic.$stable, 4);
                composer.endReplaceGroup();
            } else {
                if (!(uiState instanceof InboxViewModel.UiState.Success)) {
                    composer.startReplaceGroup(-1236470912);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(324737376);
                ComposerKt.sourceInformation(composer, "92@3508L23,100@3935L939,93@3552L1322");
                Inbox$lambda$2(mutableState, false);
                LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composer, 0, 3);
                Modifier pullRefresh$default = PullRefreshKt.pullRefresh$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), pullRefreshState, false, 2, null);
                PaddingValues m1214PaddingValues0680j_4 = PaddingKt.m1214PaddingValues0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, -1236434984, "CC(remember):Inbox.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(uiState);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.inbox.InboxKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit Inbox$lambda$12$lambda$11$lambda$10$lambda$9;
                            Inbox$lambda$12$lambda$11$lambda$10$lambda$9 = InboxKt.Inbox$lambda$12$lambda$11$lambda$10$lambda$9(InboxViewModel.UiState.this, (LazyListScope) obj);
                            return Inbox$lambda$12$lambda$11$lambda$10$lambda$9;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                boxScopeInstance = boxScopeInstance2;
                LazyDslKt.LazyColumn(pullRefresh$default, rememberLazyListState, m1214PaddingValues0680j_4, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 0, 488);
                composer.endReplaceGroup();
                PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(Inbox$lambda$1(mutableState), pullRefreshState, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, composer, PullRefreshState.$stable << 3, 56);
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
            boxScopeInstance = boxScopeInstance2;
            PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(Inbox$lambda$1(mutableState), pullRefreshState, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, composer, PullRefreshState.$stable << 3, 56);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Inbox$lambda$12$lambda$11$lambda$10$lambda$9(final InboxViewModel.UiState uiState, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<InboxViewModel.UiState.Success.Entry> data = ((InboxViewModel.UiState.Success) uiState).getData();
        final InboxKt$Inbox$lambda$12$lambda$11$lambda$10$lambda$9$$inlined$items$default$1 inboxKt$Inbox$lambda$12$lambda$11$lambda$10$lambda$9$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.inbox.InboxKt$Inbox$lambda$12$lambda$11$lambda$10$lambda$9$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(InboxViewModel.UiState.Success.Entry entry) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((InboxViewModel.UiState.Success.Entry) obj);
            }
        };
        LazyColumn.items(data.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.inbox.InboxKt$Inbox$lambda$12$lambda$11$lambda$10$lambda$9$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(data.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.inbox.InboxKt$Inbox$lambda$12$lambda$11$lambda$10$lambda$9$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                Composer composer2 = composer;
                ComposerKt.sourceInformation(composer2, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer2.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer2.changed(i) ? 32 : 16;
                }
                if (!composer2.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                InboxViewModel.UiState.Success.Entry entry = (InboxViewModel.UiState.Success.Entry) data.get(i);
                composer2.startReplaceGroup(-152464433);
                ComposerKt.sourceInformation(composer2, "CN(entry):Inbox.kt#1477v");
                if (entry instanceof InboxViewModel.UiState.Success.Entry.Heading) {
                    composer2.startReplaceGroup(-152379029);
                    ComposerKt.sourceInformation(composer2, "107@4365L10,108@4446L6,105@4237L272");
                    if (((InboxViewModel.UiState.Success) uiState).getData().indexOf(entry) != 0) {
                        composer2.startReplaceGroup(-420555498);
                        ComposerKt.sourceInformation(composer2, "104@4190L10");
                        SpacersKt.Spacer12(composer2, 0);
                    } else {
                        composer2.startReplaceGroup(-156476330);
                    }
                    composer2.endReplaceGroup();
                    TextKt.m2626Text4IGK_g(((InboxViewModel.UiState.Success.Entry.Heading) entry).getText(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65530);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    if (!(entry instanceof InboxViewModel.UiState.Success.Entry.Message)) {
                        composer2.startReplaceGroup(-420560204);
                        composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2.startReplaceGroup(-151879154);
                    ComposerKt.sourceInformation(composer2, "112@4628L168");
                    MessageKt.Message(((InboxViewModel.UiState.Success.Entry.Message) entry).getData(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer2, MessageData.$stable | 48, 0);
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
