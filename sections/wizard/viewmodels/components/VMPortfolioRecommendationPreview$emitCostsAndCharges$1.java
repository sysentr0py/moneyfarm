package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.domain.fees.CommonPricing2025StaticFees;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState;
import com.moneyfarm.sections.wizard.components.portfolioPreview.utils.CostsAndChargesWrapper;
import com.moneyfarm.sections.wizard.components.portfolioPreview.utils.CostsAndChargesWrapperKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$emitCostsAndCharges$1", f = "VMPortfolioRecommendationPreview.kt", i = {0}, l = {688}, m = "invokeSuspend", n = {"wrapper"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$emitCostsAndCharges$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* compiled from: VMPortfolioRecommendationPreview.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.GB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentStyle.values().length];
            try {
                iArr2[InvestmentStyle.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$emitCostsAndCharges$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Continuation<? super VMPortfolioRecommendationPreview$emitCostsAndCharges$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$emitCostsAndCharges$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$emitCostsAndCharges$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        HugeIcons icon;
        int i;
        int i2;
        CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple simple;
        CostsAndChargesWrapper costsAndChargesWrapper;
        CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple simple2;
        Pair pair;
        char c;
        CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple simple3;
        CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple simple4;
        String m17811xbf3d0df0;
        String m17809xf17a2474;
        int i3;
        CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple simple5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            CostsAndChargesWrapper costsAndChargesWrapper2 = new CostsAndChargesWrapper(this.this$0.getDatamanager().getPlatformEntity(), this.this$0.getModelPortfolioId(), this.this$0.getCostsAndCharges(), this.this$0.getStaticFees());
            mutableStateFlow = this.this$0._costsAndChargesUiDataFlow;
            String totalChargeLabel = costsAndChargesWrapper2.getTotalChargeLabel();
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17832getWizardComponentPortfolioPreviewFeesSubtitleJxLJQgU(), new MfSParam[0]);
            int i5 = WhenMappings.$EnumSwitchMapping$0[this.this$0.getDatamanager().getPlatformEntity().ordinal()];
            if (i5 == 1) {
                icon = HugeIcons.INSTANCE.getIcon("pound-square");
            } else {
                if (i5 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                icon = HugeIcons.INSTANCE.getIcon("euro-square");
            }
            HugeIcons hugeIcons = icon;
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17824getWizardComponentPortfolioPreviewFeesBreakdownTitleJxLJQgU(), new MfSParam[0]);
            List listOf = CollectionsKt.listOf((Object[]) new CostsAndChargesUiState.Success.Breakdown.Segment[]{new CostsAndChargesUiState.Success.Breakdown.Segment(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17827getWizardComponentPortfolioPreviewFeesBreakdownYearlyJxLJQgU(), new MfSParam[0]), CostsAndChargesUiState.Success.Breakdown.Segment.Type.YEARLY), new CostsAndChargesUiState.Success.Breakdown.Segment(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17806getWizardComponentPortfolioPreviewFeesBreakdownMonthlyJxLJQgU(), new MfSParam[0]), CostsAndChargesUiState.Success.Breakdown.Segment.Type.MONTHLY)});
            CostsAndChargesUiState.Success.Breakdown.Table[] tableArr = new CostsAndChargesUiState.Success.Breakdown.Table[3];
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17820x8e84488b(), new MfSParam[0]);
            CostsAndChargesUiState.Success.Breakdown.Table.Entry[] entryArr = new CostsAndChargesUiState.Success.Breakdown.Table.Entry[4];
            PortfolioRecommendationsCostsAndChargesEntity.Item serviceOngoingCharge = costsAndChargesWrapper2.getServiceOngoingCharge();
            if (serviceOngoingCharge != null) {
                i2 = 2;
                i = 1;
                simple = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17815x2b34e1d8(), new MfSParam[0]), CostsAndChargesWrapperKt.yearlyPercentage(serviceOngoingCharge), CostsAndChargesWrapperKt.monthlyAmount(serviceOngoingCharge), null, 8, null);
            } else {
                i = 1;
                i2 = 2;
                simple = null;
            }
            entryArr[0] = simple;
            entryArr[i] = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17805x7046a41(), new MfSParam[0]), null, null, 6, null);
            entryArr[i2] = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17826x976d352c(), new MfSParam[0]), null, null, 6, null);
            entryArr[3] = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Free(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17807xbf9d38fe(), new MfSParam[0]), null, null, 6, null);
            tableArr[0] = new CostsAndChargesUiState.Success.Breakdown.Table(m12700smithersCeaDx_A3, CollectionsKt.listOfNotNull((Object[]) entryArr), null, null, 12, null);
            int i6 = WhenMappings.$EnumSwitchMapping$0[this.this$0.getDatamanager().getPlatformEntity().ordinal()];
            if (i6 == i) {
                costsAndChargesWrapper = costsAndChargesWrapper2;
                PortfolioRecommendationsCostsAndChargesEntity.Item serviceGlobalCustody = costsAndChargesWrapper.getServiceGlobalCustody();
                if (serviceGlobalCustody != null) {
                    String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17812x66b6adb7(), new MfSParam[0]);
                    StaticFeesEntity.Custody staticCustodyFee = costsAndChargesWrapper.getStaticCustodyFee();
                    simple2 = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple(m12700smithersCeaDx_A4, CostsAndChargesWrapperKt.yearlyPercentage(serviceGlobalCustody), CostsAndChargesWrapperKt.monthlyAmount(serviceGlobalCustody), staticCustodyFee != null ? CommonPricing2025StaticFees.INSTANCE.itemCaption(staticCustodyFee) : null);
                } else {
                    simple2 = null;
                }
                pair = TuplesKt.to(CollectionsKt.listOfNotNull(simple2), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17813xd5aaf3b2(), new MfSParam[0]));
            } else {
                if (i6 != i2) {
                    throw new NoWhenBranchMatchedException();
                }
                PortfolioRecommendationsCostsAndChargesEntity.Item serviceWealthPlatform = costsAndChargesWrapper2.getServiceWealthPlatform();
                if (serviceWealthPlatform != null) {
                    i3 = 0;
                    costsAndChargesWrapper = costsAndChargesWrapper2;
                    simple5 = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17816x255b7723(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17818x9a71519a(), new MfSParam(MfSParam.Key.Value.INSTANCE, CostsAndChargesWrapperKt.monthlyAmount(serviceWealthPlatform))), CostsAndChargesWrapperKt.monthlyAmount(serviceWealthPlatform), null, 8, null);
                } else {
                    costsAndChargesWrapper = costsAndChargesWrapper2;
                    i3 = 0;
                    simple5 = null;
                }
                pair = TuplesKt.to(CollectionsKt.listOfNotNull(simple5), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17817x1ef5fc1e(), new MfSParam[i3]));
            }
            if (((Collection) pair.getFirst()).isEmpty()) {
                pair = null;
            }
            tableArr[1] = pair != null ? new CostsAndChargesUiState.Success.Breakdown.Table(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17822x8064293b(), new MfSParam[0]), (List) pair.component1(), (String) pair.component2(), null, 8, null) : null;
            CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple[] simpleArr = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple[2];
            PortfolioRecommendationsCostsAndChargesEntity.Item productOngoingCharge = costsAndChargesWrapper.getProductOngoingCharge();
            if (productOngoingCharge != null) {
                VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = this.this$0;
                MfS.Companion companion = MfS.INSTANCE;
                if (WhenMappings.$EnumSwitchMapping$1[vMPortfolioRecommendationPreview.getInvestmentStyle().ordinal()] == 1) {
                    m17809xf17a2474 = MfSSmithersKey.INSTANCE.m17808xa2d6e3de();
                } else {
                    m17809xf17a2474 = MfSSmithersKey.INSTANCE.m17809xf17a2474();
                }
                c = 0;
                simple3 = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple(companion.m12700smithersCeaDx_A(m17809xf17a2474, new MfSParam[0]), CostsAndChargesWrapperKt.yearlyPercentage(productOngoingCharge), CostsAndChargesWrapperKt.monthlyAmount(productOngoingCharge), null, 8, null);
            } else {
                c = 0;
                simple3 = null;
            }
            simpleArr[c] = simple3;
            PortfolioRecommendationsCostsAndChargesEntity.Item productTransactionCost = costsAndChargesWrapper.getProductTransactionCost();
            if (productTransactionCost != null) {
                VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview2 = this.this$0;
                MfS.Companion companion2 = MfS.INSTANCE;
                if (WhenMappings.$EnumSwitchMapping$1[vMPortfolioRecommendationPreview2.getInvestmentStyle().ordinal()] == 1) {
                    m17811xbf3d0df0 = MfSSmithersKey.INSTANCE.m17810xe4a1eb5a();
                } else {
                    m17811xbf3d0df0 = MfSSmithersKey.INSTANCE.m17811xbf3d0df0();
                }
                simple4 = new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple(companion2.m12700smithersCeaDx_A(m17811xbf3d0df0, new MfSParam[0]), CostsAndChargesWrapperKt.yearlyPercentage(productTransactionCost), CostsAndChargesWrapperKt.monthlyAmount(productTransactionCost), null, 8, null);
            } else {
                simple4 = null;
            }
            simpleArr[1] = simple4;
            List listOfNotNull = CollectionsKt.listOfNotNull((Object[]) simpleArr);
            List list = !listOfNotNull.isEmpty() ? listOfNotNull : null;
            tableArr[2] = list != null ? new CostsAndChargesUiState.Success.Breakdown.Table(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17821xd4f530d4(), new MfSParam[0]), list, null, this.this$0.getMoreInfoOtherFees(costsAndChargesWrapper.getProductTransactionCost()), 4, null) : null;
            List listOfNotNull2 = CollectionsKt.listOfNotNull((Object[]) tableArr);
            String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17823x7041908(), new MfSParam[0]);
            String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17825getWizardComponentPortfolioPreviewFeesBreakdownTotalJxLJQgU(), new MfSParam[0]);
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            Iterator<T> it = costsAndChargesWrapper.getAllCostsAndCharges().iterator();
            double d = 0.0d;
            double d2 = 0.0d;
            while (it.hasNext()) {
                d2 += ((PortfolioRecommendationsCostsAndChargesEntity.Item) it.next()).getPercentage().doubleValue();
            }
            String formatPercentage$default = MfStringUtils.formatPercentage$default(mfStringUtils, Boxing.boxDouble(d2), false, 2, null);
            MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
            Iterator<T> it2 = costsAndChargesWrapper.getAllCostsAndCharges().iterator();
            while (it2.hasNext()) {
                d += ((PortfolioRecommendationsCostsAndChargesEntity.Item) it2.next()).getAmount().doubleValue();
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(costsAndChargesWrapper);
            this.label = 1;
            if (mutableStateFlow.emit(new CostsAndChargesUiState.Success(totalChargeLabel, m12700smithersCeaDx_A, hugeIcons, new CostsAndChargesUiState.Success.Breakdown(m12700smithersCeaDx_A2, listOf, listOfNotNull2, new CostsAndChargesUiState.Success.Breakdown.Table(m12700smithersCeaDx_A5, CollectionsKt.listOf(new CostsAndChargesUiState.Success.Breakdown.Table.Entry.Simple(m12700smithersCeaDx_A6, formatPercentage$default, MfStringUtils.formatAmount$default(mfStringUtils2, d / 12, false, false, (String) null, false, 30, (Object) null), null, 8, null)), null, this.this$0.getMoreInfoTotalFees(), 4, null), new CostsAndChargesUiState.Success.Breakdown.FeesAlert(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17798xc5f5eada(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17797x538d5862(), new MfSParam[0]), this.this$0.getDatamanager().getPlatformEntity(), this.this$0.getProductMapper().mapFrom(this.this$0.getProduct())))), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
