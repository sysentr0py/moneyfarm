package com.moneyfarm.sections.recurringOrder;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecurringOrderDetailsCancelPromptSheet.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"RecurringOrderDetailsCancelPromptSheet", "", "Landroidx/compose/foundation/layout/ColumnScope;", "navController", "Landroidx/navigation/NavController;", "route", "Lcom/moneyfarm/sections/recurringOrder/RecurringOrderDetailsRoute$CancelPrompt;", "RecurringOrderDetailsCancelPromptSheet-3mdZQSU", "(Landroidx/compose/foundation/layout/ColumnScope;Landroidx/navigation/NavController;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "RecurringOrderDetailsCancelPromptSheetPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RecurringOrderDetailsCancelPromptSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsCancelPromptSheetPreview$lambda$4(int i, Composer composer, int i2) {
        RecurringOrderDetailsCancelPromptSheetPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$3(ColumnScope columnScope, NavController navController, String str, int i, Composer composer, int i2) {
        m20809RecurringOrderDetailsCancelPromptSheet3mdZQSU(columnScope, navController, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* renamed from: RecurringOrderDetailsCancelPromptSheet-3mdZQSU, reason: not valid java name */
    public static final void m20809RecurringOrderDetailsCancelPromptSheet3mdZQSU(final ColumnScope RecurringOrderDetailsCancelPromptSheet, final NavController navController, final String route, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(RecurringOrderDetailsCancelPromptSheet, "$this$RecurringOrderDetailsCancelPromptSheet");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(route, "route");
        Composer startRestartGroup = composer.startRestartGroup(-416905343);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsCancelPromptSheet)N(navController,route:com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsRoute.CancelPrompt)23@1080L7,27@1220L10,28@1266L6,25@1093L204,33@1520L10,34@1569L6,30@1302L302,39@1778L25,36@1609L200,45@2062L76,41@1814L330:RecurringOrderDetailsCancelPromptSheet.kt#hafpbo");
        if ((i & 48) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(route) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 145) != 144, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-416905343, i2, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsCancelPromptSheet (RecurringOrderDetailsCancelPromptSheet.kt:22)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            int i3 = i2;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14026getInstrumentOrderRecurringOrderCancelModalTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH5(), startRestartGroup, 0, 0, 65530);
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14025getInstrumentOrderRecurringOrderCancelModalSubtitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 5, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getParagraph().m12679getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getBody1(), startRestartGroup, 0, 0, 65528);
            startRestartGroup = startRestartGroup;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14023getInstrumentOrderRecurringOrderCancelModalCtaCancelJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1214048166, "CC(remember):RecurringOrderDetailsCancelPromptSheet.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(navController);
            RecurringOrderDetailsCancelPromptSheetKt$RecurringOrderDetailsCancelPromptSheet$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new RecurringOrderDetailsCancelPromptSheetKt$RecurringOrderDetailsCancelPromptSheet$1$1(navController);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, startRestartGroup, 48, 252);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14024getInstrumentOrderRecurringOrderCancelModalCtaConfirmJxLJQgU(), new MfSParam[0]);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1214039027, "CC(remember):RecurringOrderDetailsCancelPromptSheet.kt#9igjgp");
            boolean changedInstance2 = startRestartGroup.changedInstance(navController) | ((i3 & 896) == 256);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsCancelPromptSheetKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$2$lambda$1;
                        RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$2$lambda$1 = RecurringOrderDetailsCancelPromptSheetKt.RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$2$lambda$1(NavController.this, route);
                        return RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$2$lambda$1;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A2, m1225paddingqDBjuR0$default, secondary, null, null, null, false, false, (Function0) rememberedValue2, startRestartGroup, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsCancelPromptSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$3;
                    RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$3 = RecurringOrderDetailsCancelPromptSheetKt.RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$3(ColumnScope.this, navController, route, i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$3;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RecurringOrderDetailsCancelPromptSheet_3mdZQSU$lambda$2$lambda$1(NavController navController, String str) {
        NavController.navigate$default(navController, new RecurringOrderDetailsRoute.Cancel(str), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    public static final void RecurringOrderDetailsCancelPromptSheetPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1514283942);
        ComposerKt.sourceInformation(startRestartGroup, "C(RecurringOrderDetailsCancelPromptSheetPreview)52@2251L256:RecurringOrderDetailsCancelPromptSheet.kt#hafpbo");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1514283942, i, -1, "com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsCancelPromptSheetPreview (RecurringOrderDetailsCancelPromptSheet.kt:52)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$RecurringOrderDetailsCancelPromptSheetKt.INSTANCE.m20788getLambda$73547306$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.recurringOrder.RecurringOrderDetailsCancelPromptSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RecurringOrderDetailsCancelPromptSheetPreview$lambda$4;
                    RecurringOrderDetailsCancelPromptSheetPreview$lambda$4 = RecurringOrderDetailsCancelPromptSheetKt.RecurringOrderDetailsCancelPromptSheetPreview$lambda$4(i, (Composer) obj, ((Integer) obj2).intValue());
                    return RecurringOrderDetailsCancelPromptSheetPreview$lambda$4;
                }
            });
        }
    }
}
