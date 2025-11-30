package com.moneyfarm.sections.productintrov3.sippv2;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.productintrov3.ProductIntroScreenKt;
import com.moneyfarm.sections.productintrov3.ProductIntroState;
import com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;

/* compiled from: SippV2IntroScreen.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aC\u0010\u0000\u001a\u00020\u00012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002"}, d2 = {"SippV2ProductIntroScreen", "", "feesCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "viewModel", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntroViewModel;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "loading", "", "(Lkotlinx/coroutines/flow/FlowCollector;Lcom/moneyfarm/sections/productintrov3/model/ProductIntroViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;ZLandroidx/compose/runtime/Composer;II)V", "ProductIntroScreen_Preview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "state", "Lcom/moneyfarm/sections/productintrov3/ProductIntroState;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SippV2IntroScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductIntroScreen_Preview$lambda$6(int i, Composer composer, int i2) {
        ProductIntroScreen_Preview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SippV2ProductIntroScreen$lambda$5(FlowCollector flowCollector, ProductIntroViewModel productIntroViewModel, AppRouter appRouter, boolean z, int i, int i2, Composer composer, int i3) {
        SippV2ProductIntroScreen(flowCollector, productIntroViewModel, appRouter, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder SippV2ProductIntroScreen$lambda$1$lambda$0(FlowCollector flowCollector) {
        return ParametersHolderKt.parametersOf(flowCollector);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0161, code lost:
    
        if (r11 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SippV2ProductIntroScreen(FlowCollector<? super FeesUtils.FeesUI> flowCollector, ProductIntroViewModel<SippV2IntroIntent> productIntroViewModel, AppRouter appRouter, boolean z, Composer composer, final int i, final int i2) {
        final FlowCollector<? super FeesUtils.FeesUI> flowCollector2;
        int i3;
        AppRouter appRouter2;
        boolean z2;
        Composer composer2;
        final FlowCollector<? super FeesUtils.FeesUI> flowCollector3;
        final AppRouter appRouter3;
        final boolean z3;
        ScopeUpdateScope endRestartGroup;
        Object obj;
        boolean z4;
        int i4;
        int i5;
        ProductIntroViewModel<SippV2IntroIntent> productIntroViewModel2 = productIntroViewModel;
        Composer startRestartGroup = composer.startRestartGroup(-1677656170);
        ComposerKt.sourceInformation(startRestartGroup, "C(SippV2ProductIntroScreen)N(feesCollector,viewModel,appRouter,loading)46@1830L16,47@1878L7,50@1937L108,50@1916L129:SippV2IntroScreen.kt#3t9w6j");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            flowCollector2 = flowCollector;
        } else if ((i & 6) == 0) {
            flowCollector2 = flowCollector;
            i3 = (startRestartGroup.changedInstance(flowCollector2) ? 4 : 2) | i;
        } else {
            flowCollector2 = flowCollector;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                if ((i & 64) == 0 ? startRestartGroup.changed(productIntroViewModel2) : startRestartGroup.changedInstance(productIntroViewModel2)) {
                    i5 = 32;
                    i3 |= i5;
                }
            }
            i5 = 16;
            i3 |= i5;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                appRouter2 = appRouter;
                if (startRestartGroup.changedInstance(appRouter2)) {
                    i4 = 256;
                    i3 |= i4;
                }
            } else {
                appRouter2 = appRouter;
            }
            i4 = 128;
            i3 |= i4;
        } else {
            appRouter2 = appRouter;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            z2 = z;
            i3 |= startRestartGroup.changed(z2) ? 2048 : 1024;
            if (!startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                startRestartGroup.startDefaults();
                ComposerKt.sourceInformation(startRestartGroup, "37@1634L81,36@1579L142,43@1750L12");
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if (i6 != 0) {
                        flowCollector2 = null;
                    }
                    if ((i2 & 2) != 0) {
                        ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1614836409, "CC(remember):SippV2IntroScreen.kt#9igjgp");
                        boolean changedInstance = startRestartGroup.changedInstance(flowCollector2);
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    ParametersHolder SippV2ProductIntroScreen$lambda$1$lambda$0;
                                    SippV2ProductIntroScreen$lambda$1$lambda$0 = SippV2IntroScreenKt.SippV2ProductIntroScreen$lambda$1$lambda$0(FlowCollector.this);
                                    return SippV2ProductIntroScreen$lambda$1$lambda$0;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                        startRestartGroup.startReplaceableGroup(414512006);
                        Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                        ParametersHolder parametersHolder = (ParametersHolder) ((Function0) rememberedValue).invoke();
                        startRestartGroup.startReplaceableGroup(855649166);
                        boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope) | startRestartGroup.changed(parametersHolder);
                        Object rememberedValue2 = startRestartGroup.rememberedValue();
                        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue2 = currentKoinScope.getWithParameters(Reflection.getOrCreateKotlinClass(SippV2IntroViewModel.class), null, parametersHolder);
                            startRestartGroup.updateRememberedValue(rememberedValue2);
                        }
                        startRestartGroup.endReplaceableGroup();
                        startRestartGroup.endReplaceableGroup();
                        i3 &= -113;
                        productIntroViewModel2 = (ProductIntroViewModel) rememberedValue2;
                    }
                    if ((i2 & 4) != 0) {
                        startRestartGroup.startReplaceableGroup(-1168520582);
                        Scope currentKoinScope2 = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                        startRestartGroup.startReplaceableGroup(855682618);
                        boolean changed2 = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope2);
                        Object rememberedValue3 = startRestartGroup.rememberedValue();
                        if (!changed2) {
                            obj = rememberedValue3;
                        }
                        Object obj2 = Scope.get$default(currentKoinScope2, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                        startRestartGroup.updateRememberedValue(obj2);
                        obj = obj2;
                        startRestartGroup.endReplaceableGroup();
                        startRestartGroup.endReplaceableGroup();
                        appRouter3 = (AppRouter) obj;
                        i3 &= -897;
                    } else {
                        appRouter3 = appRouter2;
                    }
                    if (i7 != 0) {
                        z2 = false;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 2) != 0) {
                        i3 &= -113;
                    }
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    appRouter3 = appRouter2;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1677656170, i3, -1, "com.moneyfarm.sections.productintrov3.sippv2.SippV2ProductIntroScreen (SippV2IntroScreen.kt:45)");
                }
                State collectAsState = SnapshotStateKt.collectAsState(productIntroViewModel2.getState(), null, startRestartGroup, 0, 1);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Context context = (Context) consume;
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1614826686, "CC(remember):SippV2IntroScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(appRouter3) | ((((i3 & b.p) ^ 48) > 32 && startRestartGroup.changedInstance(productIntroViewModel2)) || (i3 & 48) == 32) | startRestartGroup.changedInstance(context);
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = (Function2) new SippV2IntroScreenKt$SippV2ProductIntroScreen$2$1(productIntroViewModel2, appRouter3, context, null);
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, startRestartGroup, 6);
                ProductIntroState SippV2ProductIntroScreen$lambda$2 = SippV2ProductIntroScreen$lambda$2(collectAsState);
                if (SippV2ProductIntroScreen$lambda$2 == null) {
                    startRestartGroup.startReplaceGroup(1480111696);
                    startRestartGroup.endReplaceGroup();
                    composer2 = startRestartGroup;
                    z4 = z2;
                } else {
                    startRestartGroup.startReplaceGroup(1480111697);
                    ComposerKt.sourceInformation(startRestartGroup, "*57@2077L450");
                    z4 = z2;
                    composer2 = startRestartGroup;
                    ProductIntroScreenKt.ProductIntroScreen(SippV2ProductIntroScreen$lambda$2.getToolbarTitle(), SippV2ProductIntroScreen$lambda$2.getToolbarContactUsClick(), SippV2ProductIntroScreen$lambda$2.getInfoBarText(), SippV2ProductIntroScreen$lambda$2.getHeaderTitle(), SippV2ProductIntroScreen$lambda$2.getHeaderIllustration(), SippV2ProductIntroScreen$lambda$2.getSections(), SippV2ProductIntroScreen$lambda$2.getPrimaryCta(), SippV2ProductIntroScreen$lambda$2.getSecondaryCta(), SippV2ProductIntroScreen$lambda$2.getCtaHint(), z4, composer2, (i3 << 18) & 1879048192, 0);
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                flowCollector3 = flowCollector2;
                z3 = z4;
            } else {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                flowCollector3 = flowCollector2;
                appRouter3 = appRouter2;
                z3 = z2;
            }
            final ProductIntroViewModel<SippV2IntroIntent> productIntroViewModel3 = productIntroViewModel2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        Unit SippV2ProductIntroScreen$lambda$5;
                        SippV2ProductIntroScreen$lambda$5 = SippV2IntroScreenKt.SippV2ProductIntroScreen$lambda$5(FlowCollector.this, productIntroViewModel3, appRouter3, z3, i, i2, (Composer) obj3, ((Integer) obj4).intValue());
                        return SippV2ProductIntroScreen$lambda$5;
                    }
                });
                return;
            }
            return;
        }
        z2 = z;
        if (!startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        final ProductIntroViewModel productIntroViewModel32 = productIntroViewModel2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void ProductIntroScreen_Preview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-1250397751);
        ComposerKt.sourceInformation(startRestartGroup, "C(ProductIntroScreen_Preview)75@2667L1665:SippV2IntroScreen.kt#3t9w6j");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1250397751, i, -1, "com.moneyfarm.sections.productintrov3.sippv2.ProductIntroScreen_Preview (SippV2IntroScreen.kt:74)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$SippV2IntroScreenKt.INSTANCE.getLambda$924122317$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductIntroScreen_Preview$lambda$6;
                    ProductIntroScreen_Preview$lambda$6 = SippV2IntroScreenKt.ProductIntroScreen_Preview$lambda$6(i, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductIntroScreen_Preview$lambda$6;
                }
            });
        }
    }

    private static final ProductIntroState SippV2ProductIntroScreen$lambda$2(State<ProductIntroState> state) {
        return state.getValue();
    }
}
