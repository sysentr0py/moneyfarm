package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.account.AllowanceMapper;
import com.moneyfarm.data.publicApi.Allowance;
import com.moneyfarm.domain.entities.account.AllowanceEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: AllowanceRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/account/AllowanceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.AllowanceRepositoryImpl$getAllowanceJISA$2", f = "AllowanceRepositoryImpl.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class AllowanceRepositoryImpl$getAllowanceJISA$2 extends SuspendLambda implements Function1<Continuation<? super AllowanceEntity>, Object> {
    final /* synthetic */ String $beneficiaryId;
    int label;
    final /* synthetic */ AllowanceRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AllowanceRepositoryImpl$getAllowanceJISA$2(AllowanceRepositoryImpl allowanceRepositoryImpl, String str, Continuation<? super AllowanceRepositoryImpl$getAllowanceJISA$2> continuation) {
        super(1, continuation);
        this.this$0 = allowanceRepositoryImpl;
        this.$beneficiaryId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AllowanceRepositoryImpl$getAllowanceJISA$2(this.this$0, this.$beneficiaryId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AllowanceEntity> continuation) {
        return ((AllowanceRepositoryImpl$getAllowanceJISA$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        AllowanceMapper allowanceMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getAllowanceJISA(this.$beneficiaryId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        allowanceMapper = this.this$0.allowanceMapper;
        return allowanceMapper.mapFrom((Allowance) obj);
    }
}
