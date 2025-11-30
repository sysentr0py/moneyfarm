package com.moneyfarm.sections.newproductintro.lifeinsurance;

import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.databinding.FragmentLifeInsuranceConsentSheetBinding;
import com.moneyfarm.databinding.LayerLoadingBinding;
import com.salesforce.marketingcloud.analytics.stats.b;
import kotlin.KotlinNothingValueException;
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
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: LifeInsuranceConsentSheetFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$onViewCreated$5", f = "LifeInsuranceConsentSheetFragment.kt", i = {}, l = {b.l}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class LifeInsuranceConsentSheetFragment$onViewCreated$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LifeInsuranceConsentSheetFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceConsentSheetFragment$onViewCreated$5(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment, Continuation<? super LifeInsuranceConsentSheetFragment$onViewCreated$5> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceConsentSheetFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceConsentSheetFragment$onViewCreated$5(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceConsentSheetFragment$onViewCreated$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifeInsuranceConsentSheetFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$onViewCreated$5$1", f = "LifeInsuranceConsentSheetFragment.kt", i = {}, l = {b.m}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment$onViewCreated$5$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LifeInsuranceConsentSheetFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lifeInsuranceConsentSheetFragment;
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
            LifeInsuranceConsentViewModel viewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                viewModel = this.this$0.getViewModel();
                StateFlow<Boolean> loadingFlow = viewModel.getLoadingFlow();
                final LifeInsuranceConsentSheetFragment lifeInsuranceConsentSheetFragment = this.this$0;
                this.label = 1;
                if (loadingFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.newproductintro.lifeinsurance.LifeInsuranceConsentSheetFragment.onViewCreated.5.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(boolean z, Continuation<? super Unit> continuation) {
                        FragmentLifeInsuranceConsentSheetBinding fragmentLifeInsuranceConsentSheetBinding;
                        LifeInsuranceConsentSheetFragment.this.setCancelable(!z);
                        fragmentLifeInsuranceConsentSheetBinding = LifeInsuranceConsentSheetFragment.this.binding;
                        if (fragmentLifeInsuranceConsentSheetBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentLifeInsuranceConsentSheetBinding = null;
                        }
                        LayerLoadingBinding layerLoadingBinding = fragmentLifeInsuranceConsentSheetBinding.loadingView;
                        layerLoadingBinding.progressLayer.setEnabled(z);
                        layerLoadingBinding.progressLayer.setRefreshing(z);
                        FrameLayout wait = layerLoadingBinding.wait;
                        Intrinsics.checkNotNullExpressionValue(wait, "wait");
                        wait.setVisibility(z ? 0 : 8);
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
