package com.moneyfarm.sections.signup;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.sections.signup.SignupViewModel;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SignupViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.SignupViewModel$signUp$1", f = "SignupViewModel.kt", i = {}, l = {591}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SignupViewModel$signUp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $intent;
    final /* synthetic */ String $journey;
    Object L$0;
    int label;
    final /* synthetic */ SignupViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignupViewModel$signUp$1(SignupViewModel signupViewModel, String str, String str2, Continuation<? super SignupViewModel$signUp$1> continuation) {
        super(2, continuation);
        this.this$0 = signupViewModel;
        this.$journey = str;
        this.$intent = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignupViewModel$signUp$1(this.this$0, this.$journey, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignupViewModel$signUp$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AuthorizationViewModel authorizationViewModel;
        String str;
        String str2;
        Datamanager datamanager;
        String str3;
        SignupViewModel signupViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SignupViewModel signupViewModel2 = this.this$0;
            authorizationViewModel = signupViewModel2.authorizationViewModel;
            str = this.this$0.mEmail;
            str2 = this.this$0.mPassword;
            datamanager = this.this$0.datamanager;
            Platform platform = datamanager.getPlatform();
            str3 = this.this$0.mFirstName;
            for (SignupViewModel.MultiMarketing multiMarketing : this.this$0.getMMultiMarketing()) {
                if (multiMarketing.getType() == SignupViewModel.MultiMarketing.Type.Single) {
                    this.L$0 = signupViewModel2;
                    this.label = 1;
                    Object signUp = authorizationViewModel.signUp(str, str2, platform, str3, multiMarketing.getAccepted(), this.this$0.getMReferralCode(), this.$journey, this.$intent, this);
                    if (signUp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    signupViewModel = signupViewModel2;
                    obj = signUp;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        signupViewModel = (SignupViewModel) this.L$0;
        ResultKt.throwOnFailure(obj);
        signupViewModel.onSignUpResponse((LiveDataResult) obj);
        return Unit.INSTANCE;
    }
}
