package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import io.sentry.SentryBaseEvent;
import java.util.List;
import kotlin.Metadata;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* compiled from: SetupRecurringPaymentViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00030\u0001*\u00020\u0007H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.SetupRecurringPaymentViewModel$getUserAndBankAccount$2", f = "SetupRecurringPaymentViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {156, 157}, m = "invokeSuspend", n = {"$this$coroutineScope", "userDeferred", "bankAccountsDeferred", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-SetupRecurringPaymentViewModel$getUserAndBankAccount$2$1", "$this$coroutineScope", "userDeferred", "bankAccountsDeferred", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", SentryBaseEvent.JsonKeys.USER, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-SetupRecurringPaymentViewModel$getUserAndBankAccount$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
final class SetupRecurringPaymentViewModel$getUserAndBankAccount$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends Pair<? extends UserEntity, ? extends List<? extends BankAccountEntity>>>>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ SetupRecurringPaymentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupRecurringPaymentViewModel$getUserAndBankAccount$2(SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, Continuation<? super SetupRecurringPaymentViewModel$getUserAndBankAccount$2> continuation) {
        super(2, continuation);
        this.this$0 = setupRecurringPaymentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SetupRecurringPaymentViewModel$getUserAndBankAccount$2 setupRecurringPaymentViewModel$getUserAndBankAccount$2 = new SetupRecurringPaymentViewModel$getUserAndBankAccount$2(this.this$0, continuation);
        setupRecurringPaymentViewModel$getUserAndBankAccount$2.L$0 = obj;
        return setupRecurringPaymentViewModel$getUserAndBankAccount$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends Pair<? extends UserEntity, ? extends List<? extends BankAccountEntity>>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, ? extends Pair<UserEntity, ? extends List<? extends BankAccountEntity>>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends Pair<UserEntity, ? extends List<? extends BankAccountEntity>>>> continuation) {
        return ((SetupRecurringPaymentViewModel$getUserAndBankAccount$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r6v5, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r8v4, types: [arrow.core.raise.Raise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        RaiseCancellationException raiseCancellationException;
        DefaultRaise defaultRaise;
        DefaultRaise defaultRaise2;
        Deferred async$default;
        Deferred async$default2;
        DefaultRaise defaultRaise3;
        int i;
        int i2;
        int i3;
        DefaultRaise defaultRaise4;
        int i4;
        DefaultRaise defaultRaise5;
        UserEntity userEntity;
        Raise raise;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r2 = this.label;
        try {
            if (r2 == 0) {
                ResultKt.throwOnFailure(obj);
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new SetupRecurringPaymentViewModel$getUserAndBankAccount$2$userDeferred$1(this.this$0, null), 3, null);
                async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new SetupRecurringPaymentViewModel$getUserAndBankAccount$2$bankAccountsDeferred$1(this.this$0, null), 3, null);
                DefaultRaise defaultRaise6 = new DefaultRaise(false);
                defaultRaise3 = defaultRaise6;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$2 = async$default2;
                this.L$3 = defaultRaise6;
                this.L$4 = defaultRaise3;
                this.L$5 = defaultRaise3;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 1;
                Object await = async$default.await(this);
                if (await == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = 0;
                i2 = 0;
                i3 = 0;
                defaultRaise4 = defaultRaise3;
                obj = await;
                i4 = 0;
                defaultRaise5 = defaultRaise6;
            } else {
                if (r2 != 1) {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    userEntity = (UserEntity) this.L$6;
                    raise = (Raise) this.L$5;
                    DefaultRaise defaultRaise7 = (DefaultRaise) this.L$3;
                    ResultKt.throwOnFailure(obj);
                    r2 = defaultRaise7;
                    Pair pair = TuplesKt.to(userEntity, ((PaginateEntity) raise.bind((Either) obj)).getItems());
                    r2.complete();
                    return new Either.Right(pair);
                }
                int i5 = this.I$3;
                int i6 = this.I$2;
                int i7 = this.I$1;
                int i8 = this.I$0;
                ?? r6 = (Raise) this.L$5;
                ?? r8 = (Raise) this.L$4;
                DefaultRaise defaultRaise8 = (DefaultRaise) this.L$3;
                async$default2 = (Deferred) this.L$2;
                async$default = (Deferred) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    i4 = i5;
                    defaultRaise5 = defaultRaise8;
                    defaultRaise4 = r6;
                    defaultRaise3 = r8;
                    i3 = i8;
                    i2 = i7;
                    i = i6;
                } catch (RaiseCancellationException e) {
                    raiseCancellationException = e;
                    defaultRaise2 = defaultRaise8;
                    defaultRaise2.complete();
                    return new Either.Left(RaiseKt.raisedOrRethrow(raiseCancellationException, defaultRaise2));
                } catch (Throwable th2) {
                    th = th2;
                    defaultRaise = defaultRaise8;
                    defaultRaise.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            UserEntity userEntity2 = (UserEntity) defaultRaise4.bind((Either) obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
            this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
            this.L$3 = defaultRaise5;
            this.L$4 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
            this.L$5 = defaultRaise3;
            this.L$6 = userEntity2;
            this.I$0 = i3;
            this.I$1 = i2;
            this.I$2 = i;
            this.I$3 = i4;
            this.label = 2;
            Object await2 = async$default2.await(this);
            if (await2 != coroutine_suspended) {
                userEntity = userEntity2;
                obj = await2;
                raise = defaultRaise3;
                r2 = defaultRaise5;
                Pair pair2 = TuplesKt.to(userEntity, ((PaginateEntity) raise.bind((Either) obj)).getItems());
                r2.complete();
                return new Either.Right(pair2);
            }
            return coroutine_suspended;
        } catch (RaiseCancellationException e2) {
            raiseCancellationException = e2;
            defaultRaise2 = r2;
        } catch (Throwable th3) {
            th = th3;
            defaultRaise = r2;
        }
    }
}
