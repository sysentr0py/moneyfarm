package com.moneyfarm.sections.pension.landing;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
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
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import com.google.firebase.perf.util.Constants;
import com.moneyfarm.R;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.StepChoiceKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.screens.BaseAddPensionComposablesKt;
import com.moneyfarm.sections.pension.landing.CreatePensionLandingIntent;
import com.moneyfarm.sections.pension.landing.CreatePensionLandingState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: CreatePensionLandingScreen.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a(\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"CreatePensionLanding", "", "viewModel", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingViewModel;", "onContactUs", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "DisabledComposable", Constants.ENABLE_DISABLE, "", "content", "Landroidx/compose/runtime/Composable;", "(ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "CreatePensionLandingPreview", "(Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "currentState", "Lcom/moneyfarm/sections/pension/landing/CreatePensionLandingState;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class CreatePensionLandingScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$22(CreatePensionLandingViewModel createPensionLandingViewModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        CreatePensionLanding(createPensionLandingViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLandingPreview$lambda$25(int i, Composer composer, int i2) {
        CreatePensionLandingPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisabledComposable$lambda$24(boolean z, Function2 function2, int i, Composer composer, int i2) {
        DisabledComposable(z, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if ((r36 & 1) != 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void CreatePensionLanding(CreatePensionLandingViewModel createPensionLandingViewModel, final Function0<Unit> onContactUs, Composer composer, final int i, final int i2) {
        final CreatePensionLandingViewModel createPensionLandingViewModel2;
        int i3;
        Composer composer2;
        final CreatePensionLandingViewModel createPensionLandingViewModel3;
        int i4;
        Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
        Composer startRestartGroup = composer.startRestartGroup(-433627217);
        ComposerKt.sourceInformation(startRestartGroup, "C(CreatePensionLanding)N(viewModel,onContactUs)50@2224L7,51@2265L7,52@2334L16,53@2371L23,54@2440L7,56@2474L109,56@2453L130,62@2620L162,62@2589L193,69@2817L653,89@3478L4767,68@2788L5457:CreatePensionLandingScreen.kt#5kgjic");
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                createPensionLandingViewModel2 = createPensionLandingViewModel;
                if (startRestartGroup.changedInstance(createPensionLandingViewModel2)) {
                    i4 = 4;
                    i3 = i4 | i;
                }
            } else {
                createPensionLandingViewModel2 = createPensionLandingViewModel;
            }
            i4 = 2;
            i3 = i4 | i;
        } else {
            createPensionLandingViewModel2 = createPensionLandingViewModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onContactUs) ? 32 : 16;
        }
        if (startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            startRestartGroup.startDefaults();
            ComposerKt.sourceInformation(startRestartGroup, "49@2153L15");
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    startRestartGroup.startReplaceableGroup(-1614864554);
                    ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(startRestartGroup, LocalViewModelStoreOwner.$stable);
                    if (current == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                    }
                    CreationExtras defaultExtras = CreationExtrasExtKt.defaultExtras(current);
                    Scope currentKoinScope = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                    startRestartGroup.startReplaceableGroup(-924953623);
                    ViewModel resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CreatePensionLandingViewModel.class), current.getViewModelStore(), null, defaultExtras, null, currentKoinScope, null);
                    startRestartGroup.endReplaceableGroup();
                    startRestartGroup.endReplaceableGroup();
                    createPensionLandingViewModel2 = (CreatePensionLandingViewModel) resolveViewModel;
                    i3 &= -15;
                }
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-433627217, i3, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding (CreatePensionLandingScreen.kt:49)");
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
                ComponentActivity componentActivity = (ComponentActivity) consume2;
                final State collectAsState = SnapshotStateKt.collectAsState(createPensionLandingViewModel2.getState(), null, startRestartGroup, 0, 1);
                startRestartGroup.startReplaceableGroup(-1168520582);
                Scope currentKoinScope2 = KoinApplicationKt.currentKoinScope(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(855682618);
                boolean changed = startRestartGroup.changed((Object) null) | startRestartGroup.changed(currentKoinScope2);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = Scope.get$default(currentKoinScope2, Reflection.getOrCreateKotlinClass(AppRouter.class), null, null, 4, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                startRestartGroup.endReplaceableGroup();
                startRestartGroup.endReplaceableGroup();
                AppRouter appRouter = (AppRouter) rememberedValue;
                ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume3 = startRestartGroup.consume(localLifecycleOwner);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) consume3;
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -103914884, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
                boolean changedInstance = startRestartGroup.changedInstance(createPensionLandingViewModel2) | startRestartGroup.changedInstance(appRouter) | startRestartGroup.changedInstance(componentActivity);
                CreatePensionLandingScreenKt$CreatePensionLanding$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new CreatePensionLandingScreenKt$CreatePensionLanding$1$1(createPensionLandingViewModel2, appRouter, componentActivity, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -103910159, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
                boolean changedInstance2 = startRestartGroup.changedInstance(lifecycleOwner) | startRestartGroup.changedInstance(createPensionLandingViewModel2);
                CreatePensionLandingScreenKt$CreatePensionLanding$2$1 rememberedValue3 = startRestartGroup.rememberedValue();
                if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new CreatePensionLandingScreenKt$CreatePensionLanding$2$1(lifecycleOwner, createPensionLandingViewModel2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                EffectsKt.LaunchedEffect(lifecycleOwner, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, startRestartGroup, 0);
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(337465710, true, new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CreatePensionLanding$lambda$6;
                        CreatePensionLanding$lambda$6 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$6(SmithersContext.this, onContactUs, (Composer) obj, ((Integer) obj2).intValue());
                        return CreatePensionLanding$lambda$6;
                    }
                }, startRestartGroup, 54);
                ComposableLambda rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2065822489, true, new Function3() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit CreatePensionLanding$lambda$21;
                        CreatePensionLanding$lambda$21 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21(State.this, smithersContext, createPensionLandingViewModel2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return CreatePensionLanding$lambda$21;
                    }
                }, startRestartGroup, 54);
                composer2 = startRestartGroup;
                createPensionLandingViewModel3 = createPensionLandingViewModel2;
                MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, rememberComposableLambda, null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, rememberComposableLambda2, composer2, 3072, 100663296, 262135);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                startRestartGroup.skipToGroupEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
            createPensionLandingViewModel3 = createPensionLandingViewModel2;
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CreatePensionLanding$lambda$22;
                    CreatePensionLanding$lambda$22 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$22(CreatePensionLandingViewModel.this, onContactUs, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return CreatePensionLanding$lambda$22;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$6(final SmithersContext smithersContext, final Function0 function0, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@2866L147,78@3137L309,70@2831L629:CreatePensionLandingScreen.kt#5kgjic");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(337465710, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding.<anonymous> (CreatePensionLandingScreen.kt:70)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(174859493, true, new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CreatePensionLanding$lambda$6$lambda$3;
                    CreatePensionLanding$lambda$6$lambda$3 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$6$lambda$3(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return CreatePensionLanding$lambda$6$lambda$3;
                }
            }, composer, 54), null, null, false, ComposableSingletons$CreatePensionLandingScreenKt.INSTANCE.m20048getLambda$1572471711$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(1862545816, true, new Function3() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit CreatePensionLanding$lambda$6$lambda$5;
                    CreatePensionLanding$lambda$6$lambda$5 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$6$lambda$5(Function0.this, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return CreatePensionLanding$lambda$6$lambda$5;
                }
            }, composer, 54), null, composer, 224262, 70);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$6$lambda$3(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C72@2888L107:CreatePensionLandingScreen.kt#5kgjic");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(174859493, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding.<anonymous>.<anonymous> (CreatePensionLandingScreen.kt:72)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14782getPensionTransferLandingTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$6$lambda$5(Function0 function0, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C79@3193L235,79@3159L269:CreatePensionLandingScreen.kt#5kgjic");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1862545816, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding.<anonymous>.<anonymous> (CreatePensionLandingScreen.kt:79)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(1216940340, true, new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CreatePensionLanding$lambda$6$lambda$5$lambda$4;
                    CreatePensionLanding$lambda$6$lambda$5$lambda$4 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$6$lambda$5$lambda$4(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return CreatePensionLanding$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$6$lambda$5$lambda$4(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C80@3219L187:CreatePensionLandingScreen.kt#5kgjic");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1216940340, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding.<anonymous>.<anonymous>.<anonymous> (CreatePensionLandingScreen.kt:80)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$21(State state, final SmithersContext smithersContext, final CreatePensionLandingViewModel createPensionLandingViewModel, PaddingValues it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):CreatePensionLandingScreen.kt#5kgjic");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2065822489, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding.<anonymous> (CreatePensionLandingScreen.kt:90)");
            }
            final CreatePensionLandingState CreatePensionLanding$lambda$0 = CreatePensionLanding$lambda$0(state);
            if (Intrinsics.areEqual(CreatePensionLanding$lambda$0, CreatePensionLandingState.Loading.INSTANCE)) {
                composer.startReplaceGroup(-980518186);
                ComposerKt.sourceInformation(composer, "91@3571L15");
                BaseAddPensionComposablesKt.LoadingScreen(null, composer, 0, 1);
                composer.endReplaceGroup();
            } else if (CreatePensionLanding$lambda$0 instanceof CreatePensionLandingState.Content) {
                composer.startReplaceGroup(-331109854);
                ComposerKt.sourceInformation(composer, "94@3658L3673");
                Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1221padding3ABfNKs);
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
                Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1269830230, "C95@3734L10,98@3912L10,99@3974L6,96@3765L256,101@4042L10,104@4204L122,102@4073L972,121@5066L10,126@5463L127,122@5097L515,130@5633L10,135@6042L119,131@5664L519,139@6204L10,142@6392L10,143@6454L6,140@6235L266,145@6522L10,146@6615L698,146@6553L760:CreatePensionLandingScreen.kt#5kgjic");
                SpacersKt.Spacer16(composer, 0);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14773getPensionTransferLandingHeaderTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH4(), composer, 0, 0, 65530);
                SpacersKt.Spacer32(composer, 0);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Modifier.Companion companion = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1564971336, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(createPensionLandingViewModel);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit CreatePensionLanding$lambda$21$lambda$17$lambda$8$lambda$7;
                            CreatePensionLanding$lambda$21$lambda$17$lambda$8$lambda$7 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21$lambda$17$lambda$8$lambda$7(CreatePensionLandingViewModel.this);
                            return CreatePensionLanding$lambda$21$lambda$17$lambda$8$lambda$7;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier m687clickableoSLSa3U$default = ClickableKt.m687clickableoSLSa3U$default(companion, false, null, null, null, (Function0) rememberedValue, 15, null);
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, m687clickableoSLSa3U$default);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor2);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl2 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                    m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                    m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
                }
                Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -731063719, "C110@4539L10,111@4605L6,108@4375L281,113@4681L9,117@4909L6,114@4715L308:CreatePensionLandingScreen.kt#5kgjic");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14779getPensionTransferLandingSectionTransferTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65530);
                SpacersKt.Spacer4(composer, 0);
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM()), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12588getStrong0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                SpacersKt.Spacer16(composer, 0);
                Illustration.Drawable m11291boximpl = Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.ic_pension_find_check_transfer));
                String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14778getPensionTransferLandingSectionTransferFctTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14777getPensionTransferLandingSectionTransferFctDescriptionJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, -1564931043, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
                boolean changedInstance2 = composer.changedInstance(createPensionLandingViewModel);
                Object rememberedValue2 = composer.rememberedValue();
                if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit CreatePensionLanding$lambda$21$lambda$17$lambda$11$lambda$10;
                            CreatePensionLanding$lambda$21$lambda$17$lambda$11$lambda$10 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21$lambda$17$lambda$11$lambda$10(CreatePensionLandingViewModel.this);
                            return CreatePensionLanding$lambda$21$lambda$17$lambda$11$lambda$10;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                StepChoiceKt.StepChoice(null, m11291boximpl, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, null, null, (Function0) rememberedValue2, composer, 0, 113);
                SpacersKt.Spacer12(composer, 0);
                Illustration.Drawable m11291boximpl2 = Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.ic_pension_transfer_only));
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14781x5b88780b(), new MfSParam[0]);
                String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14780x5ebb97ef(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, -1564912523, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
                boolean changedInstance3 = composer.changedInstance(createPensionLandingViewModel);
                Object rememberedValue3 = composer.rememberedValue();
                if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit CreatePensionLanding$lambda$21$lambda$17$lambda$13$lambda$12;
                            CreatePensionLanding$lambda$21$lambda$17$lambda$13$lambda$12 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21$lambda$17$lambda$13$lambda$12(CreatePensionLandingViewModel.this);
                            return CreatePensionLanding$lambda$21$lambda$17$lambda$13$lambda$12;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                StepChoiceKt.StepChoice(null, m11291boximpl2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, null, null, null, (Function0) rememberedValue3, composer, 0, 113);
                SpacersKt.Spacer32(composer, 0);
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14776getPensionTransferLandingSectionPortfolioTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getH6(), composer, 0, 0, 65530);
                SpacersKt.Spacer16(composer, 0);
                DisabledComposable(!((CreatePensionLandingState.Content) CreatePensionLanding$lambda$0).getHasActiveSippPortfolio(), ComposableLambdaKt.rememberComposableLambda(-21154699, true, new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CreatePensionLanding$lambda$21$lambda$17$lambda$16;
                        CreatePensionLanding$lambda$21$lambda$17$lambda$16 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21$lambda$17$lambda$16(SmithersContext.this, CreatePensionLanding$lambda$0, createPensionLandingViewModel, (Composer) obj, ((Integer) obj2).intValue());
                        return CreatePensionLanding$lambda$21$lambda$17$lambda$16;
                    }
                }, composer, 54), composer, 48);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                if (!Intrinsics.areEqual(CreatePensionLanding$lambda$0, CreatePensionLandingState.Error.INSTANCE)) {
                    composer.startReplaceGroup(-980516106);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(-327474856);
                ComposerKt.sourceInformation(composer, "162@7412L803");
                Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor3);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl3 = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1085124575, "C173@8058L117,166@7568L629:CreatePensionLandingScreen.kt#5kgjic");
                Modifier m1221padding3ABfNKs2 = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                String mo10998smithersCeaDx_A5 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A6 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A7 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(composer, 657747810, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
                boolean changedInstance4 = composer.changedInstance(createPensionLandingViewModel);
                Object rememberedValue4 = composer.rememberedValue();
                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit CreatePensionLanding$lambda$21$lambda$20$lambda$19$lambda$18;
                            CreatePensionLanding$lambda$21$lambda$20$lambda$19$lambda$18 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21$lambda$20$lambda$19$lambda$18(CreatePensionLandingViewModel.this);
                            return CreatePensionLanding$lambda$21$lambda$20$lambda$19$lambda$18;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A5, mo10998smithersCeaDx_A6, mo10998smithersCeaDx_A7, (Function0) rememberedValue4, 1, null), m1221padding3ABfNKs2, 0, composer, EmptyStateData.Error.$stable, 4);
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
    public static final Unit CreatePensionLanding$lambda$21$lambda$17$lambda$8$lambda$7(CreatePensionLandingViewModel createPensionLandingViewModel) {
        createPensionLandingViewModel.onIntent(CreatePensionLandingIntent.OpenPensionServices.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$21$lambda$17$lambda$11$lambda$10(CreatePensionLandingViewModel createPensionLandingViewModel) {
        createPensionLandingViewModel.onIntent(CreatePensionLandingIntent.OpenFindCheckAndTransfer.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$21$lambda$17$lambda$13$lambda$12(CreatePensionLandingViewModel createPensionLandingViewModel) {
        createPensionLandingViewModel.onIntent(CreatePensionLandingIntent.OpenTransferOnly.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$21$lambda$17$lambda$16(SmithersContext smithersContext, final CreatePensionLandingState createPensionLandingState, final CreatePensionLandingViewModel createPensionLandingViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C151@7033L232,147@6641L650:CreatePensionLandingScreen.kt#5kgjic");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-21154699, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLanding.<anonymous>.<anonymous>.<anonymous> (CreatePensionLandingScreen.kt:147)");
            }
            Illustration.Drawable m11291boximpl = Illustration.Drawable.m11291boximpl(Illustration.Drawable.m11292constructorimpl(R.drawable.product_illustration_pension_small));
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14775getPensionTransferLandingSectionPortfolioStartTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14774x7f3a1f7(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1145184349, "CC(remember):CreatePensionLandingScreen.kt#9igjgp");
            boolean changed = composer.changed(createPensionLandingState) | composer.changedInstance(createPensionLandingViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CreatePensionLanding$lambda$21$lambda$17$lambda$16$lambda$15$lambda$14;
                        CreatePensionLanding$lambda$21$lambda$17$lambda$16$lambda$15$lambda$14 = CreatePensionLandingScreenKt.CreatePensionLanding$lambda$21$lambda$17$lambda$16$lambda$15$lambda$14(CreatePensionLandingState.this, createPensionLandingViewModel);
                        return CreatePensionLanding$lambda$21$lambda$17$lambda$16$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            StepChoiceKt.StepChoice(null, m11291boximpl, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, null, null, (Function0) rememberedValue, composer, 0, 113);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$21$lambda$17$lambda$16$lambda$15$lambda$14(CreatePensionLandingState createPensionLandingState, CreatePensionLandingViewModel createPensionLandingViewModel) {
        if (!((CreatePensionLandingState.Content) createPensionLandingState).getHasActiveSippPortfolio()) {
            createPensionLandingViewModel.onIntent(CreatePensionLandingIntent.OpenCreateSipp.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreatePensionLanding$lambda$21$lambda$20$lambda$19$lambda$18(CreatePensionLandingViewModel createPensionLandingViewModel) {
        createPensionLandingViewModel.onIntent(CreatePensionLandingIntent.OpenCreateSipp.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final void DisabledComposable(final boolean z, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1317195089);
        ComposerKt.sourceInformation(startRestartGroup, "C(DisabledComposable)N(isEnabled,content)185@8343L112:CreatePensionLandingScreen.kt#5kgjic");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(content) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1317195089, i2, -1, "com.moneyfarm.sections.pension.landing.DisabledComposable (CreatePensionLandingScreen.kt:184)");
            }
            Modifier alpha = AlphaKt.alpha(Modifier.INSTANCE, z ? 1.0f : 0.3f);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, alpha);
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
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1108930821, "C189@8440L9:CreatePensionLandingScreen.kt#5kgjic");
            content.invoke(startRestartGroup, Integer.valueOf((i2 >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit DisabledComposable$lambda$24;
                    DisabledComposable$lambda$24 = CreatePensionLandingScreenKt.DisabledComposable$lambda$24(z, content, i, (Composer) obj, ((Integer) obj2).intValue());
                    return DisabledComposable$lambda$24;
                }
            });
        }
    }

    public static final void CreatePensionLandingPreview(Composer composer, final int i) {
        Composer startRestartGroup = composer.startRestartGroup(-101016174);
        ComposerKt.sourceInformation(startRestartGroup, "C(CreatePensionLandingPreview)196@8520L94:CreatePensionLandingScreen.kt#5kgjic");
        if (!startRestartGroup.shouldExecute(i != 0, i & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-101016174, i, -1, "com.moneyfarm.sections.pension.landing.CreatePensionLandingPreview (CreatePensionLandingScreen.kt:195)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableSingletons$CreatePensionLandingScreenKt.INSTANCE.m20050getLambda$191756650$app_playStoreRelease(), startRestartGroup, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.landing.CreatePensionLandingScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CreatePensionLandingPreview$lambda$25;
                    CreatePensionLandingPreview$lambda$25 = CreatePensionLandingScreenKt.CreatePensionLandingPreview$lambda$25(i, (Composer) obj, ((Integer) obj2).intValue());
                    return CreatePensionLandingPreview$lambda$25;
                }
            });
        }
    }

    private static final CreatePensionLandingState CreatePensionLanding$lambda$0(State<? extends CreatePensionLandingState> state) {
        return state.getValue();
    }
}
