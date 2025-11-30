package com.moneyfarm.sections.transferin.sipp;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SippTransferInViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$submitSippTransfers$1", f = "SippTransferInViewModel.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SippTransferInViewModel$submitSippTransfers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SippTransferInViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippTransferInViewModel$submitSippTransfers$1(SippTransferInViewModel sippTransferInViewModel, Continuation<? super SippTransferInViewModel$submitSippTransfers$1> continuation) {
        super(2, continuation);
        this.this$0 = sippTransferInViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SippTransferInViewModel$submitSippTransfers$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SippTransferInViewModel$submitSippTransfers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        SippRepository sippRepository;
        LiveDataResult success;
        MutableLiveData mutableLiveData2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mSubmittedTransfersLiveEvent;
            mutableLiveData.setValue(new LiveDataResult.Loading(false, null, 3, null));
            sippRepository = this.this$0.sippRepository;
            this.label = 1;
            obj = sippRepository.submitSippTransfersIn(this);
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
            success = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            Iterable<TransferEntity> iterable = (Iterable) ((Either.Right) either).getValue();
            final SippTransferInViewModel sippTransferInViewModel = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            for (final TransferEntity transferEntity : iterable) {
                String id = transferEntity.getId();
                String providerName = transferEntity.getProviderName();
                String sippDocumentLink = transferEntity.getSippDocumentLink();
                final String sippDocumentLink2 = transferEntity.getSippDocumentLink();
                arrayList.add(new SippTransferInViewModel.SippTransferSubmittedItemUI(id, providerName, sippDocumentLink, sippDocumentLink2 != null ? new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$submitSippTransfers$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$2$lambda$1$lambda$0;
                        invokeSuspend$lambda$2$lambda$1$lambda$0 = SippTransferInViewModel$submitSippTransfers$1.invokeSuspend$lambda$2$lambda$1$lambda$0(SippTransferInViewModel.this, transferEntity, sippDocumentLink2);
                        return invokeSuspend$lambda$2$lambda$1$lambda$0;
                    }
                } : null));
            }
            success = new LiveDataResult.Success(arrayList);
        }
        mutableLiveData2 = this.this$0.mSubmittedTransfersLiveEvent;
        mutableLiveData2.setValue(success);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1$lambda$0(SippTransferInViewModel sippTransferInViewModel, TransferEntity transferEntity, String str) {
        sippTransferInViewModel.downloadTransferInPdf(transferEntity.getId(), str);
        return Unit.INSTANCE;
    }
}
