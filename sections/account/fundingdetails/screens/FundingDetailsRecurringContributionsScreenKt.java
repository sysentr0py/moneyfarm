package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.payment.LegacyPaymentMethodEntity;
import com.moneyfarm.domain.entities.payment.RecurringPaymentEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsRecurringContributionsScreen.kt */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u009f\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032A\u0010\u0004\u001a=\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0010X\u008a\u0084\u0002"}, d2 = {"FundingDetailsRecurringContributionsScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "recurringContributions", "", "Lcom/moneyfarm/domain/entities/payment/RecurringPaymentEntity;", "loading", "", "onCtaClick", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "refreshing", "composableItems", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsRecurringContributionsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsRecurringContributionsScreen$lambda$16(FundingDetailsViewModel fundingDetailsViewModel, Function2 function2, Function1 function1, List list, boolean z, Function0 function0, int i, Composer composer, int i2) {
        FundingDetailsRecurringContributionsScreen(fundingDetailsViewModel, function2, function1, list, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsRecurringContributionsScreen(final FundingDetailsViewModel viewModel, final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final List<RecurringPaymentEntity> recurringContributions, final boolean z, final Function0<Unit> onCtaClick, Composer composer, final int i) {
        int i2;
        boolean z2;
        Composer composer2;
        final SmithersContext smithersContext;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(recurringContributions, "recurringContributions");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Composer startRestartGroup = composer.startRestartGroup(-1884787166);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsRecurringContributionsScreen)N(viewModel,showBottomSheet,hideBottomSheet,recurringContributions,loading,onCtaClick)28@1223L7,29@1253L34,30@1336L2699,81@4255L90,76@4041L310:FundingDetailsRecurringContributionsScreen.kt#13vzuu");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(showBottomSheet) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(hideBottomSheet) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(recurringContributions) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onCtaClick) ? 131072 : 65536;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1884787166, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreen (FundingDetailsRecurringContributionsScreen.kt:27)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1195744804, "CC(remember):FundingDetailsRecurringContributionsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1195750125, "CC(remember):FundingDetailsRecurringContributionsScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(recurringContributions);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                final boolean z3 = z2;
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11;
                        FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11(recurringContributions, smithersContext, z3, showBottomSheet, hideBottomSheet, viewModel, mutableState);
                        return FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11;
                    }
                });
                startRestartGroup.updateRememberedValue(rememberedValue2);
            } else {
                smithersContext = smithersContext2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List<FundingDetail> FundingDetailsRecurringContributionsScreen$lambda$13 = FundingDetailsRecurringContributionsScreen$lambda$13((State) rememberedValue2);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16831getRecurringContributionsCtaAddJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1195840924, "CC(remember):FundingDetailsRecurringContributionsScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsRecurringContributionsScreen$lambda$15$lambda$14;
                        FundingDetailsRecurringContributionsScreen$lambda$15$lambda$14 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$15$lambda$14(FundingDetailsViewModel.this);
                        return FundingDetailsRecurringContributionsScreen$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            FundingDetailsTransferListKt.FundingDetailsTransferList(FundingDetailsRecurringContributionsScreen$lambda$13, null, mo10998smithersCeaDx_A, onCtaClick, (Function0) rememberedValue3, composer2, ((i3 >> 6) & 7168) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsRecurringContributionsScreen$lambda$16;
                    FundingDetailsRecurringContributionsScreen$lambda$16 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$16(FundingDetailsViewModel.this, showBottomSheet, hideBottomSheet, recurringContributions, z, onCtaClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsRecurringContributionsScreen$lambda$16;
                }
            });
        }
    }

    private static final void FundingDetailsRecurringContributionsScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11(List list, SmithersContext smithersContext, boolean z, final Function2 function2, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel, final MutableState mutableState) {
        final SmithersContext smithersContext2 = smithersContext;
        List<RecurringPaymentEntity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (final RecurringPaymentEntity recurringPaymentEntity : list2) {
            arrayList.add(new FundingDetail.Item(recurringPaymentEntity.getId(), recurringPaymentEntity.getId(), DomainmodelExtensionsKt.getPaymentMethodLabel(recurringPaymentEntity), null, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, recurringPaymentEntity.getAmount(), false, null, 6, null), null, smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16839getRecurringContributionsItemPaymentDayJxLJQgU(), new MfSParam(MfSParam.Key.Day.INSTANCE, MfStringUtils.INSTANCE.formatNth(recurringPaymentEntity.getPaymentDay()))), smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16833getRecurringContributionsItemFromToJxLJQgU(), new MfSParam(MfSParam.Key.From.INSTANCE, MfS.INSTANCE.smithers(recurringPaymentEntity.getFrom(), new MfSParam[0])), new MfSParam(MfSParam.Key.To.INSTANCE, MfS.INSTANCE.smithers(recurringPaymentEntity.getDestination(), new MfSParam[0]))), null, null, null, null, recurringPaymentEntity.getPaymentMethod() != LegacyPaymentMethodEntity.PSD2 ? new LinkData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16832getRecurringContributionsItemCtaCancelJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9;
                    FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9(RecurringPaymentEntity.this, function2, smithersContext2, function1, fundingDetailsViewModel, mutableState);
                    return FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9;
                }
            }, 2, null) : null, null, z, 12072, null));
            smithersContext2 = smithersContext;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9(final RecurringPaymentEntity recurringPaymentEntity, Function2 function2, final SmithersContext smithersContext, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel, final MutableState mutableState) {
        final String id = recurringPaymentEntity.getId();
        function2.invoke(id, ComposableLambdaKt.composableLambdaInstance(196954551, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext.this, function1, id, fundingDetailsViewModel, recurringPaymentEntity, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext smithersContext, final Function1 function1, final String str, final FundingDetailsViewModel fundingDetailsViewModel, final RecurringPaymentEntity recurringPaymentEntity, final MutableState mutableState, Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C54@3193L317,59@3617L116,50@2708L1063:FundingDetailsRecurringContributionsScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(196954551, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsRecurringContributionsScreen.kt:50)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("tick-02");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16830getRecurringContributionsCancelConfirmationTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16829getRecurringContributionsCancelConfirmationMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16828getRecurringContributionsCancelConfirmationCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 294779540, "CC(remember):FundingDetailsRecurringContributionsScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(str) | composer.changedInstance(fundingDetailsViewModel) | composer.changedInstance(recurringPaymentEntity);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                        FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(Function1.this, str, fundingDetailsViewModel, recurringPaymentEntity, mutableState);
                        return FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pair pair = new Pair(mo10998smithersCeaDx_A3, (Function0) obj);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 294792907, "CC(remember):FundingDetailsRecurringContributionsScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function1) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsRecurringContributionsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = FundingDetailsRecurringContributionsScreenKt.FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this, str);
                        return FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FundingDetailsBottomSheetKt.m18083FundingDetailsBottomSheetWMdw5o4(icon, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, pair, new Pair(mo10998smithersCeaDx_A4, (Function0) rememberedValue2), 0L, 0L, composer, HugeIcons.$stable, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(Function1 function1, String str, FundingDetailsViewModel fundingDetailsViewModel, RecurringPaymentEntity recurringPaymentEntity, MutableState mutableState) {
        function1.invoke(str);
        fundingDetailsViewModel.onIntent(new FundingDetailsIntent.CancelRecurringContribution(recurringPaymentEntity.getId()));
        FundingDetailsRecurringContributionsScreen$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsRecurringContributionsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsRecurringContributionsScreen$lambda$15$lambda$14(FundingDetailsViewModel fundingDetailsViewModel) {
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetRecurringContributions.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final List<FundingDetail> FundingDetailsRecurringContributionsScreen$lambda$13(State<? extends List<FundingDetail.Item>> state) {
        return state.getValue();
    }
}
