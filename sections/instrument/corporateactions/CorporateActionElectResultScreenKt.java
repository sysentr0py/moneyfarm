package com.moneyfarm.sections.instrument.corporateactions;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ScaffoldKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavHostControllerKt;
import coil3.disk.DiskLruCache;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ResultScreenContentKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.delegators.Route;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import com.moneyfarm.sections.instrument.model.InstrumentDetailsPageArgs;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectResultScreen.kt */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\f\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\r\u0010\u000f\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001a\r\u0010\u0011\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0012"}, d2 = {"CorporateActionElectResultScreen", "", "navController", "Landroidx/navigation/NavController;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "route", "Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult;", "CorporateActionElectResultScreen-kxMqPLA", "(Landroidx/navigation/NavController;Landroidx/compose/foundation/layout/PaddingValues;Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;Landroidx/compose/runtime/Composer;I)V", "CorporateActionElectResultScreenBasePreview", "CorporateActionElectResultScreenBasePreview-JMNYMZg", "(Lcom/moneyfarm/sections/instrument/corporateactions/CorporateActionDetailsRoute$ElectResult$ArgsWrapper;Landroidx/compose/runtime/Composer;I)V", "CorporateActionElectResultScreenFailurePreview", "(Landroidx/compose/runtime/Composer;I)V", "CorporateActionElectResultScreenSuccessPreview", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CorporateActionElectResultScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$14(CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, int i, Composer composer, int i2) {
        m19143CorporateActionElectResultScreenBasePreviewJMNYMZg(argsWrapper, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreenFailurePreview$lambda$15(int i, Composer composer, int i2) {
        CorporateActionElectResultScreenFailurePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreenSuccessPreview$lambda$16(int i, Composer composer, int i2) {
        CorporateActionElectResultScreenSuccessPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$10(NavController navController, PaddingValues paddingValues, AppRouter appRouter, CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, int i, Composer composer, int i2) {
        m19142CorporateActionElectResultScreenkxMqPLA(navController, paddingValues, appRouter, argsWrapper, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* renamed from: CorporateActionElectResultScreen-kxMqPLA, reason: not valid java name */
    public static final void m19142CorporateActionElectResultScreenkxMqPLA(final NavController navController, final PaddingValues contentPadding, final AppRouter appRouter, final CorporateActionDetailsRoute.ElectResult.ArgsWrapper route, Composer composer, final int i) {
        int i2;
        Unit unit;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(route, "route");
        Composer startRestartGroup = composer.startRestartGroup(460073514);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectResultScreen)N(navController,contentPadding,appRouter,route:com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute.ElectResult)35@1628L7,37@1719L7:CorporateActionElectResultScreen.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(navController) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(contentPadding) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(appRouter) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(route) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(460073514, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen (CorporateActionElectResultScreen.kt:34)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            Modifier padding = PaddingKt.padding(Modifier.INSTANCE, contentPadding);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final Context context = (Context) consume2;
            final BigDecimal m19120getQuantityimpl = CorporateActionDetailsRoute.ElectResult.m19120getQuantityimpl(route);
            if (m19120getQuantityimpl == null) {
                startRestartGroup.startReplaceGroup(809778041);
                startRestartGroup.endReplaceGroup();
                unit = null;
            } else {
                startRestartGroup.startReplaceGroup(809778042);
                ComposerKt.sourceInformation(startRestartGroup, "*42@1850L106,43@1981L307,51@2312L601,40@1762L1194");
                ResultScreenContentKt.ResultScreenContent(ComposableSingletons$CorporateActionElectResultScreenKt.INSTANCE.m19051getLambda$900013866$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(-1372011275, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$0;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$0 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$0(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$0;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(-1844008684, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$1;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$1 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$1(SmithersContext.this, m19120getQuantityimpl, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$1;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(738746275, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4(SmithersContext.this, context, appRouter, route, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4;
                    }
                }, startRestartGroup, 54), padding, startRestartGroup, 3510, 0);
                startRestartGroup.endReplaceGroup();
                unit = Unit.INSTANCE;
            }
            if (unit != null) {
                startRestartGroup.startReplaceGroup(-250972681);
                startRestartGroup.endReplaceGroup();
            } else {
                startRestartGroup.startReplaceGroup(-250934427);
                ComposerKt.sourceInformation(startRestartGroup, "69@3039L103,70@3163L126,73@3309L225,67@2966L603");
                ResultScreenContentKt.ResultScreenContent(ComposableSingletons$CorporateActionElectResultScreenKt.INSTANCE.getLambda$83468999$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(529006310, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$6;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$6 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$6(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$6;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(974543621, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$7;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$7 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$7;
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(713296276, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$9;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$9 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$9(SmithersContext.this, navController, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$9;
                    }
                }, startRestartGroup, 54), padding, startRestartGroup, 3510, 0);
                startRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectResultScreen_kxMqPLA$lambda$10;
                    CorporateActionElectResultScreen_kxMqPLA$lambda$10 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$10(NavController.this, contentPadding, appRouter, route, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectResultScreen_kxMqPLA$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$0(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C42@1852L102:CorporateActionElectResultScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1372011275, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen.<anonymous>.<anonymous> (CorporateActionElectResultScreen.kt:42)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15154x875a8cce(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$1(SmithersContext smithersContext, BigDecimal bigDecimal, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1999L275:CorporateActionElectResultScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1844008684, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen.<anonymous>.<anonymous> (CorporateActionElectResultScreen.kt:44)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15152xb18261b4(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatNumber$default(MfStringUtils.INSTANCE, bigDecimal, 0, 0, 6, null))), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4(SmithersContext smithersContext, final Context context, final AppRouter appRouter, final CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, ColumnScope ResultScreenContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C55@2540L359,52@2330L569:CorporateActionElectResultScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(738746275, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen.<anonymous>.<anonymous> (CorporateActionElectResultScreen.kt:52)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15150xc33f4523(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1265574090, "CC(remember):CorporateActionElectResultScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(context) | composer.changedInstance(appRouter) | composer.changedInstance(argsWrapper);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4$lambda$3$lambda$2;
                        CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4$lambda$3$lambda$2 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4$lambda$3$lambda$2(context, appRouter, argsWrapper);
                        return CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$5$lambda$4$lambda$3$lambda$2(Context context, AppRouter appRouter, CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper) {
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        AppRouter.navigateTo$default(appRouter, context, new AppRoute.RouteToInstrumentDetails(new InstrumentDetailsPageArgs.WithPortfolio(CorporateActionDetailsRoute.ElectResult.m19118getInstrumentIdimpl(argsWrapper), CorporateActionDetailsRoute.ElectResult.m19119getPortfolioIdimpl(argsWrapper), false, 4, null)), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$6(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@3041L99:CorporateActionElectResultScreen.kt#plyec");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(529006310, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen.<anonymous> (CorporateActionElectResultScreen.kt:69)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15153x6447b5bf(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3177L102:CorporateActionElectResultScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974543621, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen.<anonymous> (CorporateActionElectResultScreen.kt:71)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15151x331c7a99(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreen_kxMqPLA$lambda$9(SmithersContext smithersContext, NavController navController, ColumnScope ResultScreenContent, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ResultScreenContent, "$this$ResultScreenContent");
        ComposerKt.sourceInformation(composer, "C77@3485L25,74@3323L201:CorporateActionElectResultScreen.kt#plyec");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(713296276, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreen.<anonymous> (CorporateActionElectResultScreen.kt:74)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13914getGenericCtaTryAgainJxLJQgU(), new MfSParam[0]);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1717040467, "CC(remember):CorporateActionElectResultScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(navController);
            CorporateActionElectResultScreenKt$CorporateActionElectResultScreen$4$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new CorporateActionElectResultScreenKt$CorporateActionElectResultScreen$4$1$1(navController);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, fillMaxWidth$default, null, null, null, null, false, false, (Function0) rememberedValue, composer, 48, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: CorporateActionElectResultScreenBasePreview-JMNYMZg, reason: not valid java name */
    public static final void m19143CorporateActionElectResultScreenBasePreviewJMNYMZg(final CorporateActionDetailsRoute.ElectResult.ArgsWrapper route, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(route, "route");
        Composer startRestartGroup = composer.startRestartGroup(-4791871);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectResultScreenBasePreview)N(route:com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute.ElectResult)86@3717L686,86@3702L701:CorporateActionElectResultScreen.kt#plyec");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(route) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-4791871, i2, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenBasePreview (CorporateActionElectResultScreen.kt:86)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1116451011, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13;
                    CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13(CorporateActionDetailsRoute.ElectResult.ArgsWrapper.this, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13;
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
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$14;
                    CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$14 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$14(CorporateActionDetailsRoute.ElectResult.ArgsWrapper.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13(final CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C87@3739L662,87@3723L678:CorporateActionElectResultScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1116451011, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenBasePreview.<anonymous> (CorporateActionElectResultScreen.kt:87)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1892454883, true, new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12;
                    CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12(CorporateActionDetailsRoute.ElectResult.ArgsWrapper.this, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12(final CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C88@3758L637,88@3749L646:CorporateActionElectResultScreen.kt#plyec");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1892454883, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenBasePreview.<anonymous>.<anonymous> (CorporateActionElectResultScreen.kt:88)");
            }
            ScaffoldKt.m2509Scaffold27mzLpw(null, null, null, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-755424549, true, new Function3() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12$lambda$11;
                    CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12$lambda$11 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12$lambda$11(CorporateActionDetailsRoute.ElectResult.ArgsWrapper.this, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12$lambda$11;
                }
            }, composer, 54), composer, 0, 12582912, 131071);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CorporateActionElectResultScreenBasePreview_JMNYMZg$lambda$13$lambda$12$lambda$11(CorporateActionDetailsRoute.ElectResult.ArgsWrapper argsWrapper, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)90@3838L23,89@3772L613:CorporateActionElectResultScreen.kt#plyec");
        if ((i & 6) == 0) {
            i |= composer.changed(it) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-755424549, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenBasePreview.<anonymous>.<anonymous>.<anonymous> (CorporateActionElectResultScreen.kt:89)");
            }
            m19142CorporateActionElectResultScreenkxMqPLA(NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0), it, new AppRouter() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$CorporateActionElectResultScreenBasePreview$1$1$1$1
                @Override // com.moneyfarm.ds.delegators.AppRouter
                public boolean canHandleDeepLink(String url, boolean fromExternalIntent) {
                    return false;
                }

                @Override // com.moneyfarm.ds.delegators.AppRouter
                public boolean handleUri(FragmentActivity context, Uri uri, boolean fallbackOnExternalBrowser, boolean fromExternalIntent) {
                    return false;
                }

                @Override // com.moneyfarm.ds.delegators.AppRouter
                public void navigateTo(Context context, Route routeTo, boolean fromExternalIntent) {
                    Intrinsics.checkNotNullParameter(routeTo, "routeTo");
                }
            }, argsWrapper, composer, (i << 3) & b.p);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void CorporateActionElectResultScreenFailurePreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-739156078);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectResultScreenFailurePreview)108@4500L106:CorporateActionElectResultScreen.kt#plyec");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-739156078, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenFailurePreview (CorporateActionElectResultScreen.kt:108)");
            }
            m19143CorporateActionElectResultScreenBasePreviewJMNYMZg(CorporateActionDetailsRoute.ElectResult.INSTANCE.m19124invokeb6qUS2M("a", DiskLruCache.VERSION, null), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectResultScreenFailurePreview$lambda$15;
                    CorporateActionElectResultScreenFailurePreview$lambda$15 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreenFailurePreview$lambda$15(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectResultScreenFailurePreview$lambda$15;
                }
            });
        }
    }

    public static final void CorporateActionElectResultScreenSuccessPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(276056505);
        ComposerKt.sourceInformation(startRestartGroup, "C(CorporateActionElectResultScreenSuccessPreview)115@4703L119:CorporateActionElectResultScreen.kt#plyec");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(276056505, i, -1, "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenSuccessPreview (CorporateActionElectResultScreen.kt:115)");
            }
            CorporateActionDetailsRoute.ElectResult.Companion companion = CorporateActionDetailsRoute.ElectResult.INSTANCE;
            BigDecimal valueOf = BigDecimal.valueOf(27);
            Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
            m19143CorporateActionElectResultScreenBasePreviewJMNYMZg(companion.m19124invokeb6qUS2M("a", DiskLruCache.VERSION, valueOf), startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectResultScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CorporateActionElectResultScreenSuccessPreview$lambda$16;
                    CorporateActionElectResultScreenSuccessPreview$lambda$16 = CorporateActionElectResultScreenKt.CorporateActionElectResultScreenSuccessPreview$lambda$16(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CorporateActionElectResultScreenSuccessPreview$lambda$16;
                }
            });
        }
    }
}
