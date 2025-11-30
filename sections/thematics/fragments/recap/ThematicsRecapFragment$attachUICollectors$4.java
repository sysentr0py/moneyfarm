package com.moneyfarm.sections.thematics.fragments.recap;

import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapViewModel;
import defpackage.isNotAttached;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThematicsRecapFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$attachUICollectors$4", f = "ThematicsRecapFragment.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ThematicsRecapFragment$attachUICollectors$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicsRecapFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapFragment$attachUICollectors$4(ThematicsRecapFragment thematicsRecapFragment, Continuation<? super ThematicsRecapFragment$attachUICollectors$4> continuation) {
        super(2, continuation);
        this.this$0 = thematicsRecapFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicsRecapFragment$attachUICollectors$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicsRecapFragment$attachUICollectors$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicsRecapFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$attachUICollectors$4$1", f = "ThematicsRecapFragment.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment$attachUICollectors$4$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ThematicsRecapFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThematicsRecapFragment thematicsRecapFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = thematicsRecapFragment;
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
            ThematicsRecapViewModel mViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mViewModel = this.this$0.getMViewModel();
                StateFlow<ThematicsRecapViewModel.ErrorState> errorStateFlow = mViewModel.getErrorStateFlow();
                Lifecycle lifecycle = this.this$0.getViewLifecycleOwner().getLifecycle();
                final ThematicsRecapFragment thematicsRecapFragment = this.this$0;
                this.label = 1;
                if (isNotAttached.collectLifecycleAware(errorStateFlow, lifecycle, new FlowCollector() { // from class: com.moneyfarm.sections.thematics.fragments.recap.ThematicsRecapFragment.attachUICollectors.4.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ThematicsRecapViewModel.ErrorState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(ThematicsRecapViewModel.ErrorState errorState, Continuation<? super Unit> continuation) {
                        if (errorState instanceof ThematicsRecapViewModel.ErrorState.FailAndRetry) {
                            ThematicsRecapFragment.this.setLoading(false);
                            LinearLayout errorStateContainer = ThematicsRecapFragment.this.getBinding().errorStateContainer;
                            Intrinsics.checkNotNullExpressionValue(errorStateContainer, "errorStateContainer");
                            errorStateContainer.setVisibility(0);
                            ThematicsRecapFragment.this.getBinding().errorState.onRetry(((ThematicsRecapViewModel.ErrorState.FailAndRetry) errorState).getRetryCallback());
                        } else {
                            if (!Intrinsics.areEqual(errorState, ThematicsRecapViewModel.ErrorState.Idle.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            LinearLayout errorStateContainer2 = ThematicsRecapFragment.this.getBinding().errorStateContainer;
                            Intrinsics.checkNotNullExpressionValue(errorStateContainer2, "errorStateContainer");
                            errorStateContainer2.setVisibility(8);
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
            return Unit.INSTANCE;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(this.this$0, Lifecycle.State.CREATED, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
