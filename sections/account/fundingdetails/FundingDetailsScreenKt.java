package com.moneyfarm.sections.account.fundingdetails;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import androidx.activity.compose.LocalActivityKt;
import androidx.activity.result.ActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.ProgressIndicatorKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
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
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.payment.RecurringPaymentEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.payment.WithdrawalEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.AnimatedNavigationContentKt;
import com.moneyfarm.ds.composables.BottomSheetContentKt;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.ds.composables.EmptyStateKt;
import com.moneyfarm.ds.composables.MfScaffoldKt;
import com.moneyfarm.ds.composables.MfToolbarKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsISATransfersScreenKt;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsMenuScreenKt;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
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
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: FundingDetailsScreen.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"FundingDetailsScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "permissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;Lcom/moneyfarm/ds/delegators/AppRouter;Landroidx/activity/result/ActivityResultLauncher;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "currentState", "Lcom/moneyfarm/sections/account/fundingdetails/actions/FundingDetailsState;", "loading", "", "title"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$41(FundingDetailsViewModel fundingDetailsViewModel, AppRouter appRouter, ActivityResultLauncher activityResultLauncher, int i, Composer composer, int i2) {
        FundingDetailsScreen(fundingDetailsViewModel, appRouter, activityResultLauncher, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsScreen(FundingDetailsViewModel fundingDetailsViewModel, AppRouter appRouter, ActivityResultLauncher<String> permissionLauncher, Composer composer, final int i) {
        int i2;
        final ActivityResultLauncher<String> activityResultLauncher;
        Composer composer2;
        FundingDetailsScreenKt$FundingDetailsScreen$2$1 fundingDetailsScreenKt$FundingDetailsScreen$2$1;
        final FundingDetailsViewModel viewModel = fundingDetailsViewModel;
        final AppRouter appRouter2 = appRouter;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appRouter2, "appRouter");
        Intrinsics.checkNotNullParameter(permissionLauncher, "permissionLauncher");
        Composer startRestartGroup = composer.startRestartGroup(1340352618);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsScreen)N(viewModel,appRouter,permissionLauncher)52@2853L7,53@2894L7,54@2963L16,55@2999L34,56@3051L85,58@3163L9456,58@3142L9477,232@12646L1396,232@12625L1417:FundingDetailsScreen.kt#6qdqsf");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(appRouter2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(permissionLauncher) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            activityResultLauncher = permissionLauncher;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1340352618, i2, -1, "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreen (FundingDetailsScreen.kt:51)");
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
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -411312564, "CC(remember):FundingDetailsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -411310849, "CC(remember):FundingDetailsScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13883getFundingDetailsSelectionTitleJxLJQgU(), new MfSParam[0]), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            BottomSheetContentKt.BottomSheetContainer(null, null, null, ComposableLambdaKt.rememberComposableLambda(1592607894, true, new Function4() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit FundingDetailsScreen$lambda$39;
                    FundingDetailsScreen$lambda$39 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39(MutableState.this, componentActivity, collectAsState, smithersContext, viewModel, appRouter2, mutableState, (Function2) obj, (Function1) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return FundingDetailsScreen$lambda$39;
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 7);
            composer2 = startRestartGroup;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -411002498, "CC(remember):FundingDetailsScreen.kt#9igjgp");
            boolean changedInstance = composer2.changedInstance(viewModel) | composer2.changedInstance(appRouter2) | composer2.changedInstance(componentActivity) | composer2.changedInstance(permissionLauncher);
            Object rememberedValue3 = composer2.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                viewModel = fundingDetailsViewModel;
                activityResultLauncher = permissionLauncher;
                appRouter2 = appRouter2;
                fundingDetailsScreenKt$FundingDetailsScreen$2$1 = new FundingDetailsScreenKt$FundingDetailsScreen$2$1(viewModel, appRouter2, componentActivity, activityResultLauncher, mutableState, null);
                composer2.updateRememberedValue(fundingDetailsScreenKt$FundingDetailsScreen$2$1);
            } else {
                viewModel = viewModel;
                fundingDetailsScreenKt$FundingDetailsScreen$2$1 = rememberedValue3;
                activityResultLauncher = permissionLauncher;
                appRouter2 = appRouter2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) fundingDetailsScreenKt$FundingDetailsScreen$2$1, composer2, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsScreen$lambda$41;
                    FundingDetailsScreen$lambda$41 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$41(FundingDetailsViewModel.this, appRouter2, activityResultLauncher, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsScreen$lambda$41;
                }
            });
        }
    }

    private static final boolean FundingDetailsScreen$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FundingDetailsScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String FundingDetailsScreen$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39(final MutableState mutableState, final ComponentActivity componentActivity, final State state, final SmithersContext smithersContext, final FundingDetailsViewModel fundingDetailsViewModel, final AppRouter appRouter, final MutableState mutableState2, final Function2 showBottomSheet, final Function1 hideBottomSheet, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        ComposerKt.sourceInformation(composer, "CN(showBottomSheet,hideBottomSheet)60@3242L295,71@3548L9065,59@3209L9404:FundingDetailsScreen.kt#6qdqsf");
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
                ComposerKt.traceEventStart(1592607894, i2, -1, "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreen.<anonymous> (FundingDetailsScreen.kt:59)");
            }
            MfScaffoldKt.m12096MfScaffoldu4IkXBM(null, null, null, ComposableLambdaKt.rememberComposableLambda(-225072265, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsScreen$lambda$39$lambda$8;
                    FundingDetailsScreen$lambda$39$lambda$8 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$8(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsScreen$lambda$39$lambda$8;
                }
            }, composer, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, ComposableLambdaKt.rememberComposableLambda(-842410914, true, new Function3() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit FundingDetailsScreen$lambda$39$lambda$38;
                    FundingDetailsScreen$lambda$39$lambda$38 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38(ComponentActivity.this, state, smithersContext, fundingDetailsViewModel, showBottomSheet, hideBottomSheet, appRouter, mutableState, mutableState2, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return FundingDetailsScreen$lambda$39$lambda$38;
                }
            }, composer, 54), composer, 3072, 100663296, 262135);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$8(final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C62@3299L59,61@3260L263:FundingDetailsScreen.kt#6qdqsf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-225072265, i, -1, "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreen.<anonymous>.<anonymous> (FundingDetailsScreen.kt:61)");
            }
            MfToolbarKt.MfToolbar(ComposableLambdaKt.rememberComposableLambda(1319083424, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsScreen$lambda$39$lambda$8$lambda$7;
                    FundingDetailsScreen$lambda$39$lambda$8$lambda$7 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$8$lambda$7(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsScreen$lambda$39$lambda$8$lambda$7;
                }
            }, composer, 54), null, null, true, ComposableSingletons$FundingDetailsScreenKt.INSTANCE.m18010getLambda$667101020$app_playStoreRelease(), null, null, composer, 27654, 102);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$8$lambda$7(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C63@3325L11:FundingDetailsScreen.kt#6qdqsf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1319083424, i, -1, "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreen.<anonymous>.<anonymous>.<anonymous> (FundingDetailsScreen.kt:63)");
            }
            TextKt.m2626Text4IGK_g(FundingDetailsScreen$lambda$5(mutableState), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38(final ComponentActivity componentActivity, State state, final SmithersContext smithersContext, final FundingDetailsViewModel fundingDetailsViewModel, final Function2 function2, final Function1 function1, final AppRouter appRouter, final MutableState mutableState, MutableState mutableState2, PaddingValues padding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)72@3573L9030:FundingDetailsScreen.kt#6qdqsf");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-842410914, i2, -1, "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreen.<anonymous>.<anonymous> (FundingDetailsScreen.kt:72)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 415159319, "C77@3737L8278:FundingDetailsScreen.kt#6qdqsf");
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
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
            final BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 342905226, "C82@4162L73,85@4258L7739,78@3798L8199:FundingDetailsScreen.kt#6qdqsf");
            FundingDetailsState FundingDetailsScreen$lambda$0 = FundingDetailsScreen$lambda$0(state);
            List listOf = CollectionsKt.listOf((Object[]) new KClass[]{Reflection.getOrCreateKotlinClass(FundingDetailsState.Empty.class), Reflection.getOrCreateKotlinClass(FundingDetailsState.Error.class)});
            List listOf2 = CollectionsKt.listOf((Object[]) new KClass[]{Reflection.getOrCreateKotlinClass(FundingDetailsState.Empty.class), Reflection.getOrCreateKotlinClass(FundingDetailsState.Error.class)});
            ComposerKt.sourceInformationMarkerStart(composer, -1928597669, "CC(remember):FundingDetailsScreen.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(componentActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$10$lambda$9;
                        FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$10$lambda$9 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$10$lambda$9(ComponentActivity.this);
                        return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AnimatedNavigationContentKt.AnimatedNavigationContent(FundingDetailsScreen$lambda$0, listOf, listOf2, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(505242141, true, new Function4() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33;
                    FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33(SmithersContext.this, fundingDetailsViewModel, function2, function1, appRouter, componentActivity, boxScopeInstance2, mutableState, (FundingDetailsState) obj, (Function0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33;
                }
            }, composer, 54), composer, 24576, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (!FundingDetailsScreen$lambda$2(mutableState2)) {
                composer.startReplaceGroup(411176810);
            } else {
                composer.startReplaceGroup(423144267);
                ComposerKt.sourceInformation(composer, "219@12215L6,220@12312L3,216@12068L503");
                Modifier m646backgroundbw27NRU$default = BackgroundKt.m646backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6103copywmQWz5c$default(MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getPrimary().m12618getRegular0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 13657787, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                FundingDetailsScreenKt$FundingDetailsScreen$1$2$1$2$1 rememberedValue2 = composer.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new PointerInputEventHandler() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$FundingDetailsScreen$1$2$1$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m646backgroundbw27NRU$default, unit, (PointerInputEventHandler) rememberedValue2);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, pointerInput);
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
                Updater.m5404setimpl(m5397constructorimpl3, maybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl3.getInserting() || !Intrinsics.areEqual(m5397constructorimpl3.rememberedValue(), Integer.valueOf(hashCode3))) {
                    m5397constructorimpl3.updateRememberedValue(Integer.valueOf(hashCode3));
                    m5397constructorimpl3.apply(Integer.valueOf(hashCode3), setCompositeKeyHash3);
                }
                Updater.m5404setimpl(m5397constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1163377008, "C223@12425L124:FundingDetailsScreen.kt#6qdqsf");
                ProgressIndicatorKt.m2486CircularProgressIndicatorLxG7B9w(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), 0L, 0.0f, 0L, 0, composer, 0, 30);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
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
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$10$lambda$9(ComponentActivity componentActivity) {
        componentActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33(SmithersContext smithersContext, final FundingDetailsViewModel fundingDetailsViewModel, Function2 function2, Function1 function1, final AppRouter appRouter, final ComponentActivity componentActivity, final BoxScope boxScope, MutableState mutableState, final FundingDetailsState state, Function0 clearStack, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(clearStack, "clearStack");
        ComposerKt.sourceInformation(composer, "CN(state,clearStack):FundingDetailsScreen.kt#6qdqsf");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(state) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 131) != 130, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(505242141, i2, -1, "com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsScreen.kt:86)");
            }
            if (!Intrinsics.areEqual(state, FundingDetailsState.FundingDetailsList.INSTANCE)) {
                if (!(state instanceof FundingDetailsState.RecurringContributions)) {
                    if (!(state instanceof FundingDetailsState.BankAccounts)) {
                        if (!(state instanceof FundingDetailsState.PensionTransfers)) {
                            if (!(state instanceof FundingDetailsState.RequestedIsaTransfers)) {
                                if (!(state instanceof FundingDetailsState.Withdrawals)) {
                                    if (state instanceof FundingDetailsState.Empty) {
                                        composer.startReplaceGroup(2108811237);
                                        ComposerKt.sourceInformation(composer, "187@10646L254,176@9894L1120");
                                        Modifier m1221padding3ABfNKs = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                                        FundingDetailsState.Empty empty = (FundingDetailsState.Empty) state;
                                        String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(empty.m18027getTitleJxLJQgU(), new MfSParam[0]);
                                        String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(empty.m18026getTextJxLJQgU(), new MfSParam[0]);
                                        IconInterface icon = empty.getIcon();
                                        String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(empty.m18025getCtaJxLJQgU(), new MfSParam[0]);
                                        EmptyStateData.Cta.Style style = EmptyStateData.Cta.Style.ButtonPrimary;
                                        ComposerKt.sourceInformationMarkerStart(composer, 206597723, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                                        boolean changedInstance = composer.changedInstance(appRouter) | ((i2 & 14) == 4) | composer.changedInstance(componentActivity);
                                        Object rememberedValue = composer.rememberedValue();
                                        if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda15
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$30$lambda$29;
                                                    FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$30$lambda$29 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$30$lambda$29(FundingDetailsState.this, appRouter, componentActivity);
                                                    return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$30$lambda$29;
                                                }
                                            };
                                            composer.updateRememberedValue(rememberedValue);
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer);
                                        EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Generic(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, icon, new EmptyStateData.Cta(mo10998smithersCeaDx_A3, style, (Function0) rememberedValue), 1, null), m1221padding3ABfNKs, 0, composer, EmptyStateData.Generic.$stable, 4);
                                        composer.endReplaceGroup();
                                    } else {
                                        if (!(state instanceof FundingDetailsState.Error)) {
                                            composer.startReplaceGroup(206402227);
                                            composer.endReplaceGroup();
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        composer.startReplaceGroup(2110036698);
                                        ComposerKt.sourceInformation(composer, "206@11769L116,198@11140L779");
                                        Modifier m1221padding3ABfNKs2 = PaddingKt.m1221padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
                                        String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
                                        String mo10998smithersCeaDx_A5 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
                                        String mo10998smithersCeaDx_A6 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
                                        ComposerKt.sourceInformationMarkerStart(composer, 206633521, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                                        boolean changedInstance2 = composer.changedInstance(fundingDetailsViewModel) | ((i2 & 14) == 4);
                                        Object rememberedValue2 = composer.rememberedValue();
                                        if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$32$lambda$31;
                                                    FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$32$lambda$31 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$32$lambda$31(FundingDetailsViewModel.this, state);
                                                    return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$32$lambda$31;
                                                }
                                            };
                                            composer.updateRememberedValue(rememberedValue2);
                                        }
                                        ComposerKt.sourceInformationMarkerEnd(composer);
                                        EmptyStateKt.m12026EmptyState8iNrtrE(new EmptyStateData.Error(null, mo10998smithersCeaDx_A4, mo10998smithersCeaDx_A5, mo10998smithersCeaDx_A6, (Function0) rememberedValue2, 1, null), m1221padding3ABfNKs2, 0, composer, EmptyStateData.Error.$stable, 4);
                                        composer.endReplaceGroup();
                                    }
                                } else {
                                    composer.startReplaceGroup(2108051861);
                                    ComposerKt.sourceInformation(composer, "170@9650L118,164@9253L515");
                                    mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13882getFundingDetailsSelectionSectionWithdrawalJxLJQgU(), new MfSParam[0]));
                                    FundingDetailsState.Withdrawals withdrawals = (FundingDetailsState.Withdrawals) state;
                                    List<WithdrawalEntity> withdrawals2 = withdrawals.getWithdrawals();
                                    boolean loading = withdrawals.getLoading();
                                    ComposerKt.sourceInformationMarkerStart(composer, 206565715, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                                    boolean changedInstance3 = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity) | ((i2 & 14) == 4);
                                    Object rememberedValue3 = composer.rememberedValue();
                                    if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda14
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$27$lambda$26;
                                                FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$27$lambda$26 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$27$lambda$26(AppRouter.this, componentActivity, state);
                                                return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$27$lambda$26;
                                            }
                                        };
                                        composer.updateRememberedValue(rememberedValue3);
                                    }
                                    ComposerKt.sourceInformationMarkerEnd(composer);
                                    FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen(fundingDetailsViewModel, function2, function1, withdrawals2, loading, (Function0) rememberedValue3, composer, 0);
                                    composer.endReplaceGroup();
                                }
                            } else {
                                composer.startReplaceGroup(2107113553);
                                ComposerKt.sourceInformation(composer, "151@8445L160,154@8669L167,149@8303L709");
                                mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13879getFundingDetailsSelectionSectionIsaTransfersJxLJQgU(), new MfSParam[0]));
                                FundingDetailsState.RequestedIsaTransfers requestedIsaTransfers = (FundingDetailsState.RequestedIsaTransfers) state;
                                ComposerKt.sourceInformationMarkerStart(composer, 206527197, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                                boolean changedInstance4 = composer.changedInstance(fundingDetailsViewModel);
                                Object rememberedValue4 = composer.rememberedValue();
                                if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue4 = new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda12
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$23$lambda$22;
                                            FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$23$lambda$22 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$23$lambda$22(FundingDetailsViewModel.this, (String) obj, (String) obj2);
                                            return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$23$lambda$22;
                                        }
                                    };
                                    composer.updateRememberedValue(rememberedValue4);
                                }
                                Function2 function22 = (Function2) rememberedValue4;
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                ComposerKt.sourceInformationMarkerStart(composer, 206534372, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                                boolean changedInstance5 = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity);
                                Object rememberedValue5 = composer.rememberedValue();
                                if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda13
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$25$lambda$24;
                                            FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$25$lambda$24 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$25$lambda$24(AppRouter.this, componentActivity);
                                            return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$25$lambda$24;
                                        }
                                    };
                                    composer.updateRememberedValue(rememberedValue5);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composer);
                                FundingDetailsISATransfersScreenKt.FundingDetailsISATransfersScreen(requestedIsaTransfers, function22, (Function0) rememberedValue5, function2, function1, composer, 0);
                                composer.endReplaceGroup();
                            }
                        } else {
                            composer.startReplaceGroup(2105323179);
                            ComposerKt.sourceInformation(composer, "129@7042L222,134@7335L681,121@6468L1582");
                            mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13881getFundingDetailsSelectionSectionTransfersJxLJQgU(), new MfSParam[0]));
                            FundingDetailsState.PensionTransfers pensionTransfers = (FundingDetailsState.PensionTransfers) state;
                            List<FindCheckTransferEntity> fctTransfers = pensionTransfers.getFctTransfers();
                            List<TransferEntity> sippTransfers = pensionTransfers.getSippTransfers();
                            String sippApplicationId = pensionTransfers.getSippApplicationId();
                            boolean loading2 = pensionTransfers.getLoading();
                            ComposerKt.sourceInformationMarkerStart(composer, 206482363, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                            boolean changedInstance6 = composer.changedInstance(appRouter) | ((i2 & 14) == 4) | composer.changedInstance(componentActivity);
                            Object rememberedValue6 = composer.rememberedValue();
                            if (changedInstance6 || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue6 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda10
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$17$lambda$16;
                                        FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$17$lambda$16 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$17$lambda$16(FundingDetailsState.this, appRouter, componentActivity);
                                        return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$17$lambda$16;
                                    }
                                };
                                composer.updateRememberedValue(rememberedValue6);
                            }
                            Function0 function0 = (Function0) rememberedValue6;
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            ComposerKt.sourceInformationMarkerStart(composer, 206492198, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                            boolean changedInstance7 = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity) | composer.changed(boxScope);
                            Object rememberedValue7 = composer.rememberedValue();
                            if (changedInstance7 || rememberedValue7 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue7 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda11
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$21$lambda$20;
                                        FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$21$lambda$20 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$21$lambda$20(BoxScope.this, appRouter, componentActivity, (String) obj);
                                        return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$21$lambda$20;
                                    }
                                };
                                composer.updateRememberedValue(rememberedValue7);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer);
                            FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen(fundingDetailsViewModel, function2, function1, fctTransfers, sippTransfers, sippApplicationId, loading2, function0, (Function1) rememberedValue7, composer, 0);
                            composer.endReplaceGroup();
                        }
                    } else {
                        composer.startReplaceGroup(2104441043);
                        ComposerKt.sourceInformation(composer, "114@6081L142,107@5612L611");
                        mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13878getFundingDetailsSelectionSectionBankAccountsJxLJQgU(), new MfSParam[0]));
                        FundingDetailsState.BankAccounts bankAccounts = (FundingDetailsState.BankAccounts) state;
                        List<BankAccountEntity> bankAccounts2 = bankAccounts.getBankAccounts();
                        String destination = bankAccounts.getDestination();
                        boolean loading3 = bankAccounts.getLoading();
                        ComposerKt.sourceInformationMarkerStart(composer, 206451531, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                        boolean changedInstance8 = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity) | ((i2 & 14) == 4);
                        Object rememberedValue8 = composer.rememberedValue();
                        if (changedInstance8 || rememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            rememberedValue8 = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$14$lambda$13;
                                    FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$14$lambda$13 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$14$lambda$13(AppRouter.this, componentActivity, state, (AppRoute) obj);
                                    return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$14$lambda$13;
                                }
                            };
                            composer.updateRememberedValue(rememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer);
                        FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen(fundingDetailsViewModel, function2, function1, bankAccounts2, destination, loading3, (Function1) rememberedValue8, composer, 0);
                        composer.endReplaceGroup();
                    }
                } else {
                    composer.startReplaceGroup(2103643816);
                    ComposerKt.sourceInformation(composer, "100@5250L118,94@4820L548");
                    mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13880getFundingDetailsSelectionSectionRecurringContributionsJxLJQgU(), new MfSParam[0]));
                    FundingDetailsState.RecurringContributions recurringContributions = (FundingDetailsState.RecurringContributions) state;
                    List<RecurringPaymentEntity> recurringContributions2 = recurringContributions.getRecurringContributions();
                    boolean loading4 = recurringContributions.getLoading();
                    ComposerKt.sourceInformationMarkerStart(composer, 206424915, "CC(remember):FundingDetailsScreen.kt#9igjgp");
                    boolean changedInstance9 = composer.changedInstance(appRouter) | composer.changedInstance(componentActivity) | ((i2 & 14) == 4);
                    Object rememberedValue9 = composer.rememberedValue();
                    if (changedInstance9 || rememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue9 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.FundingDetailsScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$12$lambda$11;
                                FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$12$lambda$11 = FundingDetailsScreenKt.FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$12$lambda$11(AppRouter.this, componentActivity, state);
                                return FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$12$lambda$11;
                            }
                        };
                        composer.updateRememberedValue(rememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen(fundingDetailsViewModel, function2, function1, recurringContributions2, loading4, (Function0) rememberedValue9, composer, 0);
                    composer.endReplaceGroup();
                }
            } else {
                composer.startReplaceGroup(2103354369);
                ComposerKt.sourceInformation(composer, "89@4521L35");
                mutableState.setValue(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13883getFundingDetailsSelectionTitleJxLJQgU(), new MfSParam[0]));
                FundingDetailsMenuScreenKt.FundingDetailsMenuScreen(fundingDetailsViewModel, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$12$lambda$11(AppRouter appRouter, ComponentActivity componentActivity, FundingDetailsState fundingDetailsState) {
        AppRouter.navigateTo$default(appRouter, componentActivity, ((FundingDetailsState.RecurringContributions) fundingDetailsState).getCtaClick(), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$14$lambda$13(AppRouter appRouter, ComponentActivity componentActivity, FundingDetailsState fundingDetailsState, AppRoute appRoute) {
        ComponentActivity componentActivity2 = componentActivity;
        if (appRoute == null) {
            appRoute = ((FundingDetailsState.BankAccounts) fundingDetailsState).getCtaClick();
        }
        AppRouter.navigateTo$default(appRouter, componentActivity2, appRoute, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$17$lambda$16(FundingDetailsState fundingDetailsState, AppRouter appRouter, ComponentActivity componentActivity) {
        AppRoute ctaClick = ((FundingDetailsState.PensionTransfers) fundingDetailsState).getCtaClick();
        if (ctaClick != null) {
            AppRouter.navigateTo$default(appRouter, componentActivity, ctaClick, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$21$lambda$20(BoxScope boxScope, AppRouter appRouter, ComponentActivity componentActivity, String str) {
        if (str != null) {
            AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToOnBoardingCallback("?applicationId=" + str), false, 4, null);
        } else {
            AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToNewProductIntroPage(ProductIntroType.SIPP, AppRoute.RouteToNewProductIntroPage.LaunchMode.SkipToNameIsTransfer, null, null, 12, null), false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$23$lambda$22(FundingDetailsViewModel fundingDetailsViewModel, String id, String url) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        fundingDetailsViewModel.onIntent(new FundingDetailsIntent.DownloadISADocument(id, url));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$25$lambda$24(AppRouter appRouter, ComponentActivity componentActivity) {
        AppRouter.navigateTo$default(appRouter, componentActivity, new AppRoute.RouteToAddMoneyTransfer(ProductEntity.IsaCash, null, 2, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$27$lambda$26(AppRouter appRouter, ComponentActivity componentActivity, FundingDetailsState fundingDetailsState) {
        AppRouter.navigateTo$default(appRouter, componentActivity, ((FundingDetailsState.Withdrawals) fundingDetailsState).getCtaClick(), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$30$lambda$29(FundingDetailsState fundingDetailsState, AppRouter appRouter, ComponentActivity componentActivity) {
        AppRoute ctaClick = ((FundingDetailsState.Empty) fundingDetailsState).getCtaClick();
        if (ctaClick != null) {
            AppRouter.navigateTo$default(appRouter, componentActivity, ctaClick, false, 4, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsScreen$lambda$39$lambda$38$lambda$37$lambda$34$lambda$33$lambda$32$lambda$31(FundingDetailsViewModel fundingDetailsViewModel, FundingDetailsState fundingDetailsState) {
        fundingDetailsViewModel.onIntent(((FundingDetailsState.Error) fundingDetailsState).getUserIntent());
        return Unit.INSTANCE;
    }

    private static final FundingDetailsState FundingDetailsScreen$lambda$0(State<? extends FundingDetailsState> state) {
        return state.getValue();
    }
}
