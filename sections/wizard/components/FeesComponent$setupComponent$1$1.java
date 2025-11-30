package com.moneyfarm.sections.wizard.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMFees;
import com.moneyfarm.ui.InputTextField;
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
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: FeesComponent.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.components.FeesComponent$setupComponent$1$1", f = "FeesComponent.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class FeesComponent$setupComponent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ VMComponent $component;
    final /* synthetic */ Fragment $this_with;
    int label;
    final /* synthetic */ FeesComponent this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeesComponent$setupComponent$1$1(VMComponent vMComponent, Fragment fragment, FeesComponent feesComponent, Continuation<? super FeesComponent$setupComponent$1$1> continuation) {
        super(2, continuation);
        this.$component = vMComponent;
        this.$this_with = fragment;
        this.this$0 = feesComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeesComponent$setupComponent$1$1(this.$component, this.$this_with, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FeesComponent$setupComponent$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeesComponent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "uiState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.wizard.components.FeesComponent$setupComponent$1$1$1", f = "FeesComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.wizard.components.FeesComponent$setupComponent$1$1$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<VMFees.UiState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FeesComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FeesComponent feesComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = feesComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VMFees.UiState uiState, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(uiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InputTextField inputTextField;
            VMFees.UiState uiState = (VMFees.UiState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.getParent().setLoading(uiState.getLoading());
            MfErrorEntity error = uiState.getError();
            if (error != null) {
                MfAlertUtils.INSTANCE.showError(this.this$0.getParent().getPageActivity(), error);
            }
            VMFees.UiState.Fees fees = uiState.getFees();
            if (fees != null) {
                this.this$0.setupFeesNew(fees.getStaticFees(), fees.getPipFees());
            }
            VMFees.UiState.PromoCode promoCode = uiState.getPromoCode();
            if (promoCode == null || (promoCode instanceof VMFees.UiState.PromoCode.Data)) {
                this.this$0.setPromoCodeInputFieldErrorState(null, false);
                inputTextField = this.this$0.mPromoInput;
                inputTextField.setText(null);
                this.this$0.setupPromoCode((VMFees.UiState.PromoCode.Data) uiState.getPromoCode());
            } else {
                if (!(promoCode instanceof VMFees.UiState.PromoCode.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (((VMFees.UiState.PromoCode.Error) uiState.getPromoCode()).getError() instanceof MfErrorEntity.BadRequest) {
                    this.this$0.setPromoCodeInputFieldErrorState(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17689getWizardComponentFeesPromoErrorInvalidJxLJQgU(), new MfSParam[0]), true);
                } else {
                    MfAlertUtils.INSTANCE.showError(this.this$0.getParent().getPageActivity(), ((VMFees.UiState.PromoCode.Error) uiState.getPromoCode()).getError());
                }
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
            StateFlow<VMFees.UiState> uiStateFlow = ((VMFees) this.$component).getUiStateFlow();
            Lifecycle lifecycle = this.$this_with.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            this.label = 1;
            if (isNotAttached.collectLatestLifecycleAware(uiStateFlow, lifecycle, new AnonymousClass1(this.this$0, null), this) == coroutine_suspended) {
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
