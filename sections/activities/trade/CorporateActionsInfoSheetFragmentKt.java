package com.moneyfarm.sections.activities.trade;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.platform.NestedScrollInteropConnectionKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.profileinstaller.ProfileVerifier;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.compose.CommonCardsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.ws.WebSocketProtocol;

/* compiled from: CorporateActionsInfoSheetFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0005\u001a\r\u0010\u0006\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"InfoSheetContent", "", "onDismiss", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "InfoSheetContentPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionsInfoSheetFragmentKt {
    public static final Unit InfoSheetContent$lambda$13(Function1 function1, int i, Composer composer, int i2) {
        InfoSheetContent(function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContentPreview$lambda$16(int i, Composer composer, int i2) {
        InfoSheetContentPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ void access$InfoSheetContent(Function1 function1, Composer composer, int i) {
        InfoSheetContent(function1, composer, i);
    }

    public static final void InfoSheetContent(final Function1<? super Boolean, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(192712228);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSheetContent)N(onDismiss)65@2716L1491,65@2701L1506:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(192712228, i2, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent (CorporateActionsInfoSheetFragment.kt:65)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1162206168, true, new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContent$lambda$12;
                    InfoSheetContent$lambda$12 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12(Function1.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContent$lambda$12;
                }
            }, startRestartGroup, 54), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContent$lambda$13;
                    InfoSheetContent$lambda$13 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$13(Function1.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContent$lambda$13;
                }
            });
        }
    }

    public static final Unit InfoSheetContent$lambda$12(final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@2738L1467,66@2722L1483:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1162206168, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous> (CorporateActionsInfoSheetFragment.kt:66)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-583368376, true, new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContent$lambda$12$lambda$11;
                    InfoSheetContent$lambda$12$lambda$11 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11(Function1.this, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContent$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11(final Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@2767L1432,67@2748L1451:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-583368376, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous>.<anonymous> (CorporateActionsInfoSheetFragment.kt:67)");
            }
            BottomSheetContentKt.BottomSheetContent(null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(908748769, true, new Function3() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit InfoSheetContent$lambda$12$lambda$11$lambda$10;
                    InfoSheetContent$lambda$12$lambda$11$lambda$10 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10(Function1.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return InfoSheetContent$lambda$12$lambda$11$lambda$10;
                }
            }, composer, 54), composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 31);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10(final Function1 function1, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C68@2804L7,69@2850L39,70@2968L1221,70@2902L1287:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(908748769, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous>.<anonymous>.<anonymous> (CorporateActionsInfoSheetFragment.kt:68)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Modifier nestedScroll$default = NestedScrollModifierKt.nestedScroll$default(Modifier.INSTANCE, NestedScrollInteropConnectionKt.rememberNestedScrollInteropConnection(null, composer, 0, 1), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1429213574, "CC(remember):CorporateActionsInfoSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(smithersContext) | composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                        InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(SmithersContext.this, function1, (LazyListScope) obj);
                        return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(nestedScroll$default, null, null, false, null, null, null, false, null, (Function1) rememberedValue, composer, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(final SmithersContext smithersContext, final Function1 function1, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(455891756, true, new Function3() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$0;
                InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$0 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$0(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$0;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1156525995, true, new Function3() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1;
                InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1(SmithersContext.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1163906316, true, new Function3() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4;
                InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4(Function1.this, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4;
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1171286637, true, new Function3() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext.this, function1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
            }
        }), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$0(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C75@3240L10,76@3302L6,72@3013L336:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(455891756, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionsInfoSheetFragment.kt:72)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12907getActivityDetailCorporateActionsModalTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH5(), composer, 0, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$1(SmithersContext smithersContext, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C80@3411L146:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1156525995, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionsInfoSheetFragment.kt:80)");
            }
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12906getActivityDetailCorporateActionsModalBodyMarkdownJxLJQgU(), new MfSParam[0]), null, null, 0, 0, 0, 0, composer, 0, WebSocketProtocol.PAYLOAD_SHORT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4(final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C87@3738L63,85@3619L182:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1163906316, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionsInfoSheetFragment.kt:85)");
            }
            Modifier m1223paddingVpY3zN4$default = PaddingKt.m1223paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12345getXlD9Ej5fM(), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1822468141, "CC(remember):CorporateActionsInfoSheetFragment.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2;
                        InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2(Function1.this);
                        return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CommonCardsKt.ContactUsCard(m1223paddingVpY3zN4$default, (Function0) rememberedValue, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3$lambda$2(Function1 function1) {
        function1.invoke(true);
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext smithersContext, final Function1 function1, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C96@4115L20,92@3863L294:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1171286637, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CorporateActionsInfoSheetFragment.kt:92)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ButtonSimpleStyle.Secondary secondary2 = secondary;
            ComposerKt.sourceInformationMarkerStart(composer, -325017817, "CC(remember):CorporateActionsInfoSheetFragment.kt#9igjgp");
            boolean changed = composer.changed(function1);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = CorporateActionsInfoSheetFragmentKt.InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this);
                        return InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, secondary2, null, null, null, false, false, (Function0) rememberedValue, composer, (ButtonSimpleStyle.Secondary.$stable << 6) | 48, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit InfoSheetContent$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1) {
        function1.invoke(false);
        return Unit.INSTANCE;
    }

    private static final void InfoSheetContentPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(207664597);
        ComposerKt.sourceInformation(startRestartGroup, "C(InfoSheetContentPreview)106@4287L2,106@4270L19:CorporateActionsInfoSheetFragment.kt#8g17nm");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(207664597, i, -1, "com.moneyfarm.sections.activities.trade.InfoSheetContentPreview (CorporateActionsInfoSheetFragment.kt:106)");
            }
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1997184599, "CC(remember):CorporateActionsInfoSheetFragment.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit InfoSheetContentPreview$lambda$15$lambda$14;
                        InfoSheetContentPreview$lambda$15$lambda$14 = CorporateActionsInfoSheetFragmentKt.InfoSheetContentPreview$lambda$15$lambda$14(((Boolean) obj).booleanValue());
                        return InfoSheetContentPreview$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            InfoSheetContent((Function1) rememberedValue, startRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.activities.trade.CorporateActionsInfoSheetFragmentKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit InfoSheetContentPreview$lambda$16;
                    InfoSheetContentPreview$lambda$16 = CorporateActionsInfoSheetFragmentKt.InfoSheetContentPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return InfoSheetContentPreview$lambda$16;
                }
            });
        }
    }

    public static final Unit InfoSheetContentPreview$lambda$15$lambda$14(boolean z) {
        return Unit.INSTANCE;
    }
}
