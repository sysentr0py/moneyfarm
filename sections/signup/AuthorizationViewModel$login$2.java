package com.moneyfarm.sections.signup;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$login$2", f = "AuthorizationViewModel.kt", i = {1, 2, 2, 2}, l = {131, 132, 134}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-also-AuthorizationViewModel$login$2$1"}, s = {"L$0", "L$0", "L$2", "I$0"})
/* loaded from: classes11.dex */
public final class AuthorizationViewModel$login$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LiveDataResult<List<? extends Auth0Authenticator>>>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $password;
    final /* synthetic */ String $username;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$login$2(AuthorizationViewModel authorizationViewModel, String str, String str2, Activity activity, Continuation<? super AuthorizationViewModel$login$2> continuation) {
        super(2, continuation);
        this.this$0 = authorizationViewModel;
        this.$username = str;
        this.$password = str2;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$login$2(this.this$0, this.$username, this.$password, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super LiveDataResult<List<? extends Auth0Authenticator>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super LiveDataResult<List<Auth0Authenticator>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super LiveDataResult<List<Auth0Authenticator>>> continuation) {
        return ((AuthorizationViewModel$login$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        if (r14 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007a  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ApiResult apiResult;
        LiveDataResult liveDataResult;
        boolean isMFALoginEnabled;
        Object checkEnrollments;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getDataManager().login(this.$username, this.$password, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                apiResult = (ApiResult) this.L$0;
                ResultKt.throwOnFailure(obj);
                AuthorizationViewModel authorizationViewModel = this.this$0;
                liveDataResult = (LiveDataResult) obj;
                if (liveDataResult instanceof LiveDataResult.Success) {
                    isMFALoginEnabled = authorizationViewModel.isMFALoginEnabled();
                    if (isMFALoginEnabled) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult);
                        this.L$1 = obj;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(liveDataResult);
                        this.I$0 = 0;
                        this.label = 3;
                        checkEnrollments = authorizationViewModel.checkEnrollments(this);
                        if (checkEnrollments == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return obj;
            }
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult2 = (ApiResult) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(apiResult2);
        this.label = 2;
        obj = AuthorizationViewModel.onApiResultAsync$default(this.this$0, this.$activity, apiResult2, false, true, null, null, 48, null).await(this);
        if (obj != coroutine_suspended) {
            apiResult = apiResult2;
            AuthorizationViewModel authorizationViewModel2 = this.this$0;
            liveDataResult = (LiveDataResult) obj;
            if (liveDataResult instanceof LiveDataResult.Success) {
            }
            return obj;
        }
        return coroutine_suspended;
    }
}
