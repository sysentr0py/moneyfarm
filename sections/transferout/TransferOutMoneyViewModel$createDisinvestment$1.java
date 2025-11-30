package com.moneyfarm.sections.transferout;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.sections.transferout.model.TransferOutResultStatus;
import com.moneyfarm.sections.transferout.model.TransferOutResultUIModel;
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
/* compiled from: TransferOutMoneyViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferout.TransferOutMoneyViewModel$createDisinvestment$1", f = "TransferOutMoneyViewModel.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class TransferOutMoneyViewModel$createDisinvestment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ double $amount;
    int label;
    final /* synthetic */ TransferOutMoneyViewModel this$0;

    /* compiled from: TransferOutMoneyViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioDisinvestmentRequestEntity.Status.values().length];
            try {
                iArr[PortfolioDisinvestmentRequestEntity.Status.Cancelled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioDisinvestmentRequestEntity.Status.Pending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioDisinvestmentRequestEntity.Status.Completed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOutMoneyViewModel$createDisinvestment$1(TransferOutMoneyViewModel transferOutMoneyViewModel, double d, Continuation<? super TransferOutMoneyViewModel$createDisinvestment$1> continuation) {
        super(2, continuation);
        this.this$0 = transferOutMoneyViewModel;
        this.$amount = d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferOutMoneyViewModel$createDisinvestment$1(this.this$0, this.$amount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferOutMoneyViewModel$createDisinvestment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        LiveDataResult failure;
        LiveEvent liveEvent;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getPortfolioRepository().createDisinvestmentRequests(this.this$0.getPortfolioId(), this.$amount, this);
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
        TransferOutMoneyViewModel transferOutMoneyViewModel = this.this$0;
        double d = this.$amount;
        if (either instanceof Either.Right) {
            PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity = (PortfolioDisinvestmentRequestEntity) ((Either.Right) either).getValue();
            int i2 = WhenMappings.$EnumSwitchMapping$0[portfolioDisinvestmentRequestEntity.getStatus().ordinal()];
            if (i2 == 1) {
                mutableLiveData2 = transferOutMoneyViewModel.mResultLiveData;
                mutableLiveData2.postValue(new TransferOutResultUIModel(0.0d, TransferOutResultStatus.Rejected));
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mutableLiveData3 = transferOutMoneyViewModel.mResultLiveData;
                mutableLiveData3.postValue(new TransferOutResultUIModel(d, TransferOutResultStatus.Executed));
            }
            failure = new LiveDataResult.Success(portfolioDisinvestmentRequestEntity);
        } else if (either instanceof Either.Left) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            mutableLiveData = transferOutMoneyViewModel.mResultLiveData;
            mutableLiveData.postValue(new TransferOutResultUIModel(0.0d, TransferOutResultStatus.Rejected));
            failure = new LiveDataResult.Failure(mfErrorEntity);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        liveEvent = this.this$0.mDisinvestmentResultLiveData;
        liveEvent.setValue(failure);
        return Unit.INSTANCE;
    }
}
