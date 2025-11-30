package com.moneyfarm.sections.pension;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.IconButtonKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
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
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.ButtonSimpleKt;
import com.moneyfarm.ds.composables.ButtonSimpleStyle;
import com.moneyfarm.ds.composables.MarkdownViewKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.TabBarKt;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.pension.PensionInfoIntent;
import com.moneyfarm.sections.pension.PensionInfoState;
import com.moneyfarm.sections.pension.add.screens.BaseAddPensionComposablesKt;
import com.moneyfarm.sections.pension.screens.FindCheckAndTransferKt;
import com.moneyfarm.sections.pension.screens.TransferOnlyKt;
import com.salesforce.marketingcloud.UrlHandler;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PensionInfoScreen.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\u001b\u0010\u000b\u001a\u00020\u00012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\r\u001aH\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\n\u0010\u001a\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"PensionInfoScreen", "", "viewModel", "Lcom/moneyfarm/sections/pension/PensionViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", GsRoute.SELECTED_TAB_KEY, "", "onContactUs", "Lkotlin/Function0;", "(Lcom/moneyfarm/sections/pension/PensionViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PensionGetStartedBottomSheet", UrlHandler.ACTION, "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PensionFAQBottomSheet", "question", "", "answer", "sheetId", "hideBottomSheet", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "currentTab", "currentState", "Lcom/moneyfarm/sections/pension/PensionInfoState;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionInfoScreenKt {

    /* compiled from: PensionInfoScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BottomSheetIds.values().length];
            try {
                iArr[BottomSheetIds.FAQ1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BottomSheetIds.FAQ2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BottomSheetIds.FAQ3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BottomSheetIds.WebRedirect.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionFAQBottomSheet$lambda$33(String str, String str2, String str3, Function1 function1, int i, Composer composer, int i2) {
        PensionFAQBottomSheet(str, str2, str3, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionGetStartedBottomSheet$lambda$30(Function0 function0, int i, Composer composer, int i2) {
        PensionGetStartedBottomSheet(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$27(PensionViewModel pensionViewModel, AppRouter appRouter, int i, Function0 function0, int i2, Composer composer, int i3) {
        PensionInfoScreen(pensionViewModel, appRouter, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    public static final void PensionInfoScreen(final PensionViewModel viewModel, final AppRouter appRouter, final int i, final Function0<Unit> onContactUs, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
        Composer startRestartGroup = composer.startRestartGroup(134685560);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionInfoScreen)N(viewModel,appRouter,selectedTab,onContactUs)48@2234L7,49@2275L7,50@2326L43,51@2410L16,53@2453L7504,53@2432L7525:PensionInfoScreen.kt#dl26el");
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(appRouter) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onContactUs) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(134685560, i3, -1, "com.moneyfarm.sections.pension.PensionInfoScreen (PensionInfoScreen.kt:47)");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 583812291, "CC(remember):PensionInfoScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotIntStateKt.mutableIntStateOf(i);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableIntState mutableIntState = (MutableIntState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final State collectAsState = SnapshotStateKt.collectAsState(viewModel.getState(), null, startRestartGroup, 0, 1);
            composer2 = startRestartGroup;
            BottomSheetContentKt.BottomSheetContainer(null, null, null, ComposableLambdaKt.rememberComposableLambda(931556300, true, new Function4() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit PensionInfoScreen$lambda$26;
                    PensionInfoScreen$lambda$26 = PensionInfoScreenKt.PensionInfoScreen$lambda$26(PensionViewModel.this, componentActivity, smithersContext, appRouter, onContactUs, mutableIntState, collectAsState, (Function2) obj, (Function1) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return PensionInfoScreen$lambda$26;
                }
            }, startRestartGroup, 54), composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$27;
                    PensionInfoScreen$lambda$27 = PensionInfoScreenKt.PensionInfoScreen$lambda$27(PensionViewModel.this, appRouter, i, onContactUs, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$27;
                }
            });
        }
    }

    private static final int PensionInfoScreen$lambda$1(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PensionInfoScreen$lambda$26$showFaqBottomSheet(Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> function2, ComponentActivity componentActivity, final SmithersContext smithersContext, final Function1<? super String, Unit> function1, BottomSheetIds bottomSheetIds) {
        final String name = bottomSheetIds.name();
        int i = WhenMappings.$EnumSwitchMapping$0[bottomSheetIds.ordinal()];
        if (i == 1) {
            function2.invoke(name, ComposableLambdaKt.composableLambdaInstance(108894505, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$4;
                    PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$4 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$4(SmithersContext.this, name, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$4;
                }
            }));
            return;
        }
        if (i == 2) {
            function2.invoke(name, ComposableLambdaKt.composableLambdaInstance(1091143328, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$5;
                    PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$5 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$5(SmithersContext.this, name, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$5;
                }
            }));
        } else if (i == 3) {
            function2.invoke(name, ComposableLambdaKt.composableLambdaInstance(-714359967, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$6;
                    PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$6 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$6(SmithersContext.this, name, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$6;
                }
            }));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            CommonUtils.Companion.startUrlCustomTab$default(CommonUtils.INSTANCE, componentActivity, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13703getExplorePageFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]), false, false, false, 0L, 60, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$4(SmithersContext smithersContext, String str, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C59@2747L391:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(108894505, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.showFaqBottomSheet.<anonymous> (PensionInfoScreen.kt:59)");
            }
            PensionFAQBottomSheet(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14722getPensionTransferIntroFindCheckTransferFaqsQuestion1JxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14719getPensionTransferIntroFindCheckTransferFaqsAnswer1JxLJQgU(), new MfSParam[0]), str, function1, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$5(SmithersContext smithersContext, String str, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C69@3291L391:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1091143328, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.showFaqBottomSheet.<anonymous> (PensionInfoScreen.kt:69)");
            }
            PensionFAQBottomSheet(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14723getPensionTransferIntroFindCheckTransferFaqsQuestion2JxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14720getPensionTransferIntroFindCheckTransferFaqsAnswer2JxLJQgU(), new MfSParam[0]), str, function1, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$showFaqBottomSheet$lambda$6(SmithersContext smithersContext, String str, Function1 function1, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3835L391:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-714359967, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.showFaqBottomSheet.<anonymous> (PensionInfoScreen.kt:79)");
            }
            PensionFAQBottomSheet(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14724getPensionTransferIntroFindCheckTransferFaqsQuestion3JxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14721getPensionTransferIntroFindCheckTransferFaqsAnswer3JxLJQgU(), new MfSParam[0]), str, function1, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26(final PensionViewModel pensionViewModel, final ComponentActivity componentActivity, final SmithersContext smithersContext, AppRouter appRouter, final Function0 function0, final MutableIntState mutableIntState, final State state, final Function2 showBottomSheet, final Function1 hideBottomSheet, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        ComposerKt.sourceInformation(composer, "CN(showBottomSheet,hideBottomSheet)94@4516L1419,127@5947L1594,93@4483L3058,162@7572L2379,162@7551L2400:PensionInfoScreen.kt#dl26el");
        if ((i & 6) == 0) {
            i2 = i | (composer.changedInstance(showBottomSheet) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composer.changedInstance(hideBottomSheet) ? 32 : 16;
        }
        int i3 = i2;
        if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(931556300, i3, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous> (PensionInfoScreen.kt:54)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(1978218571, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$26$lambda$13;
                    PensionInfoScreen$lambda$26$lambda$13 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$13(SmithersContext.this, function0, mutableIntState, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$26$lambda$13;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-104071420, true, new Function3() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PensionInfoScreen$lambda$26$lambda$24;
                    PensionInfoScreen$lambda$26$lambda$24 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$24(Function2.this, smithersContext, hideBottomSheet, componentActivity, pensionViewModel, function0, state, mutableIntState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PensionInfoScreen$lambda$26$lambda$24;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1872572919, "CC(remember):PensionInfoScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(pensionViewModel) | ((i3 & 14) == 4) | composer.changedInstance(componentActivity) | composer.changedInstance(smithersContext) | ((i3 & b.p) == 32) | composer.changedInstance(appRouter);
            PensionInfoScreenKt$PensionInfoScreen$1$3$1 rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new PensionInfoScreenKt$PensionInfoScreen$1$3$1(pensionViewModel, showBottomSheet, componentActivity, appRouter, smithersContext, hideBottomSheet, null);
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$13(final SmithersContext smithersContext, final Function0 function0, final MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@4573L161,103@4869L337,111@5237L666,95@4534L1387:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1978218571, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous> (PensionInfoScreen.kt:95)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(-1641059198, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$26$lambda$13$lambda$7;
                    PensionInfoScreen$lambda$26$lambda$13$lambda$7 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$13$lambda$7(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$26$lambda$13$lambda$7;
                }
            }, composer, 54), null, null, true, ComposableSingletons$PensionInfoScreenKt.INSTANCE.getLambda$297488126$app_playStoreRelease(), ComposableLambdaKt.rememberComposableLambda(2059277557, true, new Function3() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PensionInfoScreen$lambda$26$lambda$13$lambda$9;
                    PensionInfoScreen$lambda$26$lambda$13$lambda$9 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$13$lambda$9(Function0.this, smithersContext, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PensionInfoScreen$lambda$26$lambda$13$lambda$9;
                }
            }, composer, 54), ComposableLambdaKt.rememberComposableLambda(957094572, true, new Function3() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PensionInfoScreen$lambda$26$lambda$13$lambda$12;
                    PensionInfoScreen$lambda$26$lambda$13$lambda$12 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$13$lambda$12(SmithersContext.this, mutableIntState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PensionInfoScreen$lambda$26$lambda$13$lambda$12;
                }
            }, composer, 54), composer, 1797126, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$13$lambda$7(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C97@4599L113:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1641059198, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous>.<anonymous> (PensionInfoScreen.kt:97)");
            }
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14751getPensionTransferIntroTitleJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$13$lambda$9(Function0 function0, final SmithersContext smithersContext, RowScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C104@4929L255,104@4895L289:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2059277557, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous>.<anonymous> (PensionInfoScreen.kt:104)");
            }
            IconButtonKt.IconButton(function0, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1941987439, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionInfoScreen$lambda$26$lambda$13$lambda$9$lambda$8;
                    PensionInfoScreen$lambda$26$lambda$13$lambda$9$lambda$8 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$13$lambda$9$lambda$8(SmithersContext.this, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionInfoScreen$lambda$26$lambda$13$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 24576, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$13$lambda$9$lambda$8(SmithersContext smithersContext, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C105@4959L199:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1941987439, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PensionInfoScreen.kt:105)");
            }
            UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("customer-support"), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13294getContactUsTitleJxLJQgU(), new MfSParam[0]), null, 0L, false, 0, composer, HugeIcons.$stable, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$13$lambda$12(SmithersContext smithersContext, final MutableIntState mutableIntState, ColumnScope MfToolbar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(MfToolbar, "$this$MfToolbar");
        ComposerKt.sourceInformation(composer, "C120@5786L95,112@5263L618:PensionInfoScreen.kt#dl26el");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(957094572, i, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous>.<anonymous> (PensionInfoScreen.kt:112)");
            }
            List listOf = CollectionsKt.listOf((Object[]) new String[]{smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14749getPensionTransferIntroSwitcherFindCheckTransferJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14750getPensionTransferIntroSwitcherTransferOnlyJxLJQgU(), new MfSParam[0])});
            int PensionInfoScreen$lambda$1 = PensionInfoScreen$lambda$1(mutableIntState);
            Modifier m1222paddingVpY3zN4 = PaddingKt.m1222paddingVpY3zN4(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 644900011, "CC(remember):PensionInfoScreen.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PensionInfoScreen$lambda$26$lambda$13$lambda$12$lambda$11$lambda$10;
                        PensionInfoScreen$lambda$26$lambda$13$lambda$12$lambda$11$lambda$10 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$13$lambda$12$lambda$11$lambda$10(MutableIntState.this, ((Integer) obj).intValue());
                        return PensionInfoScreen$lambda$26$lambda$13$lambda$12$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TabBarKt.TabBar(listOf, m1222paddingVpY3zN4, PensionInfoScreen$lambda$1, (Function1) rememberedValue, composer, 3072, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$13$lambda$12$lambda$11$lambda$10(MutableIntState mutableIntState, int i) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$24(Function2 function2, SmithersContext smithersContext, Function1 function1, ComponentActivity componentActivity, final PensionViewModel pensionViewModel, Function0 function0, State state, MutableIntState mutableIntState, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding):PensionInfoScreen.kt#dl26el");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-104071420, i2, -1, "com.moneyfarm.sections.pension.PensionInfoScreen.<anonymous>.<anonymous> (PensionInfoScreen.kt:128)");
            }
            PensionInfoState PensionInfoScreen$lambda$3 = PensionInfoScreen$lambda$3(state);
            if (Intrinsics.areEqual(PensionInfoScreen$lambda$3, PensionInfoState.Loading.INSTANCE)) {
                composer.startReplaceGroup(-1228383501);
                ComposerKt.sourceInformation(composer, "129@6050L15");
                BaseAddPensionComposablesKt.LoadingScreen(null, composer, 0, 1);
                composer.endReplaceGroup();
            } else {
                if (!(PensionInfoScreen$lambda$3 instanceof PensionInfoState.SetContent)) {
                    composer.startReplaceGroup(-1228384453);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                composer.startReplaceGroup(574925573);
                ComposerKt.sourceInformation(composer, "");
                if (PensionInfoScreen$lambda$1(mutableIntState) == 0) {
                    composer.startReplaceGroup(-1228378496);
                    ComposerKt.sourceInformation(composer, "135@6380L20,136@6448L118,139@6616L126,132@6187L636");
                    boolean hasAnActiveSipp = ((PensionInfoState.SetContent) PensionInfoScreen$lambda$3).getHasAnActiveSipp();
                    ComposerKt.sourceInformationMarkerStart(composer, -1228372936, "CC(remember):PensionInfoScreen.kt#9igjgp");
                    boolean changed = composer.changed(function2) | composer.changedInstance(smithersContext) | composer.changed(function1) | composer.changedInstance(componentActivity);
                    PensionInfoScreenKt$PensionInfoScreen$1$2$1$1 rememberedValue = composer.rememberedValue();
                    if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = new PensionInfoScreenKt$PensionInfoScreen$1$2$1$1(function2, componentActivity, smithersContext, function1);
                        composer.updateRememberedValue(rememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Function1 function12 = (Function1) ((KFunction) rememberedValue);
                    ComposerKt.sourceInformationMarkerStart(composer, -1228370662, "CC(remember):PensionInfoScreen.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(pensionViewModel);
                    Object rememberedValue2 = composer.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PensionInfoScreen$lambda$26$lambda$24$lambda$16$lambda$15;
                                PensionInfoScreen$lambda$26$lambda$24$lambda$16$lambda$15 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$24$lambda$16$lambda$15(PensionViewModel.this);
                                return PensionInfoScreen$lambda$26$lambda$24$lambda$16$lambda$15;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    Function0 function02 = (Function0) rememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -1228365278, "CC(remember):PensionInfoScreen.kt#9igjgp");
                    boolean changedInstance2 = composer.changedInstance(pensionViewModel);
                    Object rememberedValue3 = composer.rememberedValue();
                    if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PensionInfoScreen$lambda$26$lambda$24$lambda$18$lambda$17;
                                PensionInfoScreen$lambda$26$lambda$24$lambda$18$lambda$17 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$24$lambda$18$lambda$17(PensionViewModel.this);
                                return PensionInfoScreen$lambda$26$lambda$24$lambda$18$lambda$17;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FindCheckAndTransferKt.FindCheckAndTransfer(padding, hasAnActiveSipp, function12, function02, (Function0) rememberedValue3, function0, composer, i2 & 14);
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-1228357072);
                    ComposerKt.sourceInformation(composer, "148@7042L20,149@7110L118,152@7278L118,145@6857L620");
                    boolean hasAnActiveSipp2 = ((PensionInfoState.SetContent) PensionInfoScreen$lambda$3).getHasAnActiveSipp();
                    ComposerKt.sourceInformationMarkerStart(composer, -1228351752, "CC(remember):PensionInfoScreen.kt#9igjgp");
                    boolean changed2 = composer.changed(function2) | composer.changedInstance(smithersContext) | composer.changed(function1) | composer.changedInstance(componentActivity);
                    PensionInfoScreenKt$PensionInfoScreen$1$2$4$1 rememberedValue4 = composer.rememberedValue();
                    if (changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new PensionInfoScreenKt$PensionInfoScreen$1$2$4$1(function2, componentActivity, smithersContext, function1);
                        composer.updateRememberedValue(rememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    Function1 function13 = (Function1) ((KFunction) rememberedValue4);
                    ComposerKt.sourceInformationMarkerStart(composer, -1228349478, "CC(remember):PensionInfoScreen.kt#9igjgp");
                    boolean changedInstance3 = composer.changedInstance(pensionViewModel);
                    Object rememberedValue5 = composer.rememberedValue();
                    if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PensionInfoScreen$lambda$26$lambda$24$lambda$21$lambda$20;
                                PensionInfoScreen$lambda$26$lambda$24$lambda$21$lambda$20 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$24$lambda$21$lambda$20(PensionViewModel.this);
                                return PensionInfoScreen$lambda$26$lambda$24$lambda$21$lambda$20;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue5);
                    }
                    Function0 function03 = (Function0) rememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, -1228344102, "CC(remember):PensionInfoScreen.kt#9igjgp");
                    boolean changedInstance4 = composer.changedInstance(pensionViewModel);
                    Object rememberedValue6 = composer.rememberedValue();
                    if (changedInstance4 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit PensionInfoScreen$lambda$26$lambda$24$lambda$23$lambda$22;
                                PensionInfoScreen$lambda$26$lambda$24$lambda$23$lambda$22 = PensionInfoScreenKt.PensionInfoScreen$lambda$26$lambda$24$lambda$23$lambda$22(PensionViewModel.this);
                                return PensionInfoScreen$lambda$26$lambda$24$lambda$23$lambda$22;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    TransferOnlyKt.TransferOnly(padding, hasAnActiveSipp2, function13, function03, (Function0) rememberedValue6, function0, composer, i2 & 14);
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$24$lambda$16$lambda$15(PensionViewModel pensionViewModel) {
        pensionViewModel.onIntent(PensionInfoIntent.OpenTransferOnly.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$24$lambda$18$lambda$17(PensionViewModel pensionViewModel) {
        pensionViewModel.onIntent(PensionInfoIntent.OpenFindCheckAndTransfer.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$24$lambda$21$lambda$20(PensionViewModel pensionViewModel) {
        pensionViewModel.onIntent(PensionInfoIntent.OpenTransferOnly.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionInfoScreen$lambda$26$lambda$24$lambda$23$lambda$22(PensionViewModel pensionViewModel) {
        pensionViewModel.onIntent(PensionInfoIntent.OpenTransferOnly.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PensionGetStartedBottomSheet(final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(-269483040);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionGetStartedBottomSheet)N(action)210@10063L7,214@10269L10,215@10315L6,211@10075L271,217@10351L253,228@10872L19,222@10609L282,229@10896L10:PensionInfoScreen.kt#dl26el");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-269483040, i2, -1, "com.moneyfarm.sections.pension.PensionGetStartedBottomSheet (PensionInfoScreen.kt:209)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            int i3 = i2;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14748getPensionTransferIntroFindCheckTransferWebRedirectTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14747xa7e5a01d(), new MfSParam[0]), null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, startRestartGroup, 0, 102);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14745getPensionTransferIntroFindCheckTransferWebRedirectCtaJxLJQgU(), new MfSParam[0]);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ButtonSimpleStyle.Primary primary = ButtonSimpleStyle.Primary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1275134509, "CC(remember):PensionInfoScreen.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionGetStartedBottomSheet$lambda$29$lambda$28;
                        PensionGetStartedBottomSheet$lambda$29$lambda$28 = PensionInfoScreenKt.PensionGetStartedBottomSheet$lambda$29$lambda$28(Function0.this);
                        return PensionGetStartedBottomSheet$lambda$29$lambda$28;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, primary, null, null, null, false, false, (Function0) rememberedValue, startRestartGroup, ButtonSimpleStyle.Primary.$stable << 6, 248);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer16(startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionGetStartedBottomSheet$lambda$30;
                    PensionGetStartedBottomSheet$lambda$30 = PensionInfoScreenKt.PensionGetStartedBottomSheet$lambda$30(Function0.this, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionGetStartedBottomSheet$lambda$30;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionGetStartedBottomSheet$lambda$29$lambda$28(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void PensionFAQBottomSheet(final String str, final String str2, final String str3, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1771171631);
        ComposerKt.sourceInformation(startRestartGroup, "C(PensionFAQBottomSheet)N(question,answer,sheetId,hideBottomSheet)234@11075L7,239@11283L6,240@11361L6,235@11087L319,245@11530L10,246@11576L6,242@11411L196,248@11612L173,259@12021L35,253@11790L266,260@12061L10:PensionInfoScreen.kt#dl26el");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(str3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1771171631, i2, -1, "com.moneyfarm.sections.pension.PensionFAQBottomSheet (PensionInfoScreen.kt:233)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            UniconKt.m12228UniconWithRoundBGlqbfp2Q(HugeIcons.INSTANCE.getIcon("book-open-01"), null, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU(), 0.0f, MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU(), false, 0, startRestartGroup, HugeIcons.$stable | 48, 208);
            TextKt.m2626Text4IGK_g(str, PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, i2 & 14, 0, 65528);
            MarkdownViewKt.m12080MarkdownViewG_u8Q3M(str2, null, null, R.style.Body1, R.color.TextParagraphRegular, 0, 0, startRestartGroup, (i2 >> 3) & 14, 102);
            String mo10998smithersCeaDx_A = ((SmithersContext) consume).mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU(), new MfSParam[0]);
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 0.0f, 0.0f, 13, null);
            ButtonSimpleStyle.Secondary secondary = ButtonSimpleStyle.Secondary.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1288923762, "CC(remember):PensionInfoScreen.kt#9igjgp");
            boolean z = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit PensionFAQBottomSheet$lambda$32$lambda$31;
                        PensionFAQBottomSheet$lambda$32$lambda$31 = PensionInfoScreenKt.PensionFAQBottomSheet$lambda$32$lambda$31(Function1.this, str3);
                        return PensionFAQBottomSheet$lambda$32$lambda$31;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ButtonSimpleKt.m11400ButtonSimpleSIJ1_Z0(mo10998smithersCeaDx_A, m1225paddingqDBjuR0$default, secondary, null, null, null, false, false, (Function0) rememberedValue, startRestartGroup, ButtonSimpleStyle.Secondary.$stable << 6, 248);
            startRestartGroup = startRestartGroup;
            SpacersKt.Spacer16(startRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.pension.PensionInfoScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PensionFAQBottomSheet$lambda$33;
                    PensionFAQBottomSheet$lambda$33 = PensionInfoScreenKt.PensionFAQBottomSheet$lambda$33(str, str2, str3, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PensionFAQBottomSheet$lambda$33;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PensionFAQBottomSheet$lambda$32$lambda$31(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    private static final PensionInfoState PensionInfoScreen$lambda$3(State<? extends PensionInfoState> state) {
        return state.getValue();
    }
}
