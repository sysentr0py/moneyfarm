package com.moneyfarm.sections.contacts.consultant;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.packages.PackageType;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.sections.contacts.consultant.ConsultantCard;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConsultantCardViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.consultant.ConsultantCardViewModel$updateCardState$1", f = "ConsultantCardViewModel.kt", i = {0, 1, 2, 2, 3, 3, 3, 3, 4, 5, 6}, l = {68, 70, 72, 82, 88, 90, 92}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "consultantCall", "$this$launch", "consultantCall", g.h, "$i$a$-let-ConsultantCardViewModel$updateCardState$1$3", "$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class ConsultantCardViewModel$updateCardState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PackageType $packageType;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ConsultantCardViewModel this$0;

    /* compiled from: ConsultantCardViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PackageType.values().length];
            try {
                iArr[PackageType.Core.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PackageType.Premium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PackageType.Private.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PackageType.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultantCardViewModel$updateCardState$1(ConsultantCardViewModel consultantCardViewModel, PackageType packageType, Continuation<? super ConsultantCardViewModel$updateCardState$1> continuation) {
        super(2, continuation);
        this.this$0 = consultantCardViewModel;
        this.$packageType = packageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ConsultantCardViewModel$updateCardState$1 consultantCardViewModel$updateCardState$1 = new ConsultantCardViewModel$updateCardState$1(this.this$0, this.$packageType, continuation);
        consultantCardViewModel$updateCardState$1.L$0 = obj;
        return consultantCardViewModel$updateCardState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ConsultantCardViewModel$updateCardState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0110, code lost:
    
        if (r2.emit(r10, r9) == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b0, code lost:
    
        if (r10 == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        if (r10.emit(r2, r9) == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0081, code lost:
    
        if (r10.emit(com.moneyfarm.sections.contacts.consultant.ConsultantCard.State.Loading.INSTANCE, r9) == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0143, code lost:
    
        if (r10.emit(com.moneyfarm.sections.contacts.consultant.ConsultantCard.State.Empty.INSTANCE, r9) == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0164, code lost:
    
        if (r10.emit(com.moneyfarm.sections.contacts.consultant.ConsultantCard.State.UpsellNoCta.INSTANCE, r9) == r0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x017f, code lost:
    
        if (r10.emit(com.moneyfarm.sections.contacts.consultant.ConsultantCard.State.Upsell.INSTANCE, r9) == r0) goto L55;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000d. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean dedicatedConsultantEnabled;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        ConsultantCard.State state;
        MutableStateFlow mutableStateFlow4;
        MutableStateFlow mutableStateFlow5;
        ConsultantCard.State state2;
        Deferred async$default;
        ConsultantCardViewModel consultantCardViewModel;
        ConsultantCard.State.ConsultantAssigned consultantAssigned;
        ConsultantCard.State state3;
        MutableStateFlow mutableStateFlow6;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                dedicatedConsultantEnabled = this.this$0.getDedicatedConsultantEnabled();
                if (!dedicatedConsultantEnabled) {
                    int i = WhenMappings.$EnumSwitchMapping$0[this.$packageType.ordinal()];
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            mutableStateFlow2 = this.this$0._state;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.label = 6;
                            break;
                        } else if (i == 4) {
                            mutableStateFlow3 = this.this$0._state;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.label = 7;
                            break;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        mutableStateFlow = this.this$0._state;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 5;
                        break;
                    }
                } else {
                    state = this.this$0.dedicatedConsultant;
                    if (state != null) {
                        mutableStateFlow5 = this.this$0._state;
                        state2 = this.this$0.dedicatedConsultant;
                        Intrinsics.checkNotNull(state2);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.label = 1;
                        break;
                    } else {
                        mutableStateFlow4 = this.this$0._state;
                        this.L$0 = coroutineScope;
                        this.label = 2;
                        break;
                    }
                    return coroutine_suspended;
                }
            case 1:
            case 5:
            case 6:
            case 7:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure(obj);
                async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ConsultantCardViewModel$updateCardState$1$consultantCall$1(this.this$0, null), 3, null);
                consultantCardViewModel = this.this$0;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                this.L$2 = consultantCardViewModel;
                this.label = 3;
                obj = async$default.await(this);
                break;
            case 3:
                consultantCardViewModel = (ConsultantCardViewModel) this.L$2;
                async$default = (Deferred) this.L$1;
                ResultKt.throwOnFailure(obj);
                Either either = (Either) obj;
                if (either instanceof Either.Right) {
                    consultantAssigned = new ConsultantCard.State.ConsultantAssigned((ConsultantEntity) ((Either.Right) either).getValue());
                } else if (either instanceof Either.Left) {
                    consultantAssigned = ((MfErrorEntity) ((Either.Left) either).getValue()) instanceof MfErrorEntity.NotFound ? ConsultantCard.State.AwaitingAssignment.INSTANCE : ConsultantCard.State.Empty.INSTANCE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                consultantCardViewModel.dedicatedConsultant = consultantAssigned;
                state3 = this.this$0.dedicatedConsultant;
                if (state3 != null) {
                    mutableStateFlow6 = this.this$0._state;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(state3);
                    this.I$0 = 0;
                    this.label = 4;
                    break;
                }
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
