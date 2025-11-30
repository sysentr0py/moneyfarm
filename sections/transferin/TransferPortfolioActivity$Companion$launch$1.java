package com.moneyfarm.sections.transferin;

import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.salesforce.marketingcloud.push.g;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.koin.java.KoinJavaComponent;

/* compiled from: TransferPortfolioActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferin.TransferPortfolioActivity$Companion$launch$1", f = "TransferPortfolioActivity.kt", i = {0, 1, 1, 1, 1, 1}, l = {37, 40}, m = "invokeSuspend", n = {"userDataSource$delegate", "userDataSource$delegate", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-TransferPortfolioActivity$Companion$launch$1$2"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* loaded from: classes11.dex */
final class TransferPortfolioActivity$Companion$launch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferPortfolioActivity$Companion$launch$1(Context context, Continuation<? super TransferPortfolioActivity$Companion$launch$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferPortfolioActivity$Companion$launch$1(this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferPortfolioActivity$Companion$launch$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        if (r7 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0048, code lost:
    
        if (r7 == r0) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x009f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Lazy inject$default;
        Either left;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            inject$default = KoinJavaComponent.inject$default(UserDataSource.class, null, null, 6, null);
            this.L$0 = inject$default;
            this.label = 1;
            obj = invokeSuspend$lambda$0(inject$default).getUser(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                left = (Either) obj;
                Context context = this.$context;
                if (!(left instanceof Either.Right)) {
                    if (isNotAttached.canTransfer(((ProductsEntity) ((Either.Right) left).getValue()).getProducts()) && context != null) {
                        context.startActivity(new Intent(context, (Class<?>) TransferPortfolioActivity.class));
                    }
                } else if (left instanceof Either.Left) {
                    MfAlertUtils.INSTANCE.showError(context, MfErrorEntity.EmptyError.INSTANCE);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
            inject$default = (Lazy) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            UserEntity userEntity = (UserEntity) ((Either.Right) either).getValue();
            UserDataSource invokeSuspend$lambda$0 = invokeSuspend$lambda$0(inject$default);
            List<ProductEntity> portfolioApplicationsEnabledProducts = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
            this.L$0 = SpillingKt.nullOutSpilledVariable(inject$default);
            this.L$1 = SpillingKt.nullOutSpilledVariable(either);
            this.L$2 = SpillingKt.nullOutSpilledVariable(userEntity);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 2;
            obj = invokeSuspend$lambda$0.getAvailableProducts(portfolioApplicationsEnabledProducts, this);
        } else {
            if (either instanceof Either.Left) {
                left = new Either.Left((MfErrorEntity) ((Either.Left) either).getValue());
                Context context2 = this.$context;
                if (!(left instanceof Either.Right)) {
                }
                return Unit.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    private static final UserDataSource invokeSuspend$lambda$0(Lazy<? extends UserDataSource> lazy) {
        return lazy.getValue();
    }
}
