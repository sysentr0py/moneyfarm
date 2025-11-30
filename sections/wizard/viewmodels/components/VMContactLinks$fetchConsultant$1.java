package com.moneyfarm.sections.wizard.viewmodels.components;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMContactLinks.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMContactLinks$fetchConsultant$1", f = "VMContactLinks.kt", i = {1, 1}, l = {40, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "invokeSuspend", n = {"consultant", "onLinkClick"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class VMContactLinks$fetchConsultant$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VMContactLinks this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMContactLinks$fetchConsultant$1(VMContactLinks vMContactLinks, Context context, Continuation<? super VMContactLinks$fetchConsultant$1> continuation) {
        super(2, continuation);
        this.this$0 = vMContactLinks;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMContactLinks$fetchConsultant$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMContactLinks$fetchConsultant$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        if (r3 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008e, code lost:
    
        if (r1.emit(r3, r6) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
    
        if (r7 == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        ActionCardRow consultantActionCardForPortfolioPreview;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getUserDataSource().getUserConsultant(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        ConsultantEntity consultantEntity = (ConsultantEntity) ((Either) obj).getOrNull();
        if (consultantEntity == null || !FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultant())) {
            consultantEntity = null;
        }
        final VMContactLinks vMContactLinks = this.this$0;
        final Context context = this.$context;
        Function0<Unit> function0 = new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMContactLinks$fetchConsultant$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$lambda$1;
                invokeSuspend$lambda$1 = VMContactLinks$fetchConsultant$1.invokeSuspend$lambda$1(VMContactLinks.this, context);
                return invokeSuspend$lambda$1;
            }
        };
        mutableStateFlow = this.this$0._uiStateFlow;
        if (consultantEntity != null) {
            consultantActionCardForPortfolioPreview = ProductUtils.INSTANCE.getDedicatedConsultantActionCard(this.$context, consultantEntity, function0);
        }
        consultantActionCardForPortfolioPreview = ProductUtils.INSTANCE.getConsultantActionCardForPortfolioPreview(function0);
        this.L$0 = SpillingKt.nullOutSpilledVariable(consultantEntity);
        this.L$1 = SpillingKt.nullOutSpilledVariable(function0);
        this.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(VMContactLinks vMContactLinks, Context context) {
        vMContactLinks.getManager().track(new TrackableEvent.WizardConsultantStarted(vMContactLinks.getParamContext().getKey()));
        AppRouter.navigateTo$default(vMContactLinks.getAppRouter(), context, new AppRoute.ModalRouteContactUs(vMContactLinks.getParamContext(), null, vMContactLinks.getParamReason(), false, 10, null), false, 4, null);
        return Unit.INSTANCE;
    }
}
