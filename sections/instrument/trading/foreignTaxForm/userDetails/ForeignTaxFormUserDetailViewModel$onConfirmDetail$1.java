package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentType;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxNavigationEvent;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxUserDetailState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForeignTaxFormUserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserDetailViewModel$onConfirmDetail$1", f = "ForeignTaxFormUserViewModel.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ForeignTaxFormUserDetailViewModel$onConfirmDetail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ForeignTaxFormUserDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeignTaxFormUserDetailViewModel$onConfirmDetail$1(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel, Continuation<? super ForeignTaxFormUserDetailViewModel$onConfirmDetail$1> continuation) {
        super(2, continuation);
        this.this$0 = foreignTaxFormUserDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForeignTaxFormUserDetailViewModel$onConfirmDetail$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ForeignTaxFormUserDetailViewModel$onConfirmDetail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        ForeignTaxFormRepository foreignTaxFormRepository;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._state;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ForeignTaxUserDetailState.Loading.INSTANCE));
            foreignTaxFormRepository = this.this$0.foreignTaxFormRepository;
            this.label = 1;
            obj = foreignTaxFormRepository.generateTaxDocument(TaxReliefDocumentType.W8_BEN, this);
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
        ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel = this.this$0;
        if (either.isRight()) {
            TaxReliefDocument taxReliefDocument = (TaxReliefDocument) ((Either.Right) either).getValue();
            channel = foreignTaxFormUserDetailViewModel._event;
            channel.mo9388trySendJP2dKIU(new ForeignTaxNavigationEvent.MoveOn(taxReliefDocument.getId(), taxReliefDocument.getDocumentId()));
        }
        ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel2 = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow2 = foreignTaxFormUserDetailViewModel2._state;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, ForeignTaxUserDetailState.Error.INSTANCE));
        }
        return Unit.INSTANCE;
    }
}
