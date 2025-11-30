package com.moneyfarm.sections.instrument.corporateactions;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainSideEffect;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionDetailsMainScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1", f = "CorporateActionDetailsMainScreen.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ CorporateActionDetailsMainViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1(CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, Context context, Continuation<? super CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = corporateActionDetailsMainViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1(this.$viewModel, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<CorporateActionDetailsMainSideEffect> sideEffectFlow = this.$viewModel.getSideEffectFlow();
            final Context context = this.$context;
            this.label = 1;
            if (sideEffectFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainScreenKt$SideEffectHandler$1$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((CorporateActionDetailsMainSideEffect) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(CorporateActionDetailsMainSideEffect corporateActionDetailsMainSideEffect, Continuation<? super Unit> continuation) {
                    if (corporateActionDetailsMainSideEffect instanceof CorporateActionDetailsMainSideEffect.OpenPdf) {
                        CommonUtils.INSTANCE.startActivityPDF(context, ((CorporateActionDetailsMainSideEffect.OpenPdf) corporateActionDetailsMainSideEffect).m19110unboximpl());
                    } else {
                        if (!Intrinsics.areEqual(corporateActionDetailsMainSideEffect, CorporateActionDetailsMainSideEffect.DownloadError.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        MfAlertUtils.INSTANCE.showError(context, MfErrorEntity.EmptyError.INSTANCE);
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
