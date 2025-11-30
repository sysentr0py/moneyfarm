package com.moneyfarm.sections.certificates.detail;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.interactor.certificates.GetCertificatePurchaseEligibilityUseCase;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.detail.ProductDetailViewModel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$onClickBuy$1$1", f = "ProductDetailViewModel.kt", i = {}, l = {656}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductDetailViewModel$onClickBuy$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ProductDetailViewModel.UiCommonState.CtaAction.Purchase $this_with;
    int label;
    final /* synthetic */ ProductDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailViewModel$onClickBuy$1$1(ProductDetailViewModel productDetailViewModel, ProductDetailViewModel.UiCommonState.CtaAction.Purchase purchase, Continuation<? super ProductDetailViewModel$onClickBuy$1$1> continuation) {
        super(2, continuation);
        this.this$0 = productDetailViewModel;
        this.$this_with = purchase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDetailViewModel$onClickBuy$1$1(this.this$0, this.$this_with, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDetailViewModel$onClickBuy$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        GetCertificatePurchaseEligibilityUseCase getCertificatePurchaseEligibilityUseCase;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        LiveEvent mAppRouterNavigationLiveEvent;
        DetailedInstrumentEntity detailedInstrumentEntity;
        NavigationFlow navigationFlow;
        DetailedInstrumentEntity detailedInstrumentEntity2;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiCommonDetailState;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ProductDetailViewModel.UiCommonState.copy$default((ProductDetailViewModel.UiCommonState) value, false, true, null, 4, null)));
            getCertificatePurchaseEligibilityUseCase = this.this$0.getCertificatePurchaseEligibilityUseCase;
            this.label = 1;
            obj = getCertificatePurchaseEligibilityUseCase.invoke(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mutableStateFlow3 = this.this$0._uiCommonDetailState;
            do {
                value3 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value3, ProductDetailViewModel.UiCommonState.copy$default((ProductDetailViewModel.UiCommonState) value3, true, false, null, 4, null)));
        } else if (either instanceof Either.Right) {
            mutableStateFlow2 = this.this$0._uiCommonDetailState;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, ProductDetailViewModel.UiCommonState.copy$default((ProductDetailViewModel.UiCommonState) value2, true, false, null, 4, null)));
            GetCertificatePurchaseEligibilityUseCase.Eligibility eligibility = (GetCertificatePurchaseEligibilityUseCase.Eligibility) ((Either.Right) either).getValue();
            if (Intrinsics.areEqual(eligibility, GetCertificatePurchaseEligibilityUseCase.Eligibility.Eligible.INSTANCE)) {
                navigationFlow = this.this$0.navigationFlow;
                detailedInstrumentEntity2 = this.this$0.instrumentDetail;
                NavigationFlow.goToRoute$default(navigationFlow, new GsRoute.ProductPurchase(detailedInstrumentEntity2, this.$this_with.getPortfolioId()), null, 2, null);
            } else if (Intrinsics.areEqual(eligibility, GetCertificatePurchaseEligibilityUseCase.Eligibility.NotEligible.INSTANCE)) {
                mAppRouterNavigationLiveEvent = this.this$0.getMAppRouterNavigationLiveEvent();
                String portfolioId = this.$this_with.getPortfolioId();
                detailedInstrumentEntity = this.this$0.instrumentDetail;
                mAppRouterNavigationLiveEvent.postValue(new AppRoute.RouteToPersonalDetailsUpdate("buy-gs-product-flow/" + portfolioId + DomExceptionUtils.SEPARATOR + detailedInstrumentEntity.getId()));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
