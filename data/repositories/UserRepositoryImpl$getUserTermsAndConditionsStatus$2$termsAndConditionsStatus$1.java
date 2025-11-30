package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.TermsAndConditionsStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/publicApi/TermsAndConditionsStatus;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1", f = "UserRepositoryImpl.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1 extends SuspendLambda implements Function1<Continuation<? super TermsAndConditionsStatus>, Object> {
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1(UserRepositoryImpl userRepositoryImpl, Continuation<? super UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1> continuation) {
        super(1, continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super TermsAndConditionsStatus> continuation) {
        return ((UserRepositoryImpl$getUserTermsAndConditionsStatus$2$termsAndConditionsStatus$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        mfClientManagerDelegate = this.this$0.mfClientManager;
        this.label = 1;
        Object userTermsAndConditionsStatus = mfClientManagerDelegate.getUserTermsAndConditionsStatus(this);
        return userTermsAndConditionsStatus == coroutine_suspended ? coroutine_suspended : userTermsAndConditionsStatus;
    }
}
