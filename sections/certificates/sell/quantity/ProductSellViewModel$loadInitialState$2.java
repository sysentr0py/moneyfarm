package com.moneyfarm.sections.certificates.sell.quantity;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.certificates.sell.quantity.models.ProductSellState;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.Iterator;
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
/* compiled from: ProductSellViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.certificates.sell.quantity.ProductSellViewModel$loadInitialState$2", f = "ProductSellViewModel.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ProductSellViewModel$loadInitialState$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ GetComplexProductMetaDataUseCase.ComplexProductCommon $metaData;
    final /* synthetic */ ProductSellState $state;
    int label;
    final /* synthetic */ ProductSellViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSellViewModel$loadInitialState$2(ProductSellViewModel productSellViewModel, ProductSellState productSellState, GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon, Continuation<? super ProductSellViewModel$loadInitialState$2> continuation) {
        super(2, continuation);
        this.this$0 = productSellViewModel;
        this.$state = productSellState;
        this.$metaData = complexProductCommon;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductSellViewModel$loadInitialState$2(this.this$0, this.$state, this.$metaData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductSellViewModel$loadInitialState$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        Object portfolioDetail;
        MutableStateFlow mutableStateFlow;
        Object value;
        String str;
        Object obj2;
        MutableStateFlow mutableStateFlow2;
        Number tradableQuantity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userDataSource = this.this$0.userDataSource;
            this.label = 1;
            portfolioDetail = userDataSource.getPortfolioDetail(this.$state.getPortfolioId(), this);
            if (portfolioDetail == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            portfolioDetail = obj;
        }
        Either either = (Either) portfolioDetail;
        ProductSellViewModel productSellViewModel = this.this$0;
        ProductSellState productSellState = this.$state;
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon = this.$metaData;
        if (either instanceof Either.Right) {
            Iterator<T> it = ((PortfolioDefinition) ((Either.Right) either).getValue()).getHoldings().iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.areEqual(((PortfolioDefinition.Holding) obj2).getInstrument().getId(), complexProductCommon.getId())) {
                    break;
                }
            }
            PortfolioDefinition.Holding holding = (PortfolioDefinition.Holding) obj2;
            int intValue = (holding == null || (tradableQuantity = holding.getTradableQuantity()) == null) ? 0 : tradableQuantity.intValue();
            mutableStateFlow2 = productSellViewModel._stateFlow;
            while (true) {
                Object value2 = mutableStateFlow2.getValue();
                ProductSellState.Info info = productSellState.getInfo();
                String m13199getCertificateSellPageAmountInfoMaxQuantityJxLJQgU = MfSSmithersKey.INSTANCE.m13199getCertificateSellPageAmountInfoMaxQuantityJxLJQgU();
                MfSParam[] mfSParamArr = new MfSParam[i2];
                mfSParamArr[0] = new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, intValue);
                ProductSellState.Info copy$default = ProductSellState.Info.copy$default(info, str, isNotAttached.m4toTextrcJrKQc(m13199getCertificateSellPageAmountInfoMaxQuantityJxLJQgU, mfSParamArr), i2, str);
                String str2 = str;
                if (mutableStateFlow2.compareAndSet(value2, ProductSellState.copy$default(productSellState, false, null, ProductSellState.Certificate.copy$default(productSellState.getProduct(), null, null, null, new BigDecimal(intValue), 7, null), null, 0, null, null, false, copy$default, 250, null))) {
                    break;
                }
                str = str2;
                i2 = 1;
            }
        } else if (either instanceof Either.Left) {
            mutableStateFlow = productSellViewModel._stateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ProductSellState.copy$default(productSellState, false, null, null, null, 0, null, null, true, null, 382, null)));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
