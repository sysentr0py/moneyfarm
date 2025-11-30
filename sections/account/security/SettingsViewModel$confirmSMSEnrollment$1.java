package com.moneyfarm.sections.account.security;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.data.network.model.Auth0Associate;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$confirmSMSEnrollment$1", f = "SettingsViewModel.kt", i = {0, 0}, l = {247}, m = "invokeSuspend", n = {"token", "oobCode"}, s = {"L$0", "L$1"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$confirmSMSEnrollment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bindingCode;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$confirmSMSEnrollment$1(String str, SettingsViewModel settingsViewModel, Continuation<? super SettingsViewModel$confirmSMSEnrollment$1> continuation) {
        super(2, continuation);
        this.$bindingCode = str;
        this.this$0 = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$confirmSMSEnrollment$1(this.$bindingCode, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$confirmSMSEnrollment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveEvent liveEvent;
        LiveEvent liveEvent2;
        String oobCode;
        ApiResult apiResult;
        LiveEvent liveEvent3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$bindingCode.length() != 0) {
                    liveEvent2 = this.this$0.mAssociateSMSLiveEvent;
                    liveEvent2.setValue(new LiveDataResult.Loading(false, null, 3, null));
                    Pair<String, String> mMfaToken = this.this$0.getMMfaToken();
                    if (mMfaToken == null) {
                        throw new IllegalArgumentException("mfaToken cannot be null");
                    }
                    Auth0Associate mAuth0Associate = this.this$0.getMAuth0Associate();
                    if (mAuth0Associate == null || (oobCode = mAuth0Associate.getOobCode()) == null) {
                        throw new IllegalArgumentException("oobCode cannot be null");
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(mMfaToken);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(oobCode);
                    this.label = 1;
                    obj = this.this$0.getDataManager().mfaLogin(mMfaToken.getSecond(), null, null, oobCode, this.$bindingCode, false, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            apiResult = (ApiResult) obj;
        } catch (Exception e) {
            liveEvent = this.this$0.mAssociateSMSLiveEvent;
            liveEvent.setValue(new LiveDataResult.ErrorException(e));
        }
        if (apiResult instanceof ApiResult.Success) {
            liveEvent3 = this.this$0.mAssociateSMSLiveEvent;
            liveEvent3.postValue(new LiveDataResult.Success(Boxing.boxBoolean(true)));
            return Unit.INSTANCE;
        }
        if (apiResult instanceof ApiResult.Error) {
            throw new IllegalStateException("SMS enrollment failed");
        }
        throw new NoWhenBranchMatchedException();
    }
}
