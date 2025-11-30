package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.promotions.ReferralCodesResponse;
import com.moneyfarm.domain.entities.promotions.ReferralCodesResponseEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PromotionsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PromotionsRepositoryImpl$getPromotionsReferralCodes$2", f = "PromotionsRepositoryImpl.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PromotionsRepositoryImpl$getPromotionsReferralCodes$2 extends SuspendLambda implements Function1<Continuation<? super ReferralCodesResponseEntity>, Object> {
    int label;
    final /* synthetic */ PromotionsRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionsRepositoryImpl$getPromotionsReferralCodes$2(PromotionsRepositoryImpl promotionsRepositoryImpl, Continuation<? super PromotionsRepositoryImpl$getPromotionsReferralCodes$2> continuation) {
        super(1, continuation);
        this.this$0 = promotionsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PromotionsRepositoryImpl$getPromotionsReferralCodes$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super ReferralCodesResponseEntity> continuation) {
        return ((PromotionsRepositoryImpl$getPromotionsReferralCodes$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.getPromotionsReferralCodes(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ReferralCodesResponse referralCodesResponse = (ReferralCodesResponse) obj;
        return new ReferralCodesResponseEntity(referralCodesResponse.getReferralCode(), referralCodesResponse.getInvitationLink());
    }
}
