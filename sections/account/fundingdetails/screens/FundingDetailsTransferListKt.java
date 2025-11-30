package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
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
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleSize;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.ColoredAreaBorder;
import com.moneyfarm.ds.composables.ColoredAreaKt;
import com.moneyfarm.ds.composables.InfoSmallCardKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfShimmerKt;
import com.moneyfarm.ds.composables.models.CardStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail;
import com.salesforce.marketingcloud.analytics.stats.b;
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

/* compiled from: FundingDetailsTransferList.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\u001aO\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"FundingDetailsTransferList", "", "items", "", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;", "footer", "", "cta", "onCtaClick", "Lkotlin/Function0;", "onRefreshClick", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_playStoreRelease", "refreshing", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsTransferListKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsTransferList$lambda$14(List list, String str, String str2, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        FundingDetailsTransferList(list, str, str2, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FundingDetailsTransferList(final List<? extends FundingDetail> items, String str, final String str2, final Function0<Unit> function0, final Function0<Unit> onRefreshClick, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        final String str4;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onRefreshClick, "onRefreshClick");
        Composer startRestartGroup = composer.startRestartGroup(-271511918);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsTransferList)N(items,footer,cta,onCtaClick,onRefreshClick)36@1754L34,40@1896L47,38@1817L132,45@1955L5516:FundingDetailsTransferList.kt#13vzuu");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(items) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            str3 = str;
            i3 |= startRestartGroup.changed(str3) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(str2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(function0) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                i3 |= startRestartGroup.changedInstance(onRefreshClick) ? 16384 : 8192;
            }
            if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                str4 = str3;
            } else {
                if (i4 != 0) {
                    str3 = null;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-271511918, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferList (FundingDetailsTransferList.kt:35)");
                }
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1070059156, "CC(remember):FundingDetailsTransferList.kt#9igjgp");
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                MutableState mutableState = (MutableState) rememberedValue;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                boolean FundingDetailsTransferList$lambda$1 = FundingDetailsTransferList$lambda$1(mutableState);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1070063713, "CC(remember):FundingDetailsTransferList.kt#9igjgp");
                boolean z = (57344 & i3) == 16384;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsTransferList$lambda$3$lambda$2;
                            FundingDetailsTransferList$lambda$3$lambda$2 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$3$lambda$2(Function0.this);
                            return FundingDetailsTransferList$lambda$3$lambda$2;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                String str5 = str3;
                PullRefreshState m2656rememberPullRefreshStateUuyPYSY = PullRefreshStateKt.m2656rememberPullRefreshStateUuyPYSY(FundingDetailsTransferList$lambda$1, (Function0) rememberedValue2, 0.0f, 0.0f, startRestartGroup, 0, 12);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion = Modifier.INSTANCE;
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
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -378154650, "C46@1972L4893:FundingDetailsTransferList.kt#13vzuu");
                Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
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
                Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 825532187, "C55@2243L4417,51@2093L4567,140@6674L181:FundingDetailsTransferList.kt#13vzuu");
                Modifier pullRefresh$default = PullRefreshKt.pullRefresh$default(TestTagKt.testTag(Modifier.INSTANCE, "list"), m2656rememberPullRefreshStateUuyPYSY, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1689202511, "CC(remember):FundingDetailsTransferList.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(items) | ((i3 & b.p) == 32);
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    str4 = str5;
                    rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7;
                            FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7(items, str4, (LazyListScope) obj);
                            return FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                } else {
                    str4 = str5;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LazyDslKt.LazyColumn(pullRefresh$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue3, startRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
                PullRefreshIndicatorKt.m2650PullRefreshIndicatorjB83MbM(FundingDetailsTransferList$lambda$1(mutableState), m2656rememberPullRefreshStateUuyPYSY, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), 0L, 0L, false, startRestartGroup, PullRefreshState.$stable << 3, 56);
                startRestartGroup = startRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (str2 == null || function0 == null) {
                    startRestartGroup.startReplaceGroup(-380282150);
                } else {
                    startRestartGroup.startReplaceGroup(-373405389);
                    ComposerKt.sourceInformation(startRestartGroup, "150@7022L6,152@7113L342,148@6928L527");
                    ColoredAreaKt.m11406ColoredArea8V94_ZQ(Modifier.INSTANCE, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU(), ColoredAreaBorder.Top, null, ComposableLambdaKt.rememberComposableLambda(329978451, true, new Function3() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit FundingDetailsTransferList$lambda$13$lambda$12;
                            FundingDetailsTransferList$lambda$13$lambda$12 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$13$lambda$12(str2, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return FundingDetailsTransferList$lambda$13$lambda$12;
                        }
                    }, startRestartGroup, 54), startRestartGroup, 24966, 8);
                    startRestartGroup = startRestartGroup;
                }
                startRestartGroup.endReplaceGroup();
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
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FundingDetailsTransferList$lambda$14;
                        FundingDetailsTransferList$lambda$14 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$14(items, str4, str2, function0, onRefreshClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FundingDetailsTransferList$lambda$14;
                    }
                });
                return;
            }
            return;
        }
        str3 = str;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 9363) == 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final boolean FundingDetailsTransferList$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsTransferList$lambda$3$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7(final List list, final String str, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Object FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$4;
                FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$4 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$4((FundingDetail) obj);
                return FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$4;
            }
        };
        final FundingDetailsTransferListKt$FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$$inlined$items$default$1 fundingDetailsTransferListKt$FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$$inlined$items$default$1 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(FundingDetail fundingDetail) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((FundingDetail) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$$inlined$items$default$4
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
                final FundingDetail fundingDetail = (FundingDetail) list.get(i);
                composer2.startReplaceGroup(-231053805);
                ComposerKt.sourceInformation(composer2, "CN(item):FundingDetailsTransferList.kt#13vzuu");
                if (fundingDetail instanceof FundingDetail.Item) {
                    composer2.startReplaceGroup(-231063447);
                    ComposerKt.sourceInformation(composer2, "59@2414L886");
                    FundingDetail.Item item = (FundingDetail.Item) fundingDetail;
                    FundingDetailsItemKt.FundingDetailsItem(item.getTestTagId(), item.getHeader(), item.getTag(), item.getTitle(), item.getTitleSuffix1(), item.getTitleSuffix2(), item.getSubTitle(), item.getDescription(), item.getDescriptionSuffix(), item.getFooterStart(), item.getFooterEnd(), item.getLink(), item.getAlert(), item.getMakeItShimmer(), composer2, 0, 0, 0);
                    composer2.endReplaceGroup();
                } else if (fundingDetail instanceof FundingDetail.PensionItem) {
                    composer2.startReplaceGroup(-230080468);
                    ComposerKt.sourceInformation(composer2, "77@3413L627");
                    FundingDetail.PensionItem pensionItem = (FundingDetail.PensionItem) fundingDetail;
                    FundingDetailsPensionItemKt.FundingDetailsPensionItem(pensionItem.getTestTagId(), pensionItem.getHeader(), pensionItem.getTag(), pensionItem.getTitle(), pensionItem.getSubtitle(), pensionItem.getDescription(), pensionItem.getFooter(), pensionItem.getBlurFooter(), pensionItem.getAlert(), pensionItem.getMakeItShimmer(), composer2, 0, 0);
                    composer2.endReplaceGroup();
                } else if (fundingDetail instanceof FundingDetail.Title) {
                    composer2.startReplaceGroup(-229355936);
                    ComposerKt.sourceInformation(composer2, "94@4362L63,96@4533L10,97@4603L6,91@4147L511");
                    FundingDetail.Title title = (FundingDetail.Title) fundingDetail;
                    TextKt.m2626Text4IGK_g(title.getTitle(), MfShimmerKt.m12098mfShimmerFAJjwEA(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 8, null), title.getMakeItShimmer(), 0L, RectangleShapeKt.getRectangleShape(), 0L, null, null, composer2, 3072, 58), MoneyfarmTheme.INSTANCE.getColors(composer2, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer2, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    if (!(fundingDetail instanceof FundingDetail.InfoCard)) {
                        composer2.startReplaceGroup(685283312);
                        composer2.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2.startReplaceGroup(-228731751);
                    ComposerKt.sourceInformation(composer2, "106@5115L397,101@4768L774");
                    FundingDetail.InfoCard infoCard = (FundingDetail.InfoCard) fundingDetail;
                    InfoSmallCardKt.InfoSmallCard(PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM()), infoCard.getTitle(), infoCard.getDescription(), null, null, CardStyle.Tertiary.INSTANCE, ComposableLambdaKt.rememberComposableLambda(-1012522126, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$FundingDetailsTransferList$1$1$1$1$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer3, Integer num) {
                            invoke(columnScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope InfoSmallCard, Composer composer3, int i4) {
                            Intrinsics.checkNotNullParameter(InfoSmallCard, "$this$InfoSmallCard");
                            ComposerKt.sourceInformation(composer3, "C107@5153L325:FundingDetailsTransferList.kt#13vzuu");
                            if (!composer3.shouldExecute((i4 & 17) != 16, i4 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1012522126, i4, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsTransferList.kt:107)");
                            }
                            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(((FundingDetail.InfoCard) FundingDetail.this).getCta(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, ButtonSimpleSize.Small.INSTANCE, null, null, false, false, ((FundingDetail.InfoCard) FundingDetail.this).getOnClick(), composer3, (ButtonSimpleSize.Small.$stable << 9) | 48, 244);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer2, 54), composer2, (CardStyle.Tertiary.$stable << 15) | 1572864, 24);
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (list.isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$FundingDetailsTransferListKt.INSTANCE.m18073getLambda$1463009730$app_playStoreRelease(), 3, null);
        }
        if (!list.isEmpty() && str != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-258620619, true, new Function3() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6;
                    FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6(str, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$4(FundingDetail it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsTransferList$lambda$13$lambda$9$lambda$8$lambda$7$lambda$6(String str, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C129@6155L451:FundingDetailsTransferList.kt#13vzuu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-258620619, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsTransferList.kt:129)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, PaddingKt.m1224paddingqDBjuR0(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), null, R.style.Body2, R.color.TextTitleRegular, 0, 0, composer, 0, 100);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsTransferList$lambda$13$lambda$12(String str, final Function0 function0, ColumnScope ColoredArea, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ColoredArea, "$this$ColoredArea");
        ComposerKt.sourceInformation(composer, "C159@7382L59,153@7131L310:FundingDetailsTransferList.kt#13vzuu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(329978451, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferList.<anonymous>.<anonymous> (FundingDetailsTransferList.kt:153)");
            }
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -718279826, "CC(remember):FundingDetailsTransferList.kt#9igjgp");
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsTransferListKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsTransferList$lambda$13$lambda$12$lambda$11$lambda$10;
                        FundingDetailsTransferList$lambda$13$lambda$12$lambda$11$lambda$10 = FundingDetailsTransferListKt.FundingDetailsTransferList$lambda$13$lambda$12$lambda$11$lambda$10(Function0.this);
                        return FundingDetailsTransferList$lambda$13$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(str, m1221padding3ABfNKs, primary, null, null, null, false, false, (Function0) rememberedValue, composer, ButtonSimpleStyle.Primary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsTransferList$lambda$13$lambda$12$lambda$11$lambda$10(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }
}
