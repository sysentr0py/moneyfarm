package com.moneyfarm.sections.thematics.fragments.investAmount;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.portfolio.ModelPortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioComponentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.thematics.ThematicUtilsKt;
import com.moneyfarm.sections.thematics.flow.ThematicState;
import com.moneyfarm.sections.thematics.flow.ThematicsFlowViewModel;
import com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.InputNumericField;
import java.math.BigDecimal;
import java.util.ArrayList;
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
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: ThematicAmountFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2", f = "ThematicAmountFragment.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class ThematicAmountFragment$onViewCreated$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ThematicAmountFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicAmountFragment$onViewCreated$2(ThematicAmountFragment thematicAmountFragment, Continuation<? super ThematicAmountFragment$onViewCreated$2> continuation) {
        super(2, continuation);
        this.this$0 = thematicAmountFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThematicAmountFragment$onViewCreated$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ThematicAmountFragment$onViewCreated$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThematicAmountFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2$1", f = "ThematicAmountFragment.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2$1, reason: invalid class name */
    /* loaded from: classes11.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ ThematicAmountFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ThematicAmountFragment thematicAmountFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = thematicAmountFragment;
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
        /* compiled from: ThematicAmountFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/moneyfarm/sections/thematics/flow/ThematicState;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @DebugMetadata(c = "com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2$1$1", f = "ThematicAmountFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C03111 extends SuspendLambda implements Function2<ThematicState, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ThematicAmountFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03111(ThematicAmountFragment thematicAmountFragment, Continuation<? super C03111> continuation) {
                super(2, continuation);
                this.this$0 = thematicAmountFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C03111 c03111 = new C03111(this.this$0, continuation);
                c03111.L$0 = obj;
                return c03111;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ThematicState thematicState, Continuation<? super Unit> continuation) {
                return ((C03111) create(thematicState, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ThematicAmountViewModel mViewModel;
                ThematicAmountViewModel mViewModel2;
                ThematicState thematicState = (ThematicState) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                PortfolioEntity portfolio = thematicState.getPortfolio();
                ModelPortfolioEntity portfolioModel = thematicState.getPortfolioModel();
                List<PortfolioComponentEntity> components = portfolioModel != null ? portfolioModel.getComponents() : null;
                final PortfolioConstraintAmountRange thematicThreshold = thematicState.getThematicThreshold();
                if (portfolio != null && components != null && thematicThreshold != null) {
                    HeaderBaseMarkdown.setMarkdown$default(this.this$0.getBinding().header, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17368getThematicsPageAddFundsHeaderSubtitleJxLJQgU(), new MfSParam(MfSParam.Key.Threshold.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, thematicThreshold.getMin(), false, null, 4, null))), 0, null, 6, null);
                    final double portfolioValue = ThematicUtilsKt.getPortfolioValue(portfolio);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : components) {
                        if (((PortfolioComponentEntity) obj2).getType() == PortfolioComponentEntity.ComponentType.Satellite) {
                            arrayList.add(obj2);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    double d = 0.0d;
                    while (it.hasNext()) {
                        d += ((PortfolioComponentEntity) it.next()).getWeight();
                    }
                    final double ceil = Math.ceil((portfolio.getMarketValue().doubleValue() * d) / (1 - d));
                    mViewModel = this.this$0.getMViewModel();
                    mViewModel2 = this.this$0.getMViewModel();
                    mViewModel.setAmount(mViewModel2.getAmount(), portfolioValue, thematicThreshold.getMin().doubleValue(), ceil);
                    InputNumericField inputNumericField = this.this$0.getBinding().inputAmount;
                    final ThematicAmountFragment thematicAmountFragment = this.this$0;
                    inputNumericField.setOnTextChanged(new Function4() { // from class: com.moneyfarm.sections.thematics.fragments.investAmount.ThematicAmountFragment$onViewCreated$2$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function4
                        public final Object invoke(Object obj3, Object obj4, Object obj5, Object obj6) {
                            Unit invokeSuspend$lambda$2;
                            invokeSuspend$lambda$2 = ThematicAmountFragment$onViewCreated$2.AnonymousClass1.C03111.invokeSuspend$lambda$2(ThematicAmountFragment.this, portfolioValue, thematicThreshold, ceil, (CharSequence) obj3, ((Integer) obj4).intValue(), ((Integer) obj5).intValue(), ((Integer) obj6).intValue());
                            return invokeSuspend$lambda$2;
                        }
                    });
                }
                Double portfolioTopUpAmount = thematicState.getPortfolioTopUpAmount();
                if (portfolioTopUpAmount != null) {
                    this.this$0.getBinding().inputAmount.setValue(new BigDecimal(String.valueOf(portfolioTopUpAmount.doubleValue())));
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2(ThematicAmountFragment thematicAmountFragment, double d, PortfolioConstraintAmountRange portfolioConstraintAmountRange, double d2, CharSequence charSequence, int i, int i2, int i3) {
                ThematicAmountViewModel mViewModel;
                mViewModel = thematicAmountFragment.getMViewModel();
                mViewModel.setAmount(thematicAmountFragment.getBinding().inputAmount.getValue().doubleValue(), d, portfolioConstraintAmountRange.getMin().doubleValue(), d2);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ThematicsFlowViewModel thematicFlowViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                thematicFlowViewModel = this.this$0.getThematicFlowViewModel();
                this.label = 1;
                if (FlowKt.collectLatest(thematicFlowViewModel.getFlowState(), new C03111(this.this$0, null), this) == coroutine_suspended) {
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
