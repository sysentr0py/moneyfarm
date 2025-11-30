package com.moneyfarm.sections.wizard.viewmodels.components;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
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
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$fetchConsultant$1", f = "VMPortfolioRecommendationPreview.kt", i = {1, 1}, l = {TypedValues.Custom.TYPE_BOOLEAN, 914}, m = "invokeSuspend", n = {"consultant", "onLinkClick"}, s = {"L$0", "L$1"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$fetchConsultant$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$fetchConsultant$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Context context, Continuation<? super VMPortfolioRecommendationPreview$fetchConsultant$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPortfolioRecommendationPreview$fetchConsultant$1(this.this$0, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$fetchConsultant$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006f, code lost:
    
        if (r4 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008c, code lost:
    
        if (r1.emit(r4, r6) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008e, code lost:
    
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
        final VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview = this.this$0;
        Function0<Unit> function0 = new Function0() { // from class: com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$fetchConsultant$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$lambda$1;
                invokeSuspend$lambda$1 = VMPortfolioRecommendationPreview$fetchConsultant$1.invokeSuspend$lambda$1(VMPortfolioRecommendationPreview.this);
                return invokeSuspend$lambda$1;
            }
        };
        mutableStateFlow = this.this$0._supportStateFlow;
        if (consultantEntity != null) {
            consultantActionCardForPortfolioPreview = ProductUtils.INSTANCE.getDedicatedConsultantActionCard(this.$context, consultantEntity, function0);
        }
        consultantActionCardForPortfolioPreview = ProductUtils.INSTANCE.getConsultantActionCardForPortfolioPreview(function0);
        this.L$0 = SpillingKt.nullOutSpilledVariable(consultantEntity);
        this.L$1 = SpillingKt.nullOutSpilledVariable(function0);
        this.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview) {
        Channel channel;
        vMPortfolioRecommendationPreview.trackSupportEvent();
        channel = vMPortfolioRecommendationPreview.appRouterNavigationChannel;
        ContactUsBottomSheet.Holder holder = ContactUsBottomSheet.Holder.WizardPfPreview;
        Product product = vMPortfolioRecommendationPreview.getProduct();
        channel.mo9388trySendJP2dKIU(new AppRoute.ModalRouteContactUs(holder, null, product != null ? product.getKey() : null, false, 10, null));
        return Unit.INSTANCE;
    }
}
