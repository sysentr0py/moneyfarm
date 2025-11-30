package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.fees.StaticFeesEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsCostsAndChargesEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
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
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$fetchCostsAndCharges$1", f = "VMPortfolioRecommendationPreview.kt", i = {1, 1, 3}, l = {622, 627, 639, 651}, m = "invokeSuspend", n = {g.h, "$i$a$-let-VMPortfolioRecommendationPreview$fetchCostsAndCharges$1$2", "modelPortfolioIds"}, s = {"L$1", "I$0", "L$0"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$fetchCostsAndCharges$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$fetchCostsAndCharges$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Continuation<? super VMPortfolioRecommendationPreview$fetchCostsAndCharges$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$fetchCostsAndCharges$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$fetchCostsAndCharges$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x01b1, code lost:
    
        if (r2 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x012d, code lost:
    
        if (r2.emit(new com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState.Loading(r10.m12700smithersCeaDx_A(r11, r12), com.moneyfarm.i18n.MfS.INSTANCE.m12700smithersCeaDx_A(com.moneyfarm.i18n.MfSSmithersKey.INSTANCE.m17832getWizardComponentPortfolioPreviewFeesSubtitleJxLJQgU(), new com.moneyfarm.i18n.MfSParam[0])), r18) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ab, code lost:
    
        if (r2 == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fc, code lost:
    
        if (r2.emit(com.moneyfarm.sections.wizard.components.portfolioPreview.models.CostsAndChargesUiState.Hidden.INSTANCE, r18) == r1) goto L62;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview;
        Object fees;
        MutableStateFlow mutableStateFlow2;
        int i;
        String recommendationId;
        Object postRecommendationExAnteCostsAndCharges;
        Set set;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!CollectionsKt.contains(CollectionsKt.listOf((Object[]) new Product[]{Product.GiaAdvisory, Product.GiaDiscretionary, Product.IsaDiscretionary, Product.JisaDiscretionary, Product.SIPPDiscretionary}), this.this$0.getProduct()) || !FeatureProviders.INSTANCE.isEnabled(new Feature.PortfolioPreviewFees())) {
                mutableStateFlow = this.this$0._costsAndChargesUiDataFlow;
                this.label = 1;
            } else {
                PlatformEntity platformEntity = this.this$0.getDatamanager().getPlatformEntity();
                if (platformEntity != PlatformEntity.GB) {
                    platformEntity = null;
                }
                if (platformEntity != null) {
                    vMPortfolioRecommendationPreview = this.this$0;
                    GetStaticFeesUseCase getStaticFeesUseCase = vMPortfolioRecommendationPreview.getGetStaticFeesUseCase();
                    this.L$0 = vMPortfolioRecommendationPreview;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(platformEntity);
                    this.I$0 = 0;
                    this.label = 2;
                    fees = getStaticFeesUseCase.getFees(platformEntity, this);
                }
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i2 == 2) {
            VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview2 = (VMPortfolioRecommendationPreview) this.L$0;
            ResultKt.throwOnFailure(obj);
            vMPortfolioRecommendationPreview = vMPortfolioRecommendationPreview2;
            fees = obj;
            Either either = (Either) fees;
            if (either instanceof Either.Right) {
                vMPortfolioRecommendationPreview.setStaticFees((StaticFeesEntity) ((Either.Right) either).getValue());
            } else {
                if (either instanceof Either.Left) {
                    vMPortfolioRecommendationPreview.setStaticFees(null);
                    vMPortfolioRecommendationPreview.emitCostsAndChargesError();
                    return Unit.INSTANCE;
                }
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                postRecommendationExAnteCostsAndCharges = obj;
                Either either2 = (Either) postRecommendationExAnteCostsAndCharges;
                VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview3 = this.this$0;
                if (either2.isLeft()) {
                    vMPortfolioRecommendationPreview3.emitCostsAndChargesError();
                }
                VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview4 = this.this$0;
                if (either2.isRight()) {
                    vMPortfolioRecommendationPreview4.setCostsAndCharges(((PortfolioRecommendationsCostsAndChargesEntity) ((Either.Right) either2).getValue()).getCostsAndCharges());
                    vMPortfolioRecommendationPreview4.emitCostsAndCharges();
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            i = 1;
            List<VMPortfolioRecommendationPreview.PortfolioModelParam> portfolioModels = this.this$0.getPortfolioModels();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : portfolioModels) {
                set = VMPortfolioRecommendationPreview.suitableStatuses;
                if (set.contains(((VMPortfolioRecommendationPreview.PortfolioModelParam) obj2).getStatus())) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((VMPortfolioRecommendationPreview.PortfolioModelParam) it.next()).getModelPortfolioId());
            }
            ArrayList arrayList4 = arrayList3;
            PortfolioRecommendationRepository recommendationRepository = this.this$0.getRecommendationRepository();
            recommendationId = this.this$0.getRecommendationId();
            this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList4);
            this.label = 4;
            postRecommendationExAnteCostsAndCharges = recommendationRepository.postRecommendationExAnteCostsAndCharges(recommendationId, CollectionsKt.listOf(Boxing.boxInt(i)), arrayList4, this);
        }
        mutableStateFlow2 = this.this$0._costsAndChargesUiDataFlow;
        MfS.Companion companion = MfS.INSTANCE;
        String m17829getWizardComponentPortfolioPreviewFeesDetailYearJxLJQgU = MfSSmithersKey.INSTANCE.m17829getWizardComponentPortfolioPreviewFeesDetailYearJxLJQgU();
        i = 1;
        MfSParam[] mfSParamArr = {new MfSParam(MfSParam.Key.YearlyPercentageFee.INSTANCE, MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Boxing.boxDouble(0.0d), false, 2, null))};
        this.L$0 = null;
        this.L$1 = null;
        this.label = 3;
    }
}
