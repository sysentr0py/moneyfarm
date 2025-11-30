package com.moneyfarm.core;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.data.network.model.Auth0Authenticator;
import com.moneyfarm.domain.entities.user.UserEntity;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Datamanager.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "authenticators", "", "Lcom/moneyfarm/data/network/model/Auth0Authenticator;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.core.Datamanager$signUp$2", f = "Datamanager.kt", i = {0}, l = {374}, m = "invokeSuspend", n = {"authenticators"}, s = {"L$0"})
/* loaded from: classes9.dex */
public final class Datamanager$signUp$2 extends SuspendLambda implements Function2<List<? extends Auth0Authenticator>, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ Datamanager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Datamanager$signUp$2(Datamanager datamanager, Continuation<? super Datamanager$signUp$2> continuation) {
        super(2, continuation);
        this.this$0 = datamanager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Datamanager$signUp$2 datamanager$signUp$2 = new Datamanager$signUp$2(this.this$0, continuation);
        datamanager$signUp$2.L$0 = obj;
        return datamanager$signUp$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(List<? extends Auth0Authenticator> list, Continuation<? super Unit> continuation) {
        return invoke2((List<Auth0Authenticator>) list, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<Auth0Authenticator> list, Continuation<? super Unit> continuation) {
        return ((Datamanager$signUp$2) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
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
