package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.moneyfarm.databinding.ScreenLifeInsuranceContractConsentBinding;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentViewModel;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.salesforce.marketingcloud.push.g;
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
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: LifeInsuranceContractConsentFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$onViewCreated$9", f = "LifeInsuranceContractConsentFragment.kt", i = {}, l = {ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class LifeInsuranceContractConsentFragment$onViewCreated$9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LifeInsuranceContractConsentFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeInsuranceContractConsentFragment$onViewCreated$9(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, Continuation<? super LifeInsuranceContractConsentFragment$onViewCreated$9> continuation) {
        super(2, continuation);
        this.this$0 = lifeInsuranceContractConsentFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeInsuranceContractConsentFragment$onViewCreated$9(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LifeInsuranceContractConsentFragment$onViewCreated$9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LifeInsuranceContractConsentFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$onViewCreated$9$1", f = "LifeInsuranceContractConsentFragment.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$onViewCreated$9$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ LifeInsuranceContractConsentFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = lifeInsuranceContractConsentFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: LifeInsuranceContractConsentFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", g.h, "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractConsentViewModel$UIModel;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$onViewCreated$9$1$1", f = "LifeInsuranceContractConsentFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractConsentFragment$onViewCreated$9$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C02841 extends SuspendLambda implements Function2<LifeInsuranceContractConsentViewModel.UIModel, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LifeInsuranceContractConsentFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C02841(LifeInsuranceContractConsentFragment lifeInsuranceContractConsentFragment, Continuation<? super C02841> continuation) {
                super(2, continuation);
                this.this$0 = lifeInsuranceContractConsentFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C02841 c02841 = new C02841(this.this$0, continuation);
                c02841.L$0 = obj;
                return c02841;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(LifeInsuranceContractConsentViewModel.UIModel uIModel, Continuation<? super Unit> continuation) {
                return ((C02841) create(uIModel, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding;
                ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding2;
                ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding3;
                LifeInsuranceContractConsentViewModel.UIModel uIModel = (LifeInsuranceContractConsentViewModel.UIModel) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    screenLifeInsuranceContractConsentBinding = this.this$0.binding;
                    ScreenLifeInsuranceContractConsentBinding screenLifeInsuranceContractConsentBinding4 = null;
                    if (screenLifeInsuranceContractConsentBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenLifeInsuranceContractConsentBinding = null;
                    }
                    CellFormItemSelectionDetailed.showCheckbox$default(screenLifeInsuranceContractConsentBinding.biometricsCheckbox, uIModel.getBiometricDataUsageAgreement(), false, 2, null);
                    screenLifeInsuranceContractConsentBinding2 = this.this$0.binding;
                    if (screenLifeInsuranceContractConsentBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        screenLifeInsuranceContractConsentBinding2 = null;
                    }
                    CellFormItemSelectionDetailed.showCheckbox$default(screenLifeInsuranceContractConsentBinding2.termsAndConditionsCheckbox, uIModel.getTermsAndConditionsAgreement(), false, 2, null);
                    screenLifeInsuranceContractConsentBinding3 = this.this$0.binding;
                    if (screenLifeInsuranceContractConsentBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        screenLifeInsuranceContractConsentBinding4 = screenLifeInsuranceContractConsentBinding3;
                    }
                    screenLifeInsuranceContractConsentBinding4.cta.setEnabled(uIModel.getAllChecked());
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (FlowKt.collectLatest(this.this$0.getViewModel().getConsentsFlow(), new C02841(this.this$0, null), this) == coroutine_suspended) {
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
