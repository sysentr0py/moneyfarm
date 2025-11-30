package com.moneyfarm.sections.account.invite;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.promotions.ReferralCodesResponseEntity;
import com.moneyfarm.domain.repository.PromotionsRepository;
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
/* compiled from: InviteViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.invite.InviteViewModel$fetchInviteLink$1", f = "InviteViewModel.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InviteViewModel$fetchInviteLink$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ InviteViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InviteViewModel$fetchInviteLink$1(InviteViewModel inviteViewModel, Continuation<? super InviteViewModel$fetchInviteLink$1> continuation) {
        super(2, continuation);
        this.this$0 = inviteViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InviteViewModel$fetchInviteLink$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InviteViewModel$fetchInviteLink$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PromotionsRepository promotionsRepository;
        InviteViewModel inviteViewModel;
        ReferralCodesResponseEntity referralCodesResponseEntity;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InviteViewModel inviteViewModel2 = this.this$0;
            promotionsRepository = inviteViewModel2.promotionsRepository;
            this.L$0 = inviteViewModel2;
            this.label = 1;
            Object promotionsReferralCodes = promotionsRepository.getPromotionsReferralCodes(this);
            if (promotionsReferralCodes == coroutine_suspended) {
                return coroutine_suspended;
            }
            inviteViewModel = inviteViewModel2;
            obj = promotionsReferralCodes;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            inviteViewModel = (InviteViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            referralCodesResponseEntity = (ReferralCodesResponseEntity) ((Either.Right) either).getValue();
        } else {
            if (!(either instanceof Either.Left)) {
                throw new NoWhenBranchMatchedException();
            }
            referralCodesResponseEntity = null;
        }
        inviteViewModel.setReferralCodes(referralCodesResponseEntity);
        mutableLiveData = this.this$0.mShareLiveData;
        mutableLiveData.setValue(new LiveDataResult.Loading(false, null, 2, null));
        return Unit.INSTANCE;
    }
}
