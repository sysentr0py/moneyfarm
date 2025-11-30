package com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.core.utils.MonetaryValueKt;
import com.moneyfarm.core.utils.MonetaryVisualTransformation;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.composables.ButtonSimpleBarKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TextFieldKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.I18n;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.salesforce.marketingcloud.analytics.stats.b;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: InstrumentDetailLimitOrderFragment.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001aK\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0001¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"adjustToUIScale", "Ljava/math/BigDecimal;", "isBond", "", "InstrumentDetailLimitOrder", "", "state", "Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderUi;", "onLimitPriceChange", "Lkotlin/Function1;", "onSend", "onDismiss", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/instrument/trading/instrumentDetail/limitOrder/InstrumentDetailLimitOrderUi;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InstrumentDetailLimitOrderPreview", "(Landroidx/compose/runtime/Composer;I)V", "InstrumentDetailLimitOrderErrorPreview", "app_playStoreRelease", "textField", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentDetailLimitOrderFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$25(InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, Function1 function1, Function1 function12, Function0 function0, int i, Composer composer, int i2) {
        InstrumentDetailLimitOrder(instrumentDetailLimitOrderUi, function1, function12, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrderErrorPreview$lambda$27(int i, Composer composer, int i2) {
        InstrumentDetailLimitOrderErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrderPreview$lambda$26(int i, Composer composer, int i2) {
        InstrumentDetailLimitOrderPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final BigDecimal adjustToUIScale(BigDecimal bigDecimal, boolean z) {
        if (!z) {
            return bigDecimal;
        }
        BigDecimal movePointRight = bigDecimal.movePointRight(2);
        Intrinsics.checkNotNull(movePointRight);
        return movePointRight;
    }

    public static final void InstrumentDetailLimitOrder(final InstrumentDetailLimitOrderUi state, final Function1<? super BigDecimal, Unit> onLimitPriceChange, final Function1<? super BigDecimal, Unit> onSend, final Function0<Unit> onDismiss, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final SmithersContext smithersContext;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onLimitPriceChange, "onLimitPriceChange");
        Intrinsics.checkNotNullParameter(onSend, "onSend");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(455461057);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailLimitOrder)N(state,onLimitPriceChange,onSend,onDismiss)116@4856L29,117@4913L7,119@4947L284,119@4926L305,127@5256L344,136@5637L18,138@5661L3524:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onLimitPriceChange) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onSend) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onDismiss) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(455461057, i2, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder (InstrumentDetailLimitOrderFragment.kt:115)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -388581634, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new FocusRequester();
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -388578467, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            InstrumentDetailLimitOrderFragmentKt$InstrumentDetailLimitOrder$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new InstrumentDetailLimitOrderFragmentKt$InstrumentDetailLimitOrder$1$1(focusRequester, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -388568519, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            Object obj = rememberedValue3;
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                MonetaryValue monetaryValue = new MonetaryValue(I18n.INSTANCE.getPlatformData().getPlatform(), state.isBond() ? 2 : 4);
                monetaryValue.setValue(adjustToUIScale(state.getInitialLimitPrice(), state.isBond()));
                startRestartGroup.updateRememberedValue(monetaryValue);
                obj = monetaryValue;
            }
            final MonetaryValue monetaryValue2 = (MonetaryValue) obj;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final MutableState<TextFieldValue> asTextFieldValue = MonetaryValueKt.asTextFieldValue(monetaryValue2, startRestartGroup, 0);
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
            final ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1061290849, "C139@5678L3119,210@8822L357,210@8806L373:InstrumentDetailLimitOrderFragment.kt#5y7qo");
            Modifier weight$default = ColumnScope.weight$default(columnScopeInstance, PaddingKt.m1223paddingVpY3zN4$default(PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 2, null), 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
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
            Updater.m5404setimpl(m5397constructorimpl2, columnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -584364522, "C146@5927L22,147@5977L47,148@6064L6,145@5875L280,151@6168L10,152@6265L2522,152@6191L2596:InstrumentDetailLimitOrderFragment.kt#5y7qo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1643716291, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean z = (i2 & 7168) == 2048;
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (z || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$7$lambda$6;
                        InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$7$lambda$6 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$7$lambda$6(Function0.this);
                        return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean z2 = false;
            IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, startRestartGroup, 0), (String) null, ClickableKt.m687clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) rememberedValue4, 15, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU(), startRestartGroup, 48, 0);
            SpacersKt.Spacer16(startRestartGroup, 0);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1643729607, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(state) | startRestartGroup.changed(asTextFieldValue) | startRestartGroup.changedInstance(monetaryValue2);
            if ((i2 & b.p) == 32) {
                z2 = true;
            }
            boolean z3 = changedInstance | z2;
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18;
                        InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18(InstrumentDetailLimitOrderUi.this, monetaryValue2, focusRequester, asTextFieldValue, onLimitPriceChange, (LazyListScope) obj2);
                        return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18;
                    }
                };
                startRestartGroup.updateRememberedValue(function1);
                rememberedValue5 = function1;
            } else {
                smithersContext = smithersContext2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue5, startRestartGroup, 0, 495);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleBarKt.ButtonSimpleBar(null, null, ComposableLambdaKt.rememberComposableLambda(-1823073095, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit InstrumentDetailLimitOrder$lambda$24$lambda$23;
                    InstrumentDetailLimitOrder$lambda$24$lambda$23 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$23(SmithersContext.this, columnScopeInstance, state, onSend, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentDetailLimitOrder$lambda$24$lambda$23;
                }
            }, startRestartGroup, 54), startRestartGroup, 384, 3);
            composer2 = startRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit InstrumentDetailLimitOrder$lambda$25;
                    InstrumentDetailLimitOrder$lambda$25 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$25(InstrumentDetailLimitOrderUi.this, onLimitPriceChange, onSend, onDismiss, i, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentDetailLimitOrder$lambda$25;
                }
            });
        }
    }

    private static final TextFieldValue InstrumentDetailLimitOrder$lambda$4(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$7$lambda$6(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18(final InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, final MonetaryValue monetaryValue, final FocusRequester focusRequester, final MutableState mutableState, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(650948546, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$8;
                InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$8 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$8(InstrumentDetailLimitOrderUi.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$8;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1646347193, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$9;
                InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$9 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$9(InstrumentDetailLimitOrderUi.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$9;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-264179462, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15;
                InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15(MonetaryValue.this, focusRequester, instrumentDetailLimitOrderUi, mutableState, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15;
            }
        }), 3, null);
        final String description = instrumentDetailLimitOrderUi.getDescription();
        if (description != null) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-393868638, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                    InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(description, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16;
                }
            }), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$8(InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C156@6407L10,157@6469L6,154@6310L210:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(650948546, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:154)");
            }
            TextKt.m2626Text4IGK_g(instrumentDetailLimitOrderUi.getTitle(), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$9(InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C161@6582L552:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1646347193, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:161)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15326x48342731(), new MfSParam(MfSParam.Key.Value.INSTANCE, instrumentDetailLimitOrderUi.getLatestPriceFormatted())), PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 1, null), null, R.style.Body1, R.color.TextLabelRegular, 0, 0, composer, 0, 100);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15(final MonetaryValue monetaryValue, FocusRequester focusRequester, final InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, final MutableState mutableState, final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C179@7517L271,194@8316L91,185@7828L320,174@7196L1233:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-264179462, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:174)");
            }
            TextFieldValue InstrumentDetailLimitOrder$lambda$4 = InstrumentDetailLimitOrder$lambda$4(mutableState);
            MonetaryVisualTransformation monetaryVisualTransformation = new MonetaryVisualTransformation(monetaryValue, false);
            Modifier focusRequester2 = FocusRequesterModifierKt.focusRequester(Modifier.INSTANCE, focusRequester);
            int m8521getNumberPjHm6EE = KeyboardType.INSTANCE.m8521getNumberPjHm6EE();
            boolean z = instrumentDetailLimitOrderUi.getInputErrorMessage() != null;
            ComposerKt.sourceInformationMarkerStart(composer, -473381271, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(monetaryValue) | composer.changed(mutableState) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11;
                        InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11(MonetaryValue.this, mutableState, function1, (TextFieldValue) obj);
                        return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldKt.m12201MfTextFielduWq5Gpg(InstrumentDetailLimitOrder$lambda$4, (Function1) rememberedValue, focusRequester2, 0, m8521getNumberPjHm6EE, 0, monetaryVisualTransformation, null, z, ComposableLambdaKt.rememberComposableLambda(562654490, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$13;
                    InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$13 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$13(InstrumentDetailLimitOrderUi.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$13;
                }
            }, composer, 54), null, ComposableLambdaKt.rememberComposableLambda(2112794411, true, new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14;
                    InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(InstrumentDetailLimitOrderUi.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14;
                }
            }, composer, 54), null, composer, 805330944, 48, 5288);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11(final MonetaryValue monetaryValue, final MutableState mutableState, final Function1 function1, TextFieldValue newInput) {
        Intrinsics.checkNotNullParameter(newInput, "newInput");
        MonetaryValueKt.handleInputChange(monetaryValue, newInput, InstrumentDetailLimitOrder$lambda$4(mutableState), new Function1() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11$lambda$10;
                InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11$lambda$10 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11$lambda$10(Function1.this, monetaryValue, mutableState, (TextFieldValue) obj);
                return InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11$lambda$10;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$12$lambda$11$lambda$10(Function1 function1, MonetaryValue monetaryValue, MutableState mutableState, TextFieldValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(monetaryValue.get_value());
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$14(InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C188@7994L10,189@8067L6,186@7858L264:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2112794411, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:186)");
            }
            String instrumentCurrency = instrumentDetailLimitOrderUi.getInstrumentCurrency();
            if (instrumentCurrency == null) {
                instrumentCurrency = "";
            }
            TextKt.m2626Text4IGK_g(instrumentCurrency, (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12662getLighter0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody1(), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$15$lambda$13(InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C195@8346L35:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(562654490, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:195)");
            }
            String inputErrorMessage = instrumentDetailLimitOrderUi.getInputErrorMessage();
            if (inputErrorMessage == null) {
                inputErrorMessage = "";
            }
            TextKt.m2626Text4IGK_g(inputErrorMessage, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(String str, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C201@8540L193:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-393868638, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:201)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str, null, null, R.style.Footer1, R.color.TextLabelRegular, 0, 0, composer, 0, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$23(SmithersContext smithersContext, ColumnScope columnScope, final InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi, final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C215@9091L64,211@8836L333:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1823073095, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrder.<anonymous>.<anonymous> (InstrumentDetailLimitOrderFragment.kt:211)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15323getPortfolioAssetsInstrumentTradingLimitOrderButtonJxLJQgU(), new MfSParam[0]);
            Modifier weight$default = ColumnScope.weight$default(columnScope, Modifier.INSTANCE, 1.0f, false, 2, null);
            boolean z = instrumentDetailLimitOrderUi.getInputErrorMessage() == null;
            ComposerKt.sourceInformationMarkerStart(composer, 373421145, "CC(remember):InstrumentDetailLimitOrderFragment.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changedInstance(instrumentDetailLimitOrderUi);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InstrumentDetailLimitOrder$lambda$24$lambda$23$lambda$22$lambda$21;
                        InstrumentDetailLimitOrder$lambda$24$lambda$23$lambda$22$lambda$21 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrder$lambda$24$lambda$23$lambda$22$lambda$21(Function1.this, instrumentDetailLimitOrderUi);
                        return InstrumentDetailLimitOrder$lambda$24$lambda$23$lambda$22$lambda$21;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, weight$default, null, null, null, null, z, false, (Function0) rememberedValue, composer, 0, 188);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentDetailLimitOrder$lambda$24$lambda$23$lambda$22$lambda$21(Function1 function1, InstrumentDetailLimitOrderUi instrumentDetailLimitOrderUi) {
        function1.invoke(instrumentDetailLimitOrderUi.getLimitPrice());
        return Unit.INSTANCE;
    }

    public static final void InstrumentDetailLimitOrderPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1263571546);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailLimitOrderPreview)226@9274L768:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1263571546, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderPreview (InstrumentDetailLimitOrderFragment.kt:225)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailLimitOrderFragmentKt.INSTANCE.getLambda$1919736610$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLimitOrderPreview$lambda$26;
                    InstrumentDetailLimitOrderPreview$lambda$26 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrderPreview$lambda$26(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLimitOrderPreview$lambda$26;
                }
            });
        }
    }

    public static final void InstrumentDetailLimitOrderErrorPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-421351364);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentDetailLimitOrderErrorPreview)252@10127L765:InstrumentDetailLimitOrderFragment.kt#5y7qo");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-421351364, i, -1, "com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderErrorPreview (InstrumentDetailLimitOrderFragment.kt:251)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentDetailLimitOrderFragmentKt.INSTANCE.getLambda$186273856$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.instrumentDetail.limitOrder.InstrumentDetailLimitOrderFragmentKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentDetailLimitOrderErrorPreview$lambda$27;
                    InstrumentDetailLimitOrderErrorPreview$lambda$27 = InstrumentDetailLimitOrderFragmentKt.InstrumentDetailLimitOrderErrorPreview$lambda$27(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentDetailLimitOrderErrorPreview$lambda$27;
                }
            });
        }
    }
}
