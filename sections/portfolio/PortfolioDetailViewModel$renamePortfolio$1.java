package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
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
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$renamePortfolio$1", f = "PortfolioDetailViewModel.kt", i = {}, l = {1511}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$renamePortfolio$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $newName;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$renamePortfolio$1(PortfolioDetailViewModel portfolioDetailViewModel, String str, Continuation<? super PortfolioDetailViewModel$renamePortfolio$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$newName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$renamePortfolio$1(this.this$0, this.$newName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$renamePortfolio$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        UserDataSource userDataSource;
        String str;
        MutableLiveData mutableLiveData3;
        LiveDataResult failure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mPortfolioRenameLiveData;
            mutableLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
            mutableLiveData2 = this.this$0.mPortfolioRenameLiveData;
            userDataSource = this.this$0.userDataSource;
            str = this.this$0.portfolioId;
            this.L$0 = mutableLiveData2;
            this.label = 1;
            Object renamePortfolio = userDataSource.renamePortfolio(str, this.$newName, this);
            if (renamePortfolio == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData3 = mutableLiveData2;
            obj = renamePortfolio;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData3 = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            failure = new LiveDataResult.Success(Unit.INSTANCE);
        } else if (either instanceof Either.Left) {
            failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        mutableLiveData3.setValue(failure);
        return Unit.INSTANCE;
    }
}
