package com.moneyfarm.sections.account.fundingdetails.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.ds.composables.SpacersKt;
import com.moneyfarm.ds.composables.models.Tag;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail;
import com.moneyfarm.sections.guidedjourney.composables.OptionKt;
import com.moneyfarm.sections.guidedjourney.shared.OptionStyle;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsBankAccountsScreen.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\u001aÀ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032A\u0010\u0004\u001a=\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00142#\u0010\u0015\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0016¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0018\u001aB\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u001c¨\u0006\u001d²\u0006\u0010\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0010X\u008a\u0084\u0002"}, d2 = {"FundingDetailsBankAccountsScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "bankAccounts", "", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", FirebaseAnalytics.Param.DESTINATION, "loading", "", "navigateTo", "Lcom/moneyfarm/router/AppRoute;", "appRoute", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "BankAccountVerificationBottomSheet", "bankAccountId", "onOptionClick", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "composableItems", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsBankAccountsScreenKt {

    /* compiled from: FundingDetailsBankAccountsScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BankAccountEntity.Status.values().length];
            try {
                iArr[BankAccountEntity.Status.WaitingValidation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BankAccountEntity.Status.ActionRequired.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankAccountVerificationBottomSheet$lambda$19(String str, String str2, Function1 function1, int i, Composer composer, int i2) {
        BankAccountVerificationBottomSheet(str, str2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBankAccountsScreen$lambda$14(FundingDetailsViewModel fundingDetailsViewModel, Function2 function2, Function1 function1, List list, String str, boolean z, Function1 function12, int i, Composer composer, int i2) {
        FundingDetailsBankAccountsScreen(fundingDetailsViewModel, function2, function1, list, str, z, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsBankAccountsScreen(final FundingDetailsViewModel viewModel, final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final List<? extends BankAccountEntity> bankAccounts, final String str, final boolean z, final Function1<? super AppRoute, Unit> navigateTo, Composer composer, final int i) {
        int i2;
        final boolean z2;
        final Function1<? super AppRoute, Unit> function1;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(bankAccounts, "bankAccounts");
        Intrinsics.checkNotNullParameter(navigateTo, "navigateTo");
        Composer startRestartGroup = composer.startRestartGroup(487794874);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsBankAccountsScreen)N(viewModel,showBottomSheet,hideBottomSheet,bankAccounts,destination,loading,navigateTo)37@1645L7,39@1702L2230,88@4155L27,89@4209L80,84@3938L357:FundingDetailsBankAccountsScreen.kt#13vzuu");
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
            i2 |= startRestartGroup.changedInstance(bankAccounts) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 131072 : 65536;
        } else {
            z2 = z;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(navigateTo) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            function1 = navigateTo;
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(487794874, i3, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreen (FundingDetailsBankAccountsScreen.kt:36)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final SmithersContext smithersContext = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619454768, "CC(remember):FundingDetailsBankAccountsScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(bankAccounts);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                function1 = navigateTo;
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List FundingDetailsBankAccountsScreen$lambda$8$lambda$7;
                        FundingDetailsBankAccountsScreen$lambda$8$lambda$7 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$8$lambda$7(bankAccounts, smithersContext, z2, navigateTo, showBottomSheet, str, hideBottomSheet);
                        return FundingDetailsBankAccountsScreen$lambda$8$lambda$7;
                    }
                });
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                function1 = navigateTo;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List<FundingDetail> FundingDetailsBankAccountsScreen$lambda$9 = FundingDetailsBankAccountsScreen$lambda$9((State) rememberedValue);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13080getBankAccountsFooterMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13079getBankAccountsCtaAddJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619531061, "CC(remember):FundingDetailsBankAccountsScreen.kt#9igjgp");
            boolean z3 = (3670016 & i3) == 1048576;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z3 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsBankAccountsScreen$lambda$11$lambda$10;
                        FundingDetailsBankAccountsScreen$lambda$11$lambda$10 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$11$lambda$10(Function1.this);
                        return FundingDetailsBankAccountsScreen$lambda$11$lambda$10;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 619532842, "CC(remember):FundingDetailsBankAccountsScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsBankAccountsScreen$lambda$13$lambda$12;
                        FundingDetailsBankAccountsScreen$lambda$13$lambda$12 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$13$lambda$12(FundingDetailsViewModel.this);
                        return FundingDetailsBankAccountsScreen$lambda$13$lambda$12;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            Function0 function02 = (Function0) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            FundingDetailsTransferListKt.FundingDetailsTransferList(FundingDetailsBankAccountsScreen$lambda$9, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, function0, function02, composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Function1<? super AppRoute, Unit> function12 = function1;
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsBankAccountsScreen$lambda$14;
                    FundingDetailsBankAccountsScreen$lambda$14 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$14(FundingDetailsViewModel.this, showBottomSheet, hideBottomSheet, bankAccounts, str, z, function12, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsBankAccountsScreen$lambda$14;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List FundingDetailsBankAccountsScreen$lambda$8$lambda$7(List list, SmithersContext smithersContext, boolean z, final Function1 function1, final Function2 function2, final String str, final Function1 function12) {
        String iban;
        AlertData alertData;
        List<BankAccountEntity> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (final BankAccountEntity bankAccountEntity : list2) {
            if (bankAccountEntity instanceof BankAccountEntity.GBBankAccountEntity) {
                iban = ((BankAccountEntity.GBBankAccountEntity) bankAccountEntity).getAccountNumber();
            } else {
                if (!(bankAccountEntity instanceof BankAccountEntity.ITBankAccountEntity)) {
                    throw new NoWhenBranchMatchedException();
                }
                iban = ((BankAccountEntity.ITBankAccountEntity) bankAccountEntity).getIban();
            }
            String str2 = iban;
            String id = bankAccountEntity.getId();
            String id2 = bankAccountEntity.getId();
            BankAccountEntity.Status status = bankAccountEntity.getStatus();
            int i = status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
            if (i == 1) {
                alertData = new AlertData(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13083getBankAccountsItemNotificationValidatingJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                }, 2, null);
            } else {
                alertData = i != 2 ? null : new AlertData(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13081getBankAccountsItemNotificationAwaitingDocsJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13082getBankAccountsItemNotificationAwaitingDocsAddJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5;
                        FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5(BankAccountEntity.this, function1, function2, str, function12);
                        return FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                });
            }
            arrayList.add(new FundingDetail.Item(id, id2, null, null, null, null, null, str2, null, null, null, null, null, alertData, z, 8060, null));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5(final BankAccountEntity bankAccountEntity, final Function1 function1, Function2 function2, final String str, final Function1 function12) {
        if (FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardVerifyBankAccountNudge())) {
            function2.invoke(bankAccountEntity.getId(), ComposableLambdaKt.composableLambdaInstance(-460750065, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                    FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(BankAccountEntity.this, str, function12, function1, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3;
                }
            }));
        } else {
            function1.invoke(new AppRoute.RouteToAddBankAccountCallback("?bankAccountId=" + bankAccountEntity.getId()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(final BankAccountEntity bankAccountEntity, String str, final Function1 function1, final Function1 function12, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C65@3278L210,62@3054L434:FundingDetailsBankAccountsScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-460750065, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsBankAccountsScreen.kt:62)");
            }
            String id = bankAccountEntity.getId();
            ComposerKt.sourceInformationMarkerStart(composer, -399172255, "CC(remember):FundingDetailsBankAccountsScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changedInstance(bankAccountEntity) | composer.changed(function12);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = FundingDetailsBankAccountsScreenKt.FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Function1.this, bankAccountEntity, function12, (AppRoute) obj);
                        return FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            BankAccountVerificationBottomSheet(id, str, (Function1) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBankAccountsScreen$lambda$8$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(Function1 function1, BankAccountEntity bankAccountEntity, Function1 function12, AppRoute appRoute) {
        Intrinsics.checkNotNullParameter(appRoute, "appRoute");
        function1.invoke(bankAccountEntity.getId());
        function12.invoke(appRoute);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBankAccountsScreen$lambda$11$lambda$10(Function1 function1) {
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsBankAccountsScreen$lambda$13$lambda$12(FundingDetailsViewModel fundingDetailsViewModel) {
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetBankAccounts.INSTANCE);
        return Unit.INSTANCE;
    }

    public static final void BankAccountVerificationBottomSheet(final String bankAccountId, final String str, final Function1<? super AppRoute, Unit> onOptionClick, Composer composer, final int i) {
        int i2;
        final String str2;
        int i3;
        Intrinsics.checkNotNullParameter(bankAccountId, "bankAccountId");
        Intrinsics.checkNotNullParameter(onOptionClick, "onOptionClick");
        Composer startRestartGroup = composer.startRestartGroup(-1105786542);
        ComposerKt.sourceInformation(startRestartGroup, "C(BankAccountVerificationBottomSheet)N(bankAccountId,destination,onOptionClick)97@4469L7,101@4658L10,102@4704L6,98@4481L254,112@5138L212,104@4740L610,131@5900L10:FundingDetailsBankAccountsScreen.kt#13vzuu");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(bankAccountId) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onOptionClick) ? 256 : 128;
        }
        if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            str2 = bankAccountId;
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1105786542, i2, -1, "com.moneyfarm.sections.account.fundingdetails.screens.BankAccountVerificationBottomSheet (FundingDetailsBankAccountsScreen.kt:96)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext = (SmithersContext) consume;
            int i4 = i2;
            TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13326getDashboardBankAccountVerifyTitleJxLJQgU(), new MfSParam[0]), PaddingKt.m1225paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM(), 7, null), MoneyfarmTheme.INSTANCE.getColors(startRestartGroup, MoneyfarmTheme.$stable).getText().getTitle().m12689getRegular0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, MoneyfarmTheme.$stable).getH6(), startRestartGroup, 0, 0, 65528);
            startRestartGroup = startRestartGroup;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            OptionStyle optionStyle = OptionStyle.Choice;
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13075getBankAccountVerifyTransferTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13073getBankAccountVerifyTransferDescriptionJxLJQgU(), new MfSParam[0]);
            List listOf = CollectionsKt.listOf(new Tag(MfTag.Style.Info, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13074getBankAccountVerifyTransferLabelJxLJQgU(), new MfSParam[0]), null, 4, null));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1803917690, "CC(remember):FundingDetailsBankAccountsScreen.kt#9igjgp");
            int i5 = i4 & 896;
            int i6 = i4 & 14;
            boolean z = (i5 == 256) | (i6 == 4) | ((i4 & b.p) == 32);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit BankAccountVerificationBottomSheet$lambda$16$lambda$15;
                        BankAccountVerificationBottomSheet$lambda$16$lambda$15 = FundingDetailsBankAccountsScreenKt.BankAccountVerificationBottomSheet$lambda$16$lambda$15(Function1.this, bankAccountId, str);
                        return BankAccountVerificationBottomSheet$lambda$16$lambda$15;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            OptionKt.Option(fillMaxWidth$default, optionStyle, null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, listOf, (Function0) rememberedValue, startRestartGroup, (Tag.$stable << 15) | 54, 4);
            if (!FeatureProviders.INSTANCE.isEnabled(new Feature.BankAccountStatementUpload())) {
                i3 = 0;
                str2 = bankAccountId;
                startRestartGroup.startReplaceGroup(-91978000);
            } else {
                startRestartGroup.startReplaceGroup(-86580838);
                ComposerKt.sourceInformation(startRestartGroup, "127@5772L117,120@5435L454");
                Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dimens.Spacing.INSTANCE.m12346getXsD9Ej5fM(), 0.0f, 0.0f, 13, null);
                OptionStyle optionStyle2 = OptionStyle.Choice;
                String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13078getBankAccountVerifyUploadTitleJxLJQgU(), new MfSParam[0]);
                String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13076getBankAccountVerifyUploadDescriptionJxLJQgU(), new MfSParam[0]);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1803897497, "CC(remember):FundingDetailsBankAccountsScreen.kt#9igjgp");
                boolean z2 = (i5 == 256) | (i6 == 4);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    str2 = bankAccountId;
                    rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit BankAccountVerificationBottomSheet$lambda$18$lambda$17;
                            BankAccountVerificationBottomSheet$lambda$18$lambda$17 = FundingDetailsBankAccountsScreenKt.BankAccountVerificationBottomSheet$lambda$18$lambda$17(Function1.this, str2);
                            return BankAccountVerificationBottomSheet$lambda$18$lambda$17;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                } else {
                    str2 = bankAccountId;
                }
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                i3 = 0;
                OptionKt.Option(m1225paddingqDBjuR0$default, optionStyle2, null, mo10998smithersCeaDx_A3, mo10998smithersCeaDx_A4, null, (Function0) rememberedValue2, startRestartGroup, 48, 36);
            }
            startRestartGroup.endReplaceGroup();
            SpacersKt.Spacer16(startRestartGroup, i3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsBankAccountsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit BankAccountVerificationBottomSheet$lambda$19;
                    BankAccountVerificationBottomSheet$lambda$19 = FundingDetailsBankAccountsScreenKt.BankAccountVerificationBottomSheet$lambda$19(str2, str, onOptionClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return BankAccountVerificationBottomSheet$lambda$19;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankAccountVerificationBottomSheet$lambda$16$lambda$15(Function1 function1, String str, String str2) {
        function1.invoke(new AppRoute.RouteToAddMoneyCallback("?source=" + str + "&method=bank-transfer&frequency=one-off&destination=" + str2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BankAccountVerificationBottomSheet$lambda$18$lambda$17(Function1 function1, String str) {
        function1.invoke(new AppRoute.RouteToAddBankAccountCallback("?bankAccountId=" + str));
        return Unit.INSTANCE;
    }

    private static final List<FundingDetail> FundingDetailsBankAccountsScreen$lambda$9(State<? extends List<FundingDetail.Item>> state) {
        return state.getValue();
    }
}
