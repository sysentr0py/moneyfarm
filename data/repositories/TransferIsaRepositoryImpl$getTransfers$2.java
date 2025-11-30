package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.transferisa.TransferIsaResponseMapper;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaListResponse;
import com.moneyfarm.data.publicApi.transferisa.TransferIsaResponse;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: TransferIsaRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/transferisa/TransferIsaResponseEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.TransferIsaRepositoryImpl$getTransfers$2", f = "TransferIsaRepositoryImpl.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class TransferIsaRepositoryImpl$getTransfers$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends TransferIsaResponseEntity>>, Object> {
    int label;
    final /* synthetic */ TransferIsaRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaRepositoryImpl$getTransfers$2(TransferIsaRepositoryImpl transferIsaRepositoryImpl, Continuation<? super TransferIsaRepositoryImpl$getTransfers$2> continuation) {
        super(1, continuation);
        this.this$0 = transferIsaRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TransferIsaRepositoryImpl$getTransfers$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends TransferIsaResponseEntity>> continuation) {
        return invoke2((Continuation<? super List<TransferIsaResponseEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<TransferIsaResponseEntity>> continuation) {
        return ((TransferIsaRepositoryImpl$getTransfers$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        TransferIsaResponseMapper transferIsaResponseMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getMfClientManager().getTransferIsaList(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<TransferIsaResponse> items = ((TransferIsaListResponse) obj).getItems();
        transferIsaResponseMapper = this.this$0.transferIsaResponseMapper;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(transferIsaResponseMapper.mapFrom((TransferIsaResponse) it.next()));
        }
        return arrayList;
    }
}
