package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.moneyfarm.domain.entities.LiveDataResult;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XOPageCommonUI.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$BindToParent$1$1", f = "XOPageCommonUI.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class XOPageCommonUI$BindToParent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ XODiscoveryParentViewModel $parent;
    final /* synthetic */ XODiscoveryChildViewModel $this_BindToParent;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XOPageCommonUI$BindToParent$1$1(XODiscoveryParentViewModel xODiscoveryParentViewModel, Lifecycle lifecycle, XODiscoveryChildViewModel xODiscoveryChildViewModel, Continuation<? super XOPageCommonUI$BindToParent$1$1> continuation) {
        super(2, continuation);
        this.$parent = xODiscoveryParentViewModel;
        this.$lifecycle = lifecycle;
        this.$this_BindToParent = xODiscoveryChildViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new XOPageCommonUI$BindToParent$1$1(this.$parent, this.$lifecycle, this.$this_BindToParent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((XOPageCommonUI$BindToParent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (isNotAttached.collectLatestLifecycleAware(this.$parent.getUiStateFlow(), this.$lifecycle, new AnonymousClass1(this.$this_BindToParent), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: XOPageCommonUI.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.instrument.discovery.XOPageCommonUI$BindToParent$1$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2<LiveDataResult<XODiscoveryParentModel>, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(2, obj, XODiscoveryChildViewModel.class, "updateParentUiModel", "updateParentUiModel(Lcom/moneyfarm/domain/entities/LiveDataResult;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(LiveDataResult<XODiscoveryParentModel> liveDataResult, Continuation<? super Unit> continuation) {
            return XOPageCommonUI$BindToParent$1$1.invokeSuspend$updateParentUiModel((XODiscoveryChildViewModel) this.receiver, liveDataResult, continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object invokeSuspend$updateParentUiModel(XODiscoveryChildViewModel xODiscoveryChildViewModel, LiveDataResult liveDataResult, Continuation continuation) {
        xODiscoveryChildViewModel.updateParentUiModel(liveDataResult);
        return Unit.INSTANCE;
    }
}
