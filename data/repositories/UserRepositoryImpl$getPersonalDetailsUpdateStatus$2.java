package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.mappers.wizard.PersonalDetailsStatusMapper;
import com.moneyfarm.domain.entities.user.PersonalDetailsStatusEntity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: UserRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/user/PersonalDetailsStatusEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl$getPersonalDetailsUpdateStatus$2", f = "UserRepositoryImpl.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class UserRepositoryImpl$getPersonalDetailsUpdateStatus$2 extends SuspendLambda implements Function1<Continuation<? super PersonalDetailsStatusEntity>, Object> {
    final /* synthetic */ Wizard.Type $wizardType;
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$getPersonalDetailsUpdateStatus$2(UserRepositoryImpl userRepositoryImpl, Wizard.Type type, Continuation<? super UserRepositoryImpl$getPersonalDetailsUpdateStatus$2> continuation) {
        super(1, continuation);
        this.this$0 = userRepositoryImpl;
        this.$wizardType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserRepositoryImpl$getPersonalDetailsUpdateStatus$2(this.this$0, this.$wizardType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PersonalDetailsStatusEntity> continuation) {
        return ((UserRepositoryImpl$getPersonalDetailsUpdateStatus$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PersonalDetailsStatusMapper personalDetailsStatusMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            Map<String, String> queryParams$default = Wizard.Type.getQueryParams$default(this.$wizardType, null, 1, null);
            this.label = 1;
            obj = mfClientManagerDelegate.getWizardFlows(null, this.$wizardType, queryParams$default, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        personalDetailsStatusMapper = this.this$0.personalDetailsStatusMapper;
        return personalDetailsStatusMapper.mapFrom((Wizard) obj);
    }
}
