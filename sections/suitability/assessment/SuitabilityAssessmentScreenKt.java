package com.moneyfarm.sections.suitability.assessment;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.pension.add.screens.BaseAddPensionComposablesKt;
import com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentIntent;
import com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* compiled from: SuitabilityAssessmentScreen.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032!\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"SuitabilityAssessmentScreen", "", "state", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;", "onIntent", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentIntent;", "Lkotlin/ParameterName;", "name", "intent", "(Lcom/moneyfarm/sections/suitability/assessment/SuitabilityAssessmentState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SuitabilityAssessmentScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$10(SuitabilityAssessmentState suitabilityAssessmentState, Function1 function1, int i, Composer composer, int i2) {
        SuitabilityAssessmentScreen(suitabilityAssessmentState, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SuitabilityAssessmentScreen(final SuitabilityAssessmentState state, final Function1<? super SuitabilityAssessmentIntent, Unit> onIntent, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onIntent, "onIntent");
        Composer startRestartGroup = composer.startRestartGroup(-351653169);
        ComposerKt.sourceInformation(startRestartGroup, "C(SuitabilityAssessmentScreen)N(state,onIntent)28@1234L7,29@1275L7,30@1324L23,33@1382L547,50@1937L1589,32@1353L2173:SuitabilityAssessmentScreen.kt#ljk1w2");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(state) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onIntent) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-351653169, i2, -1, "com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreen (SuitabilityAssessmentScreen.kt:27)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ProvidableCompositionLocal<Activity> localActivity = LocalActivityKt.getLocalActivity();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume2 = startRestartGroup.consume(localActivity);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Intrinsics.checkNotNull(consume2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            final ComponentActivity componentActivity = (ComponentActivity) consume2;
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
            composer2 = startRestartGroup;
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(509640206, true, new Function2() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SuitabilityAssessmentScreen$lambda$3;
                    SuitabilityAssessmentScreen$lambda$3 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$3(SmithersContext.this, componentActivity, (Composer) obj, ((Integer) obj2).intValue());
                    return SuitabilityAssessmentScreen$lambda$3;
                }
            }, startRestartGroup, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-523318265, true, new Function3() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit SuitabilityAssessmentScreen$lambda$9;
                    SuitabilityAssessmentScreen$lambda$9 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$9(SuitabilityAssessmentState.this, componentActivity, appRouter, smithersContext, onIntent, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return SuitabilityAssessmentScreen$lambda$9;
                }
            }, startRestartGroup, 54), composer2, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SuitabilityAssessmentScreen$lambda$10;
                    SuitabilityAssessmentScreen$lambda$10 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$10(SuitabilityAssessmentState.this, onIntent, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SuitabilityAssessmentScreen$lambda$10;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$3(final SmithersContext smithersContext, final ComponentActivity componentActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C35@1431L129,39@1636L269,34@1396L523:SuitabilityAssessmentScreen.kt#ljk1w2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(509640206, i, -1, "com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreen.<anonymous> (SuitabilityAssessmentScreen.kt:34)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-319629563, true, new Function2() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SuitabilityAssessmentScreen$lambda$3$lambda$0;
                    SuitabilityAssessmentScreen$lambda$3$lambda$0 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$3$lambda$0(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return SuitabilityAssessmentScreen$lambda$3$lambda$0;
                }
            }, composer, 54), null, null, true, ComposableLambdaKt.rememberComposableLambda(423187585, true, new Function2() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SuitabilityAssessmentScreen$lambda$3$lambda$2;
                    SuitabilityAssessmentScreen$lambda$3$lambda$2 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$3$lambda$2(ComponentActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return SuitabilityAssessmentScreen$lambda$3$lambda$2;
                }
            }, composer, 54), null, null, composer, 27654, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$3$lambda$0(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1453L89:SuitabilityAssessmentScreen.kt#ljk1w2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-319629563, i, -1, "com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreen.<anonymous>.<anonymous> (SuitabilityAssessmentScreen.kt:36)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13815xb5a95cd6(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$3$lambda$2(ComponentActivity componentActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1679L16,40@1658L229:SuitabilityAssessmentScreen.kt#ljk1w2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(423187585, i, -1, "com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreen.<anonymous>.<anonymous> (SuitabilityAssessmentScreen.kt:40)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1338622543, "CC(remember):SuitabilityAssessmentScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(componentActivity);
            SuitabilityAssessmentScreenKt$SuitabilityAssessmentScreen$1$2$1$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new SuitabilityAssessmentScreenKt$SuitabilityAssessmentScreen$1$2$1$1(componentActivity);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) ((KFunction) rememberedValue), null, false, null, ComposableSingletons$SuitabilityAssessmentScreenKt.INSTANCE.getLambda$54003557$app_playStoreRelease(), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$9(SuitabilityAssessmentState suitabilityAssessmentState, final ComponentActivity componentActivity, final AppRouter appRouter, SmithersContext smithersContext, final Function1 function1, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding):SuitabilityAssessmentScreen.kt#ljk1w2");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-523318265, i2, -1, "com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreen.<anonymous> (SuitabilityAssessmentScreen.kt:51)");
            }
            if (Intrinsics.areEqual(suitabilityAssessmentState, SuitabilityAssessmentState.Loading.INSTANCE)) {
                composer.startReplaceGroup(556939411);
                ComposerKt.sourceInformation(composer, "53@2041L40");
                BaseAddPensionComposablesKt.LoadingScreen(PaddingKt.padding(Modifier.INSTANCE, padding), composer, 0, 0);
                composer.endReplaceGroup();
            } else if (suitabilityAssessmentState instanceof SuitabilityAssessmentState.ShowWebView) {
                composer.startReplaceGroup(557082104);
                ComposerKt.sourceInformation(composer, "64@2486L137,57@2172L451");
                SuitabilityAssessmentState.ShowWebView showWebView = (SuitabilityAssessmentState.ShowWebView) suitabilityAssessmentState;
                String url = showWebView.getUrl();
                String token = showWebView.getToken();
                String payload = showWebView.getPayload();
                long expireAt = showWebView.getExpireAt();
                Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
                String closeUrl = showWebView.getCloseUrl();
                ComposerKt.sourceInformationMarkerStart(composer, -397661328, "CC(remember):SuitabilityAssessmentScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(componentActivity) | composer.changedInstance(appRouter);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit SuitabilityAssessmentScreen$lambda$9$lambda$5$lambda$4;
                            SuitabilityAssessmentScreen$lambda$9$lambda$5$lambda$4 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$9$lambda$5$lambda$4(ComponentActivity.this, appRouter);
                            return SuitabilityAssessmentScreen$lambda$9$lambda$5$lambda$4;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AuthenticatedWebViewKt.AuthenticatedWebView(url, token, payload, expireAt, padding2, closeUrl, (Function0) rememberedValue, composer, 0, 0);
                composer.endReplaceGroup();
            } else {
                if (!(suitabilityAssessmentState instanceof SuitabilityAssessmentState.Error)) {
                    composer.startReplaceGroup(-397676799);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(557624263);
                ComposerKt.sourceInformation(composer, "71@2708L788");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
                Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 2124682288, "C82@3354L102,75@2864L614:SuitabilityAssessmentScreen.kt#ljk1w2");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, 899837299, "CC(remember):SuitabilityAssessmentScreen.kt#9igjgp");
                boolean changed = composer.changed(function1);
                Object rememberedValue2 = composer.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.suitability.assessment.SuitabilityAssessmentScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit SuitabilityAssessmentScreen$lambda$9$lambda$8$lambda$7$lambda$6;
                            SuitabilityAssessmentScreen$lambda$9$lambda$8$lambda$7$lambda$6 = SuitabilityAssessmentScreenKt.SuitabilityAssessmentScreen$lambda$9$lambda$8$lambda$7$lambda$6(Function1.this);
                            return SuitabilityAssessmentScreen$lambda$9$lambda$8$lambda$7$lambda$6;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, (Function0) rememberedValue2, 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Error.$stable, 4);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$9$lambda$5$lambda$4(ComponentActivity componentActivity, AppRouter appRouter) {
        componentActivity.finish();
        AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToDashboard(null, 1, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SuitabilityAssessmentScreen$lambda$9$lambda$8$lambda$7$lambda$6(Function1 function1) {
        function1.invoke(SuitabilityAssessmentIntent.TryAgain.INSTANCE);
        return Unit.INSTANCE;
    }
}
