package com.moneyfarm.sections.signup;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.network.model.Auth0Challenge;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AuthorizationViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.signup.AuthorizationViewModel$challenge$1$1", f = "AuthorizationViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {320}, m = "invokeSuspend", n = {"elements$iv", "mfaToken", "challengeType", "authenticatorId", "$i$f$ifLet", "$i$a$-ifLet-AuthorizationViewModel$challenge$1$1$1"}, s = {"L$0", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes11.dex */
final class AuthorizationViewModel$challenge$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $authenticatorId;
    final /* synthetic */ String $challengeType;
    final /* synthetic */ String $mfaToken;
    final /* synthetic */ MutableLiveData<LiveDataResult<Auth0Challenge>> $this_apply;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AuthorizationViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationViewModel$challenge$1$1(MutableLiveData<LiveDataResult<Auth0Challenge>> mutableLiveData, String str, String str2, String str3, AuthorizationViewModel authorizationViewModel, Continuation<? super AuthorizationViewModel$challenge$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = mutableLiveData;
        this.$mfaToken = str;
        this.$challengeType = str2;
        this.$authenticatorId = str3;
        this.this$0 = authorizationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationViewModel$challenge$1$1(this.$this_apply, this.$mfaToken, this.$challengeType, this.$authenticatorId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AuthorizationViewModel$challenge$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<LiveDataResult<Auth0Challenge>> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$this_apply.postValue(new LiveDataResult.Loading(false, null, 3, null));
            String[] strArr = {this.$mfaToken, this.$challengeType, this.$authenticatorId};
            AuthorizationViewModel authorizationViewModel = this.this$0;
            MutableLiveData<LiveDataResult<Auth0Challenge>> mutableLiveData2 = this.$this_apply;
            for (int i2 = 0; i2 < 3; i2++) {
                if (strArr[i2] == null) {
                    this.$this_apply.postValue(new LiveDataResult.ErrorException(new IllegalStateException("Challenge failed with null mandatory params.")));
                    return Unit.INSTANCE;
                }
            }
            List filterNotNull = ArraysKt.filterNotNull(strArr);
            String str = (String) filterNotNull.get(0);
            String str2 = (String) filterNotNull.get(1);
            String str3 = (String) filterNotNull.get(2);
            try {
                Datamanager dataManager = authorizationViewModel.getDataManager();
                this.L$0 = SpillingKt.nullOutSpilledVariable(strArr);
                this.L$1 = mutableLiveData2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                this.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                obj = dataManager.challenge(str, str2, str3, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableLiveData = mutableLiveData2;
            } catch (Exception e) {
                e = e;
                mutableLiveData = mutableLiveData2;
                mutableLiveData.postValue(new LiveDataResult.ErrorException(e));
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = (MutableLiveData) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                mutableLiveData.postValue(new LiveDataResult.ErrorException(e));
                return Unit.INSTANCE;
            }
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Success) {
            mutableLiveData.postValue(new LiveDataResult.Success(((ApiResult.Success) apiResult).getValue()));
        } else {
            if (!(apiResult instanceof ApiResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            mutableLiveData.postValue(new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE));
        }
        return Unit.INSTANCE;
    }
}
