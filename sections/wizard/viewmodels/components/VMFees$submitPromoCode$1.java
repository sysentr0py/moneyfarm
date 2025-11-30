package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.promotions.ApplyPromoResponseEntity;
import com.moneyfarm.sections.wizard.viewmodels.components.VMFees;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMFees.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMFees$submitPromoCode$1", f = "VMFees.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMFees$submitPromoCode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $promoCode;
    int label;
    final /* synthetic */ VMFees this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMFees$submitPromoCode$1(VMFees vMFees, String str, Continuation<? super VMFees$submitPromoCode$1> continuation) {
        super(2, continuation);
        this.this$0 = vMFees;
        this.$promoCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMFees$submitPromoCode$1(this.this$0, this.$promoCode, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMFees$submitPromoCode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        MutableStateFlow mutableStateFlow4;
        Object value4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, VMFees.UiState.copy$default((VMFees.UiState) value, null, null, true, null, 3, null)));
            this.label = 1;
            obj = this.this$0.getPromotionsRepository().postPromotionsApplyCode(this.$promoCode, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        String str = this.$promoCode;
        VMFees vMFees = this.this$0;
        if (either.isLeft()) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            if ((mfErrorEntity instanceof MfErrorEntity.BadRequest) && Intrinsics.areEqual(((MfErrorEntity.BadRequest) mfErrorEntity).getErrorMessage(), "promotion-already-associated-to-user")) {
                if (str.length() > 0) {
                    vMFees.getManager().track(new TrackableEvent.PromoCodeInserted(str, true));
                }
                mutableStateFlow4 = vMFees._uiStateFlow;
                do {
                    value4 = mutableStateFlow4.getValue();
                } while (!mutableStateFlow4.compareAndSet(value4, VMFees.UiState.copy$default((VMFees.UiState) value4, null, null, false, null, 11, null)));
                vMFees.fetchPromoCodes();
                return Unit.INSTANCE;
            }
            if (str.length() > 0) {
                vMFees.getManager().track(new TrackableEvent.PromoCodeInserted(str, false));
            }
            mutableStateFlow3 = vMFees._uiStateFlow;
            do {
                value3 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value3, VMFees.UiState.copy$default((VMFees.UiState) value3, null, new VMFees.UiState.PromoCode.Error(mfErrorEntity), false, null, 9, null)));
        }
        String str2 = this.$promoCode;
        VMFees vMFees2 = this.this$0;
        if (either.isRight()) {
            ApplyPromoResponseEntity applyPromoResponseEntity = (ApplyPromoResponseEntity) ((Either.Right) either).getValue();
            if (str2.length() > 0) {
                vMFees2.getManager().track(new TrackableEvent.PromoCodeInserted(str2, true));
            }
            mutableStateFlow2 = vMFees2._uiStateFlow;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, VMFees.UiState.copy$default((VMFees.UiState) value2, null, new VMFees.UiState.PromoCode.Data(applyPromoResponseEntity.getCode(), applyPromoResponseEntity.getDescription(), null, VMFees.UiState.PromoCode.Type.DiscountedFee, 4, null), false, null, 9, null)));
            vMFees2.fetchFees();
        }
        return Unit.INSTANCE;
    }
}
