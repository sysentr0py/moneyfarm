package com.moneyfarm.core;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Datamanager.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", g.h, ""}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.Datamanager$mfaLogin$2", f = "Datamanager.kt", i = {}, l = {485}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class Datamanager$mfaLogin$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $updateUser;
    int label;
    final /* synthetic */ Datamanager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Datamanager$mfaLogin$2(boolean z, Datamanager datamanager, Continuation<? super Datamanager$mfaLogin$2> continuation) {
        super(2, continuation);
        this.$updateUser = z;
        this.this$0 = datamanager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Datamanager$mfaLogin$2(this.$updateUser, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((Datamanager$mfaLogin$2) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$updateUser) {
                this.label = 1;
                obj = this.this$0.getUserDataSource().getUser(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Either either = (Either) obj;
        Datamanager datamanager = this.this$0;
        if (either.isRight()) {
            datamanager.initializePlatform(((UserEntity) ((Either.Right) either).getValue()).getPlatform());
        }
        return Unit.INSTANCE;
    }
}
