package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.legacy.SIPPTransferIn;
import com.moneyfarm.data.mappers.payment.TransferMapper;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: SippRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/payment/TransferEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.SippRepositoryImpl$getSippTransfers$2", f = "SippRepositoryImpl.kt", i = {}, l = {33}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class SippRepositoryImpl$getSippTransfers$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends TransferEntity>>, Object> {
    int label;
    final /* synthetic */ SippRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippRepositoryImpl$getSippTransfers$2(SippRepositoryImpl sippRepositoryImpl, Continuation<? super SippRepositoryImpl$getSippTransfers$2> continuation) {
        super(1, continuation);
        this.this$0 = sippRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SippRepositoryImpl$getSippTransfers$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends TransferEntity>> continuation) {
        return invoke2((Continuation<? super List<TransferEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<TransferEntity>> continuation) {
        return ((SippRepositoryImpl$getSippTransfers$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        TransferMapper transferMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getSippTransfersIn(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((SIPPTransferIn) obj2).getStatus() != SIPPTransferIn.TransferInStatus.Draft) {
                arrayList.add(obj2);
            }
        }
        transferMapper = this.this$0.transferMapper;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            TransferEntity mapFrom = transferMapper.mapFrom((SIPPTransferIn) it.next());
            if (mapFrom != null) {
                arrayList2.add(mapFrom);
            }
        }
        return arrayList2;
    }
}
