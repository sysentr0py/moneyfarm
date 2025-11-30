package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceResponseMapper;
import com.moneyfarm.data.mappers.lifeinsurance.PatchLifeInsuranceEntityMapper;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceResponse;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.lifeinsurance.PatchLifeInsuranceEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: LifeInsuranceRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.LifeInsuranceRepositoryImpl$patchLifeInsurance$2", f = "LifeInsuranceRepositoryImpl.kt", i = {}, l = {47}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class LifeInsuranceRepositoryImpl$patchLifeInsurance$2 extends SuspendLambda implements Function1<Continuation<? super LifeInsuranceEntity>, Object> {
    final /* synthetic */ String $lifeInsuranceId;
    final /* synthetic */ PatchLifeInsuranceEntity $requestEntity;
    int label;
    final /* synthetic */ LifeInsuranceRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceRepositoryImpl$patchLifeInsurance$2(LifeInsuranceRepositoryImpl lifeInsuranceRepositoryImpl, String str, PatchLifeInsuranceEntity patchLifeInsuranceEntity, Continuation<? super LifeInsuranceRepositoryImpl$patchLifeInsurance$2> continuation) {
        super(1, continuation);
        this.this$0 = lifeInsuranceRepositoryImpl;
        this.$lifeInsuranceId = str;
        this.$requestEntity = patchLifeInsuranceEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LifeInsuranceRepositoryImpl$patchLifeInsurance$2(this.this$0, this.$lifeInsuranceId, this.$requestEntity, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super LifeInsuranceEntity> continuation) {
        return ((LifeInsuranceRepositoryImpl$patchLifeInsurance$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PatchLifeInsuranceEntityMapper patchLifeInsuranceEntityMapper;
        LifeInsuranceResponseMapper lifeInsuranceResponseMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            String str = this.$lifeInsuranceId;
            PatchLifeInsuranceEntity patchLifeInsuranceEntity = this.$requestEntity;
            patchLifeInsuranceEntityMapper = this.this$0.patchLifeInsuranceEntityMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.patchLifeInsurance(str, patchLifeInsuranceEntityMapper.mapFrom(patchLifeInsuranceEntity), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        lifeInsuranceResponseMapper = this.this$0.lifeInsuranceResponseMapper;
        return lifeInsuranceResponseMapper.mapFrom((LifeInsuranceResponse) obj);
    }
}
