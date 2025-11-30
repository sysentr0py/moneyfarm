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
import com.moneyfarm.domain.entities.payment.WithdrawalEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: FundingDetailsWithdrawalsScreen.kt */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a\u009f\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032A\u0010\u0004\u001a=\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0010X\u008a\u0084\u0002"}, d2 = {"FundingDetailsWithdrawalsScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "withdrawals", "", "Lcom/moneyfarm/domain/entities/payment/WithdrawalEntity;", "loading", "", "onCtaClick", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "refreshing", "composableItems", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsWithdrawalsScreenKt {

    /* compiled from: FundingDetailsWithdrawalsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WithdrawalEntity.Status.values().length];
            try {
                iArr[WithdrawalEntity.Status.Canceled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WithdrawalEntity.Status.Completed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WithdrawalEntity.Status.Executed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WithdrawalEntity.Status.Executing.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WithdrawalEntity.Status.Failed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WithdrawalEntity.Status.Pending.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsWithdrawalsScreen$lambda$16(FundingDetailsViewModel fundingDetailsViewModel, Function2 function2, Function1 function1, List list, boolean z, Function0 function0, int i, Composer composer, int i2) {
        FundingDetailsWithdrawalsScreen(fundingDetailsViewModel, function2, function1, list, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsWithdrawalsScreen(final FundingDetailsViewModel viewModel, final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final List<WithdrawalEntity> withdrawals, final boolean z, final Function0<Unit> onCtaClick, Composer composer, final int i) {
        int i2;
        boolean z2;
        Composer composer2;
        final SmithersContext smithersContext;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(withdrawals, "withdrawals");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Composer startRestartGroup = composer.startRestartGroup(2097745474);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsWithdrawalsScreen)N(viewModel,showBottomSheet,hideBottomSheet,withdrawals,loading,onCtaClick)27@1114L7,28@1144L34,29@1227L3140,82@4576L79,77@4373L288:FundingDetailsWithdrawalsScreen.kt#13vzuu");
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
            i2 |= startRestartGroup.changedInstance(withdrawals) ? 2048 : 1024;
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
                ComposerKt.traceEventStart(2097745474, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreen (FundingDetailsWithdrawalsScreen.kt:26)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1593750212, "CC(remember):FundingDetailsWithdrawalsScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1593755974, "CC(remember):FundingDetailsWithdrawalsScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(withdrawals);
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                final boolean z3 = z2;
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List FundingDetailsWithdrawalsScreen$lambda$12$lambda$11;
                        FundingDetailsWithdrawalsScreen$lambda$12$lambda$11 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$12$lambda$11(withdrawals, smithersContext, z3, showBottomSheet, hideBottomSheet, viewModel, mutableState);
                        return FundingDetailsWithdrawalsScreen$lambda$12$lambda$11;
                    }
                });
                startRestartGroup.updateRememberedValue(rememberedValue2);
            } else {
                smithersContext = smithersContext2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List<FundingDetail> FundingDetailsWithdrawalsScreen$lambda$13 = FundingDetailsWithdrawalsScreen$lambda$13((State) rememberedValue2);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17606getWithdrawalsCtaAddJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1593860081, "CC(remember):FundingDetailsWithdrawalsScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsWithdrawalsScreen$lambda$15$lambda$14;
                        FundingDetailsWithdrawalsScreen$lambda$15$lambda$14 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$15$lambda$14(FundingDetailsViewModel.this);
                        return FundingDetailsWithdrawalsScreen$lambda$15$lambda$14;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            FundingDetailsTransferListKt.FundingDetailsTransferList(FundingDetailsWithdrawalsScreen$lambda$13, null, mo10998smithersCeaDx_A, onCtaClick, (Function0) rememberedValue3, composer2, ((i3 >> 6) & 7168) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsWithdrawalsScreen$lambda$16;
                    FundingDetailsWithdrawalsScreen$lambda$16 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$16(FundingDetailsViewModel.this, showBottomSheet, hideBottomSheet, withdrawals, z, onCtaClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsWithdrawalsScreen$lambda$16;
                }
            });
        }
    }

    private static final void FundingDetailsWithdrawalsScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List FundingDetailsWithdrawalsScreen$lambda$12$lambda$11(List list, SmithersContext smithersContext, boolean z, final Function2 function2, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel, final MutableState mutableState) {
        TagData tagData;
        final SmithersContext smithersContext2 = smithersContext;
        List<WithdrawalEntity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (final WithdrawalEntity withdrawalEntity : list2) {
            String id = withdrawalEntity.getId();
            String id2 = withdrawalEntity.getId();
            String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(withdrawalEntity.getRequestDate());
            switch (WhenMappings.$EnumSwitchMapping$0[withdrawalEntity.getStatus().ordinal()]) {
                case 1:
                    tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17609getWithdrawalsItemStatusCancelledJxLJQgU(), new MfSParam[0]), MfTag.Style.Negative, null, null, 12, null);
                    break;
                case 2:
                    tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17610getWithdrawalsItemStatusCompletedJxLJQgU(), new MfSParam[0]), MfTag.Style.Positive, null, null, 12, null);
                    break;
                case 3:
                    tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17611getWithdrawalsItemStatusExecutedJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                    break;
                case 4:
                    tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17612getWithdrawalsItemStatusExecutingJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                    break;
                case 5:
                    tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17613getWithdrawalsItemStatusFailedJxLJQgU(), new MfSParam[0]), MfTag.Style.Negative, null, null, 12, null);
                    break;
                case 6:
                    tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17620getWithdrawalsItemStatusPendingJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            arrayList.add(new FundingDetail.Item(id, id2, formatDateMedium, tagData, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, withdrawalEntity.getAmount(), false, null, 6, null), null, null, smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17608getWithdrawalsItemDestinationJxLJQgU(), new MfSParam(MfSParam.Key.Reference.INSTANCE, StringsKt.takeLast(withdrawalEntity.getReference(), 4))), null, null, null, null, withdrawalEntity.getStatus() == WithdrawalEntity.Status.Pending ? new LinkData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16832getRecurringContributionsItemCtaCancelJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9;
                    FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9(WithdrawalEntity.this, function2, smithersContext2, function1, fundingDetailsViewModel, mutableState);
                    return FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9;
                }
            }, 2, null) : null, null, z, 12128, null));
            smithersContext2 = smithersContext;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9(final WithdrawalEntity withdrawalEntity, Function2 function2, final SmithersContext smithersContext, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel, final MutableState mutableState) {
        final String id = withdrawalEntity.getId();
        function2.invoke(id, ComposableLambdaKt.composableLambdaInstance(1789689507, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
                FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext.this, function1, id, fundingDetailsViewModel, withdrawalEntity, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(SmithersContext smithersContext, final Function1 function1, final String str, final FundingDetailsViewModel fundingDetailsViewModel, final WithdrawalEntity withdrawalEntity, final MutableState mutableState, Composer composer, int i) {
        Object obj;
        ComposerKt.sourceInformation(composer, "C56@3548L295,61@3950L116,52@3113L991:FundingDetailsWithdrawalsScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1789689507, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsWithdrawalsScreen.kt:52)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("tick-02");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17605getWithdrawalsCancelConfirmationTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17604getWithdrawalsCancelConfirmationMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17603getWithdrawalsCancelConfirmationCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1904713258, "CC(remember):FundingDetailsWithdrawalsScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(str) | composer.changedInstance(fundingDetailsViewModel) | composer.changedInstance(withdrawalEntity);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                        FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(Function1.this, str, fundingDetailsViewModel, withdrawalEntity, mutableState);
                        return FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pair pair = new Pair(mo10998smithersCeaDx_A3, (Function0) obj);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1904725943, "CC(remember):FundingDetailsWithdrawalsScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function1) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsWithdrawalsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = FundingDetailsWithdrawalsScreenKt.FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1.this, str);
                        return FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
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
    public static final Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(Function1 function1, String str, FundingDetailsViewModel fundingDetailsViewModel, WithdrawalEntity withdrawalEntity, MutableState mutableState) {
        function1.invoke(str);
        fundingDetailsViewModel.onIntent(new FundingDetailsIntent.CancelWithdrawal(withdrawalEntity.getId()));
        FundingDetailsWithdrawalsScreen$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsWithdrawalsScreen$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsWithdrawalsScreen$lambda$15$lambda$14(FundingDetailsViewModel fundingDetailsViewModel) {
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetWithdrawals.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final List<FundingDetail> FundingDetailsWithdrawalsScreen$lambda$13(State<? extends List<FundingDetail.Item>> state) {
        return state.getValue();
    }
}
