package com.moneyfarm.sections.instrument.composable;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.PrivateModeKt;
import com.moneyfarm.ds.composables.TradingBreakdownSliceKt;
import com.moneyfarm.ds.composables.models.TradingBreakdownSliceTextStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.instrument.composable.OrderItemUIModel;
import com.moneyfarm.sections.instrument.model.OrderItemStyle;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderItemContent.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0005X\u008a\u0084\u0002"}, d2 = {"OrderItemContent", "", "item", "Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$ItemInfo;", "isTop", "", "isBottom", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/instrument/composable/OrderItemUIModel$ItemInfo;ZZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewItemContent", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "hidingIsAllow"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderItemContentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemContent$lambda$9(OrderItemUIModel.ItemInfo itemInfo, boolean z, boolean z2, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        OrderItemContent(itemInfo, z, z2, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewItemContent$lambda$10(int i, Composer composer, int i2) {
        PreviewItemContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void OrderItemContent(final OrderItemUIModel.ItemInfo item, final boolean z, final boolean z2, Modifier modifier, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        Function0<Unit> function02;
        final Modifier.Companion companion;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(item, "item");
        Composer startRestartGroup = composer.startRestartGroup(-1107453715);
        ComposerKt.sourceInformation(startRestartGroup, "C(OrderItemContent)N(item,isTop,isBottom,modifier,onClick)26@1226L1655:OrderItemContent.kt#rko8ef");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? startRestartGroup.changed(item) : startRestartGroup.changedInstance(item) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(z2) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                function02 = function0;
                i3 |= startRestartGroup.changedInstance(function02) ? 16384 : 8192;
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    function03 = function02;
                } else {
                    companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    Function0<Unit> function04 = i4 != 0 ? null : function02;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1107453715, i3, -1, "com.moneyfarm.sections.instrument.composable.OrderItemContent (OrderItemContent.kt:25)");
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
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 583224938, "C28@1296L47,29@1365L1211,27@1253L1622:OrderItemContent.kt#rko8ef");
                    int i6 = ((i3 >> 3) & 7168) | 54;
                    int i7 = i3 << 9;
                    TradingBreakdownSliceKt.TradingBreakdownSlice(ComposableLambdaKt.rememberComposableLambda(1823154090, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemContentKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit OrderItemContent$lambda$8$lambda$0;
                            OrderItemContent$lambda$8$lambda$0 = OrderItemContentKt.OrderItemContent$lambda$8$lambda$0(OrderItemUIModel.ItemInfo.this, (Composer) obj, ((Integer) obj2).intValue());
                            return OrderItemContent$lambda$8$lambda$0;
                        }
                    }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(219150217, true, new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemContentKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit OrderItemContent$lambda$8$lambda$7;
                            OrderItemContent$lambda$8$lambda$7 = OrderItemContentKt.OrderItemContent$lambda$8$lambda$7(OrderItemUIModel.ItemInfo.this, (Composer) obj, ((Integer) obj2).intValue());
                            return OrderItemContent$lambda$8$lambda$7;
                        }
                    }, startRestartGroup, 54), null, function04, z, z2, new TradingBreakdownSliceTextStyle(item.getStyle() instanceof OrderItemStyle.Bold, null, 2, null), new TradingBreakdownSliceTextStyle(item.getStyle() instanceof OrderItemStyle.Bold, null, 2, null), startRestartGroup, i6 | (57344 & i7) | (i7 & 458752), 4);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function03 = function04;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemContentKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit OrderItemContent$lambda$9;
                            OrderItemContent$lambda$9 = OrderItemContentKt.OrderItemContent$lambda$9(OrderItemUIModel.ItemInfo.this, z, z2, companion, function03, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return OrderItemContent$lambda$9;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemContent$lambda$8$lambda$0(OrderItemUIModel.ItemInfo itemInfo, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C28@1298L43:OrderItemContent.kt#rko8ef");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1823154090, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemContent.<anonymous>.<anonymous> (OrderItemContent.kt:28)");
            }
            TextKt.m2626Text4IGK_g(itemInfo.getDescription(), (Modifier) Modifier.INSTANCE, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemContent$lambda$8$lambda$7(OrderItemUIModel.ItemInfo itemInfo, Composer composer, int i) {
        final OrderItemUIModel.ItemInfo itemInfo2;
        Object derivedStateOf;
        Modifier.Companion companion;
        Color m6094boximpl;
        Modifier.Companion companion2;
        ComposerKt.sourceInformation(composer, "C30@1383L1179:OrderItemContent.kt#rko8ef");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(219150217, i, -1, "com.moneyfarm.sections.instrument.composable.OrderItemContent.<anonymous>.<anonymous> (OrderItemContent.kt:30)");
            }
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM());
            Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, end, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, companion3);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1957880163, "C34@1592L332,43@1946L258:OrderItemContent.kt#rko8ef");
            OrderItemStyle style = itemInfo.getStyle();
            ComposerKt.sourceInformationMarkerStart(composer, -491031873, "CC(remember):OrderItemContent.kt#9igjgp");
            boolean changed = composer.changed(style);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                itemInfo2 = itemInfo;
                derivedStateOf = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemContentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$2$lambda$1;
                        OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$2$lambda$1 = OrderItemContentKt.OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$2$lambda$1(OrderItemUIModel.ItemInfo.this);
                        return Boolean.valueOf(OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$2$lambda$1);
                    }
                });
                composer.updateRememberedValue(derivedStateOf);
            } else {
                derivedStateOf = rememberedValue;
                itemInfo2 = itemInfo;
            }
            State state = (State) derivedStateOf;
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$3(state)) {
                composer.startReplaceGroup(-491018656);
                ComposerKt.sourceInformation(composer, "44@2015L13");
                companion = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, null, composer, 6, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-491018053);
                composer.endReplaceGroup();
                companion = Modifier.INSTANCE;
            }
            String value = itemInfo2.getValue();
            Integer valueColor = itemInfo2.getValueColor();
            if (valueColor == null) {
                composer.startReplaceGroup(1958411253);
                composer.endReplaceGroup();
                m6094boximpl = null;
            } else {
                composer.startReplaceGroup(1958411254);
                ComposerKt.sourceInformation(composer, "*46@2142L17");
                long colorResource = ColorResources_androidKt.colorResource(valueColor.intValue(), composer, 0);
                composer.endReplaceGroup();
                m6094boximpl = Color.m6094boximpl(colorResource);
            }
            TextKt.m2626Text4IGK_g(value, companion, m6094boximpl != null ? m6094boximpl.m6114unboximpl() : Color.INSTANCE.m6140getUnspecified0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
            String valuePortfolioBased = itemInfo.getValuePortfolioBased();
            if (valuePortfolioBased == null) {
                composer.startReplaceGroup(1958533641);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1958533642);
                ComposerKt.sourceInformation(composer, "*52@2473L6,49@2281L241");
                if (OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$3(state)) {
                    composer.startReplaceGroup(-415152322);
                    ComposerKt.sourceInformation(composer, "50@2354L13");
                    companion2 = PrivateModeKt.m12114privateModehXAe_Q4(Modifier.INSTANCE, null, composer, 6, 1);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-415151719);
                    composer.endReplaceGroup();
                    companion2 = Modifier.INSTANCE;
                }
                TextKt.m2626Text4IGK_g(valuePortfolioBased, companion2, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12661getLight0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131064);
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
    public static final boolean OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$2$lambda$1(OrderItemUIModel.ItemInfo itemInfo) {
        OrderItemStyle style = itemInfo.getStyle();
        if (Intrinsics.areEqual(style, OrderItemStyle.Bold.INSTANCE)) {
            return true;
        }
        if (style instanceof OrderItemStyle.Normal) {
            return ((OrderItemStyle.Normal) itemInfo.getStyle()).getAllowHiding();
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final void PreviewItemContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1148415685);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewItemContent)70@2973L317:OrderItemContent.kt#rko8ef");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1148415685, i, -1, "com.moneyfarm.sections.instrument.composable.PreviewItemContent (OrderItemContent.kt:69)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$OrderItemContentKt.INSTANCE.getLambda$275885889$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.composable.OrderItemContentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewItemContent$lambda$10;
                    PreviewItemContent$lambda$10 = OrderItemContentKt.PreviewItemContent$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewItemContent$lambda$10;
                }
            });
        }
    }

    private static final boolean OrderItemContent$lambda$8$lambda$7$lambda$6$lambda$3(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
