package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$deletePortfolio$1$1", f = "PortfolioDetailViewModel.kt", i = {}, l = {1523}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$deletePortfolio$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$deletePortfolio$1$1(PortfolioDetailViewModel portfolioDetailViewModel, AccountEntity accountEntity, Continuation<? super PortfolioDetailViewModel$deletePortfolio$1$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$account = accountEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$deletePortfolio$1$1(this.this$0, this.$account, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$deletePortfolio$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        UserDataSource userDataSource;
        String str;
        MutableLiveData mutableLiveData2;
        UserDataSource userDataSource2;
        String str2;
        UserDataSource userDataSource3;
        MutableLiveData mutableLiveData3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mPortfolioDeleteLiveData;
            mutableLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
            userDataSource = this.this$0.userDataSource;
            str = this.this$0.portfolioId;
            this.label = 1;
            obj = userDataSource.closePortfolio(str, this);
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
        PortfolioDetailViewModel portfolioDetailViewModel = this.this$0;
        AccountEntity accountEntity = this.$account;
        if (either instanceof Either.Right) {
            userDataSource2 = portfolioDetailViewModel.userDataSource;
            str2 = portfolioDetailViewModel.portfolioId;
            userDataSource2.clearPortfolio(str2);
            userDataSource3 = portfolioDetailViewModel.userDataSource;
            userDataSource3.clearAccount(accountEntity.getId());
            mutableLiveData3 = portfolioDetailViewModel.mPortfolioDeleteLiveData;
            mutableLiveData3.setValue(new LiveDataResult.Success(null));
        } else if (either instanceof Either.Left) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            mutableLiveData2 = portfolioDetailViewModel.mPortfolioDeleteLiveData;
            mutableLiveData2.setValue(new LiveDataResult.Failure(mfErrorEntity));
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }
}
