package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.UserForm;
import com.moneyfarm.domain.entities.user.Citizenship;
import com.moneyfarm.domain.entities.user.TaxResidence;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocument;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentStatus;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.apache.commons.lang3.StringUtils;

/* compiled from: ForeignTaxFormRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/trading/UserForm;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl$getUserForm$2", f = "ForeignTaxFormRepositoryImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE, 63, 64, 65}, m = "invokeSuspend", n = {"$this$coroutineScope", "taxResidence", "citizenship", "document", "$this$coroutineScope", "taxResidence", "citizenship", "document", SentryBaseEvent.JsonKeys.USER, "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u241", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ForeignTaxFormRepositoryImpl$getUserForm$2$1", "$this$coroutineScope", "taxResidence", "citizenship", "document", SentryBaseEvent.JsonKeys.USER, "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u241", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ForeignTaxFormRepositoryImpl$getUserForm$2$1", "$this$coroutineScope", "taxResidence", "citizenship", "document", SentryBaseEvent.JsonKeys.USER, "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u241", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ForeignTaxFormRepositoryImpl$getUserForm$2$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes9.dex */
final class ForeignTaxFormRepositoryImpl$getUserForm$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends UserForm>>, Object> {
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
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ ForeignTaxFormRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeignTaxFormRepositoryImpl$getUserForm$2(ForeignTaxFormRepositoryImpl foreignTaxFormRepositoryImpl, Continuation<? super ForeignTaxFormRepositoryImpl$getUserForm$2> continuation) {
        super(2, continuation);
        this.this$0 = foreignTaxFormRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ForeignTaxFormRepositoryImpl$getUserForm$2 foreignTaxFormRepositoryImpl$getUserForm$2 = new ForeignTaxFormRepositoryImpl$getUserForm$2(this.this$0, continuation);
        foreignTaxFormRepositoryImpl$getUserForm$2.L$0 = obj;
        return foreignTaxFormRepositoryImpl$getUserForm$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends UserForm>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, UserForm>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, UserForm>> continuation) {
        return ((ForeignTaxFormRepositoryImpl$getUserForm$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0215  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        DefaultRaise defaultRaise;
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        UserDataSource userDataSource;
        Object user;
        Deferred deferred;
        UserEntity userEntity;
        DefaultRaise defaultRaise2;
        int i;
        DefaultRaise defaultRaise3;
        String str;
        String joinToString$default;
        Object await;
        Deferred deferred2;
        Deferred deferred3;
        int i2;
        int i3;
        Deferred deferred4;
        UserEntity userEntity2;
        DefaultRaise defaultRaise4;
        int i4;
        UserEntity.PersonalDetails personalDetails;
        UserEntity.PersonalDetails personalDetails2;
        UserEntity.PersonalDetails personalDetails3;
        Object await2;
        Deferred deferred5;
        Deferred deferred6;
        DefaultRaise defaultRaise5;
        int i5;
        Citizenship citizenship;
        Raise raise;
        Object await3;
        TaxResidence taxResidence;
        TaxReliefDocument taxReliefDocument;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        String str2 = null;
        try {
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ForeignTaxFormRepositoryImpl$getUserForm$2$taxResidence$1(this.this$0, null), 3, null);
                    async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ForeignTaxFormRepositoryImpl$getUserForm$2$citizenship$1(this.this$0, null), 3, null);
                    async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ForeignTaxFormRepositoryImpl$getUserForm$2$document$1(this.this$0, null), 3, null);
                    userDataSource = this.this$0.userDataSource;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = async$default;
                    this.L$2 = async$default2;
                    this.L$3 = async$default3;
                    this.label = 1;
                    user = userDataSource.getUser(this);
                    if (user != coroutine_suspended) {
                        deferred = async$default;
                    }
                    return coroutine_suspended;
                }
                if (i6 != 1) {
                    if (i6 == 2) {
                        i2 = this.I$3;
                        int i7 = this.I$2;
                        i3 = this.I$1;
                        i4 = this.I$0;
                        String str3 = (String) this.L$7;
                        defaultRaise3 = (Raise) this.L$6;
                        DefaultRaise defaultRaise6 = (DefaultRaise) this.L$5;
                        UserEntity userEntity3 = (UserEntity) this.L$4;
                        deferred2 = (Deferred) this.L$3;
                        Deferred deferred7 = (Deferred) this.L$2;
                        deferred3 = (Deferred) this.L$1;
                        try {
                            ResultKt.throwOnFailure(obj);
                            deferred4 = deferred7;
                            userEntity2 = userEntity3;
                            joinToString$default = str3;
                            i = i7;
                            defaultRaise4 = defaultRaise6;
                            await = obj;
                            Citizenship citizenship2 = (Citizenship) await;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                            this.L$3 = deferred2;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(userEntity2);
                            this.L$5 = defaultRaise4;
                            this.L$6 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                            this.L$7 = citizenship2;
                            this.L$8 = joinToString$default;
                            this.L$9 = defaultRaise3;
                            this.I$0 = i4;
                            this.I$1 = i3;
                            this.I$2 = i;
                            this.I$3 = i2;
                            this.label = 3;
                            await2 = deferred3.await(this);
                            if (await2 != coroutine_suspended) {
                                deferred5 = deferred4;
                                deferred6 = deferred2;
                                defaultRaise5 = defaultRaise4;
                                i5 = i2;
                                citizenship = citizenship2;
                                raise = defaultRaise3;
                                TaxResidence taxResidence2 = (TaxResidence) defaultRaise3.bind((Either) await2);
                                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred5);
                                this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                                this.L$4 = SpillingKt.nullOutSpilledVariable(userEntity2);
                                this.L$5 = defaultRaise5;
                                this.L$6 = SpillingKt.nullOutSpilledVariable(raise);
                                this.L$7 = citizenship;
                                this.L$8 = joinToString$default;
                                this.L$9 = taxResidence2;
                                this.I$0 = i4;
                                this.I$1 = i3;
                                this.I$2 = i;
                                this.I$3 = i5;
                                this.label = 4;
                                await3 = deferred6.await(this);
                                if (await3 != coroutine_suspended) {
                                }
                            }
                            return coroutine_suspended;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            defaultRaise = defaultRaise6;
                            defaultRaise.complete();
                            return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                        } catch (Throwable th) {
                            th = th;
                            defaultRaise = defaultRaise6;
                            defaultRaise.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                    }
                    if (i6 != 3) {
                        if (i6 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        taxResidence = (TaxResidence) this.L$9;
                        String str4 = (String) this.L$8;
                        citizenship = (Citizenship) this.L$7;
                        defaultRaise = (DefaultRaise) this.L$5;
                        ResultKt.throwOnFailure(obj);
                        joinToString$default = str4;
                        await3 = obj;
                        taxReliefDocument = (TaxReliefDocument) ((Either) await3).getOrNull();
                        if (taxReliefDocument != null || (r2 = taxReliefDocument.getStatus()) == null) {
                            TaxReliefDocumentStatus taxReliefDocumentStatus = TaxReliefDocumentStatus.INVALID;
                        }
                        UserForm userForm = new UserForm(joinToString$default, citizenship, taxResidence, taxReliefDocumentStatus);
                        defaultRaise.complete();
                        return new Either.Right(userForm);
                    }
                    int i8 = this.I$3;
                    int i9 = this.I$2;
                    i3 = this.I$1;
                    i4 = this.I$0;
                    Raise raise2 = (Raise) this.L$9;
                    String str5 = (String) this.L$8;
                    Citizenship citizenship3 = (Citizenship) this.L$7;
                    Raise raise3 = (Raise) this.L$6;
                    defaultRaise5 = (DefaultRaise) this.L$5;
                    userEntity2 = (UserEntity) this.L$4;
                    Deferred deferred8 = (Deferred) this.L$3;
                    Deferred deferred9 = (Deferred) this.L$2;
                    Deferred deferred10 = (Deferred) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        deferred5 = deferred9;
                        deferred6 = deferred8;
                        deferred3 = deferred10;
                        defaultRaise3 = raise2;
                        i = i9;
                        i5 = i8;
                        citizenship = citizenship3;
                        raise = raise3;
                        joinToString$default = str5;
                        await2 = obj;
                        TaxResidence taxResidence22 = (TaxResidence) defaultRaise3.bind((Either) await2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred5);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(deferred6);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(userEntity2);
                        this.L$5 = defaultRaise5;
                        this.L$6 = SpillingKt.nullOutSpilledVariable(raise);
                        this.L$7 = citizenship;
                        this.L$8 = joinToString$default;
                        this.L$9 = taxResidence22;
                        this.I$0 = i4;
                        this.I$1 = i3;
                        this.I$2 = i;
                        this.I$3 = i5;
                        this.label = 4;
                        await3 = deferred6.await(this);
                        if (await3 != coroutine_suspended) {
                            taxResidence = taxResidence22;
                            defaultRaise = defaultRaise5;
                            taxReliefDocument = (TaxReliefDocument) ((Either) await3).getOrNull();
                            if (taxReliefDocument != null) {
                            }
                            TaxReliefDocumentStatus taxReliefDocumentStatus2 = TaxReliefDocumentStatus.INVALID;
                            UserForm userForm2 = new UserForm(joinToString$default, citizenship, taxResidence, taxReliefDocumentStatus2);
                            defaultRaise.complete();
                            return new Either.Right(userForm2);
                        }
                        return coroutine_suspended;
                    } catch (RaiseCancellationException e2) {
                        e = e2;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
                    } catch (Throwable th2) {
                        th = th2;
                        defaultRaise = defaultRaise5;
                        defaultRaise.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                async$default3 = (Deferred) this.L$3;
                Deferred deferred11 = (Deferred) this.L$2;
                deferred = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                async$default2 = deferred11;
                user = obj;
                defaultRaise3 = defaultRaise2;
                String firstName = (userEntity == null || (personalDetails3 = userEntity.getPersonalDetails()) == null) ? null : personalDetails3.getFirstName();
                if (userEntity == null || (personalDetails2 = userEntity.getPersonalDetails()) == null || (str = personalDetails2.getMiddleName()) == null || StringsKt.isBlank(str)) {
                    str = null;
                }
                if (userEntity != null && (personalDetails = userEntity.getPersonalDetails()) != null) {
                    str2 = personalDetails.getLastName();
                }
                joinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) new String[]{firstName, str, str2}), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = deferred;
                this.L$2 = SpillingKt.nullOutSpilledVariable(async$default2);
                this.L$3 = async$default3;
                this.L$4 = SpillingKt.nullOutSpilledVariable(userEntity);
                this.L$5 = defaultRaise2;
                this.L$6 = defaultRaise3;
                this.L$7 = joinToString$default;
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 2;
                await = async$default2.await(this);
                if (await != coroutine_suspended) {
                    deferred2 = async$default3;
                    deferred3 = deferred;
                    i2 = 0;
                    i3 = 0;
                    deferred4 = async$default2;
                    userEntity2 = userEntity;
                    defaultRaise4 = defaultRaise2;
                    i4 = 0;
                    Citizenship citizenship22 = (Citizenship) await;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(deferred4);
                    this.L$3 = deferred2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(userEntity2);
                    this.L$5 = defaultRaise4;
                    this.L$6 = SpillingKt.nullOutSpilledVariable(defaultRaise3);
                    this.L$7 = citizenship22;
                    this.L$8 = joinToString$default;
                    this.L$9 = defaultRaise3;
                    this.I$0 = i4;
                    this.I$1 = i3;
                    this.I$2 = i;
                    this.I$3 = i2;
                    this.label = 3;
                    await2 = deferred3.await(this);
                    if (await2 != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            } catch (RaiseCancellationException e3) {
                e = e3;
                defaultRaise = defaultRaise2;
                defaultRaise.complete();
                return new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise));
            } catch (Throwable th3) {
                th = th3;
                defaultRaise = defaultRaise2;
                defaultRaise.complete();
                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
            }
            userEntity = (UserEntity) ((Either) user).getOrNull();
            i = 0;
            defaultRaise2 = new DefaultRaise(false);
        } catch (RaiseCancellationException e4) {
            e = e4;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
