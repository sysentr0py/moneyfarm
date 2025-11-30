package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.legacy.Wizard;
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
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/legacy/Wizard;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1", f = "UserRepositoryImpl.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1 extends SuspendLambda implements Function1<Continuation<? super Wizard>, Object> {
    final /* synthetic */ Wizard.Type $wizardType;
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1(UserRepositoryImpl userRepositoryImpl, Wizard.Type type, Continuation<? super UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1> continuation) {
        super(1, continuation);
        this.this$0 = userRepositoryImpl;
        this.$wizardType = type;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1(this.this$0, this.$wizardType, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Wizard> continuation) {
        return ((UserRepositoryImpl$getRequiredActions$2$isPipMigrationTodo$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
        Wizard.Type type = this.$wizardType;
        this.label = 1;
        Object wizardFlows = mfClientManagerDelegate.getWizardFlows(null, type, Wizard.Type.getQueryParams$default(type, null, 1, null), this);
        return wizardFlows == coroutine_suspended ? coroutine_suspended : wizardFlows;
    }
}
