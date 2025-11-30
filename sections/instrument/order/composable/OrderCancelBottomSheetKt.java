package com.moneyfarm.sections.instrument.order.composable;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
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
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OrderCancelBottomSheet.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a3\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"OrderCancelBottomSheetContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "onCancel", "Lkotlin/Function0;", "onDismiss", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewOrderCancelBottomSheetContent", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class OrderCancelBottomSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderCancelBottomSheetContent$lambda$1(Modifier modifier, Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        OrderCancelBottomSheetContent(modifier, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrderCancelBottomSheetContent$lambda$2(int i, Composer composer, int i2) {
        PreviewOrderCancelBottomSheetContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OrderCancelBottomSheetContent(Modifier modifier, final Function0<Unit> onCancel, final Function0<Unit> onDismiss, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(-1882499819);
        ComposerKt.sourceInformation(startRestartGroup, "C(OrderCancelBottomSheetContent)N(modifier,onCancel,onDismiss)21@995L920,21@945L971:OrderCancelBottomSheet.kt#1157a1");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onCancel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(onDismiss) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1882499819, i3, -1, "com.moneyfarm.sections.instrument.order.composable.OrderCancelBottomSheetContent (OrderCancelBottomSheet.kt:20)");
            }
            BottomSheetContentKt.BottomSheetContent(modifier3, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(404582236, true, new Function3() { // from class: com.moneyfarm.sections.instrument.order.composable.OrderCancelBottomSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit OrderCancelBottomSheetContent$lambda$0;
                    OrderCancelBottomSheetContent$lambda$0 = OrderCancelBottomSheetKt.OrderCancelBottomSheetContent$lambda$0(Function0.this, onDismiss, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return OrderCancelBottomSheetContent$lambda$0;
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.OrderCancelBottomSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit OrderCancelBottomSheetContent$lambda$1;
                    OrderCancelBottomSheetContent$lambda$1 = OrderCancelBottomSheetKt.OrderCancelBottomSheetContent$lambda$1(Modifier.this, onCancel, onDismiss, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return OrderCancelBottomSheetContent$lambda$1;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderCancelBottomSheetContent$lambda$0(Function0 function0, Function0 function02, ColumnScope BottomSheetContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(BottomSheetContent, "$this$BottomSheetContent");
        ComposerKt.sourceInformation(composer, "C22@1028L7,26@1220L10,27@1270L6,23@1044L261,29@1314L294,37@1617L292:OrderCancelBottomSheet.kt#1157a1");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(404582236, i, -1, "com.moneyfarm.sections.instrument.order.composable.OrderCancelBottomSheetContent.<anonymous> (OrderCancelBottomSheet.kt:22)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = composer.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SmithersContext smithersContext = (SmithersContext) consume;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14017getInstrumentOrderPopupTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65528);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14018getInstrumentOrderPopupYesButtonJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), ButtonSimpleStyle.Secondary.INSTANCE, null, null, null, false, false, function0, composer, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14016getInstrumentOrderPopupNoButtonJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null), ButtonSimpleStyle.Primary.INSTANCE, null, null, null, false, false, function02, composer, ButtonSimpleStyle.Primary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewOrderCancelBottomSheetContent(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1063428408);
        ComposerKt.sourceInformation(startRestartGroup, "C(PreviewOrderCancelBottomSheetContent)52@2026L171:OrderCancelBottomSheet.kt#1157a1");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1063428408, i, -1, "com.moneyfarm.sections.instrument.order.composable.PreviewOrderCancelBottomSheetContent (OrderCancelBottomSheet.kt:51)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$OrderCancelBottomSheetKt.INSTANCE.m19497getLambda$843980620$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.order.composable.OrderCancelBottomSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PreviewOrderCancelBottomSheetContent$lambda$2;
                    PreviewOrderCancelBottomSheetContent$lambda$2 = OrderCancelBottomSheetKt.PreviewOrderCancelBottomSheetContent$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                    return PreviewOrderCancelBottomSheetContent$lambda$2;
                }
            });
        }
    }
}
