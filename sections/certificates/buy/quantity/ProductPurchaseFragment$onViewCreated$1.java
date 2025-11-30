package com.moneyfarm.sections.certificates.buy.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.certificates.buy.quantity.models.ProductPurchaseState;
import defpackage.isNotAttached;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: ProductPurchaseFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$onViewCreated$1", f = "ProductPurchaseFragment.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ProductPurchaseFragment$onViewCreated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ProductPurchaseFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductPurchaseFragment$onViewCreated$1(ProductPurchaseFragment productPurchaseFragment, Continuation<? super ProductPurchaseFragment$onViewCreated$1> continuation) {
        super(2, continuation);
        this.this$0 = productPurchaseFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductPurchaseFragment$onViewCreated$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductPurchaseFragment$onViewCreated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductPurchaseFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment$onViewCreated$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1<T> implements FlowCollector {
        final /* synthetic */ ProductPurchaseFragment this$0;

        AnonymousClass1(ProductPurchaseFragment productPurchaseFragment) {
            this.this$0 = productPurchaseFragment;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(ProductPurchaseState productPurchaseState, Continuation<? super Unit> continuation) {
            ProductPurchaseFragment$onViewCreated$1$1$emit$1 productPurchaseFragment$onViewCreated$1$1$emit$1;
            int i;
            ProductPurchaseViewModel productPurchaseViewModel;
            if (continuation instanceof ProductPurchaseFragment$onViewCreated$1$1$emit$1) {
                productPurchaseFragment$onViewCreated$1$1$emit$1 = (ProductPurchaseFragment$onViewCreated$1$1$emit$1) continuation;
                if ((productPurchaseFragment$onViewCreated$1$1$emit$1.label & Integer.MIN_VALUE) != 0) {
                    productPurchaseFragment$onViewCreated$1$1$emit$1.label -= Integer.MIN_VALUE;
                    Object obj = productPurchaseFragment$onViewCreated$1$1$emit$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = productPurchaseFragment$onViewCreated$1$1$emit$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        productPurchaseViewModel = this.this$0.getProductPurchaseViewModel();
                        StateFlow<ProductPurchaseState> purchaseStateFlow = productPurchaseViewModel.getPurchaseStateFlow();
                        final ProductPurchaseFragment productPurchaseFragment = this.this$0;
                        FlowCollector<? super ProductPurchaseState> flowCollector = new FlowCollector() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseFragment.onViewCreated.1.1.1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                                return emit((ProductPurchaseState) obj2, (Continuation<? super Unit>) continuation2);
                            }

                            public final Object emit(ProductPurchaseState productPurchaseState2, Continuation<? super Unit> continuation2) {
                                ProductPurchaseFragment.this.updateSegmentController(productPurchaseState2.getAllowInputSwitching());
                                ProductPurchaseFragment.this.updateLoadingState(productPurchaseState2.getHasLoadingError());
                                ProductPurchaseFragment.this.updateInstrumentDetails(productPurchaseState2.getHeader().getName(), productPurchaseState2.getHeader().getSubTitle(), productPurchaseState2.getHeader().getLogoUrl());
                                ProductPurchaseFragment.this.updateInputField(productPurchaseState2.getInputMode(), productPurchaseState2.getQuantity(), productPurchaseState2.getAmount(), productPurchaseState2.getInputLabel());
                                ProductPurchaseFragment.this.updateMinAndMultiples(productPurchaseState2.getLotSize(), productPurchaseState2.getLimits());
                                ProductPurchaseFragment.this.updateAvailableToInvest(productPurchaseState2.getLimits());
                                ProductPurchaseFragment.this.updateEstimatedTotal(productPurchaseState2.getTotalAmount());
                                ProductPurchaseFragment.this.updateErrorAlert(productPurchaseState2.getInputState(), productPurchaseState2.getPortfolioId());
                                ProductPurchaseFragment.this.getBinding().productPurchaseReviewCta.setEnabled(Intrinsics.areEqual(productPurchaseState2.getInputState(), ProductPurchaseState.InputState.Valid.INSTANCE) && !(productPurchaseState2.getAdvisoryFees() instanceof LiveDataResult.Loading));
                                return Unit.INSTANCE;
                            }
                        };
                        productPurchaseFragment$onViewCreated$1$1$emit$1.L$0 = SpillingKt.nullOutSpilledVariable(productPurchaseState);
                        productPurchaseFragment$onViewCreated$1$1$emit$1.label = 1;
                        if (purchaseStateFlow.collect(flowCollector, productPurchaseFragment$onViewCreated$1$1$emit$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }
            }
            productPurchaseFragment$onViewCreated$1$1$emit$1 = new ProductPurchaseFragment$onViewCreated$1$1$emit$1(this, continuation);
            Object obj2 = productPurchaseFragment$onViewCreated$1$1$emit$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = productPurchaseFragment$onViewCreated$1$1$emit$1.label;
            if (i != 0) {
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return emit((ProductPurchaseState) obj, (Continuation<? super Unit>) continuation);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductPurchaseViewModel productPurchaseViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            productPurchaseViewModel = this.this$0.getProductPurchaseViewModel();
            StateFlow<ProductPurchaseState> purchaseStateFlow = productPurchaseViewModel.getPurchaseStateFlow();
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            this.label = 1;
            if (isNotAttached.collectLifecycleAware(purchaseStateFlow, lifecycle, new AnonymousClass1(this.this$0), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
