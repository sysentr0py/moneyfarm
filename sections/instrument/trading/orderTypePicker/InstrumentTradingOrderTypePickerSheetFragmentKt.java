package com.moneyfarm.sections.instrument.trading.orderTypePicker;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.StatusIcon;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentTradingOrderTypePickerSheetFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003¢\u0006\u0002\u0010\t\u001a\r\u0010\n\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Content", "", "state", "Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetState;", "onSelectOrderType", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "onInfoClick", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/instrument/trading/orderTypePicker/InstrumentTradingOrderTypePickerSheetState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "InstrumentTradingOrderTypePickerSheetFragmentContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentTradingOrderTypePickerSheetFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$7(InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState, Function1 function1, Function0 function0, int i, Composer composer, int i2) {
        Content(instrumentTradingOrderTypePickerSheetState, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentTradingOrderTypePickerSheetFragmentContentPreview$lambda$8(int i, Composer composer, int i2) {
        InstrumentTradingOrderTypePickerSheetFragmentContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content(final InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState, final Function1<? super TradingOrderTypeConfigUIState.Type, Unit> function1, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(738385372);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(state,onSelectOrderType,onInfoClick)132@5854L1117,126@5690L1281:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(instrumentTradingOrderTypePickerSheetState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(738385372, i2, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.Content (InstrumentTradingOrderTypePickerSheetFragment.kt:126)");
            }
            BottomSheetContentKt.BottomSheetContent(null, PaddingKt.m1218PaddingValuesa9UjIt4$default(Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 2, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(1748643683, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$6;
                    Content$lambda$6 = InstrumentTradingOrderTypePickerSheetFragmentKt.Content$lambda$6(InstrumentTradingOrderTypePickerSheetState.this, function1, function0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$6;
                }
            }, startRestartGroup, 54), startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 29);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$7;
                    Content$lambda$7 = InstrumentTradingOrderTypePickerSheetFragmentKt.Content$lambda$7(InstrumentTradingOrderTypePickerSheetState.this, function1, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$7;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$6(final InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState, final Function1 function1, final Function0 function0, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C133@5883L7,135@5907L1062,135@5896L1073:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1748643683, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.Content.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:133)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(composer, 1114369385, "CC(remember):InstrumentTradingOrderTypePickerSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(smithersContext) | composer.changedInstance(instrumentTradingOrderTypePickerSheetState) | composer.changed(function1) | composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Content$lambda$6$lambda$5$lambda$4;
                        Content$lambda$6$lambda$5$lambda$4 = InstrumentTradingOrderTypePickerSheetFragmentKt.Content$lambda$6$lambda$5$lambda$4(InstrumentTradingOrderTypePickerSheetState.this, smithersContext, function1, function0, (LazyListScope) obj);
                        return Content$lambda$6$lambda$5$lambda$4;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(null, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, 511);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$6$lambda$5$lambda$4(final InstrumentTradingOrderTypePickerSheetState instrumentTradingOrderTypePickerSheetState, final SmithersContext smithersContext, final Function1 function1, final Function0 function0, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.stickyHeader$default(LazyColumn, (Object) null, (Object) null, (Function4) ComposableLambdaKt.composableLambdaInstance(1555317636, true, new Function4() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit Content$lambda$6$lambda$5$lambda$4$lambda$0;
                Content$lambda$6$lambda$5$lambda$4$lambda$0 = InstrumentTradingOrderTypePickerSheetFragmentKt.Content$lambda$6$lambda$5$lambda$4$lambda$0(SmithersContext.this, (LazyItemScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                return Content$lambda$6$lambda$5$lambda$4$lambda$0;
            }
        }), 3, (Object) null);
        final List<TradingOrderTypeConfigUIState.Type> options = instrumentTradingOrderTypePickerSheetState.getOptions();
        LazyColumn.items(options.size(), null, new Function1<Integer, Object>() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$Content$lambda$6$lambda$5$lambda$4$$inlined$itemsIndexed$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                options.get(i);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$Content$lambda$6$lambda$5$lambda$4$$inlined$itemsIndexed$default$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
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
                    ComposerKt.traceEventStart(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final TradingOrderTypeConfigUIState.Type type = (TradingOrderTypeConfigUIState.Type) options.get(i);
                composer.startReplaceGroup(-1158872203);
                ComposerKt.sourceInformation(composer, "CN(index,it)*150@6647L25,145@6320L366:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
                Modifier.Companion m1225paddingqDBjuR0$default = i > 0 ? PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null) : Modifier.INSTANCE;
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(type.mo19717getLabelKeyJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(type.mo19716descriptionY3NiEoA(instrumentTradingOrderTypePickerSheetState.getFlowType()), new MfSParam[0]);
                StatusIcon.Radio radio = new StatusIcon.Radio(Intrinsics.areEqual(type, instrumentTradingOrderTypePickerSheetState.getSelected()));
                ComposerKt.sourceInformationMarkerStart(composer, 378269145, "CC(remember):InstrumentTradingOrderTypePickerSheetFragment.kt#9igjgp");
                boolean changed = composer.changed(function1) | composer.changedInstance(type);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function1 function12 = function1;
                    rememberedValue = (Function0) new Function0<Unit>() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$Content$1$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function12.invoke(type);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                StepChoiceKt.StepChoice(m1225paddingqDBjuR0$default, null, mo10998smithersCeaDx_A, null, mo10998smithersCeaDx_A2, radio, null, (Function0) rememberedValue, composer, StatusIcon.Radio.$stable << 15, 74);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(794776696, true, new Function3() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Content$lambda$6$lambda$5$lambda$4$lambda$3;
                Content$lambda$6$lambda$5$lambda$4$lambda$3 = InstrumentTradingOrderTypePickerSheetFragmentKt.Content$lambda$6$lambda$5$lambda$4$lambda$3(SmithersContext.this, function0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Content$lambda$6$lambda$5$lambda$4$lambda$3;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$6$lambda$5$lambda$4$lambda$0(SmithersContext smithersContext, LazyItemScope stickyHeader, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(stickyHeader, "$this$stickyHeader");
        ComposerKt.sourceInformation(composer, "CN(it)140@6153L10,141@6207L6,137@5944L302:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i2 & 129) != 128, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1555317636, i2, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:137)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15390getPortfolioAssetsInstrumentTradingOrderTypeTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$6$lambda$5$lambda$4$lambda$3(SmithersContext smithersContext, Function0 function0, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C154@6724L229:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(794776696, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentTradingOrderTypePickerSheetFragment.kt:154)");
            }
            LinkSimpleKt.m12065LinkSimple64BRcE(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15378getPortfolioAssetsInstrumentTradingOrderTypeInfoButtonJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM(), 0.0f, 0.0f, 13, null), 0, null, null, null, null, false, function0, composer, 0, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void InstrumentTradingOrderTypePickerSheetFragmentContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1575701460);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentTradingOrderTypePickerSheetFragmentContentPreview)166@7081L346:InstrumentTradingOrderTypePickerSheetFragment.kt#7nhowz");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1575701460, i, -1, "com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentContentPreview (InstrumentTradingOrderTypePickerSheetFragment.kt:166)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$InstrumentTradingOrderTypePickerSheetFragmentKt.INSTANCE.getLambda$1352673840$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.trading.orderTypePicker.InstrumentTradingOrderTypePickerSheetFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentTradingOrderTypePickerSheetFragmentContentPreview$lambda$8;
                    InstrumentTradingOrderTypePickerSheetFragmentContentPreview$lambda$8 = InstrumentTradingOrderTypePickerSheetFragmentKt.InstrumentTradingOrderTypePickerSheetFragmentContentPreview$lambda$8(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentTradingOrderTypePickerSheetFragmentContentPreview$lambda$8;
                }
            });
        }
    }
}
