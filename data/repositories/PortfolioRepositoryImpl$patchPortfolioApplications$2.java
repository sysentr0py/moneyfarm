package com.moneyfarm.data.repositories;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioApplicationMapper;
import com.moneyfarm.data.publicApi.PortfolioApplication;
import com.moneyfarm.data.publicApi.Product;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$patchPortfolioApplications$2", f = "PortfolioRepositoryImpl.kt", i = {}, l = {TypedValues.AttributesType.TYPE_EASING}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$patchPortfolioApplications$2 extends SuspendLambda implements Function1<Continuation<? super PortfolioApplicationEntity>, Object> {
    final /* synthetic */ String $applicationId;
    final /* synthetic */ Boolean $isFindCheckTransfer;
    final /* synthetic */ Boolean $isTransfer;
    final /* synthetic */ Product $p;
    final /* synthetic */ String $portfolioName;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$patchPortfolioApplications$2(PortfolioRepositoryImpl portfolioRepositoryImpl, String str, Product product, String str2, Boolean bool, Boolean bool2, Continuation<? super PortfolioRepositoryImpl$patchPortfolioApplications$2> continuation) {
        super(1, continuation);
        this.this$0 = portfolioRepositoryImpl;
        this.$applicationId = str;
        this.$p = product;
        this.$portfolioName = str2;
        this.$isTransfer = bool;
        this.$isFindCheckTransfer = bool2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$patchPortfolioApplications$2(this.this$0, this.$applicationId, this.$p, this.$portfolioName, this.$isTransfer, this.$isFindCheckTransfer, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super PortfolioApplicationEntity> continuation) {
        return ((PortfolioRepositoryImpl$patchPortfolioApplications$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioApplicationMapper portfolioApplicationMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.patchPortfolioApplications(this.$applicationId, this.$p, this.$portfolioName, this.$isTransfer, this.$isFindCheckTransfer, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        portfolioApplicationMapper = this.this$0.portfolioApplicationMapper;
        return portfolioApplicationMapper.mapFrom((PortfolioApplication) obj);
    }
}
