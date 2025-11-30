package com.moneyfarm.sections.instrument;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.ComposePreviewKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.QuickActionListItemKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.trading.model.TradingOrderTypeConfigUIState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentStartTradingSheetFragment.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u0003¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Content", "", "onClick", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/instrument/trading/model/TradingOrderTypeConfigUIState$Type;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InstrumentStartTradingSheetFragmentContent", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentStartTradingSheetFragmentKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$15(Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Content(function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InstrumentStartTradingSheetFragmentContent$lambda$16(int i, Composer composer, int i2) {
        InstrumentStartTradingSheetFragmentContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content(final Function1<? super TradingOrderTypeConfigUIState.Type, Unit> function1, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(2092151880);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(onClick,modifier)98@4632L39,99@4675L1266,97@4575L1366:InstrumentStartTradingSheetFragment.kt#auvev6");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2092151880, i3, -1, "com.moneyfarm.sections.instrument.Content (InstrumentStartTradingSheetFragment.kt:97)");
            }
            BottomSheetContentKt.BottomSheetContent(NestedScrollModifierKt.nestedScroll$default(modifier, NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, startRestartGroup, 0, 1), null, 2, null), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(982836751, true, new Function3() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$14;
                    Content$lambda$14 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14(Function1.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$14;
                }
            }, startRestartGroup, 54), startRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$15;
                    Content$lambda$15 = InstrumentStartTradingSheetFragmentKt.Content$lambda$15(Function1.this, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$15;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14(final Function1 function1, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C100@4704L7,104@4818L1121,102@4717L1222:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(982836751, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous> (InstrumentStartTradingSheetFragment.kt:100)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, -386681712, "CC(remember):InstrumentStartTradingSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(smithersContext) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Content$lambda$14$lambda$13$lambda$12;
                        Content$lambda$14$lambda$13$lambda$12 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12(Function1.this, smithersContext, (LazyListScope) obj);
                        return Content$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(null, null, null, false, m1080spacedBy0680j_4, null, null, false, null, (Function1) rememberedValue, composer, 0, 495);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12(final Function1 function1, final SmithersContext smithersContext, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1973586916, true, new Function3() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Content$lambda$14$lambda$13$lambda$12$lambda$4;
                Content$lambda$14$lambda$13$lambda$12$lambda$4 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$4(Function1.this, smithersContext, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Content$lambda$14$lambda$13$lambda$12$lambda$4;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1822528795, true, new Function3() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit Content$lambda$14$lambda$13$lambda$12$lambda$11;
                Content$lambda$14$lambda$13$lambda$12$lambda$11 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$11(Function1.this, smithersContext, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return Content$lambda$14$lambda$13$lambda$12$lambda$11;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$4(final Function1 function1, final SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C107@4892L96,108@5020L96,110@5186L17,106@4847L370:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1973586916, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:106)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1152295251, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$0;
                    Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$0 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$0(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$0;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1981944244, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$1;
                    Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$1 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$1(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$1;
                }
            }, composer, 54);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("timer-02");
            ComposerKt.sourceInformationMarkerStart(composer, -1758507243, "CC(remember):InstrumentStartTradingSheetFragment.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$3$lambda$2;
                        Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$3$lambda$2 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$3$lambda$2(Function1.this);
                        return Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            QuickActionListItemKt.QuickActionListItem(rememberComposableLambda, rememberComposableLambda2, null, icon, (Function0) rememberedValue, null, false, false, composer, (HugeIcons.$stable << 9) | 54, 228);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$0(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C107@4894L92:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1152295251, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:107)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15361xb2b0360b(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$1(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C108@5022L92:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1981944244, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:108)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15360xe8d336a7(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$4$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$11(final Function1 function1, final SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C115@5300L98,116@5430L98,118@5604L64,119@5693L216,114@5255L668:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1822528795, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:114)");
            }
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(31906212, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$5;
                    Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$5 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$5(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$5;
                }
            }, composer, 54);
            ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1603140995, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$6;
                    Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$6 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$6(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$6;
                }
            }, composer, 54);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("calendar-add-01");
            ComposerKt.sourceInformationMarkerStart(composer, -896473093, "CC(remember):InstrumentStartTradingSheetFragment.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7;
                        Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7(Function1.this);
                        return Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            QuickActionListItemKt.QuickActionListItem(rememberComposableLambda, rememberComposableLambda2, null, icon, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(1090419799, true, new Function3() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
                    Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(SmithersContext.this, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), false, false, composer, (HugeIcons.$stable << 9) | 196662, 196);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$5(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C115@5302L94:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(31906212, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:115)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15364x4ffb09a1(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$6(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C116@5432L94:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1603140995, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:116)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15362x861e0a3d(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$8$lambda$7(Function1 function1) {
        function1.invoke(new TradingOrderTypeConfigUIState.Type.RecurringOrder(false, 1, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10(final SmithersContext smithersContext, RowScope QuickActionListItem, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(QuickActionListItem, "$this$QuickActionListItem");
        ComposerKt.sourceInformation(composer, "C120@5748L143,120@5721L170:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1090419799, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:120)");
            }
            MfTag.INSTANCE.WithText(MfTag.Style.Info, null, null, ComposableLambdaKt.rememberComposableLambda(964665402, true, new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                    Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9 = InstrumentStartTradingSheetFragmentKt.Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9;
                }
            }, composer, 54), composer, (MfTag.$stable << 12) | 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$14$lambda$13$lambda$12$lambda$11$lambda$10$lambda$9(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C121@5774L95:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(964665402, i, -1, "com.moneyfarm.sections.instrument.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InstrumentStartTradingSheetFragment.kt:121)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15363x4590e509(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void InstrumentStartTradingSheetFragmentContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-724752859);
        ComposerKt.sourceInformation(startRestartGroup, "C(InstrumentStartTradingSheetFragmentContent)131@6023L40:InstrumentStartTradingSheetFragment.kt#auvev6");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-724752859, i, -1, "com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentContent (InstrumentStartTradingSheetFragment.kt:131)");
            }
            ComposePreviewKt.ComposePreview(ComposableSingletons$InstrumentStartTradingSheetFragmentKt.INSTANCE.m18897getLambda$50538398$app_playStoreRelease(), startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.InstrumentStartTradingSheetFragmentKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InstrumentStartTradingSheetFragmentContent$lambda$16;
                    InstrumentStartTradingSheetFragmentContent$lambda$16 = InstrumentStartTradingSheetFragmentKt.InstrumentStartTradingSheetFragmentContent$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InstrumentStartTradingSheetFragmentContent$lambda$16;
                }
            });
        }
    }
}
