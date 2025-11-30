package com.moneyfarm.sections.contacts.phoneAppointment;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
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
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment$onBookAppointment$1", f = "VMPhoneAppointment.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {452, 458, 462, 454}, m = "invokeSuspend", n = {"raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", g.h, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-VMPhoneAppointment$onBookAppointment$1$1", "$i$a$-let-VMPhoneAppointment$onBookAppointment$1$1$1", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u242", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-VMPhoneAppointment$onBookAppointment$1$1"}, s = {"L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "I$4", "L$1", "L$2", "I$0", "I$1", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class VMPhoneAppointment$onBookAppointment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $slot;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$onBookAppointment$1(VMPhoneAppointment vMPhoneAppointment, String str, Continuation<? super VMPhoneAppointment$onBookAppointment$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
        this.$slot = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$onBookAppointment$1(this.this$0, this.$slot, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$onBookAppointment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|2|(1:(1:(1:(1:(3:8|9|10)(2:12|13))(7:14|15|16|17|18|(1:20)(2:24|(1:26)(2:27|28))|21))(10:30|31|32|33|34|35|36|37|(5:39|17|18|(0)(0)|21)|23))(1:52))(1:66)|53|54|55|(3:57|(6:59|34|35|36|37|(0))|23)(5:61|36|37|(0)|23)|(2:(0)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x01d1, code lost:
    
        if (r1.send(r0, r19) != r7) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0177, code lost:
    
        r1 = r2;
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x016d, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a2, code lost:
    
        if (r0.send(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r19) == r7) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014c  */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.moneyfarm.domain.entities.LiveDataResult] */
    /* JADX WARN: Type inference failed for: r0v48, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r10v10, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r11v9, types: [arrow.core.raise.Raise] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r2v3, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v4, types: [arrow.core.raise.DefaultRaise] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        SendChannel sendChannel;
        LiveDataResult.Failure failure;
        Channel channel;
        Channel channel2;
        VMPhoneAppointment vMPhoneAppointment;
        String str;
        DefaultRaise defaultRaise;
        Channel channel3;
        int i;
        int i2;
        DefaultRaise defaultRaise2;
        int i3;
        AppointmentRepository appointmentRepository;
        Object deleteAppointment;
        Channel channel4;
        int i4;
        DefaultRaise defaultRaise3;
        DefaultRaise defaultRaise4;
        VMPhoneAppointment vMPhoneAppointment2;
        int i5;
        String str2;
        DefaultRaise defaultRaise5;
        AppointmentRepository appointmentRepository2;
        Object bookAppointment;
        VMPhoneAppointment vMPhoneAppointment3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = this.label;
        ?? r1 = 2;
        ?? r2 = 1;
        r2 = 1;
        int i7 = 0;
        try {
        } catch (RaiseCancellationException e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        if (i6 == 0) {
            ResultKt.throwOnFailure(obj);
            channel = this.this$0.bookAppointmentChannel;
            this.label = 1;
        } else if (i6 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i6 == 2) {
                int i8 = this.I$3;
                int i9 = this.I$2;
                int i10 = this.I$1;
                int i11 = this.I$0;
                Channel channel5 = (Channel) this.L$6;
                ?? r10 = (Raise) this.L$5;
                ?? r11 = (Raise) this.L$3;
                defaultRaise2 = (DefaultRaise) this.L$2;
                String str3 = (String) this.L$1;
                VMPhoneAppointment vMPhoneAppointment4 = (VMPhoneAppointment) this.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure(obj);
                        i3 = i10;
                        channel4 = channel5;
                        vMPhoneAppointment2 = vMPhoneAppointment4;
                        str2 = str3;
                        defaultRaise5 = r11;
                        i4 = i8;
                        i7 = i11;
                        defaultRaise3 = defaultRaise2;
                        defaultRaise4 = r10;
                        i5 = i9;
                        deleteAppointment = obj;
                        defaultRaise4.bind((Either) deleteAppointment);
                        vMPhoneAppointment2.setAppointmentId(null);
                        int i12 = i4;
                        channel3 = channel4;
                        i2 = i12;
                        defaultRaise2 = defaultRaise3;
                        i = i5;
                        defaultRaise = defaultRaise5;
                        str = str2;
                        vMPhoneAppointment = vMPhoneAppointment2;
                        try {
                            appointmentRepository2 = vMPhoneAppointment.appointmentRepository;
                            String appointmentCategory = vMPhoneAppointment.getAppointmentCategory();
                            String key = vMPhoneAppointment.getType().getKey();
                            String fullPhoneNumber = vMPhoneAppointment.getFullPhoneNumber();
                            String appointmentReason = vMPhoneAppointment.getAppointmentReason();
                            this.L$0 = vMPhoneAppointment;
                            this.L$1 = defaultRaise2;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                            this.L$3 = defaultRaise;
                            this.L$4 = channel3;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.I$0 = i7;
                            this.I$1 = i3;
                            this.I$2 = i;
                            this.I$3 = i2;
                            this.label = 3;
                            bookAppointment = appointmentRepository2.bookAppointment(appointmentCategory, key, fullPhoneNumber, str, appointmentReason, this);
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            r1 = channel3;
                            r2 = defaultRaise2;
                            r2.complete();
                            sendChannel = r1;
                            obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                            VMPhoneAppointment vMPhoneAppointment5 = this.this$0;
                            if (obj2 instanceof Either.Right) {
                            }
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 4;
                        }
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        r1 = channel5;
                        r2 = defaultRaise2;
                        r2.complete();
                        sendChannel = r1;
                        obj2 = new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                        VMPhoneAppointment vMPhoneAppointment52 = this.this$0;
                        if (obj2 instanceof Either.Right) {
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.label = 4;
                    }
                    if (bookAppointment != coroutine_suspended) {
                        r1 = channel3;
                        r2 = defaultRaise2;
                        vMPhoneAppointment3 = vMPhoneAppointment;
                        Object bind = defaultRaise.bind((Either<? extends Error, ? extends Object>) bookAppointment);
                        vMPhoneAppointment3.setAppointmentId((String) bind);
                        r2.complete();
                        sendChannel = r1;
                        obj2 = new Either.Right((String) bind);
                        VMPhoneAppointment vMPhoneAppointment522 = this.this$0;
                        if (obj2 instanceof Either.Right) {
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.label = 4;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    r2 = defaultRaise2;
                    r2.complete();
                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                }
            }
            if (i6 != 3) {
                if (i6 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Channel channel6 = (Channel) this.L$4;
            ?? r0 = (Raise) this.L$3;
            DefaultRaise defaultRaise6 = (DefaultRaise) this.L$1;
            vMPhoneAppointment3 = (VMPhoneAppointment) this.L$0;
            ResultKt.throwOnFailure(obj);
            defaultRaise = r0;
            bookAppointment = obj;
            r1 = channel6;
            r2 = defaultRaise6;
            Object bind2 = defaultRaise.bind((Either<? extends Error, ? extends Object>) bookAppointment);
            vMPhoneAppointment3.setAppointmentId((String) bind2);
            r2.complete();
            sendChannel = r1;
            obj2 = new Either.Right((String) bind2);
            VMPhoneAppointment vMPhoneAppointment5222 = this.this$0;
            if (obj2 instanceof Either.Right) {
                vMPhoneAppointment5222.setAppointmentId((String) ((Either.Right) obj2).getValue());
                failure = new LiveDataResult.Success(Unit.INSTANCE);
            } else if (obj2 instanceof Either.Left) {
                failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) obj2).getValue());
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.label = 4;
        }
        channel2 = this.this$0.bookAppointmentChannel;
        vMPhoneAppointment = this.this$0;
        str = this.$slot;
        DefaultRaise defaultRaise7 = new DefaultRaise(false);
        defaultRaise = defaultRaise7;
        String appointmentId = vMPhoneAppointment.getAppointmentId();
        if (appointmentId != null) {
            appointmentRepository = vMPhoneAppointment.appointmentRepository;
            this.L$0 = vMPhoneAppointment;
            this.L$1 = str;
            this.L$2 = defaultRaise7;
            this.L$3 = defaultRaise;
            this.L$4 = SpillingKt.nullOutSpilledVariable(appointmentId);
            this.L$5 = defaultRaise;
            this.L$6 = channel2;
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.I$3 = 0;
            this.I$4 = 0;
            this.label = 2;
            deleteAppointment = appointmentRepository.deleteAppointment(appointmentId, this);
            if (deleteAppointment != coroutine_suspended) {
                channel4 = channel2;
                i4 = 0;
                defaultRaise3 = defaultRaise7;
                defaultRaise4 = defaultRaise;
                vMPhoneAppointment2 = vMPhoneAppointment;
                i3 = 0;
                i5 = 0;
                str2 = str;
                defaultRaise5 = defaultRaise4;
                defaultRaise4.bind((Either) deleteAppointment);
                vMPhoneAppointment2.setAppointmentId(null);
                int i122 = i4;
                channel3 = channel4;
                i2 = i122;
                defaultRaise2 = defaultRaise3;
                i = i5;
                defaultRaise = defaultRaise5;
                str = str2;
                vMPhoneAppointment = vMPhoneAppointment2;
                appointmentRepository2 = vMPhoneAppointment.appointmentRepository;
                String appointmentCategory2 = vMPhoneAppointment.getAppointmentCategory();
                String key2 = vMPhoneAppointment.getType().getKey();
                String fullPhoneNumber2 = vMPhoneAppointment.getFullPhoneNumber();
                String appointmentReason2 = vMPhoneAppointment.getAppointmentReason();
                this.L$0 = vMPhoneAppointment;
                this.L$1 = defaultRaise2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
                this.L$3 = defaultRaise;
                this.L$4 = channel3;
                this.L$5 = null;
                this.L$6 = null;
                this.I$0 = i7;
                this.I$1 = i3;
                this.I$2 = i;
                this.I$3 = i2;
                this.label = 3;
                bookAppointment = appointmentRepository2.bookAppointment(appointmentCategory2, key2, fullPhoneNumber2, str, appointmentReason2, this);
                if (bookAppointment != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        channel3 = channel2;
        i = 0;
        i2 = 0;
        defaultRaise2 = defaultRaise7;
        i3 = 0;
        appointmentRepository2 = vMPhoneAppointment.appointmentRepository;
        String appointmentCategory22 = vMPhoneAppointment.getAppointmentCategory();
        String key22 = vMPhoneAppointment.getType().getKey();
        String fullPhoneNumber22 = vMPhoneAppointment.getFullPhoneNumber();
        String appointmentReason22 = vMPhoneAppointment.getAppointmentReason();
        this.L$0 = vMPhoneAppointment;
        this.L$1 = defaultRaise2;
        this.L$2 = SpillingKt.nullOutSpilledVariable(defaultRaise);
        this.L$3 = defaultRaise;
        this.L$4 = channel3;
        this.L$5 = null;
        this.L$6 = null;
        this.I$0 = i7;
        this.I$1 = i3;
        this.I$2 = i;
        this.I$3 = i2;
        this.label = 3;
        bookAppointment = appointmentRepository2.bookAppointment(appointmentCategory22, key22, fullPhoneNumber22, str, appointmentReason22, this);
        if (bookAppointment != coroutine_suspended) {
        }
        return coroutine_suspended;
    }
}
