package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.databinding.ScreenLifeInsuranceSignBrokerageMandateBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.components.NotificationView;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: LifeInsuranceSignBrokerageMandateFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7", f = "LifeInsuranceSignBrokerageMandateFragment.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LifeInsuranceSignBrokerageMandateFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7(LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment, Continuation<? super LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceSignBrokerageMandateFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifeInsuranceSignBrokerageMandateFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7$1", f = "LifeInsuranceSignBrokerageMandateFragment.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment$onViewCreated$7$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LifeInsuranceSignBrokerageMandateFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lifeInsuranceSignBrokerageMandateFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<LiveDataResult<Unit>> uiStateFlow = this.this$0.getViewModel().getUiStateFlow();
                final LifeInsuranceSignBrokerageMandateFragment lifeInsuranceSignBrokerageMandateFragment = this.this$0;
                this.label = 1;
                if (uiStateFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceSignBrokerageMandateFragment.onViewCreated.7.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((LiveDataResult<Unit>) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(LiveDataResult<Unit> liveDataResult, Continuation<? super Unit> continuation) {
                        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding;
                        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding2;
                        ScreenLifeInsuranceSignBrokerageMandateBinding screenLifeInsuranceSignBrokerageMandateBinding3 = null;
                        if ((liveDataResult instanceof LiveDataResult.ErrorException) || (liveDataResult instanceof LiveDataResult.Failure)) {
                            screenLifeInsuranceSignBrokerageMandateBinding = LifeInsuranceSignBrokerageMandateFragment.this.binding;
                            if (screenLifeInsuranceSignBrokerageMandateBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                screenLifeInsuranceSignBrokerageMandateBinding3 = screenLifeInsuranceSignBrokerageMandateBinding;
                            }
                            NotificationView notification = screenLifeInsuranceSignBrokerageMandateBinding3.notification;
                            Intrinsics.checkNotNullExpressionValue(notification, "notification");
                            notification.setVisibility(0);
                            LifeInsuranceSignBrokerageMandateFragment.this.setLoading(false);
                        } else if (liveDataResult instanceof LiveDataResult.Loading) {
                            LifeInsuranceSignBrokerageMandateFragment.this.setLoading(true);
                        } else if (liveDataResult instanceof LiveDataResult.Success) {
                            screenLifeInsuranceSignBrokerageMandateBinding2 = LifeInsuranceSignBrokerageMandateFragment.this.binding;
                            if (screenLifeInsuranceSignBrokerageMandateBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                screenLifeInsuranceSignBrokerageMandateBinding3 = screenLifeInsuranceSignBrokerageMandateBinding2;
                            }
                            NotificationView notification2 = screenLifeInsuranceSignBrokerageMandateBinding3.notification;
                            Intrinsics.checkNotNullExpressionValue(notification2, "notification");
                            notification2.setVisibility(8);
                            LifeInsuranceSignBrokerageMandateFragment.this.setLoading(false);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.STARTED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
}
