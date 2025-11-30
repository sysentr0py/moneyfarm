package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.lifeinsurance.LifeInsuranceLegalRequirementsResponseMapper;
import com.moneyfarm.data.mappers.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntityMapper;
import com.moneyfarm.data.publicApi.lifeinsurance.LifeInsuranceLegalRequirementsResponse;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.entities.lifeinsurance.UpdateLifeInsuranceLegalRequirementsEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: LifeInsuranceRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2", f = "LifeInsuranceRepositoryImpl.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2 extends SuspendLambda implements Function1<Continuation<? super LifeInsuranceLegalRequirementsEntity>, Object> {
    final /* synthetic */ UpdateLifeInsuranceLegalRequirementsEntity $update;
    int label;
    final /* synthetic */ LifeInsuranceRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2(LifeInsuranceRepositoryImpl lifeInsuranceRepositoryImpl, UpdateLifeInsuranceLegalRequirementsEntity updateLifeInsuranceLegalRequirementsEntity, Continuation<? super LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2> continuation) {
        super(1, continuation);
        this.this$0 = lifeInsuranceRepositoryImpl;
        this.$update = updateLifeInsuranceLegalRequirementsEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2(this.this$0, this.$update, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super LifeInsuranceLegalRequirementsEntity> continuation) {
        return ((LifeInsuranceRepositoryImpl$updateLifeInsuranceLegalRequirements$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        UpdateLifeInsuranceLegalRequirementsEntityMapper updateLifeInsuranceLegalRequirementsEntityMapper;
        LifeInsuranceLegalRequirementsResponseMapper lifeInsuranceLegalRequirementsResponseMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            UpdateLifeInsuranceLegalRequirementsEntity updateLifeInsuranceLegalRequirementsEntity = this.$update;
            updateLifeInsuranceLegalRequirementsEntityMapper = this.this$0.updateLifeInsuranceLegalRequirementsEntityMapper;
            this.label = 1;
            obj = mfClientManagerDelegate.updateLifeInsuranceLegalRequirements(updateLifeInsuranceLegalRequirementsEntityMapper.mapFrom(updateLifeInsuranceLegalRequirementsEntity), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        lifeInsuranceLegalRequirementsResponseMapper = this.this$0.lifeInsuranceLegalRequirementsResponseMapper;
        return lifeInsuranceLegalRequirementsResponseMapper.mapFrom((LifeInsuranceLegalRequirementsResponse) obj);
    }
}
