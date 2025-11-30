package com.moneyfarm.sections.account.fundingdetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsIntent;
import com.moneyfarm.sections.account.fundingdetails.actions.FundingDetailsState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FundingDetailsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.fundingdetails.FundingDetailsViewModel$getIsaTransfers$1", f = "FundingDetailsViewModel.kt", i = {}, l = {334}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class FundingDetailsViewModel$getIsaTransfers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ FundingDetailsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FundingDetailsViewModel$getIsaTransfers$1(FundingDetailsViewModel fundingDetailsViewModel, Continuation<? super FundingDetailsViewModel$getIsaTransfers$1> continuation) {
        super(2, continuation);
        this.this$0 = fundingDetailsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FundingDetailsViewModel$getIsaTransfers$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FundingDetailsViewModel$getIsaTransfers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        TransferIsaRepository transferIsaRepository;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow.setValue(new FundingDetailsState.RequestedIsaTransfers(true, CollectionsKt.emptyList()));
            transferIsaRepository = this.this$0.transferIsaRepository;
            this.label = 1;
            obj = transferIsaRepository.getTransfers(this);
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
        FundingDetailsViewModel fundingDetailsViewModel = this.this$0;
        if (either.isRight()) {
            List list = (List) ((Either.Right) either).getValue();
            if (!list.isEmpty()) {
                mutableStateFlow4 = fundingDetailsViewModel._state;
                mutableStateFlow4.setValue(new FundingDetailsState.RequestedIsaTransfers(false, list));
            } else {
                mutableStateFlow3 = fundingDetailsViewModel._state;
                mutableStateFlow3.setValue(new FundingDetailsState.Empty(HugeIcons.INSTANCE.getIcon("arrow-down-02"), MfSSmithersKey.INSTANCE.m14130getIsaTransfersPlaceholderEmptyTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m14129getIsaTransfersPlaceholderEmptyMarkdownJxLJQgU(), MfSSmithersKey.INSTANCE.m14128getIsaTransfersPlaceholderEmptyCtaJxLJQgU(), new AppRoute.RouteToAddMoneyTransfer(ProductEntity.IsaCash, null, 2, null), null));
            }
        }
        FundingDetailsViewModel fundingDetailsViewModel2 = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow2 = fundingDetailsViewModel2._state;
            mutableStateFlow2.setValue(new FundingDetailsState.Error(FundingDetailsIntent.GetRequestedISATransfers.INSTANCE));
        }
        return Unit.INSTANCE;
    }
}
