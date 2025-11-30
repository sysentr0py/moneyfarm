package com.moneyfarm.sections.pension.add;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.IconKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.composeext.navigation.NavBackButtonKt;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.LinkSimpleKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.pension.add.AddPensionIntent;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.moneyfarm.sections.pension.add.screens.BaseAddPensionComposablesKt;
import com.moneyfarm.sections.pension.add.screens.EmployerCurrentlyContributingScreenKt;
import com.moneyfarm.sections.pension.add.screens.EmployerIndustryScreenKt;
import com.moneyfarm.sections.pension.add.screens.EmployerLocationScreensKt;
import com.moneyfarm.sections.pension.add.screens.EmployerNameScreenKt;
import com.moneyfarm.sections.pension.add.screens.EmploymentTimeScreenKt;
import com.moneyfarm.sections.pension.add.screens.MoreInfoNeededScreenKt;
import com.moneyfarm.sections.pension.add.screens.PensionOldProviderScreenKt;
import com.moneyfarm.sections.pension.add.screens.PensionProviderEstimatedValueScreenKt;
import com.moneyfarm.sections.pension.add.screens.PensionProviderManualScreenKt;
import com.moneyfarm.sections.pension.add.screens.PensionProviderPolicyNumberScreenKt;
import com.moneyfarm.sections.pension.add.screens.PensionProviderSelectScreenKt;
import com.moneyfarm.sections.pension.add.screens.ReviewScreenKt;
import com.moneyfarm.sections.pension.add.screens.TransferInProgressScreenKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AddPensionScreen.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\u001aN\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f²\u0006\u0016\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002"}, d2 = {"AddPensionScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "onContactUs", "Lkotlin/Function0;", "onReviewPageReached", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "shouldCloseParent", "(Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "currentState", "Lkotlin/Pair;", "Lcom/moneyfarm/sections/pension/add/AddPensionState;", "Lcom/moneyfarm/sections/pension/add/NavigationDirection;", "canGoBack", "canDismissBottomSheet", "title", ""}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AddPensionScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$38(AddPensionViewModel addPensionViewModel, AppRouter appRouter, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        AddPensionScreen(addPensionViewModel, appRouter, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AddPensionScreen(final AddPensionViewModel viewModel, final AppRouter appRouter, final Function0<Unit> onContactUs, final Function1<? super Boolean, Unit> onReviewPageReached, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
        Intrinsics.checkNotNullParameter(onReviewPageReached, "onReviewPageReached");
        Composer startRestartGroup = composer.startRestartGroup(-1151882618);
        ComposerKt.sourceInformation(startRestartGroup, "C(AddPensionScreen)N(viewModel,appRouter,onContactUs,onReviewPageReached)59@3120L7,60@3161L7,61@3230L16,62@3268L34,63@3336L33,64@3387L98,66@3503L65,66@3491L77,74@3692L25,74@3719L10672,74@3671L10720:AddPensionScreen.kt#1fgt3a");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(appRouter) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onContactUs) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(onReviewPageReached) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1151882618, i2, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen (AddPensionScreen.kt:58)");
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
            final State collectAsState = SnapshotStateKt.collectAsState(viewModel.getState(), null, startRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1142377640, "CC(remember):AddPensionScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1142379815, "CC(remember):AddPensionScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1142381512, "CC(remember):AddPensionScreen.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14697getPensionTransferFindCheckTransferPageTitleJxLJQgU(), new MfSParam[0]), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1142385191, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddPensionScreen$lambda$11$lambda$10;
                        AddPensionScreen$lambda$11$lambda$10 = AddPensionScreenKt.AddPensionScreen$lambda$11$lambda$10(AddPensionViewModel.this);
                        return AddPensionScreen$lambda$11$lambda$10;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) rememberedValue4, startRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1142391199, "CC(remember):AddPensionScreen.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean AddPensionScreen$lambda$5;
                        AddPensionScreen$lambda$5 = AddPensionScreenKt.AddPensionScreen$lambda$5(MutableState.this);
                        return Boolean.valueOf(AddPensionScreen$lambda$5);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1287281230, true, new Function4() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit AddPensionScreen$lambda$37;
                    AddPensionScreen$lambda$37 = AddPensionScreenKt.AddPensionScreen$lambda$37(MutableState.this, mutableState, onContactUs, smithersContext, collectAsState, viewModel, onReviewPageReached, componentActivity, appRouter, mutableState2, (Function2) obj, (Function1) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return AddPensionScreen$lambda$37;
                }
            }, startRestartGroup, 54);
            composer2 = startRestartGroup;
            BottomSheetContentKt.BottomSheetContainer((Function0) rememberedValue5, null, null, rememberComposableLambda, composer2, 3078, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddPensionScreen$lambda$38;
                    AddPensionScreen$lambda$38 = AddPensionScreenKt.AddPensionScreen$lambda$38(AddPensionViewModel.this, appRouter, onContactUs, onReviewPageReached, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AddPensionScreen$lambda$38;
                }
            });
        }
    }

    private static final boolean AddPensionScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AddPensionScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddPensionScreen$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddPensionScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AddPensionScreen$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$11$lambda$10(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.NavigateBack.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37(final MutableState mutableState, final MutableState mutableState2, final Function0 function0, final SmithersContext smithersContext, final State state, final AddPensionViewModel addPensionViewModel, final Function1 function1, final ComponentActivity componentActivity, final AppRouter appRouter, final MutableState mutableState3, final Function2 showBottomSheet, final Function1 hideBottomSheet, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        ComposerKt.sourceInformation(composer, "CN(showBottomSheet,hideBottomSheet)76@3798L1091,104@4900L9485,75@3765L10620:AddPensionScreen.kt#1fgt3a");
        if ((i & 6) == 0) {
            i2 = i | (composer.changedInstance(showBottomSheet) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composer.changedInstance(hideBottomSheet) ? 32 : 16;
        }
        if (!composer.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1287281230, i2, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous> (AddPensionScreen.kt:75)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(1686922195, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddPensionScreen$lambda$37$lambda$19;
                    AddPensionScreen$lambda$37$lambda$19 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$19(MutableState.this, mutableState2, function0, smithersContext, (Composer) obj, ((Integer) obj2).intValue());
                    return AddPensionScreen$lambda$37$lambda$19;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-189636742, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AddPensionScreen$lambda$37$lambda$36;
                    AddPensionScreen$lambda$37$lambda$36 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$36(State.this, smithersContext, showBottomSheet, hideBottomSheet, addPensionViewModel, function1, componentActivity, appRouter, mutableState2, mutableState, mutableState3, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AddPensionScreen$lambda$37$lambda$36;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$19(final MutableState mutableState, final MutableState mutableState2, final Function0 function0, final SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3855L59,82@3999L489,94@4520L337,77@3816L1059:AddPensionScreen.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1686922195, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous> (AddPensionScreen.kt:77)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(826816316, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddPensionScreen$lambda$37$lambda$19$lambda$14;
                    AddPensionScreen$lambda$37$lambda$19$lambda$14 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$19$lambda$14(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AddPensionScreen$lambda$37$lambda$19$lambda$14;
                }
            }, composer, 54), null, null, false, ComposableLambdaKt.rememberComposableLambda(921120576, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddPensionScreen$lambda$37$lambda$19$lambda$16;
                    AddPensionScreen$lambda$37$lambda$19$lambda$16 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$19$lambda$16(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AddPensionScreen$lambda$37$lambda$19$lambda$16;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(-1722951447, true, new Function3() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit AddPensionScreen$lambda$37$lambda$19$lambda$18;
                    AddPensionScreen$lambda$37$lambda$19$lambda$18 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$19$lambda$18(Function0.this, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return AddPensionScreen$lambda$37$lambda$19$lambda$18;
                }
            }, composer, 54), null, composer, 224262, 70);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$19$lambda$14(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3881L11:AddPensionScreen.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(826816316, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous>.<anonymous> (AddPensionScreen.kt:79)");
            }
            TextKt.m2626Text4IGK_g(AddPensionScreen$lambda$8(mutableState), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$19$lambda$16(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C83@4039L427,83@4025L441:AddPensionScreen.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(921120576, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous>.<anonymous> (AddPensionScreen.kt:83)");
            }
            NavBackButtonKt.NavBackButton(null, ComposableLambdaKt.rememberComposableLambda(1336452080, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddPensionScreen$lambda$37$lambda$19$lambda$16$lambda$15;
                    AddPensionScreen$lambda$37$lambda$19$lambda$16$lambda$15 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$19$lambda$16$lambda$15(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AddPensionScreen$lambda$37$lambda$19$lambda$16$lambda$15;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$19$lambda$16$lambda$15(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:AddPensionScreen.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1336452080, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddPensionScreen.kt:84)");
            }
            if (AddPensionScreen$lambda$2(mutableState)) {
                composer.startReplaceGroup(-102871208);
                ComposerKt.sourceInformation(composer, "85@4118L26");
                NavBackButtonKt.NavBackButtonDefaultIcon(null, composer, 0, 1);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-102770706);
                ComposerKt.sourceInformation(composer, "88@4266L47,87@4214L196");
                IconKt.m2430Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_navigation_close, composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$19$lambda$18(Function0 function0, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C95@4580L255,95@4546L289:AddPensionScreen.kt#1fgt3a");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1722951447, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous>.<anonymous> (AddPensionScreen.kt:95)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1332554547, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AddPensionScreen$lambda$37$lambda$19$lambda$18$lambda$17;
                    AddPensionScreen$lambda$37$lambda$19$lambda$18$lambda$17 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$19$lambda$18$lambda$17(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return AddPensionScreen$lambda$37$lambda$19$lambda$18$lambda$17;
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$19$lambda$18$lambda$17(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@4610L199:AddPensionScreen.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1332554547, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddPensionScreen.kt:96)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$36(final State state, final SmithersContext smithersContext, final Function2 function2, final Function1 function1, final AddPensionViewModel addPensionViewModel, final Function1 function12, final ComponentActivity componentActivity, final AppRouter appRouter, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)105@4925L9450:AddPensionScreen.kt#1fgt3a");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-189636742, i2, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous> (AddPensionScreen.kt:105)");
            }
            Modifier padding2 = PaddingKt.padding(Modifier.INSTANCE, padding);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, padding2);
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
            ComposerKt.sourceInformationMarkerStart(composer, 335458775, "C112@5191L750,122@5992L8369,110@5089L9272:AddPensionScreen.kt#1fgt3a");
            Pair<AddPensionState, NavigationDirection> AddPensionScreen$lambda$0 = AddPensionScreen$lambda$0(state);
            ComposerKt.sourceInformationMarkerStart(composer, 1396289314, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changed = composer.changed(state);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        ContentTransform AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$21$lambda$20;
                        AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$21$lambda$20 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$21$lambda$20(State.this, (AnimatedContentTransitionScope) obj);
                        return AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AnimatedContentKt.AnimatedContent(AddPensionScreen$lambda$0, null, (Function1) rememberedValue, null, "", null, ComposableLambdaKt.rememberComposableLambda(1050481377, true, new Function4() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34;
                    AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34(SmithersContext.this, function2, function1, addPensionViewModel, function12, componentActivity, appRouter, mutableState, mutableState2, mutableState3, (AnimatedContentScope) obj, (Pair) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34;
                }
            }, composer, 54), composer, 1597440, 42);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$21$lambda$20(State state, AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        if (AddPensionScreen$lambda$0(state).getSecond() == NavigationDirection.Forward) {
            return AnimatedContentKt.togetherWith(AnimatedContentTransitionScope.m428slideIntoContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m441getLeftDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null), AnimatedContentTransitionScope.m429slideOutOfContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m441getLeftDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null));
        }
        return AnimatedContentKt.togetherWith(AnimatedContentTransitionScope.m428slideIntoContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m442getRightDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null), AnimatedContentTransitionScope.m429slideOutOfContainermOhB8PU$default(AnimatedContent, AnimatedContentTransitionScope.SlideDirection.INSTANCE.m442getRightDKzdypw(), AnimationSpecKt.tween$default(300, 0, null, 6, null), null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34(SmithersContext smithersContext, Function2 function2, Function1 function1, final AddPensionViewModel addPensionViewModel, Function1 function12, ComponentActivity componentActivity, AppRouter appRouter, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, AnimatedContentScope AnimatedContent, Pair targetState, Composer composer, int i) {
        String mo10998smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        ComposerKt.sourceInformation(composer, "CN(targetState):AddPensionScreen.kt#1fgt3a");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1050481377, i, -1, "com.moneyfarm.sections.pension.add.AddPensionScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddPensionScreen.kt:123)");
        }
        final AddPensionState addPensionState = (AddPensionState) targetState.getFirst();
        AddPensionScreen$lambda$3(mutableState, addPensionState.getCanGoBack());
        boolean z = addPensionState instanceof AddPensionState.Review;
        if (z) {
            mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14694getPensionTransferFindCheckTransferPageReviewTitle2JxLJQgU(), new MfSParam[0]);
        } else {
            mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14697getPensionTransferFindCheckTransferPageTitleJxLJQgU(), new MfSParam[0]);
        }
        mutableState2.setValue(mo10998smithersCeaDx_A);
        if (addPensionState instanceof AddPensionState.Loading) {
            composer.startReplaceGroup(195305808);
            ComposerKt.sourceInformation(composer, "131@6525L15");
            BaseAddPensionComposablesKt.LoadingScreen(null, composer, 0, 1);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.PensionProviderSelect) {
            composer.startReplaceGroup(1759608296);
            ComposerKt.sourceInformation(composer, "134@6640L321");
            PensionProviderSelectScreenKt.PensionProviderSelectScreen(function2, function1, addPensionViewModel, ((AddPensionState.PensionProviderSelect) addPensionState).getPension().getProvider(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.PensionProviderManual) {
            composer.startReplaceGroup(195322992);
            ComposerKt.sourceInformation(composer, "142@7057L175");
            PensionProviderManualScreenKt.PensionProviderManualScreen(addPensionViewModel, ((AddPensionState.PensionProviderManual) addPensionState).getPension().getProvider(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.PensionProviderPolicyNumber) {
            composer.startReplaceGroup(195331034);
            ComposerKt.sourceInformation(composer, "147@7308L185");
            PensionProviderPolicyNumberScreenKt.PensionProviderPolicyNumberScreen(addPensionViewModel, ((AddPensionState.PensionProviderPolicyNumber) addPensionState).getPension().getPolicyNumber(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.PensionEstimatedValue) {
            composer.startReplaceGroup(195339198);
            ComposerKt.sourceInformation(composer, "152@7563L189");
            PensionProviderEstimatedValueScreenKt.PensionProviderEstimatedValueScreen(addPensionViewModel, ((AddPensionState.PensionEstimatedValue) addPensionState).getPension().getEstimatedValue(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.PensionOldProvider) {
            composer.startReplaceGroup(195347378);
            ComposerKt.sourceInformation(composer, "157@7819L177");
            PensionOldProviderScreenKt.PensionOldProviderScreen(addPensionViewModel, ((AddPensionState.PensionOldProvider) addPensionState).getPension().isOldProvider(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.EmployerName) {
            composer.startReplaceGroup(195355060);
            ComposerKt.sourceInformation(composer, "162@8057L243");
            AddPensionState.EmployerName employerName = (AddPensionState.EmployerName) addPensionState;
            EmployerNameScreenKt.EmployerNameScreen(addPensionViewModel, employerName.getPension().getEmployerName(), employerName.getShowLinkUnknown(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.EmployerLocation) {
            composer.startReplaceGroup(195364851);
            ComposerKt.sourceInformation(composer, "168@8365L178");
            EmployerLocationScreensKt.EmployerLocationScreen(addPensionViewModel, ((AddPensionState.EmployerLocation) addPensionState).getPension().getEmployerLocation(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.EmployerIndustry) {
            composer.startReplaceGroup(195372753);
            ComposerKt.sourceInformation(composer, "173@8608L304");
            EmployerIndustryScreenKt.EmployerIndustryScreen(function2, function1, addPensionViewModel, ((AddPensionState.EmployerIndustry) addPensionState).getPension().getEmployerIndustry(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.EmploymentTime) {
            composer.startReplaceGroup(195384444);
            ComposerKt.sourceInformation(composer, "180@8975L251");
            AddPensionState.EmploymentTime employmentTime = (AddPensionState.EmploymentTime) addPensionState;
            EmploymentTimeScreenKt.EmploymentTimeScreen(addPensionViewModel, employmentTime.getPension().getEmployedFrom(), employmentTime.getPension().getEmployedTo(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.EmployerCurrentContribution) {
            composer.startReplaceGroup(195394861);
            ComposerKt.sourceInformation(composer, "186@9302L204");
            EmployerCurrentlyContributingScreenKt.EmployerCurrentlyContributingScreen(addPensionViewModel, ((AddPensionState.EmployerCurrentContribution) addPensionState).getPension().getEmployerCurrentlyContributing(), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (z) {
            composer.startReplaceGroup(1762537982);
            ComposerKt.sourceInformation(composer, "195@9793L21,192@9591L395");
            ComposerKt.sourceInformationMarkerStart(composer, 195410390, "CC(remember):AddPensionScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = (KFunction) new AddPensionScreenKt$AddPensionScreen$3$2$1$2$1$1(mutableState3);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ReviewScreenKt.ReviewScreen(function2, function1, (Function1) ((KFunction) rememberedValue), addPensionViewModel, ((AddPensionState.Review) addPensionState).getShowTransferInfoItem(), composer, 384);
            composer.endReplaceGroup();
        } else if ((addPensionState instanceof AddPensionState.Error) || (addPensionState instanceof AddPensionState.ErrorDraftApplication)) {
            composer.startReplaceGroup(195422414);
            ComposerKt.sourceInformation(composer, "202@10132L1197");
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
            ComposerKt.sourceInformationMarkerStart(composer, -2134053818, "C213@10866L407,206@10320L983:AddPensionScreen.kt#1fgt3a");
            Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -1315749539, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changed = composer.changed(addPensionState) | composer.changedInstance(addPensionViewModel);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$25$lambda$24$lambda$23;
                        AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$25$lambda$24$lambda$23 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$25$lambda$24$lambda$23(AddPensionState.this, addPensionViewModel);
                        return AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$25$lambda$24$lambda$23;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A2, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, (Function0) rememberedValue2, 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Error.$stable, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.Empty) {
            composer.startReplaceGroup(195462989);
            ComposerKt.sourceInformation(composer, "223@11383L1740");
            Modifier fillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment center2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default2);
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
            Updater.m5404setimpl(m5397constructorimpl2, maybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl2.getInserting() || !Intrinsics.areEqual(m5397constructorimpl2.rememberedValue(), Integer.valueOf(hashCode2))) {
                m5397constructorimpl2.updateRememberedValue(Integer.valueOf(hashCode2));
                m5397constructorimpl2.apply(Integer.valueOf(hashCode2), setCompositeKeyHash2);
            }
            Updater.m5404setimpl(m5397constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 417872870, "C227@11571L1526:AddPensionScreen.kt#1fgt3a");
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5404setimpl(m5397constructorimpl3, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
            }
            Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 621546187, "C238@12544L152,228@11664L1146,244@12943L124,244@12843L224:AddPensionScreen.kt#1fgt3a");
            Modifier m1221padding3ABfNKs2 = PaddingKt.m1221padding3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
            String mo10998smithersCeaDx_A5 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14660getPensionTransferFindCheckTransferPageReviewEmptyTitle2JxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A6 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14658x9943203a(), new MfSParam[0]);
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("telegram");
            String mo10998smithersCeaDx_A7 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14656getPensionTransferFindCheckTransferPageReviewEmptyCta2JxLJQgU(), new MfSParam[0]);
            EmptyStateData.Cta.Style style = EmptyStateData.Cta.Style.ButtonPrimary;
            ComposerKt.sourceInformationMarkerStart(composer, -949754539, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionViewModel);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$27$lambda$26;
                        AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$27$lambda$26 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$27$lambda$26(AddPensionViewModel.this);
                        return AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$27$lambda$26;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(null, mo10998smithersCeaDx_A5, mo10998smithersCeaDx_A6, icon, new EmptyStateData.Cta(mo10998smithersCeaDx_A7, style, (Function0) rememberedValue3), 1, null), m1221padding3ABfNKs2, 0, composer, EmptyStateData.Generic.$stable, 4);
            String mo10998smithersCeaDx_A8 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14600x27f9bb17(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -949741799, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(addPensionViewModel);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$29$lambda$28;
                        AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$29$lambda$28 = AddPensionScreenKt.AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$29$lambda$28(AddPensionViewModel.this);
                        return AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$29$lambda$28;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LinkSimpleKt.m12065LinkSimple64BRcE(mo10998smithersCeaDx_A8, null, 0, null, null, null, null, false, (Function0) rememberedValue4, composer, 0, 254);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.MoreInfoNeeded) {
            composer.startReplaceGroup(195518988);
            ComposerKt.sourceInformation(composer, "250@13186L43");
            MoreInfoNeededScreenKt.MoreInfoNeededScreen(addPensionViewModel, composer, 0);
            composer.endReplaceGroup();
        } else if (addPensionState instanceof AddPensionState.FinishActivity) {
            composer.startReplaceGroup(1766236840);
            ComposerKt.sourceInformation(composer, "253@13348L295,253@13322L321");
            ComposerKt.sourceInformationMarkerStart(composer, 195524424, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changed2 = composer.changed(addPensionState) | composer.changed(function12) | composer.changedInstance(componentActivity);
            Object rememberedValue5 = composer.rememberedValue();
            if (changed2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = (Function2) new AddPensionScreenKt$AddPensionScreen$3$2$1$2$4$1(addPensionState, function12, componentActivity, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(addPensionState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 0);
            composer.endReplaceGroup();
        } else if ((addPensionState instanceof AddPensionState.TransferInProgressNoSIPP) || (addPensionState instanceof AddPensionState.TransferInProgressSIPP)) {
            composer.startReplaceGroup(1766741520);
            ComposerKt.sourceInformation(composer, "264@13839L57");
            TransferInProgressScreenKt.TransferInProgressScreen(addPensionViewModel, appRouter, addPensionState, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (!(addPensionState instanceof AddPensionState.TransferInProgressMiniJourney)) {
                composer.startReplaceGroup(195311348);
                composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            composer.startReplaceGroup(1766937440);
            ComposerKt.sourceInformation(composer, "268@14056L239,268@14030L265");
            ComposerKt.sourceInformationMarkerStart(composer, 195547024, "CC(remember):AddPensionScreen.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity) | composer.changed(addPensionState);
            Object rememberedValue6 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                rememberedValue6 = (Function2) new AddPensionScreenKt$AddPensionScreen$3$2$1$2$5$1(appRouter, componentActivity, addPensionState, null);
                composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(addPensionState, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue6, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$25$lambda$24$lambda$23(AddPensionState addPensionState, AddPensionViewModel addPensionViewModel) {
        if (addPensionState instanceof AddPensionState.ErrorDraftApplication) {
            addPensionViewModel.onIntent(AddPensionIntent.TryApplicationDraftAgain.INSTANCE);
        } else {
            addPensionViewModel.onIntent(AddPensionIntent.TryLoadingAgain.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$27$lambda$26(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.PensionJourneyStart.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddPensionScreen$lambda$37$lambda$36$lambda$35$lambda$34$lambda$31$lambda$30$lambda$29$lambda$28(AddPensionViewModel addPensionViewModel) {
        addPensionViewModel.onIntent(AddPensionIntent.BackToDashboard.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final Pair<AddPensionState, NavigationDirection> AddPensionScreen$lambda$0(State<? extends Pair<? extends AddPensionState, ? extends NavigationDirection>> state) {
        return (Pair) state.getValue();
    }
}
