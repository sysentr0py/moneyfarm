package com.moneyfarm.sections.account.advicecentre;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdviceCentreViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.advicecentre.AdviceCentreViewModel$loadRows$1", f = "AdviceCentreViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {45, 46}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AdviceCentreViewModel$loadRows$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", SentryBaseEvent.JsonKeys.USER, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-AdviceCentreViewModel$loadRows$1$1"}, s = {"L$1", "L$2", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$3", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class AdviceCentreViewModel$loadRows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AdviceCentreViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdviceCentreViewModel$loadRows$1(AdviceCentreViewModel adviceCentreViewModel, Continuation<? super AdviceCentreViewModel$loadRows$1> continuation) {
        super(2, continuation);
        this.this$0 = adviceCentreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdviceCentreViewModel$loadRows$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdviceCentreViewModel$loadRows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010e  */
    /* JADX WARN: Type inference failed for: r6v5, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AdviceCentreViewModel adviceCentreViewModel;
        DefaultRaise defaultRaise;
        Throwable th;
        RaiseCancellationException e;
        UserDataSource userDataSource;
        DefaultRaise defaultRaise2;
        int i;
        int i2;
        DefaultRaise defaultRaise3;
        int i3;
        int i4;
        Raise raise;
        UserDataSource userDataSource2;
        UserEntity userEntity;
        Either left;
        MutableLiveData mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            adviceCentreViewModel = this.this$0;
            DefaultRaise defaultRaise4 = new DefaultRaise(false);
            try {
                DefaultRaise defaultRaise5 = defaultRaise4;
                userDataSource = adviceCentreViewModel.userDataSource;
                this.L$0 = adviceCentreViewModel;
                this.L$1 = defaultRaise4;
                this.L$2 = defaultRaise5;
                this.L$3 = defaultRaise5;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                Object user = userDataSource.getUser(this);
                if (user != coroutine_suspended) {
                    defaultRaise2 = defaultRaise4;
                    i = 0;
                    i2 = 0;
                    obj = user;
                    defaultRaise3 = defaultRaise5;
                    i3 = 0;
                    i4 = 0;
                    raise = defaultRaise3;
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e2) {
                defaultRaise = defaultRaise4;
                e = e2;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                AdviceCentreViewModel adviceCentreViewModel2 = this.this$0;
                if (left instanceof Either.Right) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                defaultRaise = defaultRaise4;
                th = th2;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userEntity = (UserEntity) this.L$3;
            raise = (Raise) this.L$2;
            defaultRaise = (DefaultRaise) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                Pair pair = TuplesKt.to(userEntity, (List) raise.bind((Either) obj));
                defaultRaise.complete();
                left = new Either.Right(pair);
            } catch (RaiseCancellationException e3) {
                e = e3;
                defaultRaise.complete();
                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                AdviceCentreViewModel adviceCentreViewModel22 = this.this$0;
                if (left instanceof Either.Right) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th3) {
                th = th3;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            AdviceCentreViewModel adviceCentreViewModel222 = this.this$0;
            if (left instanceof Either.Right) {
                Pair pair2 = (Pair) ((Either.Right) left).getValue();
                adviceCentreViewModel222.setAdviceCentreRows((UserEntity) pair2.getFirst(), (List) pair2.getSecond());
            } else if (left instanceof Either.Left) {
                mutableLiveData = adviceCentreViewModel222.mAdviceCentreRowsLiveData;
                mutableLiveData.setValue(new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE));
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return Unit.INSTANCE;
        }
        int i6 = this.I$3;
        int i7 = this.I$2;
        int i8 = this.I$1;
        int i9 = this.I$0;
        ?? r6 = (Raise) this.L$3;
        Raise raise2 = (Raise) this.L$2;
        defaultRaise2 = (DefaultRaise) this.L$1;
        adviceCentreViewModel = (AdviceCentreViewModel) this.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            i3 = i6;
            raise = raise2;
            defaultRaise3 = r6;
            i4 = i9;
            i2 = i8;
            i = i7;
        } catch (RaiseCancellationException e4) {
            e = e4;
            defaultRaise = defaultRaise2;
            defaultRaise.complete();
            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
            AdviceCentreViewModel adviceCentreViewModel2222 = this.this$0;
            if (left instanceof Either.Right) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th4) {
            th = th4;
            defaultRaise = defaultRaise2;
            defaultRaise.complete();
            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
        }
        UserEntity userEntity2 = (UserEntity) defaultRaise3.bind((Either) obj);
        userDataSource2 = adviceCentreViewModel.userDataSource;
        this.L$0 = defaultRaise2;
        this.L$1 = SpillingKt.nullOutSpilledVariable(raise);
        this.L$2 = raise;
        this.L$3 = userEntity2;
        this.I$0 = i4;
        this.I$1 = i2;
        this.I$2 = i;
        this.I$3 = i3;
        this.label = 2;
        Object requiredActions = userDataSource2.getRequiredActions(this);
        if (requiredActions != coroutine_suspended) {
            userEntity = userEntity2;
            obj = requiredActions;
            defaultRaise = defaultRaise2;
            Pair pair3 = TuplesKt.to(userEntity, (List) raise.bind((Either) obj));
            defaultRaise.complete();
            left = new Either.Right(pair3);
            AdviceCentreViewModel adviceCentreViewModel22222 = this.this$0;
            if (left instanceof Either.Right) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
