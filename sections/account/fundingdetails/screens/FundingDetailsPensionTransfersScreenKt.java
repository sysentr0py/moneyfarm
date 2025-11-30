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
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.MonetaryValue;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.LinkSimpleStyle;
import com.moneyfarm.ds.composables.MfTag;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.screens.FundingDetail;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FundingDetailsPensionTransfersScreen.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\u001aÜ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032A\u0010\u0004\u001a=\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\n2#\u0010\u0018\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0019¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0010X\u008a\u0084\u0002"}, d2 = {"FundingDetailsPensionTransfersScreen", "", "viewModel", "Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;", "showBottomSheet", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "id", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "hideBottomSheet", "Lkotlin/Function1;", "fctTransfers", "", "Lcom/moneyfarm/domain/entities/pension/FindCheckTransferEntity;", "sippTransfers", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;", "sippApplicationId", "loading", "", "onCtaClick", "onContinueSippApplicationClick", "(Lcom/moneyfarm/sections/account/fundingdetails/FundingDetailsViewModel;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease", "refreshing", "hasOnHoldItem", "composableItems", "Lcom/moneyfarm/sections/account/fundingdetails/screens/FundingDetail;"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingDetailsPensionTransfersScreenKt {

    /* compiled from: FundingDetailsPensionTransfersScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FindCheckTransferEntity.Status.values().length];
            try {
                iArr[FindCheckTransferEntity.Status.CONFIRMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FindCheckTransferEntity.Status.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TransferEntity.Status.values().length];
            try {
                iArr2[TransferEntity.Status.NotManaged.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TransferEntity.Status.AwaitingForm.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TransferEntity.Status.Progress.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TransferEntity.Status.Completed.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TransferEntity.Status.Rejected.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TransferEntity.Status.Failed.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TransferEntity.Status.Cancelled.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TransferEntity.Status.OnHold.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TransferEntity.Status.Expired.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$48(FundingDetailsViewModel fundingDetailsViewModel, Function2 function2, Function1 function1, List list, List list2, String str, boolean z, Function0 function0, Function1 function12, int i, Composer composer, int i2) {
        FundingDetailsPensionTransfersScreen(fundingDetailsViewModel, function2, function1, list, list2, str, z, function0, function12, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FundingDetailsPensionTransfersScreen(final FundingDetailsViewModel viewModel, final Function2<? super String, ? super Function2<? super Composer, ? super Integer, Unit>, Unit> showBottomSheet, final Function1<? super String, Unit> hideBottomSheet, final List<FindCheckTransferEntity> fctTransfers, final List<TransferEntity> sippTransfers, final String str, final boolean z, final Function0<Unit> onCtaClick, final Function1<? super String, Unit> onContinueSippApplicationClick, Composer composer, final int i) {
        int i2;
        final boolean z2;
        Composer composer2;
        final SmithersContext smithersContext;
        final MutableState mutableState;
        int i3;
        Object derivedStateOf;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(showBottomSheet, "showBottomSheet");
        Intrinsics.checkNotNullParameter(hideBottomSheet, "hideBottomSheet");
        Intrinsics.checkNotNullParameter(fctTransfers, "fctTransfers");
        Intrinsics.checkNotNullParameter(sippTransfers, "sippTransfers");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        Intrinsics.checkNotNullParameter(onContinueSippApplicationClick, "onContinueSippApplicationClick");
        Composer startRestartGroup = composer.startRestartGroup(1481280826);
        ComposerKt.sourceInformation(startRestartGroup, "C(FundingDetailsPensionTransfersScreen)N(viewModel,showBottomSheet,hideBottomSheet,fctTransfers,sippTransfers,sippApplicationId,loading,onCtaClick,onContinueSippApplicationClick)37@1503L7,38@1533L34,39@1593L34,40@1676L16403,289@18417L84,284@18085L422:FundingDetailsPensionTransfersScreen.kt#13vzuu");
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
            i2 |= startRestartGroup.changedInstance(fctTransfers) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(sippTransfers) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(str) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
        } else {
            z2 = z;
        }
        if ((12582912 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onCtaClick) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onContinueSippApplicationClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (!startRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1481280826, i2, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreen (FundingDetailsPensionTransfersScreen.kt:36)");
            }
            ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localSmithers);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            SmithersContext smithersContext2 = (SmithersContext) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1876714972, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1876716892, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            MutableState mutableState3 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1876735917, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed = startRestartGroup.changed(fctTransfers) | startRestartGroup.changed(sippTransfers);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                smithersContext = smithersContext2;
                mutableState = mutableState3;
                i3 = 0;
                derivedStateOf = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        List FundingDetailsPensionTransfersScreen$lambda$44$lambda$43;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43(sippTransfers, fctTransfers, smithersContext, z2, mutableState, showBottomSheet, hideBottomSheet, onContinueSippApplicationClick, str, mutableState2, viewModel);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43;
                    }
                });
                startRestartGroup.updateRememberedValue(derivedStateOf);
            } else {
                smithersContext = smithersContext2;
                mutableState = mutableState3;
                derivedStateOf = rememberedValue3;
                i3 = 0;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            List<FundingDetail> FundingDetailsPensionTransfersScreen$lambda$45 = FundingDetailsPensionTransfersScreen$lambda$45((State) derivedStateOf);
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13830getFundingDetailsPensionTransfersCancelDescriptionJxLJQgU(), new MfSParam[i3]);
            String mo10998smithersCeaDx_A2 = !FundingDetailsPensionTransfersScreen$lambda$4(mutableState) ? smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17564getTransfersCtaAddJxLJQgU(), new MfSParam[i3]) : null;
            Function0<Unit> function0 = !FundingDetailsPensionTransfersScreen$lambda$4(mutableState) ? onCtaClick : null;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1877255310, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(viewModel);
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$47$lambda$46;
                        FundingDetailsPensionTransfersScreen$lambda$47$lambda$46 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$47$lambda$46(FundingDetailsViewModel.this);
                        return FundingDetailsPensionTransfersScreen$lambda$47$lambda$46;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            composer2 = startRestartGroup;
            FundingDetailsTransferListKt.FundingDetailsTransferList(FundingDetailsPensionTransfersScreen$lambda$45, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, function0, (Function0) rememberedValue4, composer2, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FundingDetailsPensionTransfersScreen$lambda$48;
                    FundingDetailsPensionTransfersScreen$lambda$48 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$48(FundingDetailsViewModel.this, showBottomSheet, hideBottomSheet, fctTransfers, sippTransfers, str, z, onCtaClick, onContinueSippApplicationClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FundingDetailsPensionTransfersScreen$lambda$48;
                }
            });
        }
    }

    private static final void FundingDetailsPensionTransfersScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FundingDetailsPensionTransfersScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void FundingDetailsPensionTransfersScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00de, code lost:
    
        if (r1 == null) goto L26;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:66:0x032a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0520  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [com.moneyfarm.sections.account.fundingdetails.screens.AlertData] */
    /* JADX WARN: Type inference failed for: r1v18, types: [kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List FundingDetailsPensionTransfersScreen$lambda$44$lambda$43(List list, List list2, SmithersContext smithersContext, boolean z, MutableState mutableState, final Function2 function2, final Function1 function1, final Function1 function12, final String str, final MutableState mutableState2, final FundingDetailsViewModel fundingDetailsViewModel) {
        MutableState mutableState3;
        boolean z2;
        ArrayList arrayList;
        List plus;
        final FundingDetailsViewModel fundingDetailsViewModel2;
        final SmithersContext smithersContext2;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str3;
        TagData tagData;
        TagData tagData2;
        TagData tagData3;
        String mo10998smithersCeaDx_A;
        int i;
        boolean z3;
        int i2;
        String mo10998smithersCeaDx_A2;
        final String sippDocumentLink;
        int i3;
        String str4;
        boolean z4;
        String str5;
        ?? r10;
        int i4;
        String mo10998smithersCeaDx_A3;
        MonetaryValue monetaryValue;
        String str6;
        String str7;
        String str8;
        ArrayList arrayList4;
        ArrayList arrayList5;
        LinkData linkData;
        TagData tagData4;
        String str9;
        String str10;
        String str11;
        String str12;
        boolean z5;
        LinkData linkData2;
        Double estimatedPensionValue;
        final SmithersContext smithersContext3 = smithersContext;
        boolean z6 = z;
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        List list3 = list;
        int i5 = 1;
        int i6 = 0;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((TransferEntity) it.next()).getStatus() == TransferEntity.Status.OnHold) {
                    mutableState3 = mutableState;
                    z2 = true;
                    break;
                }
            }
        }
        mutableState3 = mutableState;
        z2 = false;
        FundingDetailsPensionTransfersScreen$lambda$5(mutableState3, z2);
        String str13 = "information-circle";
        String str14 = "toString(...)";
        ?? r1 = 0;
        r1 = 0;
        if (!list2.isEmpty()) {
            String uuid = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
            arrayList6.add(new FundingDetail.Title(uuid, smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13867getFundingDetailsPensionTransfersSectionFctTitleJxLJQgU(), new MfSParam[0]), z6));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                final FindCheckTransferEntity findCheckTransferEntity = (FindCheckTransferEntity) it2.next();
                MonetaryValue monetaryValue2 = new MonetaryValue(smithersContext3.currentPlatform(), i6, 2, r1);
                FindCheckTransferEntity.PensionProviderDetails pensionProviderDetails = findCheckTransferEntity.getPensionProviderDetails();
                if (pensionProviderDetails == null || (estimatedPensionValue = pensionProviderDetails.getEstimatedPensionValue()) == null) {
                    i4 = i6;
                } else {
                    monetaryValue2.setValue(isNotAttached.bigDecimal(Double.valueOf(estimatedPensionValue.doubleValue())));
                    String m13860getFundingDetailsPensionTransfersSectionFctItemAmountJxLJQgU = MfSSmithersKey.INSTANCE.m13860getFundingDetailsPensionTransfersSectionFctItemAmountJxLJQgU();
                    MfSParam[] mfSParamArr = new MfSParam[i5];
                    i4 = i6;
                    mfSParamArr[i4] = new MfSParam(MfSParam.Key.Value.INSTANCE, monetaryValue2.get_formattedValueWithoutCurrency());
                    mo10998smithersCeaDx_A3 = smithersContext3.mo10998smithersCeaDx_A(m13860getFundingDetailsPensionTransfersSectionFctItemAmountJxLJQgU, mfSParamArr);
                }
                mo10998smithersCeaDx_A3 = smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13865xb9595eee(), new MfSParam[i4]);
                String str15 = mo10998smithersCeaDx_A3;
                FindCheckTransferEntity.PensionProviderDetails pensionProviderDetails2 = findCheckTransferEntity.getPensionProviderDetails();
                String pensionProvider = pensionProviderDetails2 != null ? pensionProviderDetails2.getPensionProvider() : null;
                String str16 = pensionProvider;
                if (str16 == null || str16.length() == 0) {
                    FindCheckTransferEntity.EmployerDetails employerDetails = findCheckTransferEntity.getEmployerDetails();
                    pensionProvider = employerDetails != null ? employerDetails.getEmployerName() : null;
                }
                String str17 = pensionProvider;
                String uuid2 = findCheckTransferEntity.getId().toString();
                Intrinsics.checkNotNullExpressionValue(uuid2, str14);
                String uuid3 = findCheckTransferEntity.getId().toString();
                int i7 = WhenMappings.$EnumSwitchMapping$0[findCheckTransferEntity.getStatus().ordinal()];
                if (i7 == 1) {
                    monetaryValue = monetaryValue2;
                    str6 = uuid2;
                    str7 = str13;
                    str8 = str14;
                    arrayList4 = arrayList6;
                    arrayList5 = arrayList7;
                    linkData = null;
                    tagData4 = new TagData(smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13864xfbf5a6b0(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                } else if (i7 != 2) {
                    monetaryValue = monetaryValue2;
                    str6 = uuid2;
                    str7 = str13;
                    str8 = str14;
                    arrayList4 = arrayList6;
                    arrayList5 = arrayList7;
                    linkData = null;
                    tagData4 = null;
                } else {
                    final String cancellationReason = findCheckTransferEntity.getCancellationReason();
                    if (cancellationReason == null) {
                        cancellationReason = "other-reason";
                    }
                    monetaryValue = monetaryValue2;
                    str8 = str14;
                    arrayList4 = arrayList6;
                    arrayList5 = arrayList7;
                    str7 = str13;
                    findCheckTransferEntity = findCheckTransferEntity;
                    str6 = uuid2;
                    linkData = null;
                    tagData4 = new TagData(smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13862x43d2bfcf(), new MfSParam[0]), MfTag.Style.Negative, HugeIcons.INSTANCE.getIcon(str13), new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11;
                            FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11(Function2.this, findCheckTransferEntity, smithersContext3, cancellationReason, function1);
                            return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11;
                        }
                    });
                }
                String currencySymbol$app_playStoreRelease = monetaryValue.getCurrencySymbol$app_playStoreRelease();
                String str18 = str17 == null ? "" : str17;
                if (WhenMappings.$EnumSwitchMapping$0[findCheckTransferEntity.getStatus().ordinal()] == 1) {
                    z5 = false;
                    str9 = currencySymbol$app_playStoreRelease;
                    str10 = str18;
                    str11 = str7;
                    str12 = str8;
                    linkData2 = new LinkData(smithersContext3.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13863x446904b8(), new MfSParam[0]), LinkSimpleStyle.Normal.INSTANCE, new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17;
                            FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17(Function2.this, findCheckTransferEntity, smithersContext3, function1, function12, str, mutableState2);
                            return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17;
                        }
                    });
                } else {
                    str9 = currencySymbol$app_playStoreRelease;
                    str10 = str18;
                    str11 = str7;
                    str12 = str8;
                    z5 = false;
                    linkData2 = linkData;
                }
                ArrayList arrayList9 = arrayList4;
                z6 = z;
                arrayList9.add(new FundingDetail.Item(str6, uuid3, null, tagData4, str9, str15, null, null, str10, null, null, null, linkData2, null, z, 11972, null));
                smithersContext3 = smithersContext;
                arrayList6 = arrayList9;
                list3 = list3;
                r1 = linkData;
                str13 = str11;
                str14 = str12;
                arrayList7 = arrayList5;
                arrayList8 = arrayList8;
                i5 = 1;
                i6 = 0;
            }
        }
        String str19 = r1;
        String str20 = str13;
        String str21 = str14;
        ArrayList arrayList10 = arrayList7;
        ArrayList arrayList11 = arrayList8;
        List<TransferEntity> list4 = list3;
        ArrayList arrayList12 = arrayList6;
        if (list.isEmpty()) {
            arrayList = arrayList10;
        } else {
            String uuid4 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uuid4, str21);
            int i8 = 0;
            SmithersContext smithersContext4 = smithersContext;
            arrayList = arrayList10;
            arrayList.add(new FundingDetail.Title(uuid4, smithersContext4.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13875getFundingDetailsPensionTransfersSectionTransferTitleJxLJQgU(), new MfSParam[0]), z6));
            if (FundingDetailsPensionTransfersScreen$lambda$4(mutableState)) {
                String uuid5 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(uuid5, str21);
                fundingDetailsViewModel2 = fundingDetailsViewModel;
                arrayList.add(new FundingDetail.InfoCard(uuid5, smithersContext4.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13870getFundingDetailsPensionTransfersSectionSippCardTitleJxLJQgU(), new MfSParam[0]), smithersContext4.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13869x36be32cc(), new MfSParam[0]), smithersContext4.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13868getFundingDetailsPensionTransfersSectionSippCardCtaJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$19;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$19 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$19(FundingDetailsViewModel.this);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$19;
                    }
                }));
            } else {
                fundingDetailsViewModel2 = fundingDetailsViewModel;
            }
            for (final TransferEntity transferEntity : list4) {
                String id = transferEntity.getId();
                String id2 = transferEntity.getId();
                String formatDateMedium = MfStringUtils.INSTANCE.formatDateMedium(new Date(transferEntity.getRequestDate()));
                String str22 = formatDateMedium == null ? "" : formatDateMedium;
                switch (WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()]) {
                    case 1:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17577getTransfersItemStatusNotManagedJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                        tagData3 = tagData;
                        String formatAmount$default = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                            mo10998smithersCeaDx_A = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13874getFundingDetailsPensionTransfersSectionTransferLabelJxLJQgU(), new MfSParam[0]);
                        } else {
                            mo10998smithersCeaDx_A = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13871getFundingDetailsPensionTransfersSectionTransferFctLabelJxLJQgU(), new MfSParam[0]);
                        }
                        String str23 = mo10998smithersCeaDx_A;
                        boolean z7 = transferEntity.getStatus() == TransferEntity.Status.OnHold;
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3 || i == 4 || i == 8) {
                            z3 = true;
                            i2 = 0;
                            mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        } else {
                            mo10998smithersCeaDx_A2 = str19;
                            z3 = true;
                            i2 = 0;
                        }
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                            i3 = i2;
                            str4 = formatAmount$default;
                            z4 = z7;
                            str5 = str22;
                            r10 = new AlertData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17570getTransfersItemNotificationSignatureTextJxLJQgU(), new MfSParam[i2]), smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17569getTransfersItemNotificationSignatureCtaJxLJQgU(), new MfSParam[i2]), new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40;
                                    FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40(TransferEntity.this, function2, smithersContext2, function1, fundingDetailsViewModel, sippDocumentLink, mutableState2);
                                    return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40;
                                }
                            });
                        } else {
                            i3 = i2;
                            str4 = formatAmount$default;
                            z4 = z7;
                            str5 = str22;
                            r10 = str19;
                        }
                        FundingDetail.PensionItem pensionItem = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName, str23, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 2:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData2 = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17571getTransfersItemStatusAwaitingFormJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                        tagData3 = tagData2;
                        String formatAmount$default2 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName2 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str232 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                            break;
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem2 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName2, str232, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem2);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 3:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData3 = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17576getTransfersItemStatusInProgressJxLJQgU(), new MfSParam[0]), MfTag.Style.Neutral, null, null, 12, null);
                        String formatAmount$default22 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName22 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str2322 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem22 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName22, str2322, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem22);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 4:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData3 = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17573getTransfersItemStatusCompletedJxLJQgU(), new MfSParam[0]), MfTag.Style.Positive, null, null, 12, null);
                        String formatAmount$default222 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName222 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str23222 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem222 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName222, str23222, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem222);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 5:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17578getTransfersItemStatusRejectedJxLJQgU(), new MfSParam[0]), MfTag.Style.Negative, null, null, 12, null);
                        tagData3 = tagData;
                        String formatAmount$default2222 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName2222 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str232222 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem2222 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName2222, str232222, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem2222);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 6:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData2 = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17575getTransfersItemStatusFailedJxLJQgU(), new MfSParam[0]), MfTag.Style.Negative, null, null, 12, null);
                        tagData3 = tagData2;
                        String formatAmount$default22222 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName22222 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str2322222 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem22222 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName22222, str2322222, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem22222);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 7:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        arrayList3 = arrayList;
                        str3 = str20;
                        tagData3 = new TagData(smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17572getTransfersItemStatusCancelledJxLJQgU(), new MfSParam[0]), MfTag.Style.Negative, null, null, 12, null);
                        String formatAmount$default222222 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName222222 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str23222222 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem222222 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName222222, str23222222, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem222222);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 8:
                        smithersContext2 = smithersContext4;
                        str2 = id;
                        arrayList2 = arrayList12;
                        str3 = str20;
                        String mo10998smithersCeaDx_A4 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17579getTransfersItemStatusWaitingSippActivationJxLJQgU(), new MfSParam[0]);
                        String m13872x775ed952 = MfSSmithersKey.INSTANCE.m13872x775ed952();
                        MfSParam[] mfSParamArr2 = new MfSParam[1];
                        MfSParam.Key.DaysLeft daysLeft = MfSParam.Key.DaysLeft.INSTANCE;
                        Long expirationDate = transferEntity.getExpirationDate();
                        arrayList3 = arrayList;
                        mfSParamArr2[0] = new MfSParam(daysLeft, expirationDate != null ? isNotAttached.daysUntil(expirationDate.longValue()) : 0L);
                        tagData3 = new TagData(mo10998smithersCeaDx_A4 + " · " + smithersContext2.mo10998smithersCeaDx_A(m13872x775ed952, mfSParamArr2), MfTag.Style.Neutral, HugeIcons.INSTANCE.getIcon(str3), new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26;
                                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26(TransferEntity.this, function2, smithersContext2, function1, fundingDetailsViewModel);
                                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26;
                            }
                        });
                        String formatAmount$default2222222 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName2222222 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str232222222 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem2222222 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName2222222, str232222222, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem2222222);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    case 9:
                        String str24 = str20;
                        str2 = id;
                        arrayList2 = arrayList12;
                        str3 = str24;
                        smithersContext2 = smithersContext4;
                        final FundingDetailsViewModel fundingDetailsViewModel3 = fundingDetailsViewModel2;
                        tagData3 = new TagData(smithersContext4.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17574getTransfersItemStatusExpiredJxLJQgU(), new MfSParam[i8]), MfTag.Style.Negative, HugeIcons.INSTANCE.getIcon(str24), new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33;
                                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33(TransferEntity.this, function2, smithersContext2, function1, fundingDetailsViewModel3);
                                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33;
                            }
                        });
                        arrayList3 = arrayList;
                        String formatAmount$default22222222 = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null);
                        String providerName22222222 = transferEntity.getProviderName();
                        if (transferEntity.getTransferInSource() == TransferEntity.TransferInSource.Customer) {
                        }
                        String str2322222222 = mo10998smithersCeaDx_A;
                        if (transferEntity.getStatus() == TransferEntity.Status.OnHold) {
                        }
                        i = WhenMappings.$EnumSwitchMapping$1[transferEntity.getStatus().ordinal()];
                        if (i != 3) {
                        }
                        z3 = true;
                        i2 = 0;
                        mo10998smithersCeaDx_A2 = smithersContext2.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13873x3b09636f(), new MfSParam(MfSParam.Key.Value.INSTANCE, transferEntity.getPensionReference()));
                        sippDocumentLink = transferEntity.getSippDocumentLink();
                        if (sippDocumentLink != null) {
                        }
                        FundingDetail.PensionItem pensionItem22222222 = new FundingDetail.PensionItem(str2, id2, str5, tagData3, str4, providerName22222222, str2322222222, mo10998smithersCeaDx_A2, z4, r10, z6);
                        arrayList = arrayList3;
                        arrayList.add(pensionItem22222222);
                        smithersContext4 = smithersContext;
                        z6 = z;
                        fundingDetailsViewModel2 = fundingDetailsViewModel;
                        str20 = str3;
                        arrayList12 = arrayList2;
                        i8 = i3;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        ArrayList arrayList13 = arrayList12;
        if (FundingDetailsPensionTransfersScreen$lambda$4(mutableState)) {
            plus = CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList13);
        } else {
            plus = CollectionsKt.plus((Collection) arrayList13, (Iterable) arrayList);
        }
        arrayList11.addAll(plus);
        return CollectionsKt.toList(arrayList11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11(Function2 function2, final FindCheckTransferEntity findCheckTransferEntity, final SmithersContext smithersContext, final String str, final Function1 function1) {
        function2.invoke(findCheckTransferEntity.getId() + "_cancelled", ComposableLambdaKt.composableLambdaInstance(-644029330, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10;
                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10(SmithersContext.this, str, function1, findCheckTransferEntity, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10(SmithersContext smithersContext, String str, final Function1 function1, final FindCheckTransferEntity findCheckTransferEntity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C89@5086L176,84@4521L791:FundingDetailsPensionTransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-644029330, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsPensionTransfersScreen.kt:84)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13852getFundingDetailsPensionTransfersCancelledInfoTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.m12703constructorimpl("fundingDetails.pensionTransfers.cancellationReason." + str), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -436875650, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changedInstance(findCheckTransferEntity);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10$lambda$9$lambda$8;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10$lambda$9$lambda$8 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10$lambda$9$lambda$8(Function1.this, findCheckTransferEntity);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10$lambda$9$lambda$8;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FundingDetailsBottomSheetKt.m18083FundingDetailsBottomSheetWMdw5o4(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, null, new Pair(mo10998smithersCeaDx_A3, (Function0) rememberedValue), 0L, 0L, composer, 3078, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$11$lambda$10$lambda$9$lambda$8(Function1 function1, FindCheckTransferEntity findCheckTransferEntity) {
        function1.invoke(findCheckTransferEntity.getId() + "_cancelled");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17(Function2 function2, final FindCheckTransferEntity findCheckTransferEntity, final SmithersContext smithersContext, final Function1 function1, final Function1 function12, final String str, final MutableState mutableState) {
        String uuid = findCheckTransferEntity.getId().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        function2.invoke(uuid, ComposableLambdaKt.composableLambdaInstance(63956141, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16;
                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16(SmithersContext.this, function1, findCheckTransferEntity, function12, str, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16(SmithersContext smithersContext, final Function1 function1, final FindCheckTransferEntity findCheckTransferEntity, final Function1 function12, final String str, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C117@6935L348,122@7402L161,113@6428L1185:FundingDetailsPensionTransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(63956141, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsPensionTransfersScreen.kt:113)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13859getFundingDetailsPensionTransfersOnHoldInfoTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13858getFundingDetailsPensionTransfersOnHoldInfoDescriptionJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13857getFundingDetailsPensionTransfersOnHoldInfoCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1332327529, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changedInstance(findCheckTransferEntity) | composer.changed(function12) | composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12(Function1.this, findCheckTransferEntity, function12, str, mutableState);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pair pair = new Pair(mo10998smithersCeaDx_A3, (Function0) rememberedValue);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1332342286, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function1) | composer.changedInstance(findCheckTransferEntity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(Function1.this, findCheckTransferEntity);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FundingDetailsBottomSheetKt.m18083FundingDetailsBottomSheetWMdw5o4(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, pair, new Pair(mo10998smithersCeaDx_A4, (Function0) rememberedValue2), 0L, 0L, composer, 6, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12(Function1 function1, FindCheckTransferEntity findCheckTransferEntity, Function1 function12, String str, MutableState mutableState) {
        String uuid = findCheckTransferEntity.getId().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        function1.invoke(uuid);
        function12.invoke(str);
        FundingDetailsPensionTransfersScreen$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(Function1 function1, FindCheckTransferEntity findCheckTransferEntity) {
        String uuid = findCheckTransferEntity.getId().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        function1.invoke(uuid);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$19(FundingDetailsViewModel fundingDetailsViewModel) {
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GoToSippOnboarding.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26(TransferEntity transferEntity, Function2 function2, final SmithersContext smithersContext, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel) {
        final String id = transferEntity.getId();
        function2.invoke(id, ComposableLambdaKt.composableLambdaInstance(-321868278, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24;
                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24(SmithersContext.this, function1, id, fundingDetailsViewModel, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24(SmithersContext smithersContext, final Function1 function1, final String str, final FundingDetailsViewModel fundingDetailsViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C188@12035L256,192@12410L140,184@11493L1107:FundingDetailsPensionTransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-321868278, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsPensionTransfersScreen.kt:184)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13877x4bee846c(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13876xc0a51790(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13868getFundingDetailsPensionTransfersSectionSippCardCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -77750646, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(str) | composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20(Function1.this, str, fundingDetailsViewModel);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pair pair = new Pair(mo10998smithersCeaDx_A3, (Function0) rememberedValue);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -77738762, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function1) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(Function1.this, str);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FundingDetailsBottomSheetKt.m18083FundingDetailsBottomSheetWMdw5o4(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, pair, new Pair(mo10998smithersCeaDx_A4, (Function0) rememberedValue2), 0L, 0L, composer, 6, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$21$lambda$20(Function1 function1, String str, FundingDetailsViewModel fundingDetailsViewModel) {
        function1.invoke(str);
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GoToSippOnboarding.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33(TransferEntity transferEntity, Function2 function2, final SmithersContext smithersContext, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel) {
        final String id = transferEntity.getId();
        function2.invoke(id, ComposableLambdaKt.composableLambdaInstance(913811659, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31;
                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31(SmithersContext.this, function1, id, fundingDetailsViewModel, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31(SmithersContext smithersContext, final Function1 function1, final String str, final FundingDetailsViewModel fundingDetailsViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C211@13811L259,215@14189L140,207@13301L1078:FundingDetailsPensionTransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(913811659, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsPensionTransfersScreen.kt:207)");
            }
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13856getFundingDetailsPensionTransfersExpiredInfoTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13854getFundingDetailsPensionTransfersExpiredInfoDescriptionJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13853getFundingDetailsPensionTransfersExpiredInfoCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1999694094, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(str) | composer.changedInstance(fundingDetailsViewModel);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27(Function1.this, str, fundingDetailsViewModel);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pair pair = new Pair(mo10998smithersCeaDx_A3, (Function0) rememberedValue);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, 1999706071, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function1) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Function1.this, str);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FundingDetailsBottomSheetKt.m18083FundingDetailsBottomSheetWMdw5o4(null, mo10998smithersCeaDx_A, mo10998smithersCeaDx_A2, pair, new Pair(mo10998smithersCeaDx_A4, (Function0) rememberedValue2), 0L, 0L, composer, 6, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$28$lambda$27(Function1 function1, String str, FundingDetailsViewModel fundingDetailsViewModel) {
        function1.invoke(str);
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GoToFindCheckTransfer.INSTANCE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$33$lambda$32$lambda$31$lambda$30$lambda$29(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40(final TransferEntity transferEntity, Function2 function2, final SmithersContext smithersContext, final Function1 function1, final FundingDetailsViewModel fundingDetailsViewModel, final String str, final MutableState mutableState) {
        final String id = transferEntity.getId();
        function2.invoke(id, ComposableLambdaKt.composableLambdaInstance(290401243, true, new Function2() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38;
                FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38(SmithersContext.this, function1, id, fundingDetailsViewModel, transferEntity, str, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38;
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38(SmithersContext smithersContext, final Function1 function1, final String str, final FundingDetailsViewModel fundingDetailsViewModel, final TransferEntity transferEntity, final String str2, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C253@16901L361,258@17377L132,249@16434L1121:FundingDetailsPensionTransfersScreen.kt#13vzuu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(290401243, i, -1, "com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FundingDetailsPensionTransfersScreen.kt:249)");
            }
            HugeIcons icon = HugeIcons.INSTANCE.getIcon("tick-02");
            String mo10998smithersCeaDx_A = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17567getTransfersDownloadConfirmationTitleJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A2 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17566getTransfersDownloadConfirmationMarkdownJxLJQgU(), new MfSParam[0]);
            String mo10998smithersCeaDx_A3 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17565getTransfersDownloadConfirmationCtaJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -97262940, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed = composer.changed(function1) | composer.changed(str) | composer.changedInstance(fundingDetailsViewModel) | composer.changedInstance(transferEntity) | composer.changed(str2);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34(Function1.this, str, fundingDetailsViewModel, transferEntity, str2, mutableState);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34;
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Pair pair = new Pair(mo10998smithersCeaDx_A3, (Function0) rememberedValue);
            String mo10998smithersCeaDx_A4 = smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]);
            ComposerKt.sourceInformationMarkerStart(composer, -97247937, "CC(remember):FundingDetailsPensionTransfersScreen.kt#9igjgp");
            boolean changed2 = composer.changed(function1) | composer.changed(str);
            Object rememberedValue2 = composer.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.account.fundingdetails.screens.FundingDetailsPensionTransfersScreenKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
                        FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36 = FundingDetailsPensionTransfersScreenKt.FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(Function1.this, str);
                        return FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36;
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
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$35$lambda$34(Function1 function1, String str, FundingDetailsViewModel fundingDetailsViewModel, TransferEntity transferEntity, String str2, MutableState mutableState) {
        function1.invoke(str);
        fundingDetailsViewModel.onIntent(new FundingDetailsIntent.DownloadPDF(transferEntity.getId(), str2, transferEntity.getType()));
        FundingDetailsPensionTransfersScreen$lambda$2(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$44$lambda$43$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FundingDetailsPensionTransfersScreen$lambda$47$lambda$46(FundingDetailsViewModel fundingDetailsViewModel) {
        fundingDetailsViewModel.onIntent(FundingDetailsIntent.GetPensionTransfers.INSTANCE);
        return Unit.INSTANCE;
    }

    private static final List<FundingDetail> FundingDetailsPensionTransfersScreen$lambda$45(State<? extends List<? extends FundingDetail>> state) {
        return (List) state.getValue();
    }
}
