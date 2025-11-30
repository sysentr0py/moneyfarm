package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.promotions.PromotionEntity;
import com.moneyfarm.sections.wizard.viewmodels.components.VMFees;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMFees.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMFees$fetchPromoCodes$1", f = "VMFees.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMFees$fetchPromoCodes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VMFees this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMFees$fetchPromoCodes$1(VMFees vMFees, Continuation<? super VMFees$fetchPromoCodes$1> continuation) {
        super(2, continuation);
        this.this$0 = vMFees;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMFees$fetchPromoCodes$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMFees$fetchPromoCodes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        VMFees.UiState uiState;
        Object obj2;
        PromotionEntity promotionEntity;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, VMFees.UiState.copy$default((VMFees.UiState) value, null, null, true, null, 3, null)));
            this.label = 1;
            obj = this.this$0.getPromotionsRepository().getPromotions(this);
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
        VMFees vMFees = this.this$0;
        if (either.isLeft()) {
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            mutableStateFlow3 = vMFees._uiStateFlow;
            do {
                value3 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value3, VMFees.UiState.copy$default((VMFees.UiState) value3, null, null, false, mfErrorEntity, 3, null)));
        }
        VMFees vMFees2 = this.this$0;
        if (either.isRight()) {
            List list = (List) ((Either.Right) either).getValue();
            mutableStateFlow2 = vMFees2._uiStateFlow;
            do {
                value2 = mutableStateFlow2.getValue();
                uiState = (VMFees.UiState) value2;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (((PromotionEntity) obj2).getStatus() == PromotionEntity.Status.PendingActivation) {
                        break;
                    }
                }
                promotionEntity = (PromotionEntity) obj2;
            } while (!mutableStateFlow2.compareAndSet(value2, VMFees.UiState.copy$default(uiState, null, promotionEntity != null ? new VMFees.UiState.PromoCode.Data(promotionEntity.getCode(), promotionEntity.getDescription(), null, VMFees.UiState.PromoCode.Type.DiscountedFee, 4, null) : null, false, null, 9, null)));
            vMFees2.fetchFees();
        }
        return Unit.INSTANCE;
    }
}
