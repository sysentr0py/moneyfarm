package com.moneyfarm.sections.account.security;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.security.SettingsViewModel$resetPassword$1", f = "SettingsViewModel.kt", i = {1, 1}, l = {84, 85}, m = "invokeSuspend", n = {g.h, "$i$a$-let-SettingsViewModel$resetPassword$1$1"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class SettingsViewModel$resetPassword$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SettingsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel$resetPassword$1(String str, SettingsViewModel settingsViewModel, Continuation<? super SettingsViewModel$resetPassword$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.this$0 = settingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SettingsViewModel$resetPassword$1(this.$email, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SettingsViewModel$resetPassword$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x003c, code lost:
    
        if (r6 == r0) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x007c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        UserEntity.Contacts contacts;
        ApiResult apiResult;
        LiveDataResult failure;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            str = this.$email;
            if (str == null) {
                this.label = 1;
                obj = this.this$0.getUserDataSource().getUser(this);
            }
            if (str != null) {
                SettingsViewModel settingsViewModel = this.this$0;
                mutableLiveData = settingsViewModel.mResetPasswordLiveData;
                Datamanager dataManager = settingsViewModel.getDataManager();
                this.L$0 = SpillingKt.nullOutSpilledVariable(str);
                this.L$1 = mutableLiveData;
                this.I$0 = 0;
                this.label = 2;
                obj = dataManager.resetPassword(str, this);
                if (obj != coroutine_suspended) {
                    mutableLiveData2 = mutableLiveData;
                    apiResult = (ApiResult) obj;
                    if (!(apiResult instanceof ApiResult.Success)) {
                    }
                    mutableLiveData2.setValue(failure);
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData2 = (MutableLiveData) this.L$1;
            ResultKt.throwOnFailure(obj);
            apiResult = (ApiResult) obj;
            if (!(apiResult instanceof ApiResult.Success)) {
                failure = new LiveDataResult.Success(new Object());
            } else {
                if (!(apiResult instanceof ApiResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                failure = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
            }
            mutableLiveData2.setValue(failure);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        UserEntity userEntity = (UserEntity) ((Either) obj).getOrNull();
        str = (userEntity == null || (contacts = userEntity.getContacts()) == null) ? null : contacts.getEmail();
        if (str != null) {
        }
        return Unit.INSTANCE;
    }
}
