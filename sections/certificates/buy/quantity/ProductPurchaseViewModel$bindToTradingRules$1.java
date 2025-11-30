package com.moneyfarm.sections.certificates.buy.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.repository.InstrumentTradingRulesRepository;
import com.moneyfarm.sections.certificates.buy.quantity.models.ProductPurchaseState;
import java.math.BigDecimal;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductPurchaseViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$bindToTradingRules$1", f = "ProductPurchaseViewModel.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductPurchaseViewModel$bindToTradingRules$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ProductPurchaseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductPurchaseViewModel$bindToTradingRules$1(ProductPurchaseViewModel productPurchaseViewModel, Continuation<? super ProductPurchaseViewModel$bindToTradingRules$1> continuation) {
        super(2, continuation);
        this.this$0 = productPurchaseViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductPurchaseViewModel$bindToTradingRules$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductPurchaseViewModel$bindToTradingRules$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StateFlow stateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            stateFlow = this.this$0.tradingRulesFlow;
            final ProductPurchaseViewModel productPurchaseViewModel = this.this$0;
            this.label = 1;
            if (stateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.certificates.buy.quantity.ProductPurchaseViewModel$bindToTradingRules$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((LiveDataResult<InstrumentTradingRulesRepository.Rules>) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final Object emit(LiveDataResult<InstrumentTradingRulesRepository.Rules> liveDataResult, Continuation<? super Unit> continuation) {
                    MutableStateFlow mutableStateFlow;
                    boolean z;
                    ProductPurchaseState.InputState inputState;
                    LiveDataResult.ErrorException errorException = null;
                    if (liveDataResult != null) {
                        if (liveDataResult instanceof LiveDataResult.ErrorException) {
                            errorException = new LiveDataResult.ErrorException(((LiveDataResult.ErrorException) liveDataResult).getErr());
                        } else if (liveDataResult instanceof LiveDataResult.Failure) {
                            errorException = new LiveDataResult.Failure(((LiveDataResult.Failure) liveDataResult).getErr());
                        } else if (liveDataResult instanceof LiveDataResult.Loading) {
                            LiveDataResult.Loading loading = (LiveDataResult.Loading) liveDataResult;
                            errorException = new LiveDataResult.Loading(loading.getLoading(), loading.getLoadingMessage());
                        } else if (liveDataResult instanceof LiveDataResult.Success) {
                            InstrumentTradingRulesRepository.Rules rules = (InstrumentTradingRulesRepository.Rules) ((LiveDataResult.Success) liveDataResult).getData();
                            if (rules instanceof InstrumentTradingRulesRepository.Rules.Detailed) {
                                InstrumentTradingRulesRepository.Rules.Detailed detailed = (InstrumentTradingRulesRepository.Rules.Detailed) rules;
                                BigDecimal availableCashToInvest = detailed.m11253unboximpl().getAmountRule().getAvailableCashToInvest();
                                if (availableCashToInvest == null) {
                                    availableCashToInvest = detailed.m11253unboximpl().getTradableCash();
                                }
                                BigDecimal minimum = detailed.m11253unboximpl().getAmountRule().getMinimum();
                                BigDecimal maximumAllowedInvestment = detailed.m11253unboximpl().getAmountRule().getMaximumAllowedInvestment();
                                if (maximumAllowedInvestment == null) {
                                    maximumAllowedInvestment = BigDecimal.ZERO;
                                }
                                Intrinsics.checkNotNull(maximumAllowedInvestment);
                                BigDecimal maximumSuitableInvestment = detailed.m11253unboximpl().getAmountRule().getMaximumSuitableInvestment();
                                if (maximumSuitableInvestment == null) {
                                    maximumSuitableInvestment = BigDecimal.ZERO;
                                }
                                Intrinsics.checkNotNull(maximumSuitableInvestment);
                                errorException = new LiveDataResult.Success(new ProductPurchaseState.TradingLimits(availableCashToInvest, minimum, maximumAllowedInvestment, maximumSuitableInvestment));
                            } else {
                                if (!(rules instanceof InstrumentTradingRulesRepository.Rules.Simple)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                errorException = new LiveDataResult.ErrorException(null);
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    LiveDataResult liveDataResult2 = errorException;
                    mutableStateFlow = ProductPurchaseViewModel.this.mPurchaseStateFlow;
                    ProductPurchaseViewModel productPurchaseViewModel2 = ProductPurchaseViewModel.this;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        ProductPurchaseViewModel productPurchaseViewModel3 = productPurchaseViewModel2;
                        ProductPurchaseState productPurchaseState = (ProductPurchaseState) value;
                        if ((liveDataResult2 instanceof LiveDataResult.ErrorException) || (liveDataResult2 instanceof LiveDataResult.Failure)) {
                            z = true;
                        } else {
                            if (!(liveDataResult2 instanceof LiveDataResult.Loading) && !(liveDataResult2 instanceof LiveDataResult.Success) && liveDataResult2 != null) {
                                throw new NoWhenBranchMatchedException();
                            }
                            z = false;
                        }
                        ProductPurchaseState copy$default = ProductPurchaseState.copy$default(productPurchaseState, null, null, null, null, liveDataResult2, null, 0, null, null, null, false, z, null, 6127, null);
                        inputState = productPurchaseViewModel3.getInputState(copy$default, copy$default.getAmount(), copy$default.getQuantity());
                        if (mutableStateFlow.compareAndSet(value, ProductPurchaseState.copy$default(copy$default, null, null, null, null, null, null, 0, null, null, inputState, false, false, null, 7679, null))) {
                            return Unit.INSTANCE;
                        }
                        productPurchaseViewModel2 = productPurchaseViewModel3;
                    }
                }
            }, this) == coroutine_suspended) {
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
