package com.moneyfarm.sections.transferisa.composables;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.TickersKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransferIsaSelectPortfolio.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a\b\u0010\f\u001a\u00020\u0003H\u0007\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"TransferIsaSelectPortfolio", "", "state", "Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState;", "onPortfolioSelected", "Lkotlin/Function2;", "", "onContinue", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/moneyfarm/sections/transferisa/composables/TransferIsaSelectPortfolioUiState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "transferIsaSelectPortfolioContent", "TransferIsaSelectPortfolioPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferIsaSelectPortfolioKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolio$lambda$11(TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, Function2 function2, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TransferIsaSelectPortfolio(transferIsaSelectPortfolioUiState, function2, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolioPreview$lambda$12(int i, Composer composer, int i2) {
        TransferIsaSelectPortfolioPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void TransferIsaSelectPortfolio(final TransferIsaSelectPortfolioUiState state, final Function2<? super String, ? super String, Unit> onPortfolioSelected, final Function0<Unit> onContinue, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onPortfolioSelected, "onPortfolioSelected");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        Composer startRestartGroup = composer.startRestartGroup(1272303715);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaSelectPortfolio)N(state,onPortfolioSelected,onContinue,modifier)31@1578L2138:TransferIsaSelectPortfolio.kt#m1fsll");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onPortfolioSelected) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onContinue) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1272303715, i3, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolio (TransferIsaSelectPortfolio.kt:30)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1008685320, "C41@1966L23,42@2000L1383,32@1616L1767,80@3409L301,80@3393L317:TransferIsaSelectPortfolio.kt#m1fsll");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                PaddingValues m1215PaddingValuesYgX7TsA = PaddingKt.m1215PaddingValuesYgX7TsA(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
                Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
                LazyListState rememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                Arrangement.HorizontalOrVertical horizontalOrVertical = m1080spacedBy0680j_4;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1075828844, "CC(remember):TransferIsaSelectPortfolio.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(state) | ((i3 & b.p) == 32);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6;
                            TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6(TransferIsaSelectPortfolioUiState.this, onPortfolioSelected, (LazyListScope) obj);
                            return TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Modifier modifier4 = companion;
                LazyDslKt.LazyColumn(weight$default, rememberLazyListState, m1215PaddingValuesYgX7TsA, false, horizontalOrVertical, null, null, false, null, (Function1) rememberedValue, startRestartGroup, 0, 488);
                startRestartGroup = startRestartGroup;
                ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(875648875, true, new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaSelectPortfolio$lambda$10$lambda$9;
                        TransferIsaSelectPortfolio$lambda$10$lambda$9 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$10$lambda$9(TransferIsaSelectPortfolioUiState.this, onContinue, (Composer) obj, ((Integer) obj2).intValue());
                        return TransferIsaSelectPortfolio$lambda$10$lambda$9;
                    }
                }, startRestartGroup, 54), startRestartGroup, 384, 3);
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
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit TransferIsaSelectPortfolio$lambda$11;
                        TransferIsaSelectPortfolio$lambda$11 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$11(TransferIsaSelectPortfolioUiState.this, onPortfolioSelected, onContinue, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return TransferIsaSelectPortfolio$lambda$11;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6(final TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, final Function2 function2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-553584968, true, new Function3() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$0;
                TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$0 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$0(TransferIsaSelectPortfolioUiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$0;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-524837983, true, new Function3() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$1;
                TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$1 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$1(TransferIsaSelectPortfolioUiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$1;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(528198784, true, new Function3() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$2;
                TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$2 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$2(TransferIsaSelectPortfolioUiState.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$2;
            }
        }), 3, null);
        final List<TransferIsaSelectPortfolioUiState.Portfolio> portfolios = transferIsaSelectPortfolioUiState.getPortfolios();
        final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$3;
                TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$3 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$3((TransferIsaSelectPortfolioUiState.Portfolio) obj);
                return TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$3;
            }
        };
        final TransferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$$inlined$items$default$1 transferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(TransferIsaSelectPortfolioUiState.Portfolio portfolio) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((TransferIsaSelectPortfolioUiState.Portfolio) obj);
            }
        };
        LazyColumn.items(portfolios.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(portfolios.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(portfolios.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$$inlined$items$default$4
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
                final TransferIsaSelectPortfolioUiState.Portfolio portfolio = (TransferIsaSelectPortfolioUiState.Portfolio) portfolios.get(i);
                composer.startReplaceGroup(-1740185271);
                ComposerKt.sourceInformation(composer, "CN(portfolio)*75@3288L53,71@3099L260:TransferIsaSelectPortfolio.kt#m1fsll");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                String name = portfolio.getName();
                boolean selected = portfolio.getSelected();
                ComposerKt.sourceInformationMarkerStart(composer, -1303055157, "CC(remember):TransferIsaSelectPortfolio.kt#9igjgp");
                boolean changed = composer.changed(function2) | composer.changed(portfolio);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function2 function22 = function2;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$TransferIsaSelectPortfolio$1$1$1$5$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function22.invoke(portfolio.getId(), portfolio.getName());
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TickersKt.Radiobox(name, (Function0) rememberedValue, fillMaxWidth$default, null, selected, composer, 384, 8);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$0(TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C47@2210L6,48@2280L10,44@2037L274:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-553584968, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolio.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaSelectPortfolio.kt:44)");
            }
            TextKt.m2626Text4IGK_g(transferIsaSelectPortfolioUiState.getHeadingTitle(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$1(TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C53@2362L319:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-524837983, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolio.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaSelectPortfolio.kt:53)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(transferIsaSelectPortfolioUiState.getHeadingMarkdown(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), null, R.style.Body1, R.color.TextTitleRegular, 0, 0, composer, 0, 100);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$2(TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C65@2898L6,66@2968L10,62@2732L267:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(528198784, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolio.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransferIsaSelectPortfolio.kt:62)");
            }
            TextKt.m2626Text4IGK_g(transferIsaSelectPortfolioUiState.getTitle(), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object TransferIsaSelectPortfolio$lambda$10$lambda$7$lambda$6$lambda$3(TransferIsaSelectPortfolioUiState.Portfolio it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferIsaSelectPortfolio$lambda$10$lambda$9(TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioUiState, Function0 function0, Composer composer, int i) {
        boolean z;
        ComposerKt.sourceInformation(composer, "C81@3423L277:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(875648875, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolio.<anonymous>.<anonymous> (TransferIsaSelectPortfolio.kt:81)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            String ctaLabel = transferIsaSelectPortfolioUiState.getCtaLabel();
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            List<TransferIsaSelectPortfolioUiState.Portfolio> portfolios = transferIsaSelectPortfolioUiState.getPortfolios();
            if (!(portfolios instanceof Collection) || !portfolios.isEmpty()) {
                Iterator<T> it = portfolios.iterator();
                while (it.hasNext()) {
                    if (((TransferIsaSelectPortfolioUiState.Portfolio) it.next()).getSelected()) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(ctaLabel, fillMaxWidth$default, primary, null, null, null, z, false, function0, composer, (ButtonSimpleStyle.Primary.$stable << 6) | 48, 184);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final TransferIsaSelectPortfolioUiState transferIsaSelectPortfolioContent() {
        return new TransferIsaSelectPortfolioUiState("Transfer your existing ISA to Moneyfarm", "If you currently have one or more ISAs elsewhere, you can easily transfer these to Moneyfarm.\nSimply tell us about each ISA you have using the form below, and we can begin the transfer process for you doing all of the work. Simple transfers, hassle free.", "Where would you like to invest your transferred funds?", "Continue", CollectionsKt.listOf((Object[]) new TransferIsaSelectPortfolioUiState.Portfolio[]{new TransferIsaSelectPortfolioUiState.Portfolio("portfolio1", "ISA", false), new TransferIsaSelectPortfolioUiState.Portfolio("portfolio2", "My ISA portfolio", true), new TransferIsaSelectPortfolioUiState.Portfolio("portfolio3", "Cash ISA", false)}));
    }

    public static final void TransferIsaSelectPortfolioPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-466972613);
        ComposerKt.sourceInformation(startRestartGroup, "C(TransferIsaSelectPortfolioPreview)110@4783L248:TransferIsaSelectPortfolio.kt#m1fsll");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466972613, i, -1, "com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioPreview (TransferIsaSelectPortfolio.kt:109)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$TransferIsaSelectPortfolioKt.INSTANCE.getLambda$1887691327$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TransferIsaSelectPortfolioPreview$lambda$12;
                    TransferIsaSelectPortfolioPreview$lambda$12 = TransferIsaSelectPortfolioKt.TransferIsaSelectPortfolioPreview$lambda$12(i, (Composer) obj, ((Integer) obj2).intValue());
                    return TransferIsaSelectPortfolioPreview$lambda$12;
                }
            });
        }
    }
}
