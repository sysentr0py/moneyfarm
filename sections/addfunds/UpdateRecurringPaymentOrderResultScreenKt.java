package com.moneyfarm.sections.addfunds;

import android.app.Activity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ResultScreenContentKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderRoute;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: UpdateRecurringPaymentOrderResultScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a-\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0012"}, d2 = {"UpdateRecurringPaymentOrderResultScreen", "", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "route", "Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Result;", "(Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/sections/addfunds/UpdateRecurringPaymentOrderRoute$Result;Landroidx/compose/runtime/Composer;I)V", "Content", "success", "", "onGoToPortfolio", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "UpdateRecurringPaymentOrderResultScreenContentSuccessPreview", "(Landroidx/compose/runtime/Composer;I)V", "UpdateRecurringPaymentOrderResultScreenContentFailurePreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class UpdateRecurringPaymentOrderResultScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$8(boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        Content(z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentOrderResultScreen$lambda$2(PaddingValues paddingValues, UpdateRecurringPaymentOrderRoute.Result result, int i, Composer composer, int i2) {
        UpdateRecurringPaymentOrderResultScreen(paddingValues, result, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentOrderResultScreenContentFailurePreview$lambda$10(int i, Composer composer, int i2) {
        UpdateRecurringPaymentOrderResultScreenContentFailurePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentOrderResultScreenContentSuccessPreview$lambda$9(int i, Composer composer, int i2) {
        UpdateRecurringPaymentOrderResultScreenContentSuccessPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void UpdateRecurringPaymentOrderResultScreen(final PaddingValues contentPadding, final UpdateRecurringPaymentOrderRoute.Result route, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(route, "route");
        Composer startRestartGroup = composer.startRestartGroup(2067236530);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentOrderResultScreen)N(contentPadding,route)27@1248L12,28@1294L7,32@1375L262,30@1307L389:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(contentPadding) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(route) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2067236530, i2, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreen (UpdateRecurringPaymentOrderResultScreen.kt:26)");
            }
            startRestartGroup.startReplaceableGroup(-1168520582);
            Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
            startRestartGroup.startReplaceableGroup(855682618);
            boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = Scope.get$default(currentKoinScope, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endReplaceableGroup();
            final AppRouter appRouter = (AppRouter) rememberedValue;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Activity activity = (Activity) consume;
            int i3 = i2;
            boolean success = route.getSuccess();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1955543016, "CC(remember):UpdateRecurringPaymentOrderResultScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(activity) | ((i3 & b.p) == 32);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit UpdateRecurringPaymentOrderResultScreen$lambda$1$lambda$0;
                        UpdateRecurringPaymentOrderResultScreen$lambda$1$lambda$0 = UpdateRecurringPaymentOrderResultScreenKt.UpdateRecurringPaymentOrderResultScreen$lambda$1$lambda$0(AppRouter.this, activity, route);
                        return UpdateRecurringPaymentOrderResultScreen$lambda$1$lambda$0;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Content(success, (Function0) rememberedValue2, PaddingKt.padding(Modifier.INSTANCE, contentPadding), startRestartGroup, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentOrderResultScreen$lambda$2;
                    UpdateRecurringPaymentOrderResultScreen$lambda$2 = UpdateRecurringPaymentOrderResultScreenKt.UpdateRecurringPaymentOrderResultScreen$lambda$2(PaddingValues.this, route, i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentOrderResultScreen$lambda$2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UpdateRecurringPaymentOrderResultScreen$lambda$1$lambda$0(AppRouter appRouter, Activity activity, UpdateRecurringPaymentOrderRoute.Result result) {
        AppRouter.navigateTo$default(appRouter, activity, new AppRoute.RouteToPortfolioDetail(result.getPortfolioId(), result.getPortfolioName(), null, 4, null), false, 4, null);
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final void Content(final boolean z, final Function0<Unit> onGoToPortfolio, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(onGoToPortfolio, "onGoToPortfolio");
        Composer startRestartGroup = composer.startRestartGroup(-332191635);
        ComposerKt.sourceInformation(startRestartGroup, "C(Content)N(success,onGoToPortfolio,modifier)49@1850L7,50@1912L230:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onGoToPortfolio) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        } else {
            Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-332191635, i3, -1, "com.moneyfarm.sections.addfunds.Content (UpdateRecurringPaymentOrderResultScreen.kt:48)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1466514886, true, new Function3() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Content$lambda$3;
                    Content$lambda$3 = UpdateRecurringPaymentOrderResultScreenKt.Content$lambda$3(SmithersContext.this, onGoToPortfolio, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Content$lambda$3;
                }
            }, startRestartGroup, 54);
            if (z) {
                startRestartGroup.startReplaceGroup(-715879951);
                ComposerKt.sourceInformation(startRestartGroup, "61@2259L75,62@2359L78,59@2171L340");
                ResultScreenContentKt.ResultScreenContent(ComposableSingletons$UpdateRecurringPaymentOrderResultScreenKt.INSTANCE.getLambda$1338194157$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(475889996, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$4;
                        Content$lambda$4 = UpdateRecurringPaymentOrderResultScreenKt.Content$lambda$4(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$4;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-386414165, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$5;
                        Content$lambda$5 = UpdateRecurringPaymentOrderResultScreenKt.Content$lambda$5(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$5;
                    }
                }, startRestartGroup, 54), rememberComposableLambda, modifier3, startRestartGroup, ((i3 << 6) & 57344) | 3510, 0);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-715521188);
                ComposerKt.sourceInformation(startRestartGroup, "69@2614L73,70@2712L76,67@2533L329");
                ResultScreenContentKt.ResultScreenContent(ComposableSingletons$UpdateRecurringPaymentOrderResultScreenKt.INSTANCE.getLambda$358267702$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(643403605, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$6;
                        Content$lambda$6 = UpdateRecurringPaymentOrderResultScreenKt.Content$lambda$6(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$6;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(928539508, true, new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Content$lambda$7;
                        Content$lambda$7 = UpdateRecurringPaymentOrderResultScreenKt.Content$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return Content$lambda$7;
                    }
                }, startRestartGroup, 54), rememberComposableLambda, modifier3, startRestartGroup, ((i3 << 6) & 57344) | 3510, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Content$lambda$8;
                    Content$lambda$8 = UpdateRecurringPaymentOrderResultScreenKt.Content$lambda$8(z, onGoToPortfolio, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return Content$lambda$8;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$3(SmithersContext smithersContext, Function0 function0, ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "<this>");
        ComposerKt.sourceInformation(composer, "C51@1922L214:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1466514886, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous> (UpdateRecurringPaymentOrderResultScreen.kt:51)");
            }
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15398x9ba14e37(), new MfSParam[0]), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, false, false, function0, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$4(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C61@2261L71:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(475889996, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous> (UpdateRecurringPaymentOrderResultScreen.kt:61)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15618getPortfolioDirectDebitSetupConfirmTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$5(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@2361L74:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-386414165, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous> (UpdateRecurringPaymentOrderResultScreen.kt:62)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15617getPortfolioDirectDebitSetupConfirmSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$6(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@2616L69:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(643403605, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous> (UpdateRecurringPaymentOrderResultScreen.kt:69)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15621getPortfolioDirectDebitSetupErrorTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@2714L72:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(928539508, i, -1, "com.moneyfarm.sections.addfunds.Content.<anonymous> (UpdateRecurringPaymentOrderResultScreen.kt:70)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15620getPortfolioDirectDebitSetupErrorSubtitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static final void UpdateRecurringPaymentOrderResultScreenContentSuccessPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1961472760);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentOrderResultScreenContentSuccessPreview)80@2990L104:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1961472760, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenContentSuccessPreview (UpdateRecurringPaymentOrderResultScreen.kt:80)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UpdateRecurringPaymentOrderResultScreenKt.INSTANCE.m18218getLambda$222958220$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentOrderResultScreenContentSuccessPreview$lambda$9;
                    UpdateRecurringPaymentOrderResultScreenContentSuccessPreview$lambda$9 = UpdateRecurringPaymentOrderResultScreenKt.UpdateRecurringPaymentOrderResultScreenContentSuccessPreview$lambda$9(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentOrderResultScreenContentSuccessPreview$lambda$9;
                }
            });
        }
    }

    public static final void UpdateRecurringPaymentOrderResultScreenContentFailurePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(1874724433);
        ComposerKt.sourceInformation(startRestartGroup, "C(UpdateRecurringPaymentOrderResultScreenContentFailurePreview)91@3214L105:UpdateRecurringPaymentOrderResultScreen.kt#kpo5p4");
        if (startRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1874724433, i, -1, "com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenContentFailurePreview (UpdateRecurringPaymentOrderResultScreen.kt:91)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$UpdateRecurringPaymentOrderResultScreenKt.INSTANCE.m18219getLambda$309706547$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.addfunds.UpdateRecurringPaymentOrderResultScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit UpdateRecurringPaymentOrderResultScreenContentFailurePreview$lambda$10;
                    UpdateRecurringPaymentOrderResultScreenContentFailurePreview$lambda$10 = UpdateRecurringPaymentOrderResultScreenKt.UpdateRecurringPaymentOrderResultScreenContentFailurePreview$lambda$10(i, (Composer) obj, ((Integer) obj2).intValue());
                    return UpdateRecurringPaymentOrderResultScreenContentFailurePreview$lambda$10;
                }
            });
        }
    }
}
