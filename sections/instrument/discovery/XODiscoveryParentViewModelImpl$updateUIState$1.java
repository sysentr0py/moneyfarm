package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
/* compiled from: XODiscoveryParentViewModelImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XODiscoveryParentViewModelImpl$updateUIState$1", f = "XODiscoveryParentViewModelImpl.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class XODiscoveryParentViewModelImpl$updateUIState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ XODiscoveryRootArgs $this_updateUIState;
    Object L$0;
    int label;
    final /* synthetic */ XODiscoveryParentViewModelImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryParentViewModelImpl$updateUIState$1(XODiscoveryParentViewModelImpl xODiscoveryParentViewModelImpl, XODiscoveryRootArgs xODiscoveryRootArgs, Continuation<? super XODiscoveryParentViewModelImpl$updateUIState$1> continuation) {
        super(2, continuation);
        this.this$0 = xODiscoveryParentViewModelImpl;
        this.$this_updateUIState = xODiscoveryRootArgs;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XODiscoveryParentViewModelImpl$updateUIState$1(this.this$0, this.$this_updateUIState, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((XODiscoveryParentViewModelImpl$updateUIState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        Object mapToUIModel;
        MutableStateFlow mutableStateFlow3;
        LiveDataResult success;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            mutableStateFlow.setValue(new LiveDataResult.Loading(false, null, 3, null));
            mutableStateFlow2 = this.this$0._uiStateFlow;
            this.L$0 = mutableStateFlow2;
            this.label = 1;
            mapToUIModel = this.this$0.mapToUIModel(this.$this_updateUIState, this);
            if (mapToUIModel == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableStateFlow3 = mutableStateFlow2;
            obj = mapToUIModel;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableStateFlow3 = (MutableStateFlow) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            success = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            success = new LiveDataResult.Success(((Either.Right) either).getValue());
        }
        mutableStateFlow3.setValue(success);
        return Unit.INSTANCE;
    }
}
